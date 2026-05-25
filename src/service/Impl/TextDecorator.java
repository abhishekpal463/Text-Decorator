package service.Impl;

import service.TextView;

public abstract class TextDecorator implements TextView {
    protected final TextView inner;
    public TextDecorator(TextView inner) {
        this.inner = inner;
    }
}
