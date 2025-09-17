package entities;

public class Student {
    public String name;
    public double n1;
    public double n2;
    public double n3;

    public double somarNota() {
        return n1 + n2 + n3;
    }

    public String toString(){
        return "FINAL GRADE = " + somarNota();
    }
}
