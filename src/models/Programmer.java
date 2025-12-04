package models;

import enums.Language;

public class Programmer {
    private Long id;
    private String name;
    private int salary;
    private Language language;

    public Programmer() {
    }

    public Programmer(Long id, String name, int salary, Language language) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.language = language;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    @Override
    public String toString() {
        return "\n Programmer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", language=" + language +
                '}';
    }
}
