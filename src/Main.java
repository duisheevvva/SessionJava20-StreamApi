import enums.Language;
import models.Programmer;
import service.ProgrammerService;
import service.serviceImpl.ProgrammerServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ProgrammerService programmerService = new ProgrammerServiceImpl();
    programmerService.saveProgrammer(new Programmer(1L,"Aidana",400000, Language.JAVA));
    programmerService.saveProgrammer(new Programmer(2L,"Adina", 500000,Language.GO));
    programmerService.saveProgrammer(new Programmer(3L,"Sapargul",200000, Language.JS));
    programmerService.saveProgrammer(new Programmer(4L,"Muhammad",700000, Language.JAVA));
    programmerService.saveProgrammer(new Programmer(5L,"Samagan", 300000,Language.JS));
    programmerService.saveProgrammer(new Programmer(6L,"Timur", 600000,Language.GO));
    programmerService.saveProgrammer(new Programmer(7L,"Elmirbek",800000, Language.PYTHON));
    programmerService.saveProgrammer(new Programmer(8L,"Rashid", 900000,Language.PYTHON));
    programmerService.saveProgrammer(new Programmer(9L,"Munarbek",400000, Language.JS));
    programmerService.saveProgrammer(new Programmer(10L,"Nursultan", 700000,Language.JAVA));

//    System.out.println(programmerService.getByIdProgrammer(4L));

//    System.out.println(programmerService.getAllJavaProgrammers());
//    System.out.println(programmerService.countProgrammer());
//    System.out.println(programmerService.sortBySalary());
//    System.out.println(programmerService.skip3Programmers());
    System.out.println(programmerService.getMaxSalaryProgrammer());


}
