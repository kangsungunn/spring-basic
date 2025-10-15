package kr.hatchery.api.calculator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import kr.hatchery.api.calculator.domain.CalculatorDTO;
import kr.hatchery.api.calculator.service.CalculatorService;

@Controller
public class CalculatorController {
    

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/calculator/multiply")
    public String multiply(@RequestParam(name = "num1") int num1,
     @RequestParam(name = "num2") int num2) {
        System.out.println("👀컨트롤러로 들어옴");
        System.out.println("👀화면에서 컨트롤러로 전달된 숫자1: " + num1);
        System.out.println("👀화면에서 컨트롤러로 전달된 숫자2: " + num2);

        CalculatorDTO calculatorDTO = new CalculatorDTO();
        calculatorDTO.setNum1(num1);
        calculatorDTO.setNum2(num2);

        calculatorService.multiply(calculatorDTO);

        return "calculator/multiply";
    }
    
    @GetMapping("/calculator/divide")
    public String divide(@RequestParam(name = "num1") int num1,
     @RequestParam(name = "num2") int num2) {
        System.out.println("👀컨트롤러로 들어옴");
        System.out.println("👀화면에서 컨트롤러로 전달된 숫자1: " + num1);
        System.out.println("👀화면에서 컨트롤러로 전달된 숫자2: " + num2);

        CalculatorDTO calculatorDTO = new CalculatorDTO();
        calculatorDTO.setNum1(num1);
        calculatorDTO.setNum2(num2);

        calculatorService.divide(calculatorDTO);

        return "calculator/divide"; 
    }

    @GetMapping("/calculator/plus")
    public String plus(@RequestParam(name = "num1") int num1,
     @RequestParam(name = "num2") int num2) {
        System.out.println("👀컨트롤러로 들어옴");
        System.out.println("👀화면에서 컨트롤러로 전달된 숫자1: " + num1);
        System.out.println("👀화면에서 컨트롤러로 전달된 숫자2: " + num2);

        CalculatorDTO calculatorDTO = new CalculatorDTO();
        calculatorDTO.setNum1(num1);
        calculatorDTO.setNum2(num2);

        calculatorService.plus(calculatorDTO);

        return "calculator/plus";
    }

    @GetMapping("/calculator/minus")
    public String minus(@RequestParam(name = "num1") int num1,
     @RequestParam(name = "num2") int num2) {
        System.out.println("👀컨트롤러로 들어옴");
        System.out.println("👀화면에서 컨트롤러로 전달된 숫자1: " + num1);
        System.out.println("👀화면에서 컨트롤러로 전달된 숫자2: " + num2);
        
        CalculatorDTO calculatorDTO = new CalculatorDTO();
        calculatorDTO.setNum1(num1);
        calculatorDTO.setNum2(num2);

        calculatorService.minus(calculatorDTO);

        return "calculator/minus";
    }
   
}