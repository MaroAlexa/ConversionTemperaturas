/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myTemperature.com;

/**
 *
 * @author Jessica
 */
public class ConversorTemperatura {
    
    double Temperatura;
    
    double Resultado;

    public ConversorTemperatura(double Temperatura, double Resultado) {
        this.Temperatura = Temperatura;
        this.Resultado = Resultado;
    }
    
    

    public void setTemperatura(double Temperatura) {
        this.Temperatura = Temperatura;
    }

    public void setResultado(double Resultado) {
        this.Resultado = Resultado;
    }
    
    

    public double getTemperatura() {
        return Temperatura;
    }

    public double getResultado() {
        return Resultado;
    }
    
    
    
}
