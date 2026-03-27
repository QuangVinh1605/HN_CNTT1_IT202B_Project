package dao;

import model.Category;
import java.util.List;

public interface ICategoryDao {

    List<Category> findAll();
    Category findById(int id);
    Category findByName(String name);
    boolean save(Category category);
    boolean update(Category category);
    boolean deleteSoft(int id);
}