package service;

import dao.CategoryDaoImpl;
import dao.ICategoryDao;
import model.Category;
import java.util.List;

public class CategoryService {
    private final ICategoryDao categoryDao = new CategoryDaoImpl();

    // 1. Lấy danh sách hãng
    public List<Category> getAllCategories() {
        return categoryDao.findAll();
    }

    // 2. Thêm mới (Có Validation check trùng tên)
    public String addCategory(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Lỗi: Tên hãng không được để trống!";
        }

        // Kiểm tra trùng tên hãng trước khi lưu
        if (categoryDao.findByName(name.trim()) != null) {
            return "Lỗi: Hãng '" + name + "' đã tồn tại trong hệ thống!";
        }

        Category category = new Category(0, name.trim(), 1);
        if (categoryDao.save(category)) {
            return "Thêm danh mục thành công!";
        }
        return "Thêm thất bại! Vui lòng kiểm tra lại kết nối Database.";
    }

    // 3. Cập nhật thông tin (Phương thức bạn đang cần)
    public String updateCategory(int id, String newName) {
        // Kiểm tra xem ID có tồn tại không
        Category existing = categoryDao.findById(id);
        if (existing == null) {
            return "Lỗi: Không tìm thấy hãng có ID = " + id;
        }

        if (newName == null || newName.trim().isEmpty()) {
            return "Lỗi: Tên mới không được để trống!";
        }

        // Kiểm tra nếu tên mới trùng với một hãng khác đã có
        Category duplicate = categoryDao.findByName(newName.trim());
        if (duplicate != null && duplicate.getId() != id) {
            return "Lỗi: Tên hãng '" + newName + "' đã được sử dụng bởi ID khác!";
        }

        existing.setName(newName.trim());
        if (categoryDao.update(existing)) {
            return "Cập nhật tên hãng thành công!";
        }
        return "Cập nhật thất bại!";
    }

    // 4. Xóa mềm
    public String removeCategory(int id) {
        if (categoryDao.findById(id) == null) {
            return " Lỗi: ID không tồn tại!";
        }

        if (categoryDao.deleteSoft(id)) {
            return " Đã chuyển trạng thái hãng sang 'Ngừng kinh doanh'.";
        }
        return " Xóa thất bại!";
    }

    public Category getCategoryById(int id) {
        return categoryDao.findById(id);
    }
}