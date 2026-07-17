package com.p3.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.p3.binding.SearchCriteria;
import com.p3.entity.CitizenPlan;
import com.p3.service.CitizenPlanService;

import jakarta.servlet.http.HttpServletResponse;



@Controller
public class CitizenPlanController {

	@Autowired
	private CitizenPlanService service;
	
	@GetMapping("/")
	public String index(Model model ) {
		
		formInit(model);
		
		List<String> planNames =service.getPlanNames();
		List<String>planStatus = service.getPlanStatus();
		
		model.addAttribute("planNames",planNames);
		model.addAttribute("planStatus",planStatus);
		
		model.addAttribute("search" , new SearchCriteria());
				
		
		return "index";
	}
	private void formInit(Model model) {
		// TODO Auto-generated method stub
		
	}
	@GetMapping("/create")
	public String create(Model model) {

	    model.addAttribute("planNames", service.getPlanNames());

	    return "create";
	}
	
	@PostMapping("/filter-data")
	
	public String handleSearchBtn(@ModelAttribute("search") SearchCriteria criteria ,Model model) {
		
		System.out.println(criteria);
		
	List<CitizenPlan>citizensInfo =	service.searchCitizens(criteria);
	
	model.addAttribute( "citizens",citizensInfo);
	
	formInit(model);
	
	return "index";
		
	}
	
	@GetMapping("/excel")
	public void downloadExcel(HttpServletResponse response)throws Exception{
		
		response.setContentType("application/octet-stream");
		
		String headKey = "Content-Disposition";
		String headValue = "attachment;filename=data.xls";
		
		response.addHeader(headKey, headValue);
		service.generateExcel(response);
		
	}
	
	@GetMapping("/pdf")
public void downloadPdf(HttpServletResponse response)throws Exception{
		
		response.setContentType("application/pdf");
		
		String headKey = "Content-Disposition";
		String headValue = "attachment;filename=data.pdf";
		
		response.addHeader(headKey, headValue);
		service.generatePdf(response);
}
}		
		
		