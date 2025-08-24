package sortRic;

public class Sorts {

	public Sorts() {
		super();
	}
	
	public int[] merge(int[]vetor, int inicio, int fim) {
		if(inicio < fim) {
			int meio = (inicio+fim)/2;
			merge(vetor, inicio, meio); //esquerda
			merge(vetor, meio+1, fim); //direita
			intercala(vetor, inicio, meio,fim);
		}
		return vetor;
	}
	private void intercala(int[] vetor, int inicio, int meio, int fim) {
		int novoVetor[] = new int[vetor.length];
		for(int i = inicio; i<= fim; i++) {
			novoVetor[i] = vetor[i];
		}
		int esq = inicio;
		int dir = meio+1;
		for(int cont = inicio; cont<=fim; cont++) {
			if(esq > meio) {
				vetor[cont] = novoVetor[dir];
				dir++;
			}else if(dir > fim) {
				vetor[cont] = novoVetor[esq];
				esq++;
			}else if(novoVetor[esq] < novoVetor[dir]) {
				vetor[cont] = novoVetor[esq];
				esq++;
			}else {
				vetor[cont] = novoVetor[dir];
				dir++;
			}
		}
	}
	
	public int[] bubble(int[]vetor) {
		int tamanho = vetor.length -1;
		for(int i=0;i<=tamanho-1;i++) {
			for(int j=i+1;j<=tamanho;j++) {
				if(vetor[i] > vetor[j]) {
					int aux = vetor[i];
					vetor[i] = vetor[j];
					vetor[j] = aux;
				}
			}
		}
		return vetor;
	}
}
