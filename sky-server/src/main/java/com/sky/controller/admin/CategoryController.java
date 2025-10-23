package com.sky.controller.admin;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/admin/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    //新增分类
    @PostMapping
    public Result addCategory(@RequestBody CategoryDTO categoryDTO){
        categoryService.addCategory(categoryDTO);
        return Result.success();
    }
    //分类分页查询
    @GetMapping("/page")
    public Result getCategorysPage(CategoryPageQueryDTO categoryPageQueryDTO){
        PageResult<Category> categorysPage = categoryService.getCategorysPage(categoryPageQueryDTO);
        return Result.success(categorysPage);
    }
    //菜品状态
    @PostMapping("/status/{status}")
    public Result setCategoryStatus(@PathVariable String status,@RequestParam String id){
        categoryService.setCategoryStatus(status,id);
        return Result.success();
    }
    //修改菜品信息
    @PutMapping
    public Result updateCategory(@RequestBody CategoryDTO categoryDTO){
        categoryService.updateCategory(categoryDTO);
        return Result.success();
    }
    //删除分类
    @DeleteMapping
    public Result deleteCategory(String id){
        categoryService.deleteCategory(id);
        return Result.success();
    }
    //根据类型查询分类
    @GetMapping("/list")
    public Result getCategoryByType(String type){
        List<Category> categoryList = categoryService.getCategoryByType(type);
        return Result.success(categoryList);
    }
}
