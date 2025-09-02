import java.util.Scanner;
public class RecebendoInt {
    Scanner scanner = new Scanner(System.in);
    private int valor;

    public int entradaDados() {
        System.out.println("=== ENTRADA DE DADOS ===");
        do{
            System.out.print("Digite um valor inteiro: ");

            if (scanner.hasNextInt()){ // hasNextInt() -> força o recebimento apenas de inteiro
                valor = scanner.nextInt();
                break;
            } else{
                System.out.println("Você não informou um inteiro!");
            }
        } while (true);
        return valor;
    }

    public void numPar() {
        if(valor % 2 == 0 && valor >= 0) {
            System.out.println("\número "+ valor + " informado é PAR");
        } else if(valor % 2 == 1 && valor >= 0) {
            System.out.println("\nNúmero "+ valor + " informado é impar");
        }
    }

    public void tratandoDados(){
        if (valor <= 0){
            System.out.println("\nInforme um valor inteiro positivo");
        }
        else if(valor % 1 != 0){
            System.out.println("\nInforme um valor inteiro");
        }
    }

}
