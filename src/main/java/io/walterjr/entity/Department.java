package io.walterjr.entity;

public class Department {
    private Integer id;
    private String code;
    private String name;
    private String abbreviation;
    private String description;
    private String url;
    private String jurisdiction_code;
    private String tags;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getJurisdiction_code() {
        return jurisdiction_code;
    }

    public void setJurisdiction_code(String jurisdiction_code) {
        this.jurisdiction_code = jurisdiction_code;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", abbreviation='" + abbreviation + '\'' +
                ", description='" + description + '\'' +
                ", url='" + url + '\'' +
                ", jurisdiction_code='" + jurisdiction_code + '\'' +
                ", tags='" + tags + '\'' +
                '}';
    }
}
