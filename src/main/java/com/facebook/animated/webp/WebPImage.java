package com.facebook.animated.webp;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import p000X.AnonymousClass668;
import p000X.AnonymousClass669;
import p000X.C0DX;
import p000X.C0PS;
import p000X.C0RG;
import p000X.C2C8;
import p000X.InterfaceC164937n0;

/* loaded from: classes4.dex */
public class WebPImage implements InterfaceC164937n0 {
    public Bitmap.Config mDecodeBitmapConfig = null;
    public long mNativeContext;

    public WebPImage(long j) {
        this.mNativeContext = j;
    }

    public static WebPImage createFromByteBuffer(ByteBuffer byteBuffer, C2C8 c2c8) {
        C0PS.A00();
        byteBuffer.rewind();
        WebPImage webPImageNativeCreateFromDirectByteBuffer = nativeCreateFromDirectByteBuffer(byteBuffer);
        webPImageNativeCreateFromDirectByteBuffer.mDecodeBitmapConfig = c2c8.A02;
        return webPImageNativeCreateFromDirectByteBuffer;
    }

    public static native WebPImage nativeCreateFromDirectByteBuffer(ByteBuffer byteBuffer);

    public static native WebPImage nativeCreateFromNativeMemory(long j, int i);

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDuration();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.InterfaceC164937n0
    /* renamed from: nativeGetFrame, reason: merged with bridge method [inline-methods] */
    public native WebPFrame getFrame(int i);

    private native int nativeGetFrameCount();

    private native int[] nativeGetFrameDurations();

    private native int nativeGetHeight();

    private native int nativeGetLoopCount();

    private native int nativeGetSizeInBytes();

    private native int nativeGetWidth();

    @Override // p000X.InterfaceC164937n0
    public boolean doesRenderSupportScaling() {
        return true;
    }

    public void finalize() {
        int iA03 = C0DX.A03(-1112863209);
        nativeFinalize();
        C0DX.A09(461527715, iA03);
    }

    @Override // p000X.InterfaceC164937n0
    public Bitmap.Config getAnimatedBitmapConfig() {
        return this.mDecodeBitmapConfig;
    }

    @Override // p000X.InterfaceC164937n0
    public int getFrameCount() {
        return nativeGetFrameCount();
    }

    @Override // p000X.InterfaceC164937n0
    public int[] getFrameDurations() {
        return nativeGetFrameDurations();
    }

    @Override // p000X.InterfaceC164937n0
    public AnonymousClass668 getFrameInfo(int i) {
        WebPFrame frame = getFrame(i);
        try {
            int xOffset = frame.getXOffset();
            int yOffset = frame.getYOffset();
            int width = frame.getWidth();
            int height = frame.getHeight();
            return new AnonymousClass668(frame.shouldDisposeToBackgroundColor() ? AnonymousClass669.DISPOSE_TO_BACKGROUND : AnonymousClass669.DISPOSE_DO_NOT, frame.isBlendWithPreviousFrame() ? C0RG.A00 : C0RG.A01, xOffset, yOffset, width, height);
        } finally {
            frame.dispose();
        }
    }

    @Override // p000X.InterfaceC164937n0
    public int getHeight() {
        return nativeGetHeight();
    }

    @Override // p000X.InterfaceC164937n0
    public int getLoopCount() {
        return nativeGetLoopCount();
    }

    @Override // p000X.InterfaceC164937n0
    public int getSizeInBytes() {
        return nativeGetSizeInBytes();
    }

    @Override // p000X.InterfaceC164937n0
    public int getWidth() {
        return nativeGetWidth();
    }

    public WebPImage() {
    }
}
