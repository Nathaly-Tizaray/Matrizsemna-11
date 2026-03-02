/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matrizsemna.pkg11;

import java.util.Scanner;

/**
 *
 * @author LENOVO
 */
public class Matrizsemna11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner SC  = new Scanner(System.in);
        int filas = 5;
        int columnas=5;
        int[][]matriz= new int [filas][columnas];
        // Dtaos
        System.out.println("ingrese valores de la matriz");
        for(int i=0;i< filas;i ++){
            for(int j=0;j< columnas;j ++){
                System.out.println("Elementos ["+ i +"]["+ j+"];");
                
                matriz [i][j]=SC.nextInt();
            }
        }
        //Moatrar tabla
        System.out.println("\nmatriz en froma de tabla");
        for(int i=0;i< filas;i++){
            for(int j=0;j< columnas;j++){
                System.out.print( matriz[i][j]+"\t");
            }
            System.out.println();
        }
    }
    
}
