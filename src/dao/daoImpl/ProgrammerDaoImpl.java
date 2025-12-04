package dao.daoImpl;

import dao.ProgrammerDao;
import db.Database;
import enums.Language;
import models.Programmer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProgrammerDaoImpl implements ProgrammerDao {
    @Override
    public void saveProgrammer(Programmer programmer) {
        Database.programmers.add(programmer);
    }

    @Override
    public List<Programmer> getAllProgrammer() {
        return Database.programmers;
    }

    @Override
    public Programmer getByIdProgrammer(Long id) {
        return Database.programmers.stream()
                .filter( (programmer) -> programmer.getId().equals(id))
                .findFirst().get() ;
    }

    @Override
    public String update(Long id, Programmer programmer) {
        Programmer oldProgrammer = getByIdProgrammer(id);
        oldProgrammer.setName(programmer.getName());
        oldProgrammer.setSalary(programmer.getSalary());
        oldProgrammer.setLanguage(programmer.getLanguage());
        return "Success";
    }

    @Override
    public String delete(Long id) {
        Programmer programmer = getByIdProgrammer(id);
        Database.programmers.remove(programmer);
        return "Success";
    }

    @Override
    public List<Programmer> getAllJavaProgrammers() {
//        return Database.programmers.stream()
//               .filter( (programmer) -> programmer.getLanguage() == Language.JAVA).toList();
        List<Programmer> javaProgrammers= new ArrayList<>();
        for (Programmer programmer: Database.programmers){
            if (programmer.getLanguage() == Language.JAVA){
                 javaProgrammers.add(programmer);
            }
        }
        return javaProgrammers;
    }

    @Override
    public int countProgrammer() {
        return (int) Database.programmers.stream().count();
    }

    @Override
    public List<Programmer> sortBySalary() {
        return Database.programmers.stream()
                .sorted(Comparator.comparing(Programmer::getSalary).reversed()).toList();
    }

    @Override
    public List<Programmer> skip3Programmers() {
        return Database.programmers.stream().skip(3).toList();
    }

    @Override
    public Programmer getMaxSalaryProgrammer() {
        return Database.programmers.stream()
                .max(Comparator.comparing(Programmer::getSalary)).get();
    }
}
