/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.edu.ifpr.bsi.meuprimeirografo;

/**
 *
 * @author Gabis
 */
public class MeuPrimeiroGrafo {

    public static void main(String[] args) {
        Grafo grafo = new Grafo(true, true);
        
        grafo.addVertices("A");
        grafo.addVertices("B");
        grafo.addVertices("C");
        grafo.addVertices("D");
        
        grafo.addArestas("A", "B", 5);
        grafo.addArestas("B", "C", 2);
        grafo.addArestas("A", "D", 7);
        
        grafo.mostrarGrafo();
        
        Grafo grafo2 = new Grafo(false, false);
        
        grafo.mostrarMatizAdjacente();
        grafo.mostrarListaAdjacente();
        
        grafo2.addVertices("Carlos");
        grafo2.addVertices("Beto");
        grafo2.addVertices("Daniel");
        grafo2.addVertices("Ana");
        grafo2.addVertices("Eduardo");
        grafo2.addVertices("Felipe");
        
        grafo2.addArestas("Carlos", "Daniel", 0);
        grafo2.addArestas("Carlos", "Eduardo", 0);
        grafo2.addArestas("Beto", "Ana", 0);
        grafo2.addArestas("Beto", "Eduardo", 0);
        grafo2.addArestas("Daniel", "Felipe", 0);
        grafo2.addArestas("Ana", "Felipe", 0);
        grafo2.addArestas("Eduardo", "Felipe", 0);
        
        System.out.println();
        grafo2.mostrarGrafo();
        
        grafo2.mostrarMatizAdjacente();
        grafo2.mostrarListaAdjacente();
    }
}
