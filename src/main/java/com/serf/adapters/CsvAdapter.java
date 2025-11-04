package com.serf.adapters;

import java.util.*;
import com.serf.model.Sale;

public class CsvAdapter implements IDataAdapter {

    @Override
    public List<Sale> readSalesData(String source) {
        // Simulación: normalmente leería un archivo CSV.
        System.out.println("📄 Leyendo datos de ventas desde: " + source);
        List<Sale> sales = new ArrayList<>();
        sales.add(new Sale("Laptop", 5, 4000));
        sales.add(new Sale("Smartphone", 10, 2500));
        return sales;
    }
}
