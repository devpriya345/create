package com.p3.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.p3.binding.SearchCriteria;
import com.p3.entity.CitizenPlan;

import jakarta.servlet.http.HttpServletResponse;

@Service
public interface CitizenPlanService {
	
	public List<String> getPlanNames() ;
	
	public List<String> getPlanStatus();
	
	public List<CitizenPlan> searchCitizens(SearchCriteria criteria);
	
	public void generateExcel (HttpServletResponse response)throws Exception;
	
	public void generatePdf (HttpServletResponse response)throws Exception;
}
