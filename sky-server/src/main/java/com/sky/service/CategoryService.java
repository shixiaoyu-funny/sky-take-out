package com.sky.service;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;

import java.util.List;

public interface CategoryService {

    CategoryDTO addCategory(CategoryDTO categoryDTO);

    PageResult<Category> getCategorysPage(CategoryPageQueryDTO categoryPageQueryDTO);

    void setCategoryStatus(String status, String id);

    CategoryDTO updateCategory(CategoryDTO categoryDTO);

    void deleteCategory(String id);

    List<Category> getCategoryByType(String type);
}
