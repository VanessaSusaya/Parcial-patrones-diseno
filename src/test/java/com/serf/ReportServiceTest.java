package com.serf;

import com.serf.facade.ReportService;
import com.serf.adapters.CsvAdapter;
import com.serf.composite.ReportComposite;
import org.junit.jupiter.api.Test;

class ReportServiceTest {
    @Test
    void testReportGeneration() {
        ReportService service = new ReportService(new CsvAdapter());
        ReportComposite report = service.generateFinancialReport("ventas.csv");
        report.display(2);
    }
}
