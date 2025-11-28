package example.com.springbatchproject.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;
import example.com.springbatchproject.entity.Report;

@Component
public class CustomItemProcessor implements ItemProcessor<Report, Report> {
    @Override
    public Report process(Report item) {
        // Можно обработать данные, например, обрезать строки
        if (item.getFirstName() != null) item.setFirstName(item.getFirstName().trim());
        if (item.getLastName() != null) item.setLastName(item.getLastName().trim());
        return item;
    }
}
