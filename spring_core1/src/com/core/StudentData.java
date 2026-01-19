package com.core;

public class StudentData {

    private Integer stuId;     // correct variable name
    private String stdName;
    private Float stdHt;

    // Display method
    void dispData() {
        System.out.println("stud data is " + stuId + "\t" + stdName + "\t" + stdHt);
    }

    @Override
    public String toString() {
        return "StudentData [stuId=" + stuId + ", stdName=" + stdName + ", stdHt=" + stdHt + "]";
    }

    // CORRECT getter + setter for stuId
    public Integer getStuId() {
        return stuId;
    }

    public void setStuId(Integer stuId) {
        this.stuId = stuId;
    }

    // getter/setter for stdName
    public String getStdName() {
        return stdName;
    }

    public void setStdName(String stdName) {
        this.stdName = stdName;
    }

    // getter/setter for stdHt
    public Float getStdHt() {
        return stdHt;
    }

    public void setStdHt(Float stdHt) {
        this.stdHt = stdHt;
    }

    // Parameterized constructor
    public StudentData(Integer stuId, String stdName, Float stdHt) {
        super();
        this.stuId = stuId;
        this.stdName = stdName;
        this.stdHt = stdHt;
    }

    // Default constructor
    public StudentData() {
        super();
    }
}
