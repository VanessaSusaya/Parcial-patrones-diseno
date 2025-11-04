package com.serf.facade;

import com.serf.adapters.IDataAdapter;
import com.serf.factory.ReportFactory;
import com.serf.builder.IReportBuilder;
import com.serf.composite.ReportComposite;
import com.serf.model.Sale;
import java.util.List;

public class ReportService {
    private IDataAdapter adapter;

    public ReportService(IDataAdapter adapter) {
        this.adapter = adapter;
    }

    public ReportComposite generateFinancialReport(String source) {
        List<Sale> sales = adapter.readSalesData(source);
        IReportBuilder builder = ReportFactory.createReportBuilder("financial");
        builder.reset();
        builder.addHeader("Reporte Consolidado - Ventas Globales");

        double total = 0;
        for (Sale sale : sales) {
            builder.addContent(sale.getProductName() + " - " + sale.getQuantity() + " unidades - $" + sale.getTotal());
            total += sale.getTotal();
        }

        builder.addContent("Total General: $" + total);
        return builder.getResult();
    }
}
