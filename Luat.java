package Assiggment10.code;

public class Luat extends Student {

    private int toeic;

    public Luat() {
    }

    public Luat(int id, String name, String course, float avg, int toeic) {
        super(id, name, course, avg);
        this.toeic = toeic;
    }

    public int getToeic() {
        return toeic;
    }

    public void setToeic(int toeic) {
        this.toeic = toeic;
    }

    @Override
    public void Import() {
        super.Import();
        System.out.print("Nhap diem TOEIC: ");

        setToeic(Integer.parseInt(sc.nextLine().trim()));

    }

    @Override
    public void updateInfo(int studentID) {
        super.updateInfo(studentID);
        System.out.print("Nhap diem TOEIC : ");

        setToeic(sc.nextInt());

    }

    @Override
    public void display() {
        System.out.println(super.toString() + String.format(" | TOEIC: %d", getToeic()));
    }

    @Override
    public String xetHocBong() {
        return (getAverage() >= 9.0f && toeic >= 700) ? "Dat" : "Khong";
    }
}
