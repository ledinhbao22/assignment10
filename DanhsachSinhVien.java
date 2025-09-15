package Assiggment10.code;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class DanhsachSinhVien {

    private final ArrayList<Student> ds = new ArrayList<>();

    public void addSv(Student sv) {
  
        if (timSV(sv.getStudentID()) != null) {
            throw new IllegalArgumentException("Trung ma sinh vien: " + sv.getStudentID());
        }
        ds.add(sv);
    }

    public void displayAll() {
        if (ds.isEmpty()) {
            System.out.println("(Danh sach rong)");
            return;
        }
        for (Student s : ds) s.display();
    }

    public void xuatHocBong() {
        List<Student> hb = ds.stream().filter(s -> "Dat".equals(s.xetHocBong())).collect(Collectors.toList());
        if (hb.isEmpty()) System.out.println("Khong co sinh vien dat hoc bong.");
        else {
            System.out.println("Danh sach sinh vien dat hoc bong:");
            hb.forEach(Student::display);
        }
    }

    public Student timSV(int studentID) {
        for (Student sv : ds) if (sv.getStudentID() == studentID) return sv;
        return null;
    }

    public void capNhatTheoMa(int studentID) {
        Student sv = timSV(studentID);
        if (sv == null) {
            System.out.println("Khong tim thay MSV " + studentID);
            return;
        }
        sv.updateInfo(studentID);
        System.out.println("Cap nhat xong:");
        sv.display();
    }

    public void xoaTheoMa(int studentID) {
        boolean removed = ds.removeIf(s -> s.getStudentID() == studentID);
        System.out.println(removed ? "Da xoa MSV " + studentID : "Khong tim thay MSV " + studentID);
    }

    public void xoaDiemThap55() {
        long before = ds.size();
        ds.removeIf(s -> s.getAverage() < 5.5f);
        long after = ds.size();
        System.out.printf("Da xoa %d SV co diemTB < 5.5%n", (before - after));
    }


    public void docCSV(String path) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line; int lineNo = 0;
            while ((line = br.readLine()) != null) {
                lineNo++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] p = line.split(",", -1);
                String type = p[0].trim();
                try {
                    if (type.equalsIgnoreCase("Ketoan")) {
                        Ketoan kt = new Ketoan(
                                Integer.parseInt(p[1].trim()),
                                p[2].trim(),
                                p[3].trim(),
                                Float.parseFloat(p[4].trim()),
                                Float.parseFloat(p[5].trim())
                        );
                        addSv(kt);
                    } else if (type.equalsIgnoreCase("Luat")) {
                        Luat l = new Luat(
                                Integer.parseInt(p[1].trim()),
                                p[2].trim(),
                                p[3].trim(),
                                Float.parseFloat(p[4].trim()),
                                Integer.parseInt(p[5].trim())
                        );
                        addSv(l);
                    } else {
                        System.out.println("Dong " + lineNo + " khong ho tro type: " + type);
                    }
                } catch (Exception ex) {
                    System.out.println("Loi parse dong " + lineNo + ": " + ex.getMessage());
                }
            }
        }
    }

    public void ghiCSV(String path) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            for (Student s : ds) {
                if (s instanceof Ketoan k) {
                    pw.printf("Ketoan,%d,%s,%s,%.2f,%.2f%n",
                            k.getStudentID(), k.getName(), k.getCourse(), k.getAverage(), k.getDiemTinUngDung());
                } else if (s instanceof Luat l) {
                    pw.printf("Luat,%d,%s,%s,%.2f,%d%n",
                            l.getStudentID(), l.getName(), l.getCourse(), l.getAverage(), l.getToeic());
                }
            }
        }
    }
}
