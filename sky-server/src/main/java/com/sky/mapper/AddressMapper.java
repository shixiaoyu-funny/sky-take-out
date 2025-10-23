package com.sky.mapper;

import com.sky.dto.AddressIsDefaultDTO;
import com.sky.entity.AddressBook;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AddressMapper {
    /**
     * 新增地址
     * @param addressBook
     */
    void insertAddress(AddressBook addressBook);

    /**
     * 查询当前登录用户的所有地址信息
     * @param userId
     * @return
     */
    List<AddressBook> selectCurrentAddressList(Long userId);

    /**
     * 设置默认地址
     * @param addressIsDefaultDTO
     */
    void setDefaultToAddress(AddressIsDefaultDTO addressIsDefaultDTO);

    void setNotDefaultToAnotherAddress(AddressIsDefaultDTO addressIsDefaultDTO);

    /**
     *获取当前用户的默认地址
     * @param userId
     * @return
     */
    AddressBook getDefaultAddress(Long userId);

    /**
     * 根据id修改地址
     * @param addressBook
     */
    void updateAddressById(AddressBook addressBook);

    /**
     * 根据id删除地址
     * @param id
     */
    void deleteAddressById(long id,long userId);

    /**
     * 根据id查询地址
     * @param id
     * @param userId
     * @return
     */
    AddressBook getAddressById(long id,long userId);
}
