package com.educandoweb;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Queue<Integer> n1 = new LinkedList<>();
        Queue<Integer> n2 = new LinkedList<>();
        Queue<Integer> n3 = new LinkedList<>();


        n1.add(1);
        n1.add(2);
        n1.add(3);
        n1.add(4);

        n2.add(10);
        n2.add(20);
        n2.add(30);
        n2.add(40);


        System.out.println("n1: " + n1);
        System.out.println("n2: " + n2);

        Queue<Integer> iguais = elementosIguais(n1, n2);
        System.out.println("n1 após elementosIguais: " + n1); // deve ser [1,2,3,4]
        System.out.println("n2 após elementosIguais: " + n2); // deve ser [10,20,30,40]
        System.out.println("iguais: " + iguais);              // deve ser []

        System.out.println("repetidos: " + elementosRepetidos(n1));
        System.out.println("Iguais: " + filasIguais(n1, n2));
        System.out.println("Inverter fila com pilha: " + inverteFilaComPilha(n1));
        System.out.println("Intercalar: " + intercalar(n1, n2));
        System.out.println("Remover ultimo: " + eliminarUltimo(n1));
        System.out.println("Clonar: " + clonarFila(n3, n2));
        System.out.println("n3: " + n3);
        System.out.println("Inverter fila sem pilha: " + inverterFilaSemFila(n2));
        System.out.println("Verificar duplicados: " + verificarDuplicados(n3));
        System.out.println("Eliminar impares: " + eliminarImpares(n1));
        System.out.println("Buscar elemento especifico: " + elementoEspecifico(20, n3));
        System.out.println("n2: " + n2);
        System.out.println("Primeiro pelo ultimo: " + primeiroPeloUltimo(n2));
    }

    public static Queue<Integer> elementosIguais(Queue<Integer> n1, Queue<Integer> n2) {
        Queue<Integer> n3 = new LinkedList<>();
        Queue<Integer> a1 = new LinkedList<>();
        Queue<Integer> a2 = new LinkedList<>();

        int tamanho = n1.size();

        for (int i = 0; i < tamanho; i++) {
            int elem1 = n1.poll();
            int elem2 = n2.poll();

            if (elem1 == elem2) {
                n3.add(elem1);
            }

            a1.add(elem1);
            a2.add(elem2);
        }

        while (!a1.isEmpty()) {
            n1.add(a1.poll());
            n2.add(a2.poll());
        }

        return n3;
    }

    public static boolean elementosRepetidos(Queue<Integer> fila1) {
        Queue<Integer> aux1 = new LinkedList<>();
        boolean repetido = false;
        int tamanho = fila1.size();

        for (int i = 0; i < tamanho; i++) {
            int ele = fila1.poll();

            int tamanhoAux = aux1.size();
            boolean achou = false;
            for (int j = 0; j < tamanhoAux; j++) {
                int auxElem = aux1.poll();
                if (auxElem == ele) {
                    achou = true;
                }

                aux1.add(auxElem);
            }

            if (achou) {
                repetido = true;
            }

            aux1.add(ele);

        }

        while (!aux1.isEmpty()) {
            fila1.add(aux1.poll());
        }
        return repetido;
    }

    public static boolean filasIguais(Queue<Integer> fila1, Queue<Integer> fila2) {
        Queue<Integer> aux1 = new LinkedList<>();
        Queue<Integer> aux2 = new LinkedList<>();
        boolean igual = true;
        int tamanho = fila1.size();

        for (int i = 0; i < tamanho; i++) {
            int num1 = fila1.poll();
            int num2 = fila2.poll();

            if (num1 != num2) {
                igual = false;
            }

            aux1.add(num1);
            aux2.add(num2);
        }

        while (!aux1.isEmpty() && !aux2.isEmpty()) {
            fila1.add(aux1.poll());
            fila2.add(aux2.poll());
        }

        return igual;
    }

    public static Queue<Integer> inverteFilaComPilha(Queue<Integer> fila) {
        Queue<Integer> aux = new LinkedList<>();

        Stack<Integer> pilha = new Stack<>();
        Stack<Integer> pilha2 = new Stack<>();


        while (!fila.isEmpty()) {
            pilha.push(fila.poll());
        }

        while (!pilha.isEmpty()) {
            int num = pilha.pop();
            aux.add(num);
            pilha2.add(num);
        }

        while (!pilha2.isEmpty()) {
            fila.add(pilha2.pop());
        }

        return aux;
    }

    public static Queue<Integer> intercalar(Queue<Integer> fila1, Queue<Integer> fila2) {
        Queue<Integer> fila3 = new LinkedList<>();
        Queue<Integer> aux1 = new LinkedList<>();
        Queue<Integer> aux2 = new LinkedList<>();

        int tamanho = fila1.size();

        for (int i = 0; i < tamanho; i++) {
            int num1 = fila1.poll();
            int num2 = fila2.poll();

            fila3.add(num1);
            fila3.add(num2);

            aux1.add(num1);
            aux2.add(num2);
        }

        while (!aux1.isEmpty() && !aux2.isEmpty()) {
            fila1.add(aux1.poll());
            fila2.add(aux2.poll());
        }

        return fila3;
    }

    public static Queue<Integer> eliminarUltimo(Queue<Integer> fila) {
        Queue<Integer> aux = new LinkedList<>();
        int tamanho = fila.size();

        for (int i = 0; i < tamanho - 1; i++) {
            fila.add(fila.poll());
        }

        fila.poll();

        return fila;
    }

    public static Queue<Integer> clonarFila(Queue<Integer> filaClone, Queue<Integer> origem) {
        Queue<Integer> aux = new LinkedList<>();

        while (!origem.isEmpty()) {
            int num = origem.poll();
            aux.add(num);
            filaClone.add(num);
        }

        while (!aux.isEmpty()) {
            origem.add(aux.poll());
        }

        return filaClone;
    }

    public static Queue<Integer> inverterFilaSemFila(Queue<Integer> fila) {
        Queue<Integer> aux = new LinkedList<>();
        Queue<Integer> aux2 = new LinkedList<>();
        Queue<Integer> invertida = new LinkedList<>();

        int tamanho = fila.size();

        while (!fila.isEmpty()) {
            int num = fila.poll();
            aux.add(num);
        }

        while (!aux.isEmpty()) {
            int num = aux.poll();
            fila.add(num);
            aux2.add(num);
        }

        for (int i = 0; i < tamanho; i++) {
            int aux2Tamanho = aux2.size();
            for (int j = 0; j < aux2Tamanho - 1; j++) {
                aux2.add(aux2.poll());
            }
            invertida.add(aux2.poll());
        }
        return invertida;
    }

    public static boolean verificarDuplicados(Queue<Integer> fila) {
        Queue<Integer> aux = new LinkedList<>();
        boolean duplicados = true;
        int tamanho = fila.size();

        for (int i = 0; i < tamanho; i++) {
            int elem = fila.poll();
            aux.add(elem);
            fila.add(elem);
        }

        for (int i = 0; i < tamanho; i++) {
            int elem = aux.poll();
            int contador = 1;

            int tamanhoAux = aux.size();
            for (int j = 0; j < tamanhoAux; j++) {
                int auxElem = aux.poll();
                if (auxElem == elem) {
                    contador++;
                }
                aux.add(auxElem);
            }
            if (contador < 2) {
                duplicados = false;
            }

            aux.add(elem);
        }

        while (!aux.isEmpty()) {
            fila.add(aux.poll());
        }
        return duplicados;

    }

    public static Queue<Integer> eliminarImpares(Queue<Integer> fila) {
        int tamanho = fila.size();

        for (int i = 0; i < tamanho; i++) {
            int elem = fila.poll();
            if (elem % 2 == 0) {
                fila.add(elem);
            }
        }

        return fila;
    }

    public static boolean elementoEspecifico(int elemento, Queue<Integer> fila) {
        int tamanho = fila.size();
        boolean contem = false;
        Queue<Integer> aux = new LinkedList<>();
        for (int i = 0; i < tamanho; i++) {
            int elem = fila.poll();
            aux.add(elem);
            if (elem == elemento) {
                contem = true;
            }
        }

        while (!aux.isEmpty()) {
            fila.add(aux.poll());
        }

        return contem;
    }

    public static Queue<Integer> primeiroPeloUltimo(Queue<Integer> fila) {
        Queue<Integer> aux = new LinkedList<>();
        Queue<Integer> aux2 = new LinkedList<>();

        int tamanho = fila.size();

        for (int i = 0; i < tamanho - 1; i++) {
            aux2.add(fila.poll());
        }

        aux.add(fila.poll());

        int primeiro = aux2.poll();

        fila.add(aux.poll());

        while (!aux2.isEmpty()) {
            fila.add(aux2.poll());
        }

        fila.add(primeiro);

        return fila;

    }
}

