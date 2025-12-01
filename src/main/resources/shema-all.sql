DROP TABLE IF EXISTS report_table;

CREATE TABLE report_table
(
    id                              INT NOT NULL AUTO_INCREMENT,
    year                            INT,
    industry_aggregation_nzsio      VARCHAR(255),
    industry_code_nzsio             VARCHAR(255),
    industry_name_nzsio             VARCHAR(255),
    units                           VARCHAR(255),
    variable_code                   VARCHAR(255),
    variable_name                   VARCHAR(255),
    variable_category               VARCHAR(255),
    value                           VARCHAR(255),
    industry_code_anzsic06          VARCHAR(255),
    PRIMARY KEY (id)
);
