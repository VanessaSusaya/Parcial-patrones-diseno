package com.serf.prototype;

import com.serf.composite.ReportComposite;

public class ReportPrototype implements Cloneable {
    private ReportComposite template;

    public ReportPrototype(ReportComposite template) {
        this.template = template;
    }

    public ReportComposite cloneReport() {
        try {
            return (ReportComposite) template.clone();
        } catch (Exception e) {
            throw new RuntimeException("Error al clonar el reporte");
        }
    }
}
