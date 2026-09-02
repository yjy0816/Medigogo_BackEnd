package com.medilogitech.be.service;

import java.util.List;

import com.medilogitech.be.common.Result;
import com.medilogitech.be.domain.CustomerDto;
import com.medilogitech.be.domain.DetailCodeDto;
import com.medilogitech.be.domain.GrpCodeDto;



public interface CustomerService {

	public List<CustomerDto> listCustomer(String custNm, String customerType) throws Exception;
	
	public List<CustomerDto> selectList( String customerType, String custCd  ) throws Exception;
	
	public void saveCustomer( CustomerDto  row ) throws Exception;
	
	public void saveCustomers( List<CustomerDto> rows ) throws Exception;
	
		
}
