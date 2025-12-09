package com.example.springboot_EmployeeManagementSystem.Controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.springboot_EmployeeManagementSystem.model.Usermodel;

@Controller
public class HelloController {
	@Autowired
	JdbcTemplate jdbc;

	@GetMapping("index")
	public String indexpage() {
		return "index";
	}

	@GetMapping("deleteform")
	public String datpage(Model m) {
		Usermodel u = new Usermodel();
		m.addAttribute("data", u);

		return "deletepage";
	}

	@GetMapping("reg")
	public String Regpage(Model m) {
		Usermodel u = new Usermodel();
		m.addAttribute("data", u);
		List<String> listprofession = Arrays.asList("Developer", "Tester", "Architect");
		m.addAttribute("listprofession", listprofession);
		return "home";
	}
	@GetMapping("/details")
	public String showDetails(Model model) {
	    String sql = "select * from employees";
	    List<Usermodel> users = jdbc.query(sql, BeanPropertyRowMapper.newInstance(Usermodel.class));
	    model.addAttribute("users", users);
	    return "details";  
	}


	@GetMapping("view")
	public String submitpage(Model m, @ModelAttribute("data") Usermodel u) {
		System.out.println(u.getName());
		m.addAttribute("userform", u);
		jdbc.update("insert into employees (name,email,password,gender,address,profession)values(?,?,?,?,?,?)",
				u.getName(), u.getEmail(), u.getPassword(), u.getGender(), u.getAddress(), u.getProfession());
		return "viewpage";
	}

	@RequestMapping(value = "delete", method = RequestMethod.POST)
	public String deletepage(@ModelAttribute("data") Usermodel u, @RequestParam("deleteBy") String deleteBy) {
	    if ("email".equals(deleteBy)) {
	        jdbc.update("DELETE FROM employees WHERE email = ?", u.getEmail());
	    } else if ("name".equals(deleteBy)) {
	        jdbc.update("DELETE FROM employees WHERE name = ?", u.getName());
	    }
	    return "redirect:/details";
	}
	
	@GetMapping("/deleteform-alt")
	public String chooseDeleteMethod() {
	    return "choose-delete-method";
	}

	@GetMapping("/deleteform/email")
	public String deleteByEmailForm(Model m) {
	    m.addAttribute("data", new Usermodel());
	    return "delete-by-email";
	}

	@GetMapping("/deleteform/name")
	public String deleteByNameForm(Model m) {
	    m.addAttribute("data", new Usermodel());
	    return "delete-by-name";
	}


}
