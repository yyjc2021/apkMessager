package com.facebook.animated.webp;

import android.graphics.Bitmap;
import p000X.C0DX;
import p000X.InterfaceC164717me;

/* loaded from: classes4.dex */
public class WebPFrame implements InterfaceC164717me {
    public long mNativeContext;

    public WebPFrame(long j) {
        this.mNativeContext = j;
    }

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDurationMs();

    private native int nativeGetHeight();

    private native int nativeGetWidth();

    private native int nativeGetXOffset();

    private native int nativeGetYOffset();

    private native boolean nativeIsBlendWithPreviousFrame();

    private native void nativeRenderFrame(int i, int i2, Bitmap bitmap);

    private native boolean nativeShouldDisposeToBackgroundColor();

    @Override // p000X.InterfaceC164717me
    public void dispose() {
        nativeDispose();
    }

    public void finalize() {
        int iA03 = C0DX.A03(-1672337682);
        nativeFinalize();
        C0DX.A09(-249947288, iA03);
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

    public boolean isBlendWithPreviousFrame() {
        return nativeIsBlendWithPreviousFrame();
    }

    @Override // p000X.InterfaceC164717me
    public void renderFrame(int i, int i2, Bitmap bitmap) {
        nativeRenderFrame(i, i2, bitmap);
    }

    public boolean shouldDisposeToBackgroundColor() {
        return nativeShouldDisposeToBackgroundColor();
    }
}
