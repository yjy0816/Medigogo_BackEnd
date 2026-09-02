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
import com.medilogitech.be.domain.DetailCodeDto;
import com.medilogitech.be.domain.GrpCodeDto;
import com.medilogitech.be.service.CommonCodeService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j

@RestController

public class CommonCodeController {
	
	private final CommonCodeService service ;
	

	public CommonCodeController(CommonCodeService service) {
        this.service = service;
    }
	
	
	@RequestMapping("/api/common-code/grpcode/list")
	@GetMapping
	public ResponseEntity<List<GrpCodeDto>> list(@RequestParam("codeNm") String codeNm ) throws Exception {
				
		return new ResponseEntity<>(service.list(codeNm), HttpStatus.OK);
	}
	
	

	@PostMapping("/api/common-code/grpcode/save")
	public ResponseEntity<Map<String, Object>> save( @RequestBody List<GrpCodeDto> rows) throws Exception {

	    service.saveGrpCode(rows);

	    Map<String, Object> result = new HashMap<>();
	    result.put("success", true);
	    result.put("message", "저장되었습니다.");

	    return ResponseEntity.ok(result);
	}
   
	
	
	@RequestMapping("/api/common-code/Detail/list")
	@GetMapping
	public ResponseEntity<List<DetailCodeDto>> listDetail( @RequestParam("codeCd") String codeCd  ) throws Exception {
		
		return new ResponseEntity<>(service.listDetail(codeCd), HttpStatus.OK);
	
	}
	
	
	@PostMapping("/api/common-code/Detail/save")
	public ResponseEntity<Map<String, Object>> saveDetail( @RequestBody List<DetailCodeDto> rows) throws Exception {

	    service.saveDetail(rows);

	    Map<String, Object> result = new HashMap<>();
	    result.put("success", true);
	    result.put("message", "저장되었습니다.");

	    return ResponseEntity.ok(result);
	}
	
  
    
	
}
