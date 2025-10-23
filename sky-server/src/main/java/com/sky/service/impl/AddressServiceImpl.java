package com.sky.service.impl;

import com.sky.context.GetBasedInfo;
import com.sky.dto.AddressIsDefaultDTO;
import com.sky.entity.AddressBook;
import com.sky.mapper.AddressMapper;
import com.sky.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {
    @Autowired
    private AddressMapper addressMapper;

    /**
     * 新增地址
     * @param addressBook
     */
    @Override
    public void insertAddress(AddressBook addressBook) {
        addressBook.setUserId(GetBasedInfo.getCurrentId());
        addressMapper.insertAddress(addressBook);
    }

    /**
     * 查询当前登录用户的所有地址信息
     * @return
     */
    @Override
    public List<AddressBook> selectCurrentAddressList() {
        return addressMapper.selectCurrentAddressList(GetBasedInfo.getCurrentId());
    }

    /**
     * 设置为默认地址
     * @param addressIsDefaultDTO
     */
    //若其中一个操作失败，需回滚，否则会出现 “多个默认地址” 或 “无默认地址” 的异常情况。
    @Transactional
    @Override
    public void setDefaultToAddress(AddressIsDefaultDTO addressIsDefaultDTO) {
        addressMapper.setDefaultToAddress(addressIsDefaultDTO);
        //设置其他地址的is_Default=0
        addressMapper.setNotDefaultToAnotherAddress(addressIsDefaultDTO);
    }
    /**
     *获取当前用户的默认地址
     * @return
     */
    @Override
    public AddressBook getDefaultAddress() {
        Long userId=GetBasedInfo.getCurrentId();
        return addressMapper.getDefaultAddress(userId);
    }
    /**
     * 根据id修改地址
     * @param addressBook
     */
    @Override
    public void updateAddressById(AddressBook addressBook) {
        addressBook.setUserId(GetBasedInfo.getCurrentId());
        addressMapper.updateAddressById(addressBook);
    }

    /**
     *根据id删除地址
     * @param id
     */
    @Override
    public void deleteAddressById(String id) {
        Long userId=GetBasedInfo.getCurrentId();
        addressMapper.deleteAddressById(Long.parseLong(id),userId);
    }

    /**
     * 根据id查询地址
     * @param id
     * @return
     */
    @Override
    public AddressBook getAddressById(String id) {
        Long userId=GetBasedInfo.getCurrentId();
        return addressMapper.getAddressById(Long.parseLong(id),userId);
    }
}
