import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/*
 * Tarea: Fundamentos de la Programacion
 * Sistema de gestion de vehiculos
 */

interface Mantenible {
    void realizarMantenimiento();      
    boolean necesitaMantenimiento();   


    default String resumenMantenimiento() {
        if (necesitaMantenimiento()) {
            return "PENDIENTE";
        }
        return "AL DIA";
    }
}

class Motor {
    private int cilindrada;  
    private int potenciaHp;
    private boolean encendido;

    public Motor(int cilindrada, int potenciaHp) {
        this.cilindrada = cilindrada;
        this.potenciaHp = potenciaHp;
        this.encendido = false;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public int getPotenciaHp() {
        return potenciaHp;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public void encender() {
        encendido = true;
    }

    public void apagar() {
        encendido = false;
    }

    public String describir() {
        return cilindrada + " cc / " + potenciaHp + " HP";
    }
}


abstract class Vehiculo {

    private String marca;
    private String modelo;
    private String placa;
    private int anio;
    private int kilometraje;
    private int kilometrajeUltimoMantenimiento;
    private Motor motor;  

    public Vehiculo(String marca, String modelo, String placa, int anio,
                    int cilindrada, int potenciaHp) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.anio = anio;
        this.kilometraje = 0;
        this.kilometrajeUltimoMantenimiento = 0;
        this.motor = new Motor(cilindrada, potenciaHp);
    }
    public abstract String getTipo();

    public abstract double calcularCostoMantenimiento();

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public int getAnio() {
        return anio;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public Motor getMotor() {
        return motor;
    }

    public int getKilometrosDesdeMantenimiento() {
        return kilometraje - kilometrajeUltimoMantenimiento;
    }

    public void arrancar() {
        motor.encender();
        System.out.println("   " + marca + " " + modelo + ": motor encendido ("
                + motor.describir() + ")");
    }

    public void detener() {
        motor.apagar();
        System.out.println("   " + marca + " " + modelo + ": motor apagado");
    }

    public void registrarRecorrido(int km) {
        if (acumularKilometros(km)) {
            System.out.println("   " + marca + " " + modelo
                    + " -> recorrido registrado: " + km + " km");
        }
    }

    public void registrarRecorrido(int km, String ruta) {
        if (acumularKilometros(km)) {
            System.out.println("   " + marca + " " + modelo
                    + " -> recorrido registrado: " + km + " km por la ruta " + ruta);
        }
    }

    public void mostrarInformacion() {
        System.out.println("   Vehiculo    : " + marca + " " + modelo + " (" + anio + ")");
        System.out.println("   Placa       : " + placa);
        System.out.println("   Motor       : " + motor.describir());
        System.out.println("   Kilometraje : " + kilometraje + " km");
    }


    protected void actualizarUltimoMantenimiento() {
        kilometrajeUltimoMantenimiento = kilometraje;
    }

    private boolean acumularKilometros(int km) {
        if (km <= 0) {
            return false;
        }
        kilometraje = kilometraje + km;
        return true;
    }
}

class Automovil extends Vehiculo implements Mantenible {
    private static final int INTERVALO_MANTENIMIENTO_KM = 10000;
    private int numeroPuertas;

    public Automovil(String marca, String modelo, String placa, int anio,
                     int cilindrada, int potenciaHp, int numeroPuertas) {
        super(marca, modelo, placa, anio, cilindrada, potenciaHp);
        this.numeroPuertas = numeroPuertas;
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    @Override
    public String getTipo() {
        return "Automovil";
    }

    @Override
    public double calcularCostoMantenimiento() {
        return 60.0 + getMotor().getCilindrada() * 0.04 + numeroPuertas * 5.0;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();   
        System.out.println("   Puertas     : " + numeroPuertas);
    }

    @Override
    public boolean necesitaMantenimiento() {
        return getKilometrosDesdeMantenimiento() >= INTERVALO_MANTENIMIENTO_KM;
    }

    @Override
    public void realizarMantenimiento() {
        System.out.println("   Mantenimiento de automovil: cambio de aceite, "
                + "filtros y revision de frenos.");
        actualizarUltimoMantenimiento();
    }
}

class Motocicleta extends Vehiculo implements Mantenible {
    private static final int INTERVALO_MANTENIMIENTO_KM = 5000;
    private boolean tieneBaul;

    public Motocicleta(String marca, String modelo, String placa, int anio,
                       int cilindrada, int potenciaHp, boolean tieneBaul) {
        super(marca, modelo, placa, anio, cilindrada, potenciaHp);
        this.tieneBaul = tieneBaul;
    }

    public boolean isTieneBaul() {
        return tieneBaul;
    }

    @Override
    public String getTipo() {
        return "Motocicleta";
    }

    @Override
    public double calcularCostoMantenimiento() {
        double costo = 25.0 + getMotor().getCilindrada() * 0.10;
        if (tieneBaul) {
            costo = costo + 5.0;
        }
        return costo;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        if (tieneBaul) {
            System.out.println("   Baul        : Si");
        } else {
            System.out.println("   Baul        : No");
        }
    }

    @Override
    public boolean necesitaMantenimiento() {
        return getKilometrosDesdeMantenimiento() >= INTERVALO_MANTENIMIENTO_KM;
    }

    @Override
    public void realizarMantenimiento() {
        System.out.println("   Mantenimiento de motocicleta: cambio de aceite, "
                + "ajuste de cadena y revision de llantas.");
        actualizarUltimoMantenimiento();
    }
}


public class Main {

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("   SISTEMA DE GESTION DE VEHICULOS (POO)");
        System.out.println("==============================================");
        System.out.println();

        // POLIMORFISMO: la lista es de tipo Vehiculo, pero guarda hijos distintos
        List<Vehiculo> flota = new ArrayList<>();
        flota.add(new Automovil("Chevrolet", "Sail", "PBA-1234", 2020, 1400, 98, 4));
        flota.add(new Motocicleta("Yamaha", "FZ 150", "AB-123C", 2022, 150, 13, false));
        flota.add(new Automovil("Kia", "Sportage", "PCD-5678", 2019, 2000, 154, 5));

        titulo("1. REGISTRO DE RECORRIDOS (sobrecarga)");
        flota.get(0).registrarRecorrido(12000);                    // version con 1 parametro
        flota.get(1).registrarRecorrido(3500);
        flota.get(2).registrarRecorrido(2500, "Quito - Ibarra");   // version con 2 parametros
        System.out.println();

        titulo("2. INFORMACION DE LA FLOTA (polimorfismo)");
        for (Vehiculo v : flota) {
            System.out.println("[" + v.getTipo() + "]");
            v.mostrarInformacion();   // se ejecuta la version de cada clase hija
            System.out.println("   Costo de mantenimiento: "
                    + dinero(v.calcularCostoMantenimiento()));
            System.out.println();
        }

        titulo("3. ARRANQUE DE MOTORES (composicion)");
        for (Vehiculo v : flota) {
            v.arrancar();
            v.detener();
        }
        System.out.println();

        titulo("4. REVISION DE MANTENIMIENTO (interfaz)");
        for (Vehiculo v : flota) {
            if (v instanceof Mantenible) {
                Mantenible m = (Mantenible) v;
                System.out.println(v.getMarca() + " " + v.getModelo()
                        + " -> estado: " + m.resumenMantenimiento());
                if (m.necesitaMantenimiento()) {
                    m.realizarMantenimiento();
                    System.out.println("   Nuevo estado: " + m.resumenMantenimiento());
                }
            }
        }
        System.out.println();
        System.out.println("=============== FIN DEL PROGRAMA ===============");
    }

    private static void titulo(String texto) {
        System.out.println("--- " + texto + " ---");
    }

    private static String dinero(double valor) {
        return String.format(Locale.US, "$%.2f", valor);
    }
}
