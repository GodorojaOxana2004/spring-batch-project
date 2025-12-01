package example.com.springbatchproject.entity;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "report")
public class Report {

    private int year;
    private String industryAggregation;
    private String industryCodeNzsio;
    private String industryNameNzsio;
    private String units;
    private String variableCode;
    private String variableName;
    private String variableCategory;
    private String value;
    private String industryCodeAnzsic06;

    @XmlElement(name = "Year")
    public int getYear() {
        return year;
    }

    @XmlElement(name = "Industry_aggregation_NZSIOC")
    public String getIndustryAggregation() {
        return industryAggregation;
    }

    @XmlElement(name = "Industry_code_NZSIOC")
    public String getIndustryCodeNzsio() {
        return industryCodeNzsio;
    }

    @XmlElement(name = "Industry_name_NZSIOC")
    public String getIndustryNameNzsio() {
        return industryNameNzsio;
    }

    @XmlElement(name = "Units")
    public String getUnits() {
        return units;
    }

    @XmlElement(name = "Variable_code")
    public String getVariableCode() {
        return variableCode;
    }

    @XmlElement(name = "Variable_name")
    public String getVariableName() {
        return variableName;
    }

    @XmlElement(name = "Variable_category")
    public String getVariableCategory() {
        return variableCategory;
    }

    @XmlElement(name = "Value")
    public String getValue() {
        return value;
    }

    @XmlElement(name = "Industry_code_ANZSIC06")
    public String getIndustryCodeAnzsic06() {
        return industryCodeAnzsic06;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setIndustryAggregation(String industryAggregation) {
        this.industryAggregation = industryAggregation;
    }

    public void setIndustryCodeNzsio(String industryCodeNzsio) {
        this.industryCodeNzsio = industryCodeNzsio;
    }

    public void setIndustryNameNzsio(String industryNameNzsio) {
        this.industryNameNzsio = industryNameNzsio;
    }

    public void setUnits(String units) {
        this.units = units;
    }

    public void setVariableCode(String variableCode) {
        this.variableCode = variableCode;
    }

    public void setVariableName(String variableName) {
        this.variableName = variableName;
    }

    public void setVariableCategory(String variableCategory) {
        this.variableCategory = variableCategory;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public void setIndustryCodeAnzsic06(String industryCodeAnzsic06) {
        this.industryCodeAnzsic06 = industryCodeAnzsic06;
    }

    @Override
    public String toString() {
        return "Report{" +
                "year=" + year +
                ", industryAggregation='" + industryAggregation + '\'' +
                ", industryCodeNzsio='" + industryCodeNzsio + '\'' +
                ", industryNameNzsio='" + industryNameNzsio + '\'' +
                ", units='" + units + '\'' +
                ", variableCode='" + variableCode + '\'' +
                ", variableName='" + variableName + '\'' +
                ", variableCategory='" + variableCategory + '\'' +
                ", value=" + value +
                ", industryCodeAnzsic06='" + industryCodeAnzsic06 + '\'' +
                '}';
    }
}
