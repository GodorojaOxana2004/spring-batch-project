package example.com.springbatchproject.processor;

import example.com.springbatchproject.entity.Report;
import example.com.springbatchproject.validator.ReportValidator;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CustomItemProcessor implements ItemProcessor<Report, Report> {


    private final ReportValidator validator;

    @Autowired
    public CustomItemProcessor(ReportValidator validator) {
        this.validator = validator;
    }


    @Override
    public Report process(Report item) {

        if (item.getIndustryAggregation() != null)
            item.setIndustryAggregation(item.getIndustryAggregation().trim());

        if (item.getIndustryCodeNzsio() != null)
            item.setIndustryCodeNzsio(item.getIndustryCodeNzsio().trim());

        if (item.getIndustryNameNzsio() != null)
            item.setIndustryNameNzsio(item.getIndustryNameNzsio().trim());

        if (item.getUnits() != null)
            item.setUnits(item.getUnits().trim());

        if (item.getVariableCode() != null)
            item.setVariableCode(item.getVariableCode().trim());

        if (item.getVariableName() != null)
            item.setVariableName(item.getVariableName().trim());

        if (item.getVariableCategory() != null)
            item.setVariableCategory(item.getVariableCategory().trim());

        if (item.getIndustryCodeAnzsic06() != null)
            item.setIndustryCodeAnzsic06(item.getIndustryCodeAnzsic06().trim());

        if (!validator.isValid(item)) {
            return null;
        }

        return item;
    }
}
