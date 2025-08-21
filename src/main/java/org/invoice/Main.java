package org.invoice;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static int[] vet = {10,8,5,3,4,12};
    static int vetLenght = 0;
    public static void main(String[] args) {


        bubleSort(vet);

        for (int i = 0; i < vetLenght ; i++) {
            System.out.println(vet[i] + " ");
        }
    }


   static void bubleSort(int[] value){
       vetLenght = value.length;

       for (int i = 0; i < vetLenght; i++) {
           for (int j = 0; j < (vetLenght - i - 1 ); j++) {
               if(value[j] > value[j+1]) {
                int temp = value[j];
                value[j] = value[j+1];
                value[j+1] = temp;
               }
           }
       }
    }
}