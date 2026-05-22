package CSE201_Theory;
    import java.util.Date;
    import java.util.Arrays;

public class StudentAddress_Chap2 {
    public static void main(String[] args) {
        // 1. Tạo một địa chỉ
        Address studentAddress = new Address("Vietnam", "Ho Chi Minh", "District 1", "Vo Van Tan");

        // 2. Tạo một mảng địa chỉ (Vì 1 sinh viên có thể có nhiều nhà: nhà trọ, nhà ở quê...)
        Address[] myAddresses = { studentAddress };

        // 3. Tạo một sinh viên
        // Lưu ý: new Date() sẽ tự động lấy ngày giờ hiện tại của hệ thống
        Student student = new Student("2024001", "Nguyen Van A", new Date(), "a.nguyen@eiu.edu.vn");

        // 4. Thiết lập GPA và Địa chỉ cho sinh viên đó
        student.setGpa(3.8);
        student.setAddresses(myAddresses); // Link địa chỉ vào sinh viên (Điều mà trong ảnh bị thiếu)

        // 5. In kết quả ra màn hình
        System.out.println(student); 
        System.out.println("Is Honor Student? " + student.isHonorStudent()); 
    }



 static class Student {
    // Fields
    private String id;
    private String name;
    private Date birthday;
    private String email;
    // Đây chính là Composition: Lớp Student chứa đối tượng của lớp Address
    private Address[] addresses; 
    private double gpa;

    // Constructor (Lưu ý: Không bắt buộc phải truyền Address ngay khi tạo Student)
    public Student(String id, String name, Date birthday, String email) {
        this.id = id;
        this.name = name;
        this.birthday = birthday;
        this.email = email;
    }

    public Student(String id2, double grade) {
        //TODO Auto-generated constructor stub
    }

    // Setters
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void setAddresses(Address[] addresses) {
        this.addresses = addresses;
    }

    // Custom method: Kiểm tra học sinh giỏi
    // Giả sử GPA >= 3.5 là học sinh giỏi
    public boolean isHonorStudent() {
        return this.gpa >= 3.5; 
    }

    // toString method
    @Override
    public String toString() {
        // Dùng Arrays.toString() để in đẹp mảng địa chỉ
        return "Student[" 
                + "ID: " + id 
                + ", Name: " + name 
                + ", Birthday: " + birthday 
                + ", Email: " + email 
                + ", GPA: " + gpa 
                + ", Address: " + Arrays.toString(addresses) 
                + "]";
    }
}
// 3. Class Address (Không có chữ public)
static class Address {
    private String country;
    private String province;
    private String city;
    private String street;

    public Address(String country, String province, String city, String street) {
        this.country = country;
        this.province = province;
        this.city = city;
        this.street = street;
    }

    public String getCountry() { return country; }
    public String getProvince() { return province; }
    public String getCity() { return city; }
    public String getStreet() { return street; }

    @Override
    public String toString() {
        return street + ", " + city + ", " + province + ", " + country;
    }
}
}