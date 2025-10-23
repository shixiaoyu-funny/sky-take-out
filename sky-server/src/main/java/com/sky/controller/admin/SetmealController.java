package com.sky.controller.admin;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.SetmealService;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/admin/setmeal")
@RestController
@Slf4j
@Api(tags="管理端套餐接口")
public class SetmealController {
    @Autowired
    private SetmealService setmealService;

    /**
     * 添加套餐
     * @param setmealDTO
     * @return
     */
    @ApiOperation("添加套餐")
    @PostMapping
    public Result addSetmeal(@RequestBody SetmealDTO setmealDTO){
        log.info("添加套餐：{}",setmealDTO.getName());
        setmealService.addSetmeal(setmealDTO);
        return Result.success();
    }

    /**
     * 分页查询
     * @param setmealPageQueryDTO
     * @return
     */
    @ApiOperation("分页查询")
    @GetMapping("/page")
    public Result pageSelect(SetmealPageQueryDTO setmealPageQueryDTO){
        log.info("分页查询，条件：{}-{}-{}",setmealPageQueryDTO.getName(),setmealPageQueryDTO.getCategoryId(),setmealPageQueryDTO.getStatus());
        PageResult<Setmeal> setmealPageResult = setmealService.pageSelect(setmealPageQueryDTO);
        return Result.success(setmealPageResult);
    }

    /**
     * 根据id查询套餐
     * @param id
     * @return
     */
    @ApiOperation("根据id查询套餐")
    @GetMapping("/{id}")
    public Result selectSetmealById(@PathVariable String id){
        log.info("根据套餐id查询套餐：{}",id);
        SetmealVO setmealVO = setmealService.selectSetmealByCategoryId(Long.valueOf(id));
        return Result.success(setmealVO);
    }

    /**
     * 修改套餐
     * @param setmealDTO
     * @return
     */
    @ApiOperation("修改套餐")
    @PutMapping
    public Result updateSetmeal(@RequestBody SetmealDTO setmealDTO){
        log.info("修改套餐：{}",setmealDTO.getName());
        setmealService.updateSetmeal(setmealDTO);
        return Result.success();
    }

    /**
     * 修改套餐售卖状态
     * @param status
     * @param id
     * @return
     */
    @ApiOperation("修改套餐售卖状态")
    @PostMapping("/status/{status}")
    public Result updateSetmealStatus(@PathVariable String status,@RequestParam String id){
        log.info("正在修改套餐{}的售卖状态为{}...",id,status);
        setmealService.updateSetmealStatus(status,id);
        return Result.success();
    }

    /**
     * 删除套餐
     * @param ids
     * @return
     */
    @ApiOperation("删除套餐")
    @DeleteMapping
    public Result deleteSetmeals(@RequestParam String ids){
        log.info("批量删除套餐：{}",ids);
        setmealService.deleteSetmeals(ids);
        return Result.success();
    }
}
