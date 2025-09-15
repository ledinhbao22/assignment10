package Assiggment10.code;

import java.util.Scanner;

public abstract class Student {

    protected final Scanner sc = new Scanner(System.in);

    private int studentID;
    private String name;
    private String course;
    private float average;

    public Student() {
    }

    public Student(int studentID, String name, String course, float average) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
        this.average = average;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public float getAverage() {
        return average;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setAverage(float average) {
        this.average = average;
    }

    public void Import() {
        System.out.print("Nhap ma so sinh vien: ");

        setStudentID(Integer.parseInt(sc.nextLine()));

        System.out.print("Nhap ho va ten: ");
        setName(sc.nextLine());

        System.out.print("Nhap khoa: ");
        setCourse(sc.nextLine());

        System.out.print("Nhap diem trung binh: ");

        setAverage(Float.parseFloat(sc.nextLine().trim()));

    }

    public void updateInfo(int studentID) {

        setStudentID(studentID);

        System.out.print("Nhap ten: ");
        String s = sc.nextLine();
        if (!s.isEmpty()) {
            setName(s);
        }

        System.out.print("Nhap khoa: ");
        s = sc.nextLine();
        if (!s.isEmpty()) {
            setCourse(s);
        }

        System.out.print("Nhap diem trung binh: ");
        s = sc.nextLine();

        setAverage(Float.parseFloat(s));

    }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return String.format("%s | MSV: %d | Ten: %s | Khoa: %s | DiemTB: %.2f | HB: %s",
                getClass().getSimpleName(), studentID, name, course, average, xetHocBong());
    }

    public abstract String xetHocBong();
}
