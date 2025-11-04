package com.serf.composite;
import java.util.ArrayList;
import java.util.List;

public class ReportComposite extends ReportComponent implements Cloneable {
    private String name;
    private List<ReportComponent> children = new ArrayList<>();

    public ReportComposite(String name) {
        this.name = name;
    }

    @Override
    public void add(ReportComponent component) {
        children.add(component);
    }

    @Override
    public void display(int indent) {
        System.out.println(" ".repeat(indent) + "📊 Sección: " + name);
        for (ReportComponent child : children) {
            child.display(indent + 2);
        }
    }
    @Override
    public ReportComposite clone() {
        try {
            ReportComposite cloned = (ReportComposite) super.clone();
            cloned.children = new ArrayList<>(this.children);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Error al clonar ReportComposite");
        }
    }
}
