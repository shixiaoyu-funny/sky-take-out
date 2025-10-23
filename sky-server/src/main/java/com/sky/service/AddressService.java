package com.sky.service;

import com.sky.dto.AddressIsDefaultDTO;
import com.sky.entity.AddressBook;

import java.util.List;

public interface AddressService {
    /**
     * 新增地址
     * @param addressBook
     */
    void insertAddress(AddressBook addressBook);

    /**
     * 查询当前登录用户的所有地址信息
     * @return
     */
    List<AddressBook> selectCurrentAddressList();

    /**
     * 设置为默认地址
     * @param addressIsDefaultDTO
     */
    void setDefaultToAddress(AddressIsDefaultDTO addressIsDefaultDTO);
    /**
     *获取当前用户的默认地址
     * @return
     */
    AddressBook getDefaultAddress();
    /**
     * 根据id修改地址
     * @param addressBook
     */
    void updateAddressById(AddressBook addressBook);

    /**
     * 根据id删除地址
     * @param id
     */
    void deleteAddressById(String id);

    /**
     * 根据id查询地址
     * @param id
     * @return
     */
    AddressBook getAddressById(String id);
}
