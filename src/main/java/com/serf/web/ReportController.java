package com.serf.web;

import org.springframework.web.bind.annotation.*;
import com.serf.facade.ReportService;
import com.serf.adapters.CsvAdapter;
import com.serf.composite.ReportComposite;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @GetMapping("/generate")
    public String generateReport() {
        ReportService service = new ReportService(new CsvAdapter());
        ReportComposite report = service.generateFinancialReport("ventas.csv");

        System.out.println("🧾 Reporte generado:");
        report.display(2);
        return "Reporte financiero generado en consola correctamente ✅";
    }
}
