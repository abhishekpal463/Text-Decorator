package service.Impl;

import service.TextView;

public class Italic extends TextDecorator {
    public Italic(TextView inner) {
        super(inner);
    }

    @Override
    public void render() {
        System.out.print("<i>");
        inner.render();
        System.out.print("</i>");
    }
}
