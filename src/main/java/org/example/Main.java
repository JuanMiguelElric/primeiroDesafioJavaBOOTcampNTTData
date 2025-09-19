package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Main app = new Main();
        var scanner = new Scanner(System.in);
        System.out.printf("Olá digite aqui o valor do seu salario \n");
        var salario = scanner.nextInt();
        System.out.printf("Você confirma que o salário que você recebe é de %s \n 1 = Sim \n 2 = Não",salario);
        var option = scanner.nextInt();

        switch (option){
            case 1:
                if(salario == 1100){
                    app.Calculo_de_Salario(salario, 5);

                } else if (salario >=1001 && salario <=2500 ) {
                    app.Calculo_de_Salario(salario, 10);
                } else if (salario > 2500){
                    app.Calculo_de_Salario(salario ,15);
                }
            case 2:
                return;
        }
    }
    public void Calculo_de_Salario(int Salario, int porcentagem){
        var salario = (Salario * porcentagem) / 100;
        var salarioFinal = Salario - salario;
        System.out.printf("O desconto do seu salário é de R$%s", salarioFinal);
    }
}