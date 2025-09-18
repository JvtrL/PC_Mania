package PCMania;

import PCMania.Cliente.Cliente;
import PCMania.Computador.Computador;
import PCMania.Computador.Hardware.HardwareBasico;
import PCMania.Computador.Memoria.MemoriaUSB;
import PCMania.Computador.Pedido.ProcessarPedido;
import PCMania.Computador.SistemaOP.SistemaOperacional;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        float matricula = 500;

        Scanner entrada = new Scanner(System.in);
        Cliente cliente = new Cliente("João Vitor", 12345678900L);
        int computadorCount = 0;

        SistemaOperacional so1 = new SistemaOperacional("macOS Sequoia", 64);
        HardwareBasico[] hw1 = new HardwareBasico[3];
        hw1[0] = new HardwareBasico("Pentium Core i3", 2200);
        hw1[1] = new HardwareBasico("Memória RAM", 8);
        hw1[2] = new HardwareBasico("HD", 500);
        Computador promo1 = new Computador("Apple", matricula, so1, hw1);
        promo1.addMemoriaUSB(new MemoriaUSB("Pen-drive", 16));

        SistemaOperacional so2 = new SistemaOperacional("Windows 8", 64);
        HardwareBasico[] hw2 = new HardwareBasico[3];
        hw2[0] = new HardwareBasico("Pentium Core i5", 3370);
        hw2[1] = new HardwareBasico("Memória RAM", 16);
        hw2[2] = new HardwareBasico("HD", 1000); // 1Tb
        Computador promo2 = new Computador("Samsung", matricula + 1234, so2, hw2);
        promo2.addMemoriaUSB(new MemoriaUSB("Pen-drive", 32));

        SistemaOperacional so3 = new SistemaOperacional("Windows 10", 64);
        HardwareBasico[] hw3 = new HardwareBasico[3];
        hw3[0] = new HardwareBasico("Pentium Core i7", 4500);
        hw3[1] = new HardwareBasico("Memória RAM", 32);
        hw3[2] = new HardwareBasico("HD", 2000); // 2Tb
        Computador promo3 = new Computador("Dell", matricula + 5678, so3, hw3);
        promo3.addMemoriaUSB(new MemoriaUSB("HD Externo", 1000)); // 1Tb

        int opcao;
        do {
            System.out.println("Bem-vindo à PC Mania!");
            System.out.println("Escolha uma promoção ou digite 0 para sair:");
            System.out.println("1 - Promoção 1, um computador da Apple.");
            System.out.println("2 - Promoção 2 um computador da Samsung.");
            System.out.println("3 - Promoção 3 um computador da Dell.");
            System.out.print("Opção: ");
            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    cliente.computadores[computadorCount++] = promo1;
                    System.out.println("PC da Promoção 1 adicionado ao carrinho!");
                    break;
                case 2:
                    cliente.computadores[computadorCount++] = promo2;
                    System.out.println("PC da Promoção 2 adicionado ao carrinho!");
                    break;
                case 3:
                    cliente.computadores[computadorCount++] = promo3;
                    System.out.println("PC da Promoção 3 adicionado ao carrinho!");
                    break;
                case 0:
                    System.out.println("Finalizando a compra...");
                    break;
                default:
                    System.out.println("Estamos sem estoque desse aí, digite uma opção válida.");
                    break;
            }
            System.out.println();

        } while (opcao != 0);

        System.out.println("========================================");
        System.out.println("RECIBO DE COMPRA");
        System.out.println("========================================");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());
        System.out.println("--- Computadores Adquiridos ---");

        for (int i = 0; i < computadorCount; i++) {
            if (cliente.computadores[i] != null) {
                cliente.computadores[i].mostraPCConfigs();
            }
        }

        System.out.println("TOTAL DA COMPRA: R$ " + cliente.calculaTotalCompra());
        System.out.println("========================================");

        ProcessarPedido.processar(cliente.computadores);

        entrada.close();

    }

}
