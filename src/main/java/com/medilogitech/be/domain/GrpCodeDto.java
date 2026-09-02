package com.medilogitech.be.domain;

import lombok.Data;



public class GrpCodeDto {
	
	private String  codeCd;
	private String  codeNm;
	private String  rowStatus;
		
	public String getCodeCd() {
		return codeCd;
	}
	public void setCodeCd(String codeCd) {
		this.codeCd = codeCd;
	}
	public String getCodeNm() {
		return codeNm;
	}
	public void setCodeNm(String codeNm) {
		this.codeNm = codeNm;
	}
	public String getRowStatus() {
		return rowStatus;
	}
	public void setRowStatus(String rowStatus) {
		this.rowStatus =  rowStatus;
	}
	
	
	
	
	

};
