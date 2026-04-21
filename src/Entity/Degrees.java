package Entity;

public class Degrees {
    private int degree_id;
    private String degree_name;
    private String emp_id;
    private String degree_date ;
    private String school_name ;
    private int degree_year;
    private String degree_classification;

    public Degrees() {
    }

    public Degrees(int degree_id, String degree_name, String emp_id, String degree_date, String school_name, int degree_year, String degree_classification) {
        this.degree_id = degree_id;
        this.degree_name = degree_name;
        this.emp_id = emp_id;
        this.degree_date = degree_date;
        this.school_name = school_name;
        this.degree_year = degree_year;
        this.degree_classification = degree_classification;
    }

    public int getDegree_id() {
        return degree_id;
    }

    public void setDegree_id(int degree_id) {
        this.degree_id = degree_id;
    }

    public String getDegree_name() {
        return degree_name;
    }

    public void setDegree_name(String degree_name) {
        this.degree_name = degree_name;
    }

    public String getEmp_id() {
        return emp_id;
    }

    public void setEmp_id(String emp_id) {
        this.emp_id = emp_id;
    }

    public String getDegree_date() {
        return degree_date;
    }

    public void setDegree_date(String degree_date) {
        this.degree_date = degree_date;
    }

    public String getSchool_name() {
        return school_name;
    }

    public void setSchool_name(String school_name) {
        this.school_name = school_name;
    }

    public int getDegree_year() {
        return degree_year;
    }

    public void setDegree_year(int degree_year) {
        this.degree_year = degree_year;
    }

    public String getDegree_classification() {
        return degree_classification;
    }

    public void setDegree_classification(String degree_classification) {
        this.degree_classification = degree_classification;
    }
}
