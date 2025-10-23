package com.sky.controller.user;

import com.sky.entity.Category;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user/category")
@Api(tags="用户端分类接口")
public class CategoryUserController {
    @Autowired
    private CategoryService categoryService;

    /**
     * 根据类型查找分类
     * @param type
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("根据类型查找分类")
    public Result getCategoryByType(@RequestParam(required = false) String type){
        if(type==null){
            type="1";//默认查找1类型
        }
        List<Category> categoryList = categoryService.getCategoryByType(type);
        return Result.success(categoryList);
    }
}
