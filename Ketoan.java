package Assiggment10.code;

public class Ketoan extends Student {

    private float diemTinUngDung;

    public Ketoan() {
    }

    public Ketoan(int id, String name, String course, float avg, float tinUD) {
        super(id, name, course, avg);
        this.diemTinUngDung = tinUD;
    }

    public float getDiemTinUngDung() {
        return diemTinUngDung;
    }

    public void setDiemTinUngDung(float diemTinUngDung) {
        this.diemTinUngDung = diemTinUngDung;
    }

    @Override
    public void Import() {
        super.Import();
        System.out.print("Nhap diem Tin ung dung: ");

        setDiemTinUngDung(Float.parseFloat(sc.nextLine()));

    }

    @Override
    public void updateInfo(int studentID) {
        super.updateInfo(studentID);

        setDiemTinUngDung(sc.nextFloat());

    }

    @Override
    public void display() {
        System.out.println(super.toString() + String.format(" | TinUD: %.2f", getDiemTinUngDung()));
    }

    @Override
    public String xetHocBong() {
        return (getAverage() >= 9.0f && diemTinUngDung >= 9.5f) ? "Dat" : "Khong";
    }
}
