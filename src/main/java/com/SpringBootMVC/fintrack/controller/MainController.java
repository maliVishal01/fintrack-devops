package com.SpringBootMVC.fintrack.controller;

import com.SpringBootMVC.fintrack.DTO.ExpenseDTO;
import com.SpringBootMVC.fintrack.DTO.FilterDTO;
import com.SpringBootMVC.fintrack.entity.Client;
import com.SpringBootMVC.fintrack.entity.Expense;
import com.SpringBootMVC.fintrack.service.CategoryService;
import com.SpringBootMVC.fintrack.service.ExpenseService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class MainController {

    private ExpenseService expenseService;
    private CategoryService categoryService;

    @Autowired
    public MainController(ExpenseService expenseService, CategoryService categoryService) {
        this.expenseService = expenseService;
        this.categoryService = categoryService;
    }

    // ✅ HOME PAGE
    @GetMapping("/")
    public String landingPage(HttpSession session, Model model) {
        Client client = (Client) session.getAttribute("client");
        model.addAttribute("sessionClient", client);
        return "landing-page";
    }

    // ✅ SHOW ADD PAGE
    @GetMapping("/showAdd")
    public String addExpense(Model model) {
        model.addAttribute("expense", new ExpenseDTO());
        return "add-expense";
    }

    // ✅ ADD EXPENSE
    @PostMapping("/submitAdd")
    public String submitAdd(@ModelAttribute("expense") ExpenseDTO expenseDTO, HttpSession session) {

        Client client = (Client) session.getAttribute("client");

        if (client == null) {
            return "redirect:/showLoginPage";
        }

        expenseDTO.setClientId(client.getId());
        expenseService.save(expenseDTO);

        return "redirect:/list";
    }

    // ✅ LIST PAGE (SAFE)
    @GetMapping("/list")
    public String list(Model model, HttpSession session) {

        Client client = (Client) session.getAttribute("client");

        if (client == null) {
            return "redirect:/showLoginPage";
        }

        List<Expense> expenseList = expenseService.findAllExpensesByClientId(client.getId());

        if (expenseList == null) {
            expenseList = List.of();
        }

        for (Expense expense : expenseList) {

            if (expense.getCategory() != null) {
                expense.setCategoryName(
                        categoryService.findCategoryById(
                                expense.getCategory().getId()
                        ).getName()
                );
            } else {
                expense.setCategoryName("N/A");
            }

            try {
                LocalDateTime dateTime = LocalDateTime.parse(
                        expense.getDateTime(),
                        DateTimeFormatter.ISO_LOCAL_DATE_TIME
                );

                expense.setDate(dateTime.toLocalDate().toString());
                expense.setTime(dateTime.toLocalTime().toString());

            } catch (Exception e) {
                expense.setDate("Invalid");
                expense.setTime("Invalid");
            }
        }

        model.addAttribute("expenseList", expenseList);
        model.addAttribute("filter", new FilterDTO());

        return "list-page";
    }

    // ✅ DELETE
    @GetMapping("/delete")
    public String delete(@RequestParam("expId") int id) {
        expenseService.deleteExpenseById(id);
        return "redirect:/list";
    }
}