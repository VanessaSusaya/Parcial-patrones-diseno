package com.serf.factory;

import com.serf.builder.*;

public class ReportFactory {
    public static IReportBuilder createReportBuilder(String type) {
        if ("financial".equalsIgnoreCase(type)) {
            return new ConcreteReportBuilder();
        }
        // Aquí se podrían agregar más tipos de reportes en el futuro.
        throw new IllegalArgumentException("Tipo de reporte desconocido: " + type);
    }
}
