package com.example.productmanagement.controller;

import com.example.productmanagement.model.Product;
import com.example.productmanagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(@RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("products", service.findAll(keyword));
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("totalProducts", service.countAll());
        model.addAttribute("lowStockCount", service.countLowStock());
        return "products/list";
    }

    @GetMapping("/products/new")
    public String newProduct(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("pageTitle", "Add Product");
        return "products/form";
    }

    @PostMapping("/products/save")
    public String save(@Valid @ModelAttribute("product") Product product,
                       BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", product.getId() == null ? "Add Product" : "Edit Product");
            return "products/form";
        }
        boolean isNew = product.getId() == null;
        service.save(product);
        redirect.addFlashAttribute("successMessage",
                isNew ? "Product added successfully." : "Product updated successfully.");
        return "redirect:/";
    }

    @GetMapping("/products/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("product", service.findById(id));
        model.addAttribute("pageTitle", "Edit Product");
        return "products/form";
    }

    @PostMapping("/products/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        service.delete(id);
        redirect.addFlashAttribute("successMessage", "Product deleted successfully.");
        return "redirect:/";
    }
}
