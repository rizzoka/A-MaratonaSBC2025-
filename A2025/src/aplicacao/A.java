package aplicacao;

import java.util.Scanner;

public class A {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = 0;
		int M = 0;
		do {
			N = sc.nextInt();
		}while (!(N >=1));
		do {
			M = sc.nextInt();
		}while (!(M <=1000));
		
		int[][] frutas = new int [N][M];
		
		int i = 0;
		int j = 0;
		for(i = 0; i < N; i++) {
			for (j = 0; j < M; j++) {
				frutas[i][j] = sc.nextInt();
			}
		}
		
		int alunos = 0;
		for(j = 0; j < M; j++) {
			int aux = 0;
			for(i = 0; i < N; i++) {
				if(frutas[i][j] > aux) {
					aux = frutas[i][j];
				}
			}
			alunos = alunos + aux; 
		}
		System.out.println(alunos);
		sc.close();
	}

}
