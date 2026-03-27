package presentation;

import model.Category;
import service.CategoryService;
import java.util.List;
import java.util.Scanner;

public class CategoryMenu {
    private final CategoryService categoryService = new CategoryService();
    private final Scanner scanner = new Scanner(System.in);

    public void displayMenu() {
        while (true) {
            System.out.println("\n========= QUẢN LÝ DANH MỤC HÃNG (ADMIN) =========");
            System.out.println("1. Hiển thị danh sách hãng sản xuất");
            System.out.println("2. Thêm hãng mới (Kiểm tra trùng tên)");
            System.out.println("3. Sửa tên hãng (Theo ID)");
            System.out.println("4. Xóa hãng (Xóa mềm - Chuyển trạng thái)");
            System.out.println("0. Quay lại Menu chính");
            System.out.print("Mời bạn chọn (0-4): ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> showAllCategories();
                    case 2 -> addCategory();
                    case 3 -> updateCategory();
                    case 4 -> deleteCategory();
                    case 0 -> { return; }
                    default -> System.out.println(" Lựa chọn không hợp lệ!");
                }
            } catch (NumberFormatException e) {
                System.out.println(" Lỗi: Vui lòng nhập số từ 0 đến 4!");
            }
        }
    }

    private void showAllCategories() {
        List<Category> list = categoryService.getAllCategories();
        if (list.isEmpty()) {
            System.out.println(" Danh sách hãng hiện đang trống.");
            return;
        }

        System.out.println("\n-------------------------------------------------");
        System.out.printf("| %-5s | %-25s | %-12s |%n", "ID", "Tên Hãng Sản Xuất", "Trạng Thái");
        System.out.println("-------------------------------------------------");
        for (Category c : list) {
            // Theo SRS: Chỉ hiển thị các hãng đang hoạt động hoặc hiển thị trạng thái rõ ràng
            String statusText = (c.getStatus() == 1) ? "Đang bán" : "Ngừng bán";
            System.out.printf("| %-5d | %-25s | %-12s |%n", c.getId(), c.getName(), statusText);
        }
        System.out.println("-------------------------------------------------");
    }

    private void addCategory() {
        System.out.println("\n--- THÊM HÃNG MỚI ---");
        System.out.print("Nhập tên hãng sản xuất: ");
        String name = scanner.nextLine();

        // Gọi Service xử lý (Service sẽ check trống và check trùng tên)
        String result = categoryService.addCategory(name);
        System.out.println(result);
    }

    private void updateCategory() {
        System.out.println("\n--- SỬA TÊN HÃNG ---");
        System.out.print("Nhập ID hãng cần sửa: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());

            // Theo SRS: Hiển thị thông tin cũ trước khi nhập mới
            Category oldCat = categoryService.getCategoryById(id);
            if (oldCat == null) {
                System.out.println(" Không tìm thấy hãng có ID: " + id);
                return;
            }
            System.out.println("Tên hiện tại: " + oldCat.getName());

            System.out.print("Nhập tên mới: ");
            String newName = scanner.nextLine();

            String result = categoryService.updateCategory(id, newName);
            System.out.println(result);
        } catch (NumberFormatException e) {
            System.out.println("ID phải là số!");
        }
    }

    private void deleteCategory() {
        System.out.println("\n--- XÓA HÃNG (XÓA MỀM) ---");
        System.out.print("Nhập ID hãng muốn xóa: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Bạn có chắc chắn muốn xóa hãng này? (Y/N): ");
            String confirm = scanner.nextLine();

            if (confirm.equalsIgnoreCase("Y")) {
                String result = categoryService.removeCategory(id);
                System.out.println(result);
            } else {
                System.out.println(" Đã hủy thao tác xóa.");
            }
        } catch (NumberFormatException e) {
            System.out.println(" ID phải là số!");
        }
    }
}