import entities.Student;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student student = new Student();

        student.n1 = sc.nextDouble();
        student.n2 = sc.nextDouble();
        student.n3 = sc.nextDouble();

        if (student.somarNota() > 60){
            System.out.println(student + "\nPASS");
        }
        else {
            System.out.println(student + "\nFAILED\nMISSING " + (60 - student.somarNota()) + " POINTS");
        }
    }
}