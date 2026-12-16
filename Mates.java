public class Mates {
    
public double calcularImc(Mediciones mediciones) {
    double imc = mediciones.getPeso() / (mediciones.getAltura() * mediciones.getAltura());
    return imc;
}

public double calcularICC(Mediciones mediciones) {
    double icc = mediciones.getcircunferenciaCintura() / mediciones.getcircunferenciaCadera();
    return icc;

}

public double calcularRCE(Mediciones mediciones) {
    double rce = mediciones.getcircunferenciaCintura() / (mediciones.getAltura()*100);
    return rce;
}

public double calcularRFM(Mediciones mediciones, Datospersonales datos) {
    double rfm;
    if (datos.getSexo().equalsIgnoreCase("Hombre")) {
        rfm = 64 - (20 * (mediciones.getAltura()*100) / mediciones.getcircunferenciaCintura());
    } else {
        rfm = 76 - (20 * (mediciones.getAltura()*100) / mediciones.getcircunferenciaCintura());
    }
    return rfm;
}

public double calcularDeurenberg(Mediciones mediciones, Datospersonales datos) {
    double deurenberg = (1.2 * (mediciones.getPeso() / (mediciones.getAltura() * mediciones.getAltura()))) + (0.23 * datos.getEdad()) - (10.8 * (datos.getSexo().equalsIgnoreCase("Hombre") ? 1 : 0)) - 5.4;
    return deurenberg;
}

public double calcularMG(Mediciones mediciones, Datospersonales datos) {
    double grasa = calcularDeurenberg(mediciones, datos);
    return mediciones.getPeso() * (grasa / 100);
}


public double calcularMLG(Mediciones mediciones, Datospersonales datos) {
    double mlg = mediciones.getPeso() - calcularMG(mediciones, datos);
    return mlg;
}

public double calcularMB(Mediciones mediciones, Datospersonales datos) {
    double mb;

    if (datos.getSexo().equalsIgnoreCase("Hombre")) {
        mb = (10 * mediciones.getPeso())
                + (6.25 * (mediciones.getAltura() * 100))
                - (5 * datos.getEdad()) + 5;
    } else {
        mb = (10 * mediciones.getPeso())
                + (6.25 * (mediciones.getAltura() * 100))
                - (5 * datos.getEdad()) - 161;
    }

    return mb;
}
}
