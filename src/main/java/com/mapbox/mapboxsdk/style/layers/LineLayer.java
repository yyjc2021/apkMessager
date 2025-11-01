package com.mapbox.mapboxsdk.style.layers;

import com.google.gson.JsonElement;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class LineLayer extends Layer {
    public LineLayer(long j) {
        super(j);
    }

    private native Object nativeGetLineBlur();

    private native TransitionOptions nativeGetLineBlurTransition();

    private native Object nativeGetLineCap();

    private native Object nativeGetLineColor();

    private native TransitionOptions nativeGetLineColorTransition();

    private native Object nativeGetLineDasharray();

    private native TransitionOptions nativeGetLineDasharrayTransition();

    private native Object nativeGetLineGapWidth();

    private native TransitionOptions nativeGetLineGapWidthTransition();

    private native Object nativeGetLineGradient();

    private native Object nativeGetLineJoin();

    private native Object nativeGetLineMiterLimit();

    private native Object nativeGetLineOffset();

    private native TransitionOptions nativeGetLineOffsetTransition();

    private native Object nativeGetLineOpacity();

    private native TransitionOptions nativeGetLineOpacityTransition();

    private native Object nativeGetLinePattern();

    private native TransitionOptions nativeGetLinePatternTransition();

    private native Object nativeGetLineRoundLimit();

    private native Object nativeGetLineTranslate();

    private native Object nativeGetLineTranslateAnchor();

    private native TransitionOptions nativeGetLineTranslateTransition();

    private native Object nativeGetLineWidth();

    private native TransitionOptions nativeGetLineWidthTransition();

    private native void nativeSetLineBlurTransition(long j, long j2);

    private native void nativeSetLineColorTransition(long j, long j2);

    private native void nativeSetLineDasharrayTransition(long j, long j2);

    private native void nativeSetLineGapWidthTransition(long j, long j2);

    private native void nativeSetLineOffsetTransition(long j, long j2);

    private native void nativeSetLineOpacityTransition(long j, long j2);

    private native void nativeSetLinePatternTransition(long j, long j2);

    private native void nativeSetLineTranslateTransition(long j, long j2);

    private native void nativeSetLineWidthTransition(long j, long j2);

    @Override // com.mapbox.mapboxsdk.style.layers.Layer
    public native void finalize();

    public Expression getFilter() {
        AbstractC50865Og0.A1D();
        JsonElement jsonElementNativeGetFilter = nativeGetFilter();
        if (jsonElementNativeGetFilter != null) {
            return Expression.Converter.convert(jsonElementNativeGetFilter);
        }
        return null;
    }

    public PropertyValue getLineBlur() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineBlur(), "line-blur");
    }

    public TransitionOptions getLineBlurTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetLineBlurTransition();
    }

    public PropertyValue getLineCap() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineCap(), "line-cap");
    }

    public PropertyValue getLineColor() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineColor(), "line-color");
    }

    public int getLineColorAsInt() {
        AbstractC50865Og0.A1D();
        PropertyValue lineColor = getLineColor();
        if (lineColor.isValue()) {
            return AbstractC50866Og1.A08(lineColor);
        }
        throw AnonymousClass001.A0T("line-color was set as a Function");
    }

    public TransitionOptions getLineColorTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetLineColorTransition();
    }

    public PropertyValue getLineDasharray() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineDasharray(), "line-dasharray");
    }

    public TransitionOptions getLineDasharrayTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetLineDasharrayTransition();
    }

    public PropertyValue getLineGapWidth() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineGapWidth(), "line-gap-width");
    }

    public TransitionOptions getLineGapWidthTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetLineGapWidthTransition();
    }

    public PropertyValue getLineGradient() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineGradient(), "line-gradient");
    }

    public int getLineGradientAsInt() {
        AbstractC50865Og0.A1D();
        PropertyValue lineGradient = getLineGradient();
        if (lineGradient.isValue()) {
            return AbstractC50866Og1.A08(lineGradient);
        }
        throw AnonymousClass001.A0T("line-gradient was set as a Function");
    }

    public PropertyValue getLineJoin() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineJoin(), "line-join");
    }

    public PropertyValue getLineMiterLimit() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineMiterLimit(), "line-miter-limit");
    }

    public PropertyValue getLineOffset() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineOffset(), "line-offset");
    }

    public TransitionOptions getLineOffsetTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetLineOffsetTransition();
    }

    public PropertyValue getLineOpacity() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineOpacity(), "line-opacity");
    }

    public TransitionOptions getLineOpacityTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetLineOpacityTransition();
    }

    public PropertyValue getLinePattern() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLinePattern(), "line-pattern");
    }

    public TransitionOptions getLinePatternTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetLinePatternTransition();
    }

    public PropertyValue getLineRoundLimit() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineRoundLimit(), "line-round-limit");
    }

    public PropertyValue getLineTranslate() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineTranslate(), "line-translate");
    }

    public PropertyValue getLineTranslateAnchor() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineTranslateAnchor(), "line-translate-anchor");
    }

    public TransitionOptions getLineTranslateTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetLineTranslateTransition();
    }

    public PropertyValue getLineWidth() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetLineWidth(), "line-width");
    }

    public TransitionOptions getLineWidthTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetLineWidthTransition();
    }

    public String getSourceId() {
        AbstractC50865Og0.A1D();
        return nativeGetSourceId();
    }

    public String getSourceLayer() {
        AbstractC50865Og0.A1D();
        return nativeGetSourceLayer();
    }

    public native void initialize(String str, String str2);

    public void setFilter(Expression expression) {
        AbstractC50865Og0.A1D();
        nativeSetFilter(expression.toArray());
    }

    public void setLineBlurTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetLineBlurTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setLineColorTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetLineColorTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setLineDasharrayTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetLineDasharrayTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setLineGapWidthTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetLineGapWidthTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setLineOffsetTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetLineOffsetTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setLineOpacityTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetLineOpacityTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setLinePatternTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetLinePatternTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setLineTranslateTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetLineTranslateTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setLineWidthTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetLineWidthTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setSourceLayer(String str) {
        AbstractC50865Og0.A1D();
        nativeSetSourceLayer(str);
    }

    public LineLayer withFilter(Expression expression) {
        setFilter(expression);
        return this;
    }

    public LineLayer withProperties(PropertyValue... propertyValueArr) {
        setProperties(propertyValueArr);
        return this;
    }

    public LineLayer withSourceLayer(String str) {
        setSourceLayer(str);
        return this;
    }

    public LineLayer(String str, String str2) {
        initialize(str, str2);
    }
}
