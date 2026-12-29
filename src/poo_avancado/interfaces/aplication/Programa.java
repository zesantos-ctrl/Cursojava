package poo_avancado.interfaces.aplication;

import poo_avancado.interfaces.device.ComboDevice;
import poo_avancado.interfaces.device.ConcretePrinter;
import poo_avancado.interfaces.device.ConcreteScanner;

public class Programa {
    public static void main(String[] args) {
        ConcretePrinter p = new ConcretePrinter("1080");
        p.processDoc("My letter");
        p.print("My letter");

        System.out.println();
        ConcreteScanner teclado = new ConcreteScanner("2004");
        teclado.processDoc("My email");
        System.out.println("Scan result: " + teclado.scan());

        System.out.println();
        ComboDevice c = new ComboDevice("281");
        c.processDoc("my dissertion");
        c.print("my dissertion");
        System.out.println("Scan retult: " + c.scan());
    }
}
