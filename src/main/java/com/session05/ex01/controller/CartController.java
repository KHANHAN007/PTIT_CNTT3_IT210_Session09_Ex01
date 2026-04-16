package com.session05.ex01.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {
    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session){
        List<String> cart = (List<String>) session.getAttribute("cart");
        if(cart == null){
            cart = new ArrayList<>();
        }
        cart.add(productId);
        session.setAttribute("cart", cart);
        return "redirect:/cart/checkout";
    }

    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model){
        List<String> cart = (List<String>) session.getAttribute("cart");
        if(cart == null || cart.isEmpty()){
            model.addAttribute("message", "Your cart is empty.");
        } else {
            model.addAttribute("cartItems", cart);
        }
        return "checkout";
    }

    @GetMapping("/clear-cart")
    public String clearCart(HttpSession session){
        session.removeAttribute("cart");
        return "redirect:/cart/checkout";
    }

}
