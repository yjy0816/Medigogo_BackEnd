package com.medilogitech.be.domain;

import lombok.Data;



public class DetailCodeDto {
	
	private String  codeCd;
	private String  detailCd;
	private String  detailNm;
	private String  rowStatus;
	
	
	
	public String getCodeCd() {
		return codeCd;
	}
	public void setCodeCd(String codeCd) {
		this.codeCd = codeCd;
	}
	public String getDetailCd() {
		return detailCd;
	}
	public void setDetailCd(String detailCd) {
		this.detailCd = detailCd;
	}
	public String getDetailNm() {
		return detailNm;
	}
	public void setDetailNm(String detailNm) {
		this.detailNm = detailNm;
	}
	public String getRowStatus() {
		return rowStatus;
	}
	public void setRowStatus(String rowStatus) {
		this.rowStatus = rowStatus;
	}

	
	
	
	
	
	

};
