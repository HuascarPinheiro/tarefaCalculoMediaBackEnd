package br.com.hpinheiro.exemplos;

public class Main {
	public static void main(String[] args) {
        
        Aluno aluno = new Aluno(7.5, 8.0, 6.5, 9.0);
       
        double media = aluno.calcularMedia();
   
        System.out.println("A média do aluno é: " + media);
    }
}
