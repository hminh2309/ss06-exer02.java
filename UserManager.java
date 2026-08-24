package vn.edu.rikkei.session06.ex02;
import java.util.Scanner;
public class UserManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fullName = "", email = "", phone = "", password = "";
        boolean hasData = false;
        int choice;

        do {
            System.out.println("\n****************** QUẢN LÝ NGƯỜI DÙNG ******************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            if (!hasData && choice >= 2 && choice <= 5) {
                System.out.println("=> Vui lòng nhập thông tin người dùng (chọn 1) trước!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhập họ và tên: ");
                    fullName = scanner.nextLine();
                    System.out.print("Nhập email: ");
                    email = scanner.nextLine();
                    System.out.print("Nhập số điện thoại: ");
                    phone = scanner.nextLine();
                    System.out.print("Nhập mật khẩu: ");
                    password = scanner.nextLine();
                    hasData = true;
                    System.out.println("=> Đã lưu thông tin người dùng!");
                    break;

                case 2:
                    String[] words = fullName.trim().split("\\s+");
                    StringBuilder normalizedName = new StringBuilder();

                    for (String word : words) {
                        if (!word.isEmpty()) {
                            String formattedWord = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
                            normalizedName.append(formattedWord).append(" ");
                        }
                    }
                    fullName = normalizedName.toString().trim();
                    System.out.println("=> Họ tên sau khi chuẩn hóa: " + fullName);
                    break;

                case 3:
                    String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
                    if (email.matches(emailRegex)) {
                        System.out.println("=> Email [" + email + "] HỢP LỆ.");
                    } else {
                        System.out.println("=> Email [" + email + "] KHÔNG HỢP LỆ.");
                    }
                    break;

                case 4:
                    String phoneRegex = "^0[35789]\\d{8}$";
                    if (phone.matches(phoneRegex)) {
                        System.out.println("=> Số điện thoại [" + phone + "] HỢP LỆ.");
                    } else {
                        System.out.println("=> Số điện thoại [" + phone + "] KHÔNG HỢP LỆ.");
                    }
                    break;

                case 5:
                    String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
                    if (password.matches(passwordRegex)) {
                        System.out.println("=> Mật khẩu HỢP LỆ (Đạt chuẩn bảo mật).");
                    } else {
                        System.out.println("=> Mật khẩu KHÔNG HỢP LỆ (Cần >= 8 ký tự, gồm chữ hoa, chữ thường, số, ký tự đặc biệt).");
                    }
                    break;

                case 6:
                    System.out.println("=> Đã thoát chương trình. Hẹn gặp lại!");
                    break;

                default:
                    System.out.println("=> Lựa chọn không hợp lệ, vui lòng chọn từ 1 đến 6.");
            }
        } while (choice != 6);

        scanner.close();
    }
}
