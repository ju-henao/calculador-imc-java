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
        double circunferenciacadera, double circunferenciacuello, double circunferenciabrazo, double circunferenciapecho, 
        double circunferenciahombros, double circunferenciamuslo, double circunferenciapantorrilla) {
        this.peso = peso;
        this.altura = altura;
        this.circunferenciacintura = circunferenciacintura;
        this.circunferenciacadera = circunferenciacadera;
        this.circunferenciacuello = circunferenciacuello;
        this.circunferenciabrazo = circunferenciabrazo;
        this.circunferenciapecho = circunferenciapecho;
        this.circunferenciahombros = circunferenciahombros;
        this.circunferenciamuslo = circunferenciamuslo;
        this.circunferenciapantorrilla = circunferenciapantorrilla;
    }

    public double getPeso() {
        return peso;
    }

    public double setPeso(double peso) {
        if (peso > 0 && peso <= 640) {
            this.peso = peso;
        } else {
            System.out.println("El peso no puede ser negativo o exceder 640 kg.");
        }
        return peso;
    }

    public double getAltura() {
        return altura;
    }

    public double setAltura(double altura) {
        if (altura > 0 && altura <= 2.5) {
            this.altura = altura;
        } else {
            System.out.println("La altura no puede ser negativa o exceder 2.5 m.");
        }
        return altura;
    }
    public double getcircunferenciaCintura() {
        return circunferenciacintura;
    }

    public double setcircunferenciaCintura(double circunferenciacintura) {
        if (circunferenciacintura > 0 && circunferenciacintura <= 200) {
            this.circunferenciacintura = circunferenciacintura;
        } else {
            System.out.println("La circunferencia de la cintura no puede ser negativa o exceder 200 cm.");
        }
        return circunferenciacintura;
    }

    public double getcircunferenciaCadera() {
        return circunferenciacadera;
    }

    public double setcircunferenciaCadera(double circunferenciacadera) {
        if (circunferenciacadera > 0 && circunferenciacadera <= 260) {
            this.circunferenciacadera = circunferenciacadera;
        } else {
            System.out.println("La circunferencia de la cadera no puede ser negativa o exceder 260 cm.");
        }
        return circunferenciacadera;
    }

    public double getcircunferenciaCuello() {
        return circunferenciacuello;
    }

    public double setcircunferenciaCuello(double circunferenciacuello) {
        if (circunferenciacuello > 0 && circunferenciacuello <= 60) {
            this.circunferenciacuello = circunferenciacuello;
        } else {
            System.out.println("La circunferencia del cuello no puede ser negativa o exceder 60 cm.");
        }
        return circunferenciacuello;
    }

    public double getcircunferenciaBrazo() {
        return circunferenciabrazo;
    }

    public double setcircunferenciaBrazo(double circunferenciabrazo) {
        if (circunferenciabrazo > 0 && circunferenciabrazo <= 80) {
            this.circunferenciabrazo = circunferenciabrazo;
        } else {
            System.out.println("La circunferencia del brazo no puede ser negativa o exceder 80 cm.");
        }
        return circunferenciabrazo;
    }

    public double getcircunferenciaPecho() {
        return circunferenciapecho;
    }

    public double setcircunferenciaPecho(double circunferenciapecho) {
        if (circunferenciapecho > 0 && circunferenciapecho <= 200) {
            this.circunferenciapecho = circunferenciapecho;
        } else {
            System.out.println("La circunferencia del pecho no puede ser negativa o exceder 200 cm.");
        }
        return circunferenciapecho;
    }

    public double getcircunferenciaHombros() {
        return circunferenciahombros;
    }

    public double setcircunferenciaHombros(double circunferenciahombros) {
        if (circunferenciahombros > 0 && circunferenciahombros <= 120) {
            this.circunferenciahombros = circunferenciahombros;
        } else {
            System.out.println("La circunferencia de los hombros no puede ser negativa o exceder 120 cm.");
        }
        return circunferenciahombros;
    }

    public double getcircunferenciaMuslo() {
        return circunferenciamuslo;
    }

    public double setcircunferenciaMuslo(double circunferenciamuslo) {
        if (circunferenciamuslo > 0 && circunferenciamuslo <= 150) {
            this.circunferenciamuslo = circunferenciamuslo;
        } else {
            System.out.println("La circunferencia del muslo no puede ser negativa o exceder 150 cm.");
        }
        return circunferenciamuslo;
    }

    public double getcircunferenciaPantorrilla() {
        return circunferenciapantorrilla;
    }

    public double setcircunferenciaPantorrilla(double circunferenciapantorrilla) {
        if (circunferenciapantorrilla > 0 && circunferenciapantorrilla <= 100) {
            this.circunferenciapantorrilla = circunferenciapantorrilla;
        } else {
            System.out.println("La circunferencia de la pantorrilla no puede ser negativa o exceder 100 cm.");
        }
        return circunferenciapantorrilla;
    }


}