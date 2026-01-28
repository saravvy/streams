package app;

import java.time.LocalDate;
import java.time.Month;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Company {

    public void runStreamExcercise(){
        System.out.println("velkommen til firmaet");

        List<Employee> employees = List.of(
                new Employee("Benny Olsen",     LocalDate.of(1985, 2, 10), "Salg",        34000),
                new Employee("Anna Larsen",     LocalDate.of(1998, 7, 21), "Marketing",   31000),
                new Employee("Thomas Nielsen",  LocalDate.of(1975, 11, 3), "IT",          52000),
                new Employee("Sara Madsen",     LocalDate.of(1992, 4, 14), "HR",          38000),
                new Employee("Jonas Pedersen",  LocalDate.of(2001, 9, 30), "Support",     28000),
                new Employee("Lene Kristensen", LocalDate.of(1968, 1, 5),  "Ledelse",     65000),
                new Employee("Mikkel Hansen",   LocalDate.of(1989, 6, 18), "IT",          47000),
                new Employee("Fatima Ali",      LocalDate.of(1995, 2, 8), "Økonomi",     42000),
                new Employee("Peter Sørensen",  LocalDate.of(1983, 3, 25), "Produktion",  36000),
                new Employee("Emma Jensen",     LocalDate.of(2003, 5, 2),  "Student",     22000)
        );

       //print alle ud
        employees.stream().forEach(e -> System.out.println(e));

        //beregn gennemsnitalder
        double gennemsnitAlder = employees.stream().collect(Collectors.averagingDouble(e -> e.getAge()));
        System.out.println(gennemsnitAlder);

        //find medarbejder med hæjeste løn

        Employee highestSalary = employees.stream().max(Comparator.comparingInt(e -> e.getSalary())).get();
        System.out.println("medarbejder med højeste løn" + highestSalary);

        //Gruper efter afdeling og beregn gennemsnitsløn pr. afdeling.
        Map<String, Double> gennemsnitslønafdeling = employees.stream().collect(Collectors.groupingBy(e -> e.getDepartment(),Collectors.averagingDouble(e->e.getSalary())));

        gennemsnitslønafdeling.forEach((afdeling, løn) -> System.out.println(afdeling + "," + løn) );


        //Tæl antal medarbejdere i hver afdeling.
        Map<String, Long> antalemployeesperafdeling = employees.stream().collect(Collectors.groupingBy(Employee :: getDepartment, Collectors.counting()));
        antalemployeesperafdeling.forEach((department, employee)-> System.out.println(department + "," + employee));

        //find de 3 ældste medarbejdere

        List<Employee> treældste = employees.stream().sorted(Comparator.comparingInt(Employee :: getAge).reversed()).limit(3).toList();

        treældste.forEach(e-> System.out.println(e));

        //Filtrér og vis medarbejdere med løn over en given grænse.
        int limit = 40000;
        List<Employee> overgrænse = employees.stream().filter(employee -> employee.getSalary() > limit).toList();
        System.out.println("Medarbejder over grænnsenn");
        overgrænse.forEach(e -> System.out.println(e));

        //Filtrér og vis medarbejdere med fødselsdag i en bestemt måned.

        List<Employee> februar = employees.stream().filter(employee -> employee.getBirthDate().getMonth() == Month.FEBRUARY).toList();
        System.out.println("medarbejdee i februar");
        februar.forEach(e -> System.out.println(e));

        // Gruper efter fødselsmåned og vis antal pr. måned.

        Map<Month, Long> antalpermåned = employees.stream().collect(Collectors.groupingBy(e -> e.getBirthDate().getMonth(), TreeMap :: new, Collectors.counting()));
        antalpermåned.forEach(((month, aLong) -> System.out.println(month + "  " + aLong)));


    }
}
