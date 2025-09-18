package PCMania.Computador;

import PCMania.Computador.Hardware.HardwareBasico;
import PCMania.Computador.Memoria.MemoriaUSB;
import PCMania.Computador.SistemaOP.SistemaOperacional;

public class Computador {

    private String marca;
    private float preco;
    private SistemaOperacional sistemaOperacional;
    private HardwareBasico[] hardwareBasicos;
    private MemoriaUSB memoriaUSB;

    public Computador(String marca, float preco, SistemaOperacional so, HardwareBasico[] hardwares)
    {
        this.marca = marca;
        this.preco = preco;
        this.sistemaOperacional = so;
        this.hardwareBasicos = hardwares;
    }

    public void mostraPCConfigs() {
        System.out.println("Marca: " + this.marca);
        System.out.println("Preço: R$ " + this.preco);
        System.out.println("Sistema Operacional: " + this.sistemaOperacional.getNome() + " (" + this.sistemaOperacional.getTipo() + " bits)");
        System.out.println("Hardware Básico:");

        for (int i = 0; i < hardwareBasicos.length; i++)
        {
            if (hardwareBasicos[i] != null)
            {
                System.out.println("- " + hardwareBasicos[i].getNome() + " (" + hardwareBasicos[i].getCapacidade() + ")");
            }
        }
        if (memoriaUSB != null) {
            System.out.println("Acompanha: " + memoriaUSB.getNome() + " de " + memoriaUSB.getCapacidade() + "Gb");
        }
        System.out.println("----------------------------------------");
    }

    public void addMemoriaUSB(MemoriaUSB musb) {
        this.memoriaUSB = musb;
    }

    public float getPreco() {
        return preco;
    }

}
