package service.Impl;

import service.TextView;

public class BoldText extends TextDecorator {
    public BoldText(TextView inner) {
        super(inner);
    }

    @Override
    public void render() {
        System.out.print("<b>");
        inner.render();
        System.out.print("</b>");
    }
}
