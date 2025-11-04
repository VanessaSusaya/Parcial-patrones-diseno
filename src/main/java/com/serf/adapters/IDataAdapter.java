package com.serf.adapters;

import java.util.List;
import com.serf.model.Sale;

public interface IDataAdapter {
    List<Sale> readSalesData(String source);
}

