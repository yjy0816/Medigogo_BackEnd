package com.medilogitech.be.domain;

public class SequenceDto {

   private String seqName;
   private String prefix;
   private Integer nextVal;
	  	  
	public String getSeqName() {
		return seqName;
	}
	public void setSeqName(String seqName) {
		this.seqName = seqName;
	}
	public String getPrefix() {
		return prefix;
	}
	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}
	public Integer getNextVal() {
		return nextVal;
	}
	public void setNextVal(Integer nextVal) {
		this.nextVal = nextVal;
	}
	
	
}
