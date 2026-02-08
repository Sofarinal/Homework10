//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Задание 1
        System.out.println();
        System.out.println("Задание 1");

        String firstName = "Семён";
        String middleName = "Семёновочи";
        String lastName = "Иванов";
        String fullName = lastName + " " + firstName + " " + middleName;

        System.out.println("Ф. И. О. сотрудника — " + fullName);
        System.out.println();

        // Задание 2
        System.out.println("Задание 2");

        String small = fullName;
        System.out.println(small.toUpperCase());
        System.out.println();

        //Задание 3
        System.out.println("Задание 3");

        fullName = fullName.replace("ё", "е");

        System.out.println("Данные Ф. И. О. сотрудника — " + fullName);
    }
}