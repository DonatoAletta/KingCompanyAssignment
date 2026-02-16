package org.example.NumberResistance;

public class NumberResistanceAssignment {
    //Per trovare un numero con resistenza 7 ho creato un metodo che mi permetta di iterare sul numberResistance fino a quando
    //non trovo il numero che ha resistenza pari all'argomento passato.
    public int trovaIlNumeroConFrequenza(int number) {
        for (int i = 0; i < Integer.MAX_VALUE; i++) {
            if(getResistenza(i) >= number){
                return i;
            }
        }
        return -1;
    }

    public  int getResistenza(int number) {
        int counter = 0;

        while (number >= 10) {
            int prodotto = 1;

            while (number > 0) {
                prodotto *= number % 10;
                number /= 10;
            }

            number = prodotto;
            counter++;
        }
        return counter;
    }
}

