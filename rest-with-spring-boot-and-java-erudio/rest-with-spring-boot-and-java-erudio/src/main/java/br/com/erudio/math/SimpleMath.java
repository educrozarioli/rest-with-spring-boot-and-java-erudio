package br.com.erudio.math;

import br.com.erudio.exception.UnsupportedMathOperationException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

public class SimpleMath {

    @RequestMapping("/sum/{numberOne}/{numberTwo}")
    public Double sum(Double numberOne,Double numberTwo){
        double sum = numberOne + numberTwo;
        return sum;
    }

    @RequestMapping("/sub/{numberOne}/{numberTwo}")
    public Double sub(Double numberOne,Double numberTwo){
        double sub = numberOne - numberTwo;
        return sub;
    };

    @RequestMapping("/mult/{numberOne}/{numberTwo}")
    public Double multi(Double numberOne, Double numberTwo){
        double multi = numberOne * numberTwo;
        return multi;
    };


    @RequestMapping("/div/{numberOne}/{numberTwo}")
    public Double div(Double numberOne, Double numberTwo){
        double div =numberOne / numberTwo;
        return div;
    };


    @RequestMapping("/sqrt/{numberOne}")
    public Double sqrt(Double numberOne) {
        double sqrt = Math.sqrt(numberOne);
        return sqrt;
    };


    @RequestMapping("/avg/{numeros}")
    public Double avg(Double numberOne, Double numberTwo) {
        double avg = (numberOne + numberTwo) / 2;
        return avg;
    }

}
