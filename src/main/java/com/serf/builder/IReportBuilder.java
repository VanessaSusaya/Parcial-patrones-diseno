package com.serf.builder;

import com.serf.composite.ReportComposite;

public interface IReportBuilder {
    void reset();
    void addHeader(String title);
    void addSection(String sectionName);
    void addContent(String content);
    ReportComposite getResult();
}
