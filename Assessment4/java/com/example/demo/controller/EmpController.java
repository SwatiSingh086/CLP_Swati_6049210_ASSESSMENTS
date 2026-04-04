package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo.entity.Emp;
import com.example.demo.entity.EmpDto;
import com.example.demo.service.EmpService;

import jakarta.validation.Valid;

@Controller
public class EmpController {
	
	@Autowired
	private EmpService service;
	
	@GetMapping("/viewAll")
	public ModelAndView viewAll() {
		 ModelAndView mv = new ModelAndView();

	        mv.addObject("list", service.getAll());
	        mv.setViewName("view");

	        return mv;
	}
	
	@GetMapping("/edit/{id}")
	public ModelAndView edit(@PathVariable Integer id) {

	    ModelAndView mv = new ModelAndView("edit");

	    Emp emp = service.getById(id);

	    EmpDto dto = new EmpDto();

	   
	    dto.setEmpId(emp.getEmpId());
	    dto.setEmpName(emp.getEmpName());
	    dto.setEmpSal(emp.getEmpSal());
	    dto.setEmpDoj(emp.getEmpDoj());
	    dto.setDeptName(emp.getDeptName());

	    mv.addObject("emp", dto);

	    return mv;
	}
	
	@PostMapping("/save")
	public ModelAndView save(@Valid @ModelAttribute("emp") EmpDto dto,
	                         BindingResult result) {

	    ModelAndView mv = new ModelAndView();

	    if (result.hasErrors()) {
	        mv.setViewName("edit");
	        return mv;
	    }

	    Emp emp = new Emp();

	    
	    emp.setEmpId(dto.getEmpId());
	    emp.setEmpName(dto.getEmpName());
	    emp.setEmpSal(dto.getEmpSal());
	    emp.setEmpDoj(dto.getEmpDoj());
	    emp.setDeptName(dto.getDeptName());

	    service.save(emp);

	    mv.addObject("msg", "Employee Edited");
	    mv.addObject("list", service.getAll());
	    mv.setViewName("view");

	    return mv;
	}
	
	 @GetMapping("/delete/{id}")
	    public ModelAndView delete(@PathVariable Integer id) {

	        ModelAndView mv = new ModelAndView();

	        service.delete(id);

	        mv.addObject("msg", "Employee Deleted");
	        mv.addObject("list", service.getAll());
	        mv.setViewName("view");

	        return mv;
	    }
	
}
