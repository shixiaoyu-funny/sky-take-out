package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {
    /**
     * 新增分类
     * @param categoryDTO
     */
    @AutoFill(value= OperationType.INSERT)
    void addCategory(CategoryDTO categoryDTO);

    /**
     * 分页获取分类
     * @param categoryPageQueryDTO
     * @return
     */
    List<Category> getCategorysPage(CategoryPageQueryDTO categoryPageQueryDTO);

    /**
     * 设置分类状态
     * @param category
     */
    @AutoFill(value= OperationType.UPDATE)
    void setCategoryStatus(Category category);

    /**
     * 新增分类
     * @param categoryDTO
     */
    @AutoFill(value= OperationType.UPDATE)
    void updateCategory(CategoryDTO categoryDTO);

    /**
     * 删除分类
     * @param id
     */
    void deleteCategory(int id);

    /**
     * 根据属性获取分类
     * @param type
     * @return
     */
    List<Category> getCategoryByType(int type);
}
