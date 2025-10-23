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
    @AutoFill(value= OperationType.INSERT)
    void addCategory(CategoryDTO categoryDTO);

    List<Category> getCategorysPage(CategoryPageQueryDTO categoryPageQueryDTO);

    @AutoFill(value= OperationType.UPDATE)
    void setCategoryStatus(Category category);

    @AutoFill(value= OperationType.UPDATE)
    void updateCategory(CategoryDTO categoryDTO);

    void deleteCategory(int id);

    List<Category> getCategoryByType(int type);
}
