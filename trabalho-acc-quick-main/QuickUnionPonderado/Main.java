package QuickUnionPonderado;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main{

    public static void main(String[] args) throws Exception{

        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha uma opção:");
        System.out.println("1) Escolher o valor de N");
        System.out.println("2) Caso Tiny (N=10)");
        System.out.println("3) Caso Medium (N=625)");
        System.out.println("4) Caso Large (N=1000000)");

        String opcao = scanner.next();

        int n = 0;
        boolean isFileMode = false;
        String inputFile = "";
        String outputFile = "";

        switch (opcao){
            case "1":
                System.out.println("Escolha um valor de 1 a 4 para decidir o valor de N:");
                System.out.println("1) N=10000 | 2) N=50000 | 3) N=100000 | 4) N=500000");
                String valorN = scanner.next();

                switch (valorN){
                    case "1": n = 10000; break;
                    case "2": n = 50000; break;
                    case "3": n = 100000; break;
                    case "4": n = 500000; break;
                    default:
                        System.out.println("VALOR INVALIDO");
                        scanner.close();
                        return;
                }
                outputFile = "trabalho-acc-quick-main/CSV/qUniPond_" + n + ".csv";
                break;

            case "2":
                n = 10;
                isFileMode = true;
                inputFile = "trabalho-acc-quick-main/arquivosdeteste/tiny.txt";
                outputFile = "trabalho-acc-quick-main/CSV/qUniPond_tiny.csv";
                break;

            case "3":
                n = 625;
                isFileMode = true;
                inputFile = "trabalho-acc-quick-main/arquivosdeteste/medium.txt";
                outputFile = "trabalho-acc-quick-main/CSV/qUniPond_medium.csv";
                break;

            case "4":
                n = 1000000;
                isFileMode = true;
                inputFile = "trabalho-acc-quick-main/arquivosdeteste/large.txt";
                outputFile = "trabalho-acc-quick-main/CSV/qUniPond_large.csv";
                break;

            default:
                System.out.println("VALOR INVALIDO");
                scanner.close();
                return;
        }

        scanner.close();

        double[] tempos = new double[10];

        File outDir = new File("trabalho-acc-quick-main/CSV");
        if (!outDir.exists()){
            outDir.mkdirs();
        }

        for (int exec = 0; exec < 10; exec++){

            QuickUnionPonderado pond = new QuickUnionPonderado(n);

            long inicioTempo = System.nanoTime();

            if (isFileMode){
                Scanner fileScanner = new Scanner(new File(inputFile));

                if (fileScanner.hasNextInt()){
                    fileScanner.nextInt();
                }

                while (fileScanner.hasNext()){
                    int p = fileScanner.nextInt();
                    int q = fileScanner.nextInt();

                    if (!pond.connected(p, q)){
                        pond.union(p, q);
                    }
                }

                fileScanner.close();

            } else{
                for (int i = 1; i < n; i++){
                    int p = 0;
                    int q = i;

                    if (!pond.connected(p, q)){
                        pond.union(p, q);
                    }
                }
            }

            long fimTempo = System.nanoTime();
            tempos[exec] = (fimTempo - inicioTempo) / 1_000_000.0;
        }

        QuickUnionPonderado pond = new QuickUnionPonderado(n);

        PrintWriter writer = new PrintWriter(new FileWriter(outputFile));
        writer.println("operacao,custo,total,media");

        int operacoes = 0;

        if (isFileMode){
            Scanner fileScanner = new Scanner(new File(inputFile));

            if (fileScanner.hasNextInt()){
                fileScanner.nextInt();
            }

            while (fileScanner.hasNext()){
                int p = fileScanner.nextInt();
                int q = fileScanner.nextInt();

                operacoes++;

                if (!pond.connected(p, q)){

                    int custo_i = pond.union(p, q);
                    long total = pond.getAcessaVet();
                    double media = (double) total / operacoes;

                    writer.println(operacoes + "," + custo_i + "," + total + "," + media);
                }
            }

            fileScanner.close();

        } else{
            for (int i = 1; i < n; i++){

                int p = 0;
                int q = i;

                operacoes++;

                if (!pond.connected(p, q)){

                    int custo_i = pond.union(p, q);
                    long total = pond.getAcessaVet();
                    double media = (double) total / operacoes;

                    writer.println(operacoes + "," + custo_i + "," + total + "," + media);
                }
            }
        }

        writer.close();

        double soma = 0;
        for (double t : tempos) soma += t;
        double mediaTempo = soma / 10;

        double soma2 = 0;
        for (double t : tempos) soma2 += Math.pow(t - mediaTempo, 2);
        double desvio = Math.sqrt(soma2 / 10);

        System.out.println("");
        System.out.println("ARQUIVO GERADO: " + outputFile);
        System.out.printf("TEMPO MEDIO: %.2f ms\n", mediaTempo);
        System.out.printf("DESVIO PADRAO: %.2f ms\n", desvio);
        System.out.println("");
    }
}