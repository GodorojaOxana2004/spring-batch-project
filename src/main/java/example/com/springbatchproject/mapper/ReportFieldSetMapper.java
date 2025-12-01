package example.com.springbatchproject.mapper;

import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.validation.BindException;
import example.com.springbatchproject.entity.Report;

public class ReportFieldSetMapper implements FieldSetMapper<Report> {

    @Override
    public Report mapFieldSet(FieldSet fieldSet) throws BindException {
        Report report = new Report();
        report.setYear(fieldSet.readInt("year"));
        report.setIndustryAggregation(fieldSet.readString("industryAggregation"));
        report.setIndustryCodeNzsio(fieldSet.readString("industryCodeNzsio"));
        report.setIndustryNameNzsio(fieldSet.readString("industryNameNzsio"));
        report.setUnits(fieldSet.readString("units"));
        report.setVariableCode(fieldSet.readString("variableCode"));
        report.setVariableName(fieldSet.readString("variableName"));
        report.setVariableCategory(fieldSet.readString("variableCategory"));
        report.setValue(fieldSet.readString("value"));
        report.setIndustryCodeAnzsic06(fieldSet.readString("industryCodeAnzsic06"));
        return report;
    }
}
