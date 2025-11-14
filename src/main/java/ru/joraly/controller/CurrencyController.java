package ru.joraly.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.joraly.service.CurrencyService;

@Controller
public class CurrencyController {

    @Autowired
    private CurrencyService currencyService;

    @GetMapping("/currency")
    public String showConverter(Model model) {
        model.addAttribute("result", "");
        model.addAttribute("currencies", currencyService.getSupportedCurrencies());
        return "currency";
    }

    @PostMapping("/convert")
    public String convert(
            @RequestParam("amount") double amount,
            @RequestParam("currency") String currency,
            Model model) {
        
        double convertedAmount = currencyService.convertRUBToCurrency(amount, currency);
        String result = String.format("%.2f RUB = %.2f %s", amount, convertedAmount, currency);
        model.addAttribute("result", result);
        model.addAttribute("currencies", currencyService.getSupportedCurrencies());
        return "currency";
    }
}