package com.medilogitech.be.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.medilogitech.be.common.Result;
import com.medilogitech.be.domain.CustomerDto;
import com.medilogitech.be.domain.DetailCodeDto;
import com.medilogitech.be.service.CustomerService;
import com.medilogitech.be.service.SequenceService;

import lombok.extern.slf4j.Slf4j;



@Slf4j

@RestController

public class CustomerController {
	
	private final CustomerService service ;
	
	private final SequenceService sequenceService;
	

	public CustomerController(CustomerService service, SequenceService sequenceService ) {
        this.service = service;
        this.sequenceService = sequenceService;
    }
	
	
	@RequestMapping("/api/customer/list")
	@GetMapping
	public ResponseEntity<List<CustomerDto>> list( @RequestParam("custNm") String custNm, @RequestParam("customerType") String customerType ) throws Exception {
				
		return new ResponseEntity<>(service.listCustomer(custNm, customerType ), HttpStatus.OK);
	}
	
	
	
	@RequestMapping("/api/customer/selectList")
	@GetMapping
	public ResponseEntity<List<CustomerDto>> selectList( @RequestParam("customerType") String customerType, @RequestParam("custCd") String custCd ) throws Exception {
				
		return new ResponseEntity<>(service.selectList( customerType, custCd ), HttpStatus.OK);
	}
	
	/**
	 * 거래처코드등록 
	 *
	 * @param
	 * @return
	 */            
	@PostMapping("/api/customer/save")
	public ResponseEntity<Map<String, Object>> saveCustomer( @RequestBody CustomerDto row) throws Exception {

		// 거래처 일련번호 생성
		String custCd = sequenceService.generate("CUSTOMER");
		row.setCustCd(custCd);
		
	    service.saveCustomer(row);

	    Map<String, Object> result = new HashMap<>();
	    result.put("success", true);
	    result.put("message", "저장되었습니다.");

	    return ResponseEntity.ok(result);
	}
   
    
	/**
	 * 거래처코드 수정 및 저장 
	 *
	 * @param
	 * @return
	 */            
	@PostMapping("/api/customers/save")
	public ResponseEntity<Map<String, Object>> saveCustomers( @RequestBody List<CustomerDto> rows) throws Exception {

		
		
	    service.saveCustomers(rows);

	    Map<String, Object> result = new HashMap<>();
	    result.put("success", true);
	    result.put("message", "저장되었습니다.");

	    return ResponseEntity.ok(result);
	}
	
	
	
}
