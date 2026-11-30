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

    public double getValue() {
        double total = 0;

        for (Valuable valuable : valuables) {
            total += valuable.getValue();
        }

        return total;
    }

    public Valuable getMostValuable() {
        if (valuables.isEmpty()) {
            return null;
        }

        Valuable mostValuable = valuables.get(0);

        for (Valuable valuable : valuables) {
            if (valuable.getValue() > mostValuable.getValue()) {
                mostValuable = valuable;
            }
        }

        return mostValuable;
    }

    public Valuable getLeastValuable() {
        if (valuables.isEmpty()) {
            return null;
        }

        Valuable leastValuable = valuables.get(0);

        for (Valuable valuable : valuables) {
            if (valuable.getValue() < leastValuable.getValue()) {
                leastValuable = valuable;
            }
        }

        return leastValuable;
    }
}