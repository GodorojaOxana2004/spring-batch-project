package example.com.springbatchproject.config;

import example.com.springbatchproject.entity.AnnualEnterprise;
import example.com.springbatchproject.repository.AnnualEnterpriseRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.util.StringUtils;

import java.util.List;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;
    private final AnnualEnterpriseRepository annualEnterpriseRepository;

    public BatchConfig(JobRepository jobRepository,
                       PlatformTransactionManager transactionManager,
                       AnnualEnterpriseRepository annualEnterpriseRepository) {
        this.jobRepository = jobRepository;
        this.transactionManager = transactionManager;
        this.annualEnterpriseRepository = annualEnterpriseRepository;
    }

    // --- Кастомный FieldSetMapper с улучшенной обработкой ошибок ---
    public static class AnnualEnterpriseFieldSetMapper implements FieldSetMapper<AnnualEnterprise> {
        @Override
        public AnnualEnterprise mapFieldSet(FieldSet fieldSet) {
            AnnualEnterprise ae = new AnnualEnterprise();

            try {
                // Детальное логирование для отладки
                System.out.println("=== Parsing CSV row ===");
                System.out.println("FieldSet: " + fieldSet.toString());

                // Конвертация year с trim()
                String yearStr = fieldSet.readString("Year");
                System.out.println("Year raw value: '" + yearStr + "'");
                if (yearStr != null && !yearStr.trim().isEmpty()) {
                    ae.setYear(Integer.parseInt(yearStr.trim()));
                }

                // Все строковые поля
                ae.setIndustryAggregationNZSIOC(fieldSet.readString("Industry_aggregation_NZSIOC"));
                ae.setIndustryCodeNZSIOC(fieldSet.readString("Industry_code_NZSIOC"));
                ae.setIndustryNameNZSIOC(fieldSet.readString("Industry_name_NZSIOC"));
                ae.setUnits(fieldSet.readString("Units"));
                ae.setVariableCode(fieldSet.readString("Variable_code"));
                ae.setVariableName(fieldSet.readString("Variable_name"));
                ae.setVariableCategory(fieldSet.readString("Variable_category"));

                // Конвертация value с trim()
                String valueStr = fieldSet.readString("Value");
                System.out.println("Value raw value: '" + valueStr + "'");
                if (valueStr != null && !valueStr.trim().isEmpty()) {
                    ae.setValue(Long.parseLong(valueStr.trim()));
                }

                ae.setIndustryCodeANZSIC06(fieldSet.readString("Industry_code_ANZSIC06"));

                System.out.println("Successfully parsed: Year=" + ae.getYear() +
                        ", Industry=" + ae.getIndustryNameNZSIOC() +
                        ", Value=" + ae.getValue());

            } catch (NumberFormatException e) {
                System.err.println("ERROR: Неверный формат числа в строке CSV");
                System.err.println("FieldSet: " + fieldSet.toString());
                e.printStackTrace();
                throw new RuntimeException("Ошибка парсинга числового значения", e);
            } catch (Exception e) {
                System.err.println("ERROR: Общая ошибка при разборе строки CSV");
                System.err.println("FieldSet: " + fieldSet.toString());
                e.printStackTrace();
                throw new RuntimeException("Ошибка парсинга CSV строки", e);
            }

            return ae;
        }
    }

    // --- LineMapper ---
    @Bean
    public LineMapper<AnnualEnterprise> lineMapper() {
        DefaultLineMapper<AnnualEnterprise> lineMapper = new DefaultLineMapper<>();

        DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer() {
            @Override
            protected List<String> doTokenize(String line) {
                return List.of(StringUtils.commaDelimitedListToStringArray(
                        line.replace("\",\"", "\";\"")
                ));
            }
        };

        tokenizer.setDelimiter(";");
        tokenizer.setQuoteCharacter('"');
        tokenizer.setStrict(false);

        tokenizer.setNames(
                "Year",
                "Industry_aggregation_NZSIOC",
                "Industry_code_NZSIOC",
                "Industry_name_NZSIOC",
                "Units",
                "Variable_code",
                "Variable_name",
                "Variable_category",
                "Value",
                "Industry_code_ANZSIC06"
        );

        lineMapper.setLineTokenizer(tokenizer);
        lineMapper.setFieldSetMapper(new AnnualEnterpriseFieldSetMapper());

        return lineMapper;
    }

    // --- Reader с кодировкой ---
    @Bean
    public FlatFileItemReader<AnnualEnterprise> reader() {
        FlatFileItemReader<AnnualEnterprise> reader = new FlatFileItemReader<>();
        reader.setResource(new ClassPathResource("annual-enterprise-survey-2024-financial-year-provisional.csv"));
        reader.setLinesToSkip(1); // пропускаем заголовок
        reader.setLineMapper(lineMapper());
        reader.setStrict(true); // выбросит ошибку, если файла нет
        reader.setEncoding("UTF-8"); // явно указываем кодировку

        // Добавляем имя для reader (для отладки)
        reader.setName("csvReader");

        return reader;
    }

    // --- Writer с улучшенным логированием ---
    @Bean
    public ItemWriter<AnnualEnterprise> writer() {
        return items -> {
            System.out.println("=== Writing batch of " + items.size() + " items ===");
            items.forEach(ae -> {
                System.out.println(
                        "Saving entity -> Year: " + ae.getYear() +
                                ", Value: " + ae.getValue() +
                                ", Industry: " + ae.getIndustryNameNZSIOC() +
                                ", Variable: " + ae.getVariableName()
                );
            });
            annualEnterpriseRepository.saveAll(items);
            System.out.println(" Batch saved successfully");
        };
    }

    // --- Step ---
    @Bean
    public Step csvToDbStep() {
        return new StepBuilder("csvToDbStep", jobRepository)
                .<AnnualEnterprise, AnnualEnterprise>chunk(100, transactionManager)
                .reader(reader())
                .writer(writer())
                .faultTolerant()
                .skipLimit(10) // пропускаем до 10 ошибочных строк
                .skip(Exception.class) // какие исключения пропускать
                .build();
    }

    // --- Job ---
    @Bean
    public Job importCsvToDbJob() {
        return new JobBuilder("importCsvToDbJob", jobRepository)
                .start(csvToDbStep())
                .incrementer(new org.springframework.batch.core.launch.support.RunIdIncrementer()) // Позволяет запускать Job многократно
                .build();
    }
}

