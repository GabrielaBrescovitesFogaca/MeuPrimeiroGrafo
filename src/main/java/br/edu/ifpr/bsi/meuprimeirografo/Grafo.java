/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.bsi.meuprimeirografo;

import java.util.ArrayList;

/**
 *
 * @author Gabis
 */
public class Grafo {
    private ArrayList<Vertice> vertices;
    private ArrayList<Aresta> arestas;
    
    private boolean ponderado ;
    private boolean direcionado;

    public Grafo(boolean ponderado, boolean direcionado) {
        this.ponderado = ponderado;
        this.direcionado = direcionado;
        this.vertices = new ArrayList<>();
        this.arestas = new ArrayList<>();
    }
    
    public void addVertices(String valor){
        if(validarVertice(valor)){
            vertices.add(new Vertice(valor));
        }
    }
    
    public void mostrarVertices(){
        for(Vertice v: vertices){
            System.out.println(" * " + v);
        }
    }
    
    private boolean validarVertice(String valor){
        for(Vertice v: vertices){
            if(v.getValor().equals(valor)){
                System.out.println("O vertice ("+valor+") já existe no grafo");
                return false;
            }
        }
        return true;
    }
    
    public void addArestas(String verticeInicial, String verticeFinal, int peso){
        Vertice origem = buscarVertice(verticeInicial);
        Vertice destino = buscarVertice(verticeFinal) ;
        
        if(origem == null || destino == null){
            System.out.println("Vertices não encontrados: "+ origem+ " - "+ destino);
            return;
        }
        
        for(Aresta a: arestas){
            if(a.getDestino().equals(destino) && a.getOrigem().equals(origem)){
                System.out.println("Já exite a aresta: " + a);
                return;
            }
        }
        
        if(!ponderado){
            peso = 0;
        }
        if(direcionado){
            arestas.add(new Aresta(origem, destino, peso));
        }else{
            arestas.add(new Aresta(origem, destino, peso));
            arestas.add(new Aresta(destino, origem, peso));
        }

    }

    private Vertice buscarVertice(String valor) {
        for(Vertice v : vertices){
            if(v.getValor().equals(valor)){
                return v;
            }
        }
        return null;
    }
    
    private void removeVertice(String valor){
        Vertice v = buscarVertice(valor);
        if(v == null){
            System.out.println("Vértice não encontrado");
            return;
        }
        
        for(Aresta a: arestas){
            if(a.getOrigem() == v || a.getDestino()== v){
                System.out.println("Não é possível remover este vértice pois ele está ligado a uma aresta. Origem: " + a.getOrigem() + "Destino: " + a.getDestino()); 
                return;
            }
        }
        
        vertices.remove(v);
        System.out.println("vertice removido: " + v);
    }
    
    public void mostrarAresta(){
        for(Aresta a: arestas){
            System.out.println(a);
        }
    }
    
    public void mostrarGrafo(){
        System.out.println("Grafos: " + (ponderado ? "Ponderado " : "Não ponderado") + " - " + (direcionado ? "Direcionado " : "Não direcionado"));
        System.out.println("Quantidade de vértices do grafo: "+ vertices.size());
        mostrarVertices();
        System.out.println("Quantidade de arestas do grafo: "+ arestas.size());
        mostrarAresta();
    }

    public void removeAresta(String origem, String destino){
        for(int i = 0; i<arestas.size(); i++){
            Aresta a = arestas.get(i);
            boolean ida = a.getOrigem().getValor().equals(origem) && a.getDestino().getValor().equals(destino);
            
            boolean volta = a.getOrigem().getValor().equals(destino) && a.getDestino().getValor().equals(origem);
            
            if(ida|| volta){
                arestas.remove(i);
                i--;
            }
        }
    }
    
    public void mostrarMatizAdjacente(){
        int n = vertices.size();
        int [][] matriz = new int [n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; i < n ; i++){
                matriz[i][j] = 0;
            }
        }
        for(Aresta a: arestas){
            int i = vertices.indexOf(a.getOrigem());
            int j = vertices.indexOf(a.getDestino());
            int valor = ponderado ? a.getPeso() : 1;
            
            matriz [i][j] = valor;
        }
        System.out.println("\nMatriz de Adjacência: ");
        System.out.print("   ");
        for(Vertice v: vertices){
            System.out.print(v + " ");
        }
        System.out.println();
        
        for(int i = 0; i < n; i++){
            System.out.print(vertices.get(i) + " ");
            for(int j = 0; j < n; j++){
                System.out.print(" " + matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    
    public void mostrarListaAdjacente(){
        System.out.println("\nLista de Ajacência: ");
        for(Vertice v : vertices){
            ArrayList<String> adj = new ArrayList<>();
            for(Aresta a: arestas){
                if(a.getOrigem() == v){
                    String destino = a.getDestino().getValor();
                    if(ponderado){
                        destino += "(" + a.getPeso() + ")";
                    }
                    adj.add(destino);
                }
            }
            System.out.println(v + " -> " + adj);
        }
    }
    
    
    
    
}
