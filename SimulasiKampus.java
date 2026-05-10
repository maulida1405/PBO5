import java.util.Scanner;

// ======================= CLASS PERSON =======================
class Person {
    private String name;
    private String address;

    // Constructor
    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Getter
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    // Setter
    public void setAddress(String address) {
        this.address = address;
    }

    // toString
    public String toString() {
        return name + " (" + address + ")";
    }
}

// ======================= CLASS STUDENT =======================
class Student extends Person {

    private int numCourses = 0;
    private String[] courses = new String[10];
    private int[] grades = new int[10];

    // Constructor
    public Student(String name, String address) {
        super(name, address);
    }

    // Tambah mata kuliah dan nilai
    public void addCourseGrade(String course, int grade) {
        courses[numCourses] = course;
        grades[numCourses] = grade;
        numCourses++;
    }

    // Tampilkan nilai
    public void printGrades() {
        for (int i = 0; i < numCourses; i++) {
            System.out.println(courses[i] + " : " + grades[i]);
        }
    }

    // Hitung rata-rata
    public double getAverageGrade() {
        int sum = 0;

        for (int i = 0; i < numCourses; i++) {
            sum += grades[i];
        }

        return (double) sum / numCourses;
    }

    // toString
    @Override
    public String toString() {
        return "Student: " + super.toString();
    }
}

// ======================= CLASS TEACHER =======================
class Teacher extends Person {

    private int numCourses = 0;
    private String[] courses = new String[10];

    // Constructor
    public Teacher(String name, String address) {
        super(name, address);
    }

    // Tambah course
    public boolean addCourse(String course) {

        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equals(course)) {
                return false;
            }
        }

        courses[numCourses] = course;
        numCourses++;

        return true;
    }

    // Hapus course
    public boolean removeCourse(String course) {

        for (int i = 0; i < numCourses; i++) {

            if (courses[i].equals(course)) {

                for (int j = i; j < numCourses - 1; j++) {
                    courses[j] = courses[j + 1];
                }

                numCourses--;
                return true;
            }
        }

        return false;
    }

    // toString
    @Override
    public String toString() {
        return "Teacher: " + super.toString();
    }
}

// ======================= MAIN CLASS =======================
public class SimulasiKampus {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ================= DATA MAHASISWA =================
        System.out.println("===== INPUT DATA MAHASISWA =====");

        System.out.print("Nama Mahasiswa : ");
        String namaMhs = input.nextLine();

        System.out.print("Alamat Mahasiswa : ");
        String alamatMhs = input.nextLine();

        Student s1 = new Student(namaMhs, alamatMhs);

        System.out.print("Jumlah Mata Kuliah : ");
        int jumlahMK = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlahMK; i++) {

            System.out.print("Nama Mata Kuliah : ");
            String mk = input.nextLine();

            System.out.print("Nilai : ");
            int nilai = input.nextInt();
            input.nextLine();

            s1.addCourseGrade(mk, nilai);
        }

        // OUTPUT MAHASISWA
        System.out.println("\n===== DATA MAHASISWA =====");
        System.out.println(s1);

        System.out.println("Daftar Nilai : ");
        s1.printGrades();

        System.out.println("Rata-rata Nilai : " + s1.getAverageGrade());

        // ================= DATA DOSEN =================
        System.out.println("\n===== INPUT DATA DOSEN =====");

        System.out.print("Nama Dosen : ");
        String namaDosen = input.nextLine();

        System.out.print("Alamat Dosen : ");
        String alamatDosen = input.nextLine();

        Teacher t1 = new Teacher(namaDosen, alamatDosen);

        System.out.print("Jumlah Mata Kuliah yang Diampu : ");
        int jumlahDosenMK = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlahDosenMK; i++) {

            System.out.print("Nama Mata Kuliah : ");
            String mk = input.nextLine();

            if (t1.addCourse(mk)) {
                System.out.println("Mata kuliah berhasil ditambahkan");
            } else {
                System.out.println("Mata kuliah sudah ada");
            }
        }

        // OUTPUT DOSEN
        System.out.println("\n===== DATA DOSEN =====");
        System.out.println(t1);

        // Hapus mata kuliah
        System.out.print("\nMasukkan mata kuliah yang ingin dihapus : ");
        String hapusMK = input.nextLine();

        if (t1.removeCourse(hapusMK)) {
            System.out.println("Mata kuliah berhasil dihapus");
        } else {
            System.out.println("Mata kuliah tidak ditemukan");
        }

        input.close();
    }
}