package com.medilogitech.be.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.medilogitech.be.common.Result;
import com.medilogitech.be.common.StateCode;
import com.medilogitech.be.domain.CustomerDto;
import com.medilogitech.be.domain.DetailCodeDto;
import com.medilogitech.be.domain.GrpCodeDto;
import com.medilogitech.be.mapper.CommonCodeMapper;
import com.medilogitech.be.mapper.CustomerMapper;

import lombok.RequiredArgsConstructor;


@Service
public class CustomerServiceImpl implements  CustomerService  {

	private final CustomerMapper mapper;
	
	
	public CustomerServiceImpl(CustomerMapper mapper) {
        this.mapper = mapper;
    }

	
	
	/**
	 * 고객 조회
	 *
	 * @param word
	 * @return
	 */
	public List<CustomerDto> listCustomer(String custNm, String customerType)  throws Exception {
		
		return mapper.listCustomer(custNm, customerType);
		
	}
	
	
	/**
	 * 고객 selectBox조회
	 *
	 * @param word
	 * @return
	 */
	public List<CustomerDto> selectList( String customerType, String custCd)  throws Exception {
		
		return mapper.selectList(customerType, custCd );
		
	}
	
	
	/**
	 * 고객저장 CRUD
	 *
	 * @param word
	 * @return
	 */
	@Transactional
	public void saveCustomer( @RequestBody CustomerDto row) throws Exception {

	     mapper.saveCustomer(row);
	               
	}
	
 
	/**
	 * 거래처코드 수정및 저장
	 *
	 * @param 
	 * @return
	 */
	@Transactional
	public void saveCustomers( @RequestBody List<CustomerDto> rows) throws Exception {

		
		
	    for (CustomerDto row : rows) {
	    	
	    	
	        switch (row.getRowStatus()) {

	            case "U":
	                mapper.updateCustomer(row);
	                break;

	            case "D":
	                mapper.deleteCustomer(row);
	                break;
	        }
	    }
	}
	
	
	
	
}
