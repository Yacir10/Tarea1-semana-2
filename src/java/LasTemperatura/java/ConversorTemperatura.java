/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LasTemperatura.java;

/**
 *
 * @author PC
 */
public class ConversorTemperatura {
    
    public double convertir(double valor, String tipo) {

        double resultado = 0;

        switch(tipo) {

            case "CF":
                resultado = (valor * 9/5) + 32;
                break;

            case "FC":
                resultado = (valor - 32) * 5/9;
                break;

            case "CK":
                resultado = valor + 273.15;
                break;

            case "KC":
                resultado = valor - 273.15;
                break;
        }

        return resultado;
    }
    
}
