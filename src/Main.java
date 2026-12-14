public class Main {
    public static void main(String[] args) {
        Person student = new Student("Ali Valiyev", "Toshkent, Yunusobod", "Computer Science", 2, 18500.0);
        Person staff = new Staff("Dilnoza Karimova", "Samarqand, Registon", "PDP / TATU", 6500.0);

        System.out.println(student.toString());
        System.out.println(staff.toString());

        ((Student) student).setYear(3);
        ((Student) student).setFee(19200.0);
        student.setAddress("Toshkent, Chilonzor");
        System.out.println("Yangilangan talaba: " + student);

        ((Staff) staff).setPay(7200.0);
        System.out.println("Yangilangan xodim: " + staff);
    }
}
