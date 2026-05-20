package CSE201_Theory;

public class AddressChapter2 {
    public static void main(String[] args) {
        // 1. Tạo một đối tượng Address mới và truyền dữ liệu vào thông qua Constructor
        Address myAddress = new Address("Việt Nam", "Bình Dương", "Thủ Dầu Một", "Phú Lợi");

        // 2. Thử dùng hàm Getter để lấy riêng một thông tin nào đó
        System.out.println("Quốc gia hiện tại: " + myAddress.getCountry());
        System.out.println("Thành phố hiện tại: " + myAddress.getCity());

        // 3. Thử in trực tiếp đối tượng ra màn hình
        // Lúc này, Java sẽ tự động gọi hàm toString() mà chúng ta đã Override ở trên
        System.out.println("Địa chỉ giao hàng: " + myAddress);
    }
}

class Address {
    // Fields (Các thuộc tính)
    private String country;
    private String province;
    private String city;
    private String street;

    // Constructor (Hàm khởi tạo)
    public Address(String country, String province, String city, String street) {
        this.country = country;
        this.province = province;
        this.city = city;
        this.street = street;
    }

    // Getter methods (Các hàm lấy dữ liệu)
    public String getCountry() {
        return country;
    }

    public String getProvince() {
        return province;
    }

    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    // toString method (Hàm định dạng chuỗi in ra)
    @Override
    public String toString() {
        return street + ", " + city + ", " + province + ", " + country;
    }
}