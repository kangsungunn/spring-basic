package kr.hatchery.api.calculator.service;

import org.springframework.stereotype.Service;

import kr.hatchery.api.calculator.domain.CalculatorDTO;

@Service
public class CalculatorService {
    
    public int multiply(CalculatorDTO calculatorDTO) {
        System.out.println("👀곱셈 서비스로 들어옴");
        System.out.println("👀서비스로 전달된 숫자1: " + calculatorDTO.getNum1());
        System.out.println("👀서비스로 전달된 숫자2: " + calculatorDTO.getNum2());

        return calculatorDTO.getNum1() * calculatorDTO.getNum2();
    }
    public int divide(CalculatorDTO calculatorDTO) {
        System.out.println("👀나눗셈 서비스로 들어옴");
        System.out.println("👀서비스로 전달된 숫자1: " + calculatorDTO.getNum1());
        System.out.println("👀서비스로 전달된 숫자2: " + calculatorDTO.getNum2());

        return calculatorDTO.getNum1() / calculatorDTO.getNum2();
    }   
    public int plus(CalculatorDTO calculatorDTO) {
        System.out.println("👀덧셈 서비스로 들어옴");
        System.out.println("👀서비스로 전달된 숫자1: " + calculatorDTO.getNum1());
        System.out.println("👀서비스로 전달된 숫자2: " + calculatorDTO.getNum2());

        return calculatorDTO.getNum1() + calculatorDTO.getNum2();
    }   
    public int minus(CalculatorDTO calculatorDTO) {
        System.out.println("👀뺄셈 서비스로 들어옴");
        System.out.println("👀서비스로 전달된 숫자1: " + calculatorDTO.getNum1());
        System.out.println("👀서비스로 전달된 숫자2: " + calculatorDTO.getNum2());

        return calculatorDTO.getNum1() - calculatorDTO.getNum2();
    }   
}
