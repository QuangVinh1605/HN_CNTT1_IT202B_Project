import presentation.CategoryMenu;

public class Main {
    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("CHƯƠNG TRÌNH KIỂM TRA QUẢN LÝ DANH MỤC");
        System.out.println("=============================================");

        try {
            // Khởi tạo trực tiếp Menu Danh mục để kiểm tra luồng DB
            CategoryMenu categoryMenu = new CategoryMenu();

            // Bắt đầu chạy menu
            categoryMenu.displayMenu();

        } catch (Exception e) {
            System.err.println("Có lỗi xảy ra: " + e.getMessage());
            e.printStackTrace();
        } finally {
            System.out.println("\n--- KẾT THÚC KIỂM TRA NGÀY 1 ---");
        }
    }
}