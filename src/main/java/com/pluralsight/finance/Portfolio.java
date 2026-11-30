package com.pluralsight.finance;

import java.util.ArrayList;
import java.util.List;

public class Portfolio {

    private List<Valuable> valuables;

    public Portfolio() {
        valuables = new ArrayList<>();
    }

    public void add(Valuable valuable) {
        valuables.add(valuable);
    }

    public double getTotalValue() {
        double total = 0;

        for (Valuable valuable : valuables) {
            total += valuable.getValue();
        }

        return total;
    }
}
