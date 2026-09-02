package com.medilogitech.be.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.medilogitech.be.domain.CustomerDto;
import com.medilogitech.be.domain.DetailCodeDto;
import com.medilogitech.be.domain.GrpCodeDto;



public interface CustomerMapper {

	public List<CustomerDto> listCustomer( @Param("custNm") String custNm, @Param("customerType") String customerType) throws Exception;
	
	public List<CustomerDto> selectList(  @Param("customerType") String customerType, @Param("custCd") String custCd) throws Exception;

	public int saveCustomer(CustomerDto row) throws Exception;
	
	public int updateCustomer(CustomerDto row) throws Exception;
		   
	public int deleteCustomer(CustomerDto row) throws Exception;
	
	
}
