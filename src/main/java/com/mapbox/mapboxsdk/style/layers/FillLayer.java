package com.mapbox.mapboxsdk.style.layers;

import com.google.gson.JsonElement;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class FillLayer extends Layer {
    public FillLayer(long j) {
        super(j);
    }

    private native Object nativeGetFillAntialias();

    private native Object nativeGetFillColor();

    private native TransitionOptions nativeGetFillColorTransition();

    private native Object nativeGetFillOpacity();

    private native TransitionOptions nativeGetFillOpacityTransition();

    private native Object nativeGetFillOutlineColor();

    private native TransitionOptions nativeGetFillOutlineColorTransition();

    private native Object nativeGetFillPattern();

    private native TransitionOptions nativeGetFillPatternTransition();

    private native Object nativeGetFillTranslate();

    private native Object nativeGetFillTranslateAnchor();

    private native TransitionOptions nativeGetFillTranslateTransition();

    private native void nativeSetFillColorTransition(long j, long j2);

    private native void nativeSetFillOpacityTransition(long j, long j2);

    private native void nativeSetFillOutlineColorTransition(long j, long j2);

    private native void nativeSetFillPatternTransition(long j, long j2);

    private native void nativeSetFillTranslateTransition(long j, long j2);

    @Override // com.mapbox.mapboxsdk.style.layers.Layer
    public native void finalize();

    public PropertyValue getFillAntialias() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetFillAntialias(), "fill-antialias");
    }

    public PropertyValue getFillColor() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetFillColor(), "fill-color");
    }

    public int getFillColorAsInt() {
        AbstractC50865Og0.A1D();
        PropertyValue fillColor = getFillColor();
        if (fillColor.isValue()) {
            return AbstractC50866Og1.A08(fillColor);
        }
        throw AnonymousClass001.A0T("fill-color was set as a Function");
    }

    public TransitionOptions getFillColorTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetFillColorTransition();
    }

    public PropertyValue getFillOpacity() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetFillOpacity(), "fill-opacity");
    }

    public TransitionOptions getFillOpacityTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetFillOpacityTransition();
    }

    public PropertyValue getFillOutlineColor() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetFillOutlineColor(), "fill-outline-color");
    }

    public int getFillOutlineColorAsInt() {
        AbstractC50865Og0.A1D();
        PropertyValue fillOutlineColor = getFillOutlineColor();
        if (fillOutlineColor.isValue()) {
            return AbstractC50866Og1.A08(fillOutlineColor);
        }
        throw AnonymousClass001.A0T("fill-outline-color was set as a Function");
    }

    public TransitionOptions getFillOutlineColorTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetFillOutlineColorTransition();
    }

    public PropertyValue getFillPattern() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetFillPattern(), "fill-pattern");
    }

    public TransitionOptions getFillPatternTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetFillPatternTransition();
    }

    public PropertyValue getFillTranslate() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetFillTranslate(), "fill-translate");
    }

    public PropertyValue getFillTranslateAnchor() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetFillTranslateAnchor(), "fill-translate-anchor");
    }

    public TransitionOptions getFillTranslateTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetFillTranslateTransition();
    }

    public Expression getFilter() {
        AbstractC50865Og0.A1D();
        JsonElement jsonElementNativeGetFilter = nativeGetFilter();
        if (jsonElementNativeGetFilter != null) {
            return Expression.Converter.convert(jsonElementNativeGetFilter);
        }
        return null;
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

    public void setFillColorTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetFillColorTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setFillOpacityTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetFillOpacityTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setFillOutlineColorTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetFillOutlineColorTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setFillPatternTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetFillPatternTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setFillTranslateTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetFillTranslateTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setFilter(Expression expression) {
        AbstractC50865Og0.A1D();
        nativeSetFilter(expression.toArray());
    }

    public void setSourceLayer(String str) {
        AbstractC50865Og0.A1D();
        nativeSetSourceLayer(str);
    }

    public FillLayer withFilter(Expression expression) {
        setFilter(expression);
        return this;
    }

    public FillLayer withProperties(PropertyValue... propertyValueArr) {
        setProperties(propertyValueArr);
        return this;
    }

    public FillLayer withSourceLayer(String str) {
        setSourceLayer(str);
        return this;
    }

    public FillLayer(String str, String str2) {
        initialize(str, str2);
    }
}
