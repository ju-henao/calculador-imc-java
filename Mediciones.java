public class Mediciones {
    
    private double peso;
    private double altura;
    private double circunferenciacintura;
    private double circunferenciacadera;
    private double circunferenciacuello;
    private double circunferenciabrazo;
    private double circunferenciapecho;
    private double circunferenciahombros;
    private double circunferenciamuslo;
    private double circunferenciapantorrilla;

    public Mediciones(double peso, double altura, double circunferenciacintura,
        double circunferenciacadera, double circunferenciacuello,
        double circunferenciabrazo, double circunferenciapecho,
        double circunferenciahombros, double circunferenciamuslo,
        double circunferenciapantorrilla) {

    setPeso(peso);
    setAltura(altura);
    setcircunferenciaCintura(circunferenciacintura);
    setcircunferenciaCadera(circunferenciacadera);
    setcircunferenciaCuello(circunferenciacuello);
    setcircunferenciaBrazo(circunferenciabrazo);
    setcircunferenciaPecho(circunferenciapecho);
    setcircunferenciaHombros(circunferenciahombros);
    setcircunferenciaMuslo(circunferenciamuslo);
    setcircunferenciaPantorrilla(circunferenciapantorrilla);
}
    public double getPeso() {
        return peso;
    }

    public void  setPeso(double peso) {
        if (peso > 0 && peso <= 640) {
            this.peso = peso;
        } else {
            System.out.println("El peso no puede ser negativo o exceder 640 kg.");
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura > 0 && altura <= 2.5) {
            this.altura = altura;
        } else {
            System.out.println("La altura no puede ser negativa o exceder 2.5 m.");
        }
    }
    public double getcircunferenciaCintura() {
        return circunferenciacintura;
    }

    public void setcircunferenciaCintura(double circunferenciacintura) {
        if (circunferenciacintura > 0 && circunferenciacintura <= 200) {
            this.circunferenciacintura = circunferenciacintura;
        } else {
            System.out.println("La circunferencia de la cintura no puede ser negativa o exceder 200 cm.");
        }
    }

    public double getcircunferenciaCadera() {
        return circunferenciacadera;
    }

    public void setcircunferenciaCadera(double circunferenciacadera) {
        if (circunferenciacadera > 0 && circunferenciacadera <= 260) {
            this.circunferenciacadera = circunferenciacadera;
        } else {
            System.out.println("La circunferencia de la cadera no puede ser negativa o exceder 260 cm.");
        }
    }

    public double getcircunferenciaCuello() {
        return circunferenciacuello;
    }

    public void setcircunferenciaCuello(double circunferenciacuello) {
        if (circunferenciacuello > 0 && circunferenciacuello <= 60) {
            this.circunferenciacuello = circunferenciacuello;
        } else {
            System.out.println("La circunferencia del cuello no puede ser negativa o exceder 60 cm.");
        }
    }

    public double getcircunferenciaBrazo() {
        return circunferenciabrazo;
    }

    public void setcircunferenciaBrazo(double circunferenciabrazo) {
        if (circunferenciabrazo > 0 && circunferenciabrazo <= 80) {
            this.circunferenciabrazo = circunferenciabrazo;
        } else {
            System.out.println("La circunferencia del brazo no puede ser negativa o exceder 80 cm.");
        }
    }

    public double getcircunferenciaPecho() {
        return circunferenciapecho;
    }

    public void setcircunferenciaPecho(double circunferenciapecho) {
        if (circunferenciapecho > 0 && circunferenciapecho <= 200) {
            this.circunferenciapecho = circunferenciapecho;
        } else {
            System.out.println("La circunferencia del pecho no puede ser negativa o exceder 200 cm.");
        }
    }

    public double getcircunferenciaHombros() {
        return circunferenciahombros;
    }

    public void setcircunferenciaHombros(double circunferenciahombros) {
        if (circunferenciahombros > 0 && circunferenciahombros <= 120) {
            this.circunferenciahombros = circunferenciahombros;
        } else {
            System.out.println("La circunferencia de los hombros no puede ser negativa o exceder 120 cm.");
        }
    }

    public double getcircunferenciaMuslo() {
        return circunferenciamuslo;
    }

    public void setcircunferenciaMuslo(double circunferenciamuslo) {
        if (circunferenciamuslo > 0 && circunferenciamuslo <= 150) {
            this.circunferenciamuslo = circunferenciamuslo;
        } else {
            System.out.println("La circunferencia del muslo no puede ser negativa o exceder 150 cm.");
        }
    }

    public double getcircunferenciaPantorrilla() {
        return circunferenciapantorrilla;
    }

    public void setcircunferenciaPantorrilla(double circunferenciapantorrilla) {
        if (circunferenciapantorrilla > 0 && circunferenciapantorrilla <= 100) {
            this.circunferenciapantorrilla = circunferenciapantorrilla;
        } else {
            System.out.println("La circunferencia de la pantorrilla no puede ser negativa o exceder 100 cm.");
        }
    }


}