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
import com.medilogitech.be.domain.ProductCategoryDto;
import com.medilogitech.be.domain.ProductDto;
import com.medilogitech.be.service.CustomerService;
import com.medilogitech.be.service.ProductService;
import com.medilogitech.be.service.SequenceService;

import lombok.extern.slf4j.Slf4j;



@Slf4j

@RestController

public class ProductController {
	
	private final ProductService service ;
	
	private final SequenceService sequenceService;
	

	public ProductController(ProductService service, SequenceService sequenceService ) {
        this.service = service;
        this.sequenceService = sequenceService;
    }
	
	/**
	 * PRODUCT CATEGORY  조회
	 *
	 * @param
	 * @return
	 */    
	@RequestMapping("/api/productCategory/list")
	@GetMapping
	public ResponseEntity<List<ProductCategoryDto>> listProductCategory( @RequestParam("custCd") String custCd ) throws Exception {
				
		return new ResponseEntity<>( service.listProductCategory(custCd ), HttpStatus.OK);
	}
	
	
	/**
	 * PRODUCT CATEGORY  신규추가, 수정, 삭제 및 저장 
	 *
	 * @param
	 * @return
	 */            
	@PostMapping("/api/productCategory/save")
	public ResponseEntity<Map<String, Object>> saveProductCategory( @RequestBody List<ProductCategoryDto> rows) throws Exception {

		
	    service.saveProductCategory(rows);

	    Map<String, Object> result = new HashMap<>();
	    result.put("success", true);
	    result.put("message", "저장되었습니다.");

	    return ResponseEntity.ok(result);
	}
    
	
		
		/**
		 * PRODUCT   조회
		 *
		 * @param
		 * @return
		 */    
		@RequestMapping("/api/product/list")
		@GetMapping
		public ResponseEntity<List<ProductDto>> listProduct( @RequestParam("categoryCd") String categoryCd ) throws Exception {
					
			return new ResponseEntity<>( service.listProduct(categoryCd ), HttpStatus.OK);
		}
	
	
		/**
		 * 상품등록 
		 *
		 * @param
		 * @return
		 */            
		@PostMapping("/api/product/save")
		public ResponseEntity<Map<String, Object>> saveProduct( @RequestBody ProductDto row) throws Exception {
            
			
			// 거래처 일련번호 생성
			String productCd = sequenceService.generate("PRODUCT");
			row.setProdCd(productCd);
			
		    service.saveProduct(row);

		    Map<String, Object> result = new HashMap<>();
		    result.put("success", true);
		    result.put("message", "저장되었습니다.");

		    return ResponseEntity.ok(result);
		}
	   
		
		/**
		 * 상품들 수정 및 저장 
		 *
		 * @param
		 * @return
		 */            
		@PostMapping("/api/products/save")
		public ResponseEntity<Map<String, Object>> savProducts( @RequestBody List<ProductDto> rows) throws Exception {

			
			
		    service.saveProducts(rows);

		    Map<String, Object> result = new HashMap<>();
		    result.put("success", true);
		    result.put("message", "저장되었습니다.");

		    return ResponseEntity.ok(result);
		}		
		
		
	
}
