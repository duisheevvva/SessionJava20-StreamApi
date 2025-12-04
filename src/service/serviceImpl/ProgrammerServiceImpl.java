package service.serviceImpl;

import dao.ProgrammerDao;
import dao.daoImpl.ProgrammerDaoImpl;
import models.Programmer;
import service.ProgrammerService;

import java.util.List;

public class ProgrammerServiceImpl implements ProgrammerService {

    private final ProgrammerDao programmerDao = new ProgrammerDaoImpl();
    @Override
    public String saveProgrammer(Programmer programmer) {
        programmerDao.saveProgrammer(programmer);
        return "Success";
    }

    @Override
    public List<Programmer> getAllProgrammer() {
        return programmerDao.getAllProgrammer();
    }

    @Override
    public Programmer getByIdProgrammer(Long id) {
        return programmerDao.getByIdProgrammer(id);
    }

    @Override
    public String update(Long id, Programmer programmer) {
       return programmerDao.update(id, programmer);
    }

    @Override
    public String delete(Long id) {
        return programmerDao.delete(id);
    }

    @Override
    public List<Programmer> getAllJavaProgrammers() {
        return programmerDao.getAllJavaProgrammers();
    }

    @Override
    public int countProgrammer() {
        return programmerDao.countProgrammer();
    }

    @Override
    public List<Programmer> sortBySalary() {
        return programmerDao.sortBySalary();
    }

    @Override
    public List<Programmer> skip3Programmers() {
        return programmerDao.skip3Programmers();
    }

    @Override
    public Programmer getMaxSalaryProgrammer() {
        return programmerDao.getMaxSalaryProgrammer();
    }
}
