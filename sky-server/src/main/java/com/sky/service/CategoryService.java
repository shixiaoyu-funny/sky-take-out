package com.sky.service;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;

import java.util.List;

public interface CategoryService {
    /**
     * 添加分类
     * @param categoryDTO
     * @return
     */
    CategoryDTO addCategory(CategoryDTO categoryDTO);

    /**
     * 分页查询分类
     * @param categoryPageQueryDTO
     * @return
     */
    PageResult<Category> getCategorysPage(CategoryPageQueryDTO categoryPageQueryDTO);

    /**
     * 设置分类状态
     * @param status
     * @param id
     */
    void setCategoryStatus(String status, String id);

    /**
     * 修改分类
     * @param categoryDTO
     * @return
     */
    CategoryDTO updateCategory(CategoryDTO categoryDTO);

    /**
     * 删除分类
     * @param id
     */
    void deleteCategory(String id);

    /**
     * 根据属性获取分类
     * @param type
     * @return
     */
    List<Category> getCategoryByType(String type);
}
