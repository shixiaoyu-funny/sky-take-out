package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.annotation.DeleteCache;
import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.mapper.CategoryMapper;
import com.sky.result.PageResult;
import com.sky.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;
    //新增分类
    @Override
    public CategoryDTO addCategory(CategoryDTO categoryDTO) {
        categoryMapper.addCategory(categoryDTO);
        return categoryDTO;
    }
    //分页查询分类
    @Override
    public PageResult<Category> getCategorysPage(CategoryPageQueryDTO categoryPageQueryDTO) {
        PageHelper.startPage(categoryPageQueryDTO.getPage(), categoryPageQueryDTO.getPageSize());
        List<Category> categoryList= categoryMapper.getCategorysPage(categoryPageQueryDTO);
        Page<Category> p=(Page<Category>) categoryList;
        return new PageResult<Category>(p.getTotal(),p.getResult());
    }
    //设置分类状态
    @Override
    public void setCategoryStatus(String statusStr, String idStr) {
        int status=Integer.parseInt(statusStr);
        Long id=Long.parseLong(idStr);
        Category category=new Category();
        category.setStatus(status);
        category.setId(id);
        categoryMapper.setCategoryStatus(category);
    }
    //修改分类
    @Override
    public CategoryDTO updateCategory(CategoryDTO categoryDTO) {
        categoryMapper.updateCategory(categoryDTO);
        return categoryDTO;
    }

    /**
     * 删除分类
     * @param idStr
     */
    @Override
    public void deleteCategory(String idStr) {
        int id=Integer.parseInt(idStr);
        categoryMapper.deleteCategory(id);
    }

    /**
     * 根据属性删除分类
     * @param typeStr
     * @return
     */
    @Override
    public List<Category> getCategoryByType(String typeStr) {
        int type=Integer.parseInt(typeStr);
        return categoryMapper.getCategoryByType(type);
    }
}
