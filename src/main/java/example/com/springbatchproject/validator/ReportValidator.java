package example.com.springbatchproject.validator;

import example.com.springbatchproject.entity.Report;
import org.springframework.stereotype.Component;

@Component
public class ReportValidator {

    public boolean isValid(Report report) {
        if (report == null) return false;
        if (report.getYear() < 2000) return false;
        if (report.getValue() == null || report.getValue().isEmpty()) return false;
        // Можно добавить другие проверки
        return true;
    }
}
