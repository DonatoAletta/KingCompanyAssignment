package org.example.ArrayFrequency;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ArrayFrequencyAssignment {

    public int getMaxFrequente(int[] array) {
        Map<Integer, Integer> frequenze = new HashMap<>();

        for (int num : array) {
            frequenze.put(num, frequenze.getOrDefault(num, 0) + 1);
        }

        int maxFreq = -1;
        int risultato = Integer.MAX_VALUE;
        for (Map.Entry<Integer, Integer> entry : frequenze.entrySet()) {
            int numero = entry.getKey();
            int freq = entry.getValue();

            if (freq > maxFreq ||
                    (freq == maxFreq && numero < risultato)) {
                maxFreq = freq;
                risultato = numero;
            }
        }
        return risultato;
    }

    public List<Integer> getMaxFrequenti(int[] array, int k) {
        Map<Integer, Integer> frequenze = new HashMap<>();
        for (int num : array) {
            frequenze.put(num, frequenze.getOrDefault(num, 0) + 1);
        }

        List<Map.Entry<Integer, Integer>> lista =
                new ArrayList<>(frequenze.entrySet());

        lista.sort((a, b) -> {
            if (!a.getValue().equals(b.getValue())) {
                return b.getValue() - a.getValue();
            }
            return a.getKey() - b.getKey();
        });
        List<Integer> risultato = new ArrayList<>();
        for (int i = 0; i < k && i < lista.size(); i++) {
            risultato.add(lista.get(i).getKey());
        }
        return risultato;
    }
}
