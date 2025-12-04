package service;

import models.Programmer;

import java.util.List;

public interface ProgrammerService {
    String saveProgrammer(Programmer programmer);
    List<Programmer> getAllProgrammer();
    Programmer getByIdProgrammer(Long id);
    String update(Long id, Programmer programmer);
    String delete(Long id);
    List<Programmer> getAllJavaProgrammers();
    int countProgrammer();
    List<Programmer> sortBySalary();
    List<Programmer> skip3Programmers();
    Programmer getMaxSalaryProgrammer();
}
