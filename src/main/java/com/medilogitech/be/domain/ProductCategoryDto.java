package com.medilogitech.be.domain;

import java.util.List;

import lombok.Data;

public class ProductCategoryDto {
	

	private String categoryCd;
	private String inCustCd;
	private String categoryNm; 
	private String parentCd; 
	private int sortNo; 
	private String useYn;
	private Integer level;
	private List<ProductCategoryDto> children;
	private String rowStatus;
	
	
	public String getCategoryCd() {
		return categoryCd;
	}
	public void setCategoryCd(String categoryCd) {
		this.categoryCd = categoryCd;
	}
	public String getInCustCd() {
		return inCustCd;
	}
	public void setInCustCd(String inCustCd) {
		this.inCustCd = inCustCd;
	}
	public String getCategoryNm() {
		return categoryNm;
	}
	public void setCategoryNm(String categoryNm) {
		this.categoryNm = categoryNm;
	}
	public String getParentCd() {
		return parentCd;
	}
	public void setParentCd(String parentCd) {
		this.parentCd = parentCd;
	}
	public int getSortNo() {
		return sortNo;
	}
	public void setSortNo(int sortNo) {
		this.sortNo = sortNo;
	}
	public String getUseYn() {
		return useYn;
	}
	public void setUseYn(String useYn) {
		this.useYn = useYn;
	}
	public Integer getLevel() {
		return level;
	}
	public void setLevel(Integer level) {
		this.level = level;
	}
	public List<ProductCategoryDto> getChildren() {
		return children;
	}
	public void setChildren(List<ProductCategoryDto> children) {
		this.children = children;
	}
	public String getRowStatus() {
		return rowStatus;
	}
	public void setRowStatus(String rowStatus) {
		this.rowStatus = rowStatus;
	}
	
	
	

	
	
	

	
	
};
