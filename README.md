Конечно! Я подготовила подробный `README.md` для твоего Spring Batch проекта, учитывая работу с CSV, XML, базой данных и Tasklet для перемещения файлов.

---

```markdown
# Spring Batch Project

**Проект:** Spring Batch Demo — импорт данных из CSV в базу данных, конвертация в XML и перемещение исходного файла.  

**Стек:**  
- Java 21  
- Spring Boot 3.3.2  
- Spring Batch 5.1.2  
- Spring Data JPA  
- MySQL  
- JAXB (для XML)  

---

## 📂 Структура проекта

```

springBatchProject/
├─ src/main/java/example/com/springbatchproject/
│  ├─ SpringBatchProjectApplication.java       # Точка входа
│  ├─ entity/
│  │  └─ Report.java                           # Entity для данных CSV
│  ├─ mapper/
│  │  └─ ReportFieldSetMapper.java             # Mapper для CSV → Entity
│  ├─ processor/
│  │  └─ CustomItemProcessor.java              # Processor (опционально)
│  ├─ tasklet/
│  │  └─ MoveCsvTasklet.java                   # Tasklet для перемещения CSV
│  └─ config/                                  # XML-конфиги Spring Batch
│     ├─ context.xml
│     ├─ database.xml
│     └─ jobs/job-batch-demo.xml               # Описание Job
├─ src/main/resources/csv/input/
│  └─ report.csv                               # Исходный CSV
├─ src/main/resources/csv/processed/           # Папка для перемещенных CSV
├─ src/main/resources/xml/outputs/
│  └─ report.xml                               
└─ pom.xml

````

---

## 📝 Описание работы Job

Job `DemoJobXMLWriter` состоит из трёх шагов:

1. **Step 1 – CSV → DB**
   - Чтение CSV через `FlatFileItemReader`.
   - Обработка данных через `CustomItemProcessor`.
   - Запись в базу данных через `JdbcBatchItemWriter`.

2. **Step 2 – CSV → XML**
   - Чтение CSV через `FlatFileItemReader`.
   - Обработка данных через `CustomItemProcessor`.
   - Запись в XML через `StaxEventItemWriter` с использованием `Jaxb2Marshaller`.

3. **Step 3 – Move CSV**
   - Tasklet `MoveCsvTasklet` перемещает CSV в папку `processed`.

---

## ⚙️ Конфигурация

### application.properties
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/testdb
spring.datasource.username=user
spring.datasource.password=User123!
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
````

---

### XML Job Configuration (`job-batch-demo.xml`)

```xml
<batch:job id="DemoJobXMLWriter">
    <batch:step id="step1_csv_to_db">
        <batch:tasklet>
            <batch:chunk reader="csvFileItemReader" writer="jdbcItemWriter" commit-interval="10"/>
        </batch:tasklet>
        <batch:next on="COMPLETED" to="step2_xml_writer"/>
    </batch:step>

    <batch:step id="step2_xml_writer">
        <batch:tasklet>
            <batch:chunk reader="csvFileItemReader" writer="xmlItemWriter" processor="itemProcessor" commit-interval="10"/>
        </batch:tasklet>
        <batch:next on="COMPLETED" to="step3_move_csv"/>
    </batch:step>

    <batch:step id="step3_move_csv">
        <batch:tasklet>
            <bean class="example.com.springbatchproject.tasklet.MoveCsvTasklet">
                <property name="sourceFile" value="csv/input/report.csv"/>
                <property name="targetDirectory" value="csv/processed/"/>
            </bean>
        </batch:tasklet>
    </batch:step>
</batch:job>
```

---

## 🔹 Ключевые классы

### `Report.java` (Entity)

* Поля соответствуют колонкам CSV.
* JAXB аннотации для XML (`@XmlRootElement`, `@XmlElement`).

### `ReportFieldSetMapper.java`

* Преобразует строки CSV в объект `Report`.

### `CustomItemProcessor.java`

* Опционально обрабатывает данные (например, обрезка строк, проверка).

### `MoveCsvTasklet.java`

* Перемещает CSV после завершения Job.
* Сеттеры `sourceFile` и `targetDirectory` задаются в XML.

---

## 🚀 Запуск проекта

```java
ConfigurableApplicationContext context = SpringApplication.run(SpringBatchProjectApplication.class, args);
JobLauncher jobLauncher = context.getBean(JobLauncher.class);
Job job = context.getBean("DemoJobXMLWriter", Job.class);

JobParameters params = new JobParametersBuilder()
        .addLong("time", System.currentTimeMillis())
        .toJobParameters();

jobLauncher.run(job, params);
```

**Пояснение:**

1. Создаём Spring Context.
2. Получаем `JobLauncher` и `Job`.
3. Создаём уникальные `JobParameters`.
4. Запускаем Job.

---

## ⚡ Логика работы Spring Batch

```
[CSV файл]
    │
    ▼
[Step 1: CSV → DB] 
    Reader → Processor → Writer
    │
    ▼
[Step 2: CSV → XML] 
    Reader → Processor → Writer
    │
    ▼
[Step 3: Move CSV] 
    Tasklet (перемещение)
    │
    ▼
[Job завершён]
```

---

## 🛠 Ошибки и их решение

* **`InvalidPathException: Illegal char <:>`**
  → Используй нормальный путь Windows без `file:` префикса:

  ```xml
  <property name="sourceFile" value="csv/input/report.csv"/>
  ```

* **Job не видит Step**
  → Все `step` должны быть связаны через `next` или `flow`.

---

## ✅ Результат

После успешного запуска:

1. Данные из CSV записаны в базу.
2. Создан XML-файл с данными.
3. CSV перемещён в папку `processed`.

---

## 📌 Примечания

* Commit interval в chunk влияет на транзакции.
* Tasklet выполняется один раз после завершения основного потока.
* Spring Batch хранит метаданные о запуске Job в таблицах `BATCH_*` в базе данных.

```
