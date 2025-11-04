package com.serf.composite;

public class ReportLeaf extends ReportComponent {
    private String content;

    public ReportLeaf(String content) {
        this.content = content;
    }

    @Override
    public void display(int indent) {
        System.out.println(" ".repeat(indent) + "- " + content);
    }
}
