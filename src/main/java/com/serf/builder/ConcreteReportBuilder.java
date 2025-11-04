package com.serf.builder;

import com.serf.composite.*;

public class ConcreteReportBuilder implements IReportBuilder {
    private ReportComposite report;

    @Override
    public void reset() {
        report = new ReportComposite("Reporte Financiero");
    }

    @Override
    public void addHeader(String title) {
        report.add(new ReportLeaf("Título: " + title));
    }

    @Override
    public void addSection(String sectionName) {
        report.add(new ReportComposite(sectionName));
    }

    @Override
    public void addContent(String content) {
        report.add(new ReportLeaf(content));
    }

    @Override
    public ReportComposite getResult() {
        return report;
    }
}
