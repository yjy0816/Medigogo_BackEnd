package com.medilogitech.be.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;

import com.medilogitech.be.domain.CustomerDto;
import com.medilogitech.be.domain.ProductCategoryDto;
import com.medilogitech.be.domain.ProductDto;

public interface ProductMapper {

	public List<ProductCategoryDto> listProductCategory( @Param("custCd") String custCd) throws Exception;
	
	public int insertProductCategory(ProductCategoryDto row) throws Exception;
	
	public int updateProductCategory(ProductCategoryDto row) throws Exception;
	   
	public int deleteProductCategory(ProductCategoryDto row) throws Exception;
	
	public List<ProductDto> listProduct( @Param("categoryCd") String categoryCd) throws Exception;
	
	public int saveProduct(ProductDto row) throws Exception;
	
	public int updateProducts(ProductDto row) throws Exception;
	   
	public int deleteProducts(ProductDto row) throws Exception;
	
}
