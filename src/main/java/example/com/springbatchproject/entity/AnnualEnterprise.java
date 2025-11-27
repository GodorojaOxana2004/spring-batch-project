package example.com.springbatchproject.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "annual_enterprise")
public class AnnualEnterprise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ИЗМЕНЕНО: убрали nullable = false, чтобы разрешить пустые значения
    @Column(name = "year")
    private Integer year;

    @Column(name = "value")
    private Long value;

    @Column(name = "industry_aggregation_nzsioc", length = 500)
    private String industryAggregationNZSIOC;

    @Column(name = "industry_code_anzsic06", length = 1000) // Увеличено для длинных описаний
    private String industryCodeANZSIC06;

    @Column(name = "industry_code_nzsioc", length = 100)
    private String industryCodeNZSIOC;

    @Column(name = "industry_name_nzsioc", length = 500)
    private String industryNameNZSIOC;

    @Column(name = "units", length = 100)
    private String units;

    @Column(name = "variable_category", length = 200)
    private String variableCategory;

    @Column(name = "variable_code", length = 100)
    private String variableCode;

    @Column(name = "variable_name", length = 500)
    private String variableName;

    // --- Getters and Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Long getValue() {
        return value;
    }

    public void setValue(Long value) {
        this.value = value;
    }

    public String getIndustryAggregationNZSIOC() {
        return industryAggregationNZSIOC;
    }

    public void setIndustryAggregationNZSIOC(String industryAggregationNZSIOC) {
        this.industryAggregationNZSIOC = industryAggregationNZSIOC;
    }

    public String getIndustryCodeANZSIC06() {
        return industryCodeANZSIC06;
    }

    public void setIndustryCodeANZSIC06(String industryCodeANZSIC06) {
        this.industryCodeANZSIC06 = industryCodeANZSIC06;
    }

    public String getIndustryCodeNZSIOC() {
        return industryCodeNZSIOC;
    }

    public void setIndustryCodeNZSIOC(String industryCodeNZSIOC) {
        this.industryCodeNZSIOC = industryCodeNZSIOC;
    }

    public String getIndustryNameNZSIOC() {
        return industryNameNZSIOC;
    }

    public void setIndustryNameNZSIOC(String industryNameNZSIOC) {
        this.industryNameNZSIOC = industryNameNZSIOC;
    }

    public String getUnits() {
        return units;
    }

    public void setUnits(String units) {
        this.units = units;
    }

    public String getVariableCategory() {
        return variableCategory;
    }

    public void setVariableCategory(String variableCategory) {
        this.variableCategory = variableCategory;
    }

    public String getVariableCode() {
        return variableCode;
    }

    public void setVariableCode(String variableCode) {
        this.variableCode = variableCode;
    }

    public String getVariableName() {
        return variableName;
    }

    public void setVariableName(String variableName) {
        this.variableName = variableName;
    }

    @Override
    public String toString() {
        return "AnnualEnterprise{" +
                "id=" + id +
                ", year=" + year +
                ", value=" + value +
                ", industryNameNZSIOC='" + industryNameNZSIOC + '\'' +
                ", variableName='" + variableName + '\'' +
                '}';
    }
}