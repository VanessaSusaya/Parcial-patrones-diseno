package com.serf.composite;

public abstract class ReportComponent {
    public void add(ReportComponent component) {}
    public void remove(ReportComponent component) {}
    public abstract void display(int indent);
}
