import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner scanner = new Scanner(System.in);

    static String[] plates = new String[100];
    static int count = 0;

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n******** QUẢN LÝ BIỂN SỐ XE ********");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");

            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    addLicensePlates();
                    break;

                case 2:
                    displayLicensePlates();
                    break;

                case 3:
                    searchLicensePlate();
                    break;

                case 4:
                    searchByProvinceCode();
                    break;

                case 5:
                    sortLicensePlates();
                    break;

                case 6:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);
    }

    // =========================
    // Thêm biển số xe
    // =========================
    public static void addLicensePlates() {

        System.out.print("Nhập số lượng biển số xe cần thêm: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {

            String plate;

            do {

                System.out.print("Nhập biển số xe thứ " + (i + 1) + ": ");
                plate = scanner.nextLine().trim().toUpperCase();

                if (!isValidLicensePlate(plate)) {
                    System.out.println("Biển số xe không đúng định dạng!");
                }

            } while (!isValidLicensePlate(plate));

            plates[count] = plate;
            count++;
        }

        System.out.println("Thêm biển số xe thành công!");
    }

    // =========================
    // Hiển thị danh sách
    // =========================
    public static void displayLicensePlates() {

        if (count == 0) {
            System.out.println("Danh sách trống!");
            return;
        }

        System.out.println("Danh sách biển số xe:");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + plates[i]);
        }
    }

    // =========================
    // Tìm kiếm chính xác
    // =========================
    public static void searchLicensePlate() {

        if (count == 0) {
            System.out.println("Danh sách trống!");
            return;
        }

        System.out.print("Nhập biển số xe cần tìm: ");
        String keyword = scanner.nextLine().trim().toUpperCase();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (plates[i].equals(keyword)) {

                System.out.println("Tìm thấy biển số xe: " + plates[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy biển số xe!");
        }
    }

    // =========================
    // Tìm theo mã tỉnh
    // =========================
    public static void searchByProvinceCode() {

        if (count == 0) {
            System.out.println("Danh sách trống!");
            return;
        }

        System.out.print("Nhập mã tỉnh cần tìm: ");
        String provinceCode = scanner.nextLine().trim();

        boolean found = false;

        System.out.println("Danh sách biển số xe thuộc mã tỉnh "
                + provinceCode + ":");

        for (int i = 0; i < count; i++) {

            if (plates[i].startsWith(provinceCode)) {

                System.out.println(plates[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có biển số xe nào!");
        }
    }

    // =========================
    // Sắp xếp tăng dần
    // =========================
    public static void sortLicensePlates() {

        if (count == 0) {
            System.out.println("Danh sách trống!");
            return;
        }

        Arrays.sort(plates, 0, count);

        System.out.println("Danh sách biển số xe sau sắp xếp:");

        for (int i = 0; i < count; i++) {
            System.out.println(plates[i]);
        }
    }

    // =========================
    // Validate biển số xe
    // Ví dụ: 30F-123.45
    // =========================
    public static boolean isValidLicensePlate(String plate) {

        String regex = "^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$";

        return plate.matches(regex);
    }
}