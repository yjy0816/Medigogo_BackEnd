package com.medilogitech.be.service;

import java.util.List;

import com.medilogitech.be.domain.CustomerDto;
import com.medilogitech.be.domain.ProductCategoryDto;
import com.medilogitech.be.domain.ProductDto;



public interface ProductService {

	public List<ProductCategoryDto> listProductCategory(String custCd) throws Exception;
	
	public void saveProductCategory( List<ProductCategoryDto> rows ) throws Exception;
		
	public List<ProductDto> listProduct(String categoryCd) throws Exception;
	
	public void saveProduct( ProductDto  row ) throws Exception;
	
	public void saveProducts( List<ProductDto> rows ) throws Exception;
	
		
}
