package com.facebook.animated.gif;

import android.graphics.Bitmap;
import p000X.C0DX;
import p000X.InterfaceC164717me;

/* loaded from: classes4.dex */
public class GifFrame implements InterfaceC164717me {
    public long mNativeContext;

    public GifFrame(long j) {
        this.mNativeContext = j;
    }

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDisposalMode();

    private native int nativeGetDurationMs();

    private native int nativeGetHeight();

    private native int nativeGetTransparentPixelColor();

    private native int nativeGetWidth();

    private native int nativeGetXOffset();

    private native int nativeGetYOffset();

    private native boolean nativeHasTransparency();

    private native void nativeRenderFrame(int i, int i2, Bitmap bitmap);

    @Override // p000X.InterfaceC164717me
    public void dispose() {
        nativeDispose();
    }

    public void finalize() {
        int iA03 = C0DX.A03(-1588782772);
        nativeFinalize();
        C0DX.A09(1416592124, iA03);
    }

    public int getDisposalMode() {
        return nativeGetDisposalMode();
    }

    @Override // p000X.InterfaceC164717me
    public int getHeight() {
        return nativeGetHeight();
    }

    @Override // p000X.InterfaceC164717me
    public int getWidth() {
        return nativeGetWidth();
    }

    @Override // p000X.InterfaceC164717me
    public int getXOffset() {
        return nativeGetXOffset();
    }

    @Override // p000X.InterfaceC164717me
    public int getYOffset() {
        return nativeGetYOffset();
    }

    @Override // p000X.InterfaceC164717me
    public void renderFrame(int i, int i2, Bitmap bitmap) {
        nativeRenderFrame(i, i2, bitmap);
    }
}
