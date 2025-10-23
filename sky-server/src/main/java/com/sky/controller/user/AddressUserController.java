package com.sky.controller.user;

import com.sky.dto.AddressIsDefaultDTO;
import com.sky.entity.AddressBook;
import com.sky.result.Result;
import com.sky.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/addressBook")
public class AddressUserController {
    @Autowired
    private AddressService addressService;

    /**
     * 新增地址
     * @param addressBook
     * @return
     */
    @PostMapping
    public Result insertAddress(@RequestBody AddressBook addressBook){
        addressService.insertAddress(addressBook);
        return Result.success();
    }

    /**
     * 查询当前登录用户的所有地址信息
     * @return
     */
    @GetMapping("/list")
    public Result selectCurrentAddressList(){
        List<AddressBook> addressBookList= addressService.selectCurrentAddressList();
        return Result.success(addressBookList);
    }

    /**
     * 设置默认地址
     * @param addressIsDefaultDTO
     * @return
     */
    @PutMapping("/default")
    public Result setDefaultToAddress(@RequestBody AddressIsDefaultDTO addressIsDefaultDTO){
        addressService.setDefaultToAddress(addressIsDefaultDTO);
        return Result.success();
    }

    /**
     * 获取当前用户的默认地址信息
     * @return
     */
    @GetMapping("/default")
    public Result getDefaultAddress(){
        AddressBook address=addressService.getDefaultAddress();
        return Result.success(address);
    }

    /**
     * 根据id修改地址
     * @param addressBook
     * @return
     */
    @PutMapping
    public Result updateAddressById(@RequestBody AddressBook addressBook){
        addressService.updateAddressById(addressBook);
        return Result.success();
    }

    /**
     * 根据id删除地址
     * @param id
     * @return
     */
    @DeleteMapping
    public Result deleteAddressById(@RequestParam String id){
        addressService.deleteAddressById(id);
        return Result.success();
    }

    /**
     * 根据id查询地址
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result getAddressById(@PathVariable String id){
        AddressBook address=addressService.getAddressById(id);
        return Result.success(address);
    }
}
