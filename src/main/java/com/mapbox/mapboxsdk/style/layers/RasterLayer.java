package com.mapbox.mapboxsdk.style.layers;

import p000X.AbstractC50865Og0;

/* loaded from: classes10.dex */
public class RasterLayer extends Layer {
    public RasterLayer(long j) {
        super(j);
    }

    private native Object nativeGetRasterBrightnessMax();

    private native TransitionOptions nativeGetRasterBrightnessMaxTransition();

    private native Object nativeGetRasterBrightnessMin();

    private native TransitionOptions nativeGetRasterBrightnessMinTransition();

    private native Object nativeGetRasterContrast();

    private native TransitionOptions nativeGetRasterContrastTransition();

    private native Object nativeGetRasterFadeDuration();

    private native Object nativeGetRasterHueRotate();

    private native TransitionOptions nativeGetRasterHueRotateTransition();

    private native Object nativeGetRasterOpacity();

    private native TransitionOptions nativeGetRasterOpacityTransition();

    private native Object nativeGetRasterResampling();

    private native Object nativeGetRasterSaturation();

    private native TransitionOptions nativeGetRasterSaturationTransition();

    private native void nativeSetRasterBrightnessMaxTransition(long j, long j2);

    private native void nativeSetRasterBrightnessMinTransition(long j, long j2);

    private native void nativeSetRasterContrastTransition(long j, long j2);

    private native void nativeSetRasterHueRotateTransition(long j, long j2);

    private native void nativeSetRasterOpacityTransition(long j, long j2);

    private native void nativeSetRasterSaturationTransition(long j, long j2);

    @Override // com.mapbox.mapboxsdk.style.layers.Layer
    public native void finalize();

    public PropertyValue getRasterBrightnessMax() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetRasterBrightnessMax(), "raster-brightness-max");
    }

    public TransitionOptions getRasterBrightnessMaxTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetRasterBrightnessMaxTransition();
    }

    public PropertyValue getRasterBrightnessMin() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetRasterBrightnessMin(), "raster-brightness-min");
    }

    public TransitionOptions getRasterBrightnessMinTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetRasterBrightnessMinTransition();
    }

    public PropertyValue getRasterContrast() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetRasterContrast(), "raster-contrast");
    }

    public TransitionOptions getRasterContrastTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetRasterContrastTransition();
    }

    public PropertyValue getRasterFadeDuration() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetRasterFadeDuration(), "raster-fade-duration");
    }

    public PropertyValue getRasterHueRotate() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetRasterHueRotate(), "raster-hue-rotate");
    }

    public TransitionOptions getRasterHueRotateTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetRasterHueRotateTransition();
    }

    public PropertyValue getRasterOpacity() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetRasterOpacity(), "raster-opacity");
    }

    public TransitionOptions getRasterOpacityTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetRasterOpacityTransition();
    }

    public PropertyValue getRasterResampling() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetRasterResampling(), "raster-resampling");
    }

    public PropertyValue getRasterSaturation() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0d(nativeGetRasterSaturation(), "raster-saturation");
    }

    public TransitionOptions getRasterSaturationTransition() {
        AbstractC50865Og0.A1D();
        return nativeGetRasterSaturationTransition();
    }

    public String getSourceId() {
        AbstractC50865Og0.A1D();
        return nativeGetSourceId();
    }

    public native void initialize(String str, String str2);

    public void setRasterBrightnessMaxTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetRasterBrightnessMaxTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setRasterBrightnessMinTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetRasterBrightnessMinTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setRasterContrastTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetRasterContrastTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setRasterHueRotateTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetRasterHueRotateTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setRasterOpacityTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetRasterOpacityTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setRasterSaturationTransition(TransitionOptions transitionOptions) {
        AbstractC50865Og0.A1D();
        nativeSetRasterSaturationTransition(transitionOptions.duration, transitionOptions.delay);
    }

    public void setSourceLayer(String str) {
        AbstractC50865Og0.A1D();
        nativeSetSourceLayer(str);
    }

    public RasterLayer withProperties(PropertyValue... propertyValueArr) {
        setProperties(propertyValueArr);
        return this;
    }

    public RasterLayer withSourceLayer(String str) {
        setSourceLayer(str);
        return this;
    }

    public RasterLayer(String str, String str2) {
        initialize(str, str2);
    }
}
