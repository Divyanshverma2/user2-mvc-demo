package com.user2.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.user2.model.User2;
import com.user2.sevice.User2Service;

@Controller
public class User2Controller {
	@Autowired
	private User2Service user2Service;

	@GetMapping("/homePage")
	public String home() {
		return "home";
	}

	@GetMapping("/registerPage")
	public String showRegisterForm(Model model) {
		model.addAttribute("user2", new User2());
		return "register";
	}

	@PostMapping("/saveData")
	public String saveData(@ModelAttribute("user2") User2 user2, Model model) {

		try {
			User2 dbuser2 = user2Service.save(user2);
			model.addAttribute("sucess", "user register successfully");
		} catch (Exception e) {
			String errorMessage = e.getMessage();
			if (errorMessage.contains("Duplicate")) {
				model.addAttribute("failed", "user register not successfully. Due to email id already exist");
			}
			return "error";
		}
		return "successRegister";
	}

	@GetMapping("/showData")
	public String showUser2(Model model) {
		List<User2> listUser2 = user2Service.showuser2Datials();
		model.addAttribute("lUser2", listUser2);
		return "viewUser2";
	}

	@GetMapping("/updateData")
	public String updateName(Model model) {
		model.addAttribute("user2", new User2());
		return "update";
	}

	@GetMapping("/user2/edit/{id}")
	public String editUser2(@PathVariable Long id, Model model) {

		User2 user2 = user2Service.getUser2ById(id);
		model.addAttribute("user2", user2);
		return "editPage";
	}

	@GetMapping("/user2/delete/{id}")
	public String deleteUser2(@PathVariable Long id, Model model) {
		user2Service.deleteUser2(id);
		return "home";
	}

	@PutMapping("/update/name")
	public String updateName(@ModelAttribute("user2") User2 user2) {
		user2Service.updateUser2(user2);
		return "home";
	}

	@PutMapping("/updateuser2")
	public String updateUser2(@ModelAttribute("user2") User2 user2) {
		user2Service.updateUser2(user2);
		System.out.println("===========university============");
		return "home";
	}

	@GetMapping("/deletePage")
	public String deletePage(Model model) {
		model.addAttribute("user2", new User2());
		return "delete";
	}

	@DeleteMapping("/deleteData")
	public String deleteuser2(@RequestParam Long id) {
		user2Service.deleteUser2(id);
		return "home";
	}

	@GetMapping("/loginPage")
	public String showLogin() {
		return "login";
	}

	@GetMapping("/register")
	public String showRegisterPage(Model model) {
		model.addAttribute("user2", new User2());
		return "register";
	}

	@PostMapping("/login")
	public String doLogin(@RequestParam String username, @RequestParam String password, Model model) {

		User2 dbuser2 = user2Service.getUser2ByEmailAndPassword(username, password);

		if (dbuser2 != null && username.equals(dbuser2.getEmail()) && password.equals(dbuser2.getPassword())) {

			model.addAttribute("user2", dbuser2.getName());
			return "home";
		}

		model.addAttribute("error", "Invalid username or password");
		return "login";
	}

	@PostMapping("/register")
	public String createAccount(@ModelAttribute User2 user2, Model model) {

		user2Service.saveUser2(user2);

		model.addAttribute("createdUser", user2);
		return "accountSuccess";
	}

	@PostMapping("/reset-password")
	public String resetPassword(@RequestParam String email, @RequestParam String password, Model model) {

		User2 user2 = user2Service.findByEmail(email);

		if (user2 != null) {
			(user2).setPassword(password);
			user2Service.updatePassword(user2);
		}

		model.addAttribute("success", "Password updated successfully");
		return "login";
	}

}
