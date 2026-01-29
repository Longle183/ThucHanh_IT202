import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    static String[] mssvList = new String[100];
    static int size = 0;
    static final String MSSV_REGEX = "^B\\d{7}$";
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            showMenu();
            System.out.print("Chọn chức năng: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Vui lòng nhập số: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    displayList();
                    break;
                case 2:
                    addMssv(scanner);
                    break;
                case 3:
                    updateMssv(scanner);
                    break;
                case 4:
                    deleteMssv(scanner);
                    break;
                case 5:
                    break;
                case 0:
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);

        scanner.close();
    }
        static void showMenu() {
        System.out.println("\n===== Quản lý MSSV ===== \n");
        System.out.println("1. Hiển thị danh sách MSSV");
        System.out.println("2. Thêm mới sinh viên");
        System.out.println("3. Cập nhật MSSV");
        System.out.println("4. Xoá MSSV");
        System.out.println("5. Tìm kiếm MSSV");
        }
        static void displayList(){
            if (size == 0){
                System.out.println("Danh sách MSSV đang trống");
                return;
            }
            System.out.println("Danh sách MSSV");
            for (int i = 0; i < size; i++) {
                System.out.println((i + 1) + ". " + mssvList[i]);
            }
        }

        static void addMssv(Scanner scanner){
            if (size == 100){
                System.out.println("Mảng đã đầy không thể thêm");
                return;
            }
            String mssv;
            do {
                System.out.print("Nhập MSSV mới: ");
                mssv = scanner.nextLine();
                if (!Pattern.matches(MSSV_REGEX, mssv)) {
                    System.out.println("Sai định dạng! (VD: B2101234)");
                }
            } while (!Pattern.matches(MSSV_REGEX, mssv));

            mssvList[size++] = mssv;
            System.out.println("Thêm MSSV thành công!");
        }

        static void updateMssv(Scanner scanner){
            if (size == 0) {
                System.out.println("Danh sách rỗng, không thể cập nhật!");
                return;
            }

            System.out.print("Nhập index cần sửa (0 - " + (size - 1) + "): ");
            int index = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            if (index < 0 || index >= size) {
                System.out.println("Index không hợp lệ!");
                return;
            }

            String newMssv;
            do {
                System.out.print("Nhập MSSV mới: ");
                newMssv = scanner.nextLine();
                if (!Pattern.matches(MSSV_REGEX, newMssv)) {
                    System.out.println("Sai định dạng MSSV!");
                }
            } while (!Pattern.matches(MSSV_REGEX, newMssv));

            mssvList[index] = newMssv;
            System.out.println("Cập nhật thành công!");
        }

        static void deleteMssv(Scanner scanner) {
            if (size == 0) {
                System.out.println("Danh sách rỗng, không thể xóa!");
                return;
            }

            System.out.print("Nhập MSSV cần xóa: ");
            String target = scanner.nextLine();

            int index = -1;
            for (int i = 0; i < size; i++) {
                if (mssvList[i].equalsIgnoreCase(target)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("Không tìm thấy MSSV!");
                return;
            }

            for (int i = index; i < size - 1; i++) {
                mssvList[i] = mssvList[i + 1];
            }
            mssvList[size - 1] = null;
            size--;

            System.out.println("Xóa MSSV thành công!");
        }

    }
