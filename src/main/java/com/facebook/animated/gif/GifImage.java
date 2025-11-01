package com.facebook.animated.gif;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import p000X.AnonymousClass668;
import p000X.AnonymousClass669;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C17950lL;
import p000X.C2C8;
import p000X.InterfaceC164937n0;

/* loaded from: classes4.dex */
public class GifImage implements InterfaceC164937n0 {
    public static volatile boolean sInitialized;
    public Bitmap.Config mDecodeBitmapConfig = null;
    public long mNativeContext;

    public GifImage(long j) {
        this.mNativeContext = j;
    }

    public static GifImage createFromByteBuffer(ByteBuffer byteBuffer, C2C8 c2c8) {
        ensure();
        byteBuffer.rewind();
        GifImage gifImageNativeCreateFromDirectByteBuffer = nativeCreateFromDirectByteBuffer(byteBuffer, c2c8.A00, c2c8.A09);
        gifImageNativeCreateFromDirectByteBuffer.mDecodeBitmapConfig = c2c8.A02;
        return gifImageNativeCreateFromDirectByteBuffer;
    }

    public static synchronized void ensure() {
        if (!sInitialized) {
            sInitialized = true;
            C17950lL.loadLibrary("gifimage");
        }
    }

    public static native GifImage nativeCreateFromDirectByteBuffer(ByteBuffer byteBuffer, int i, boolean z);

    public static native GifImage nativeCreateFromFileDescriptor(int i, int i2, boolean z);

    public static native GifImage nativeCreateFromNativeMemory(long j, int i, int i2, boolean z);

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDuration();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.InterfaceC164937n0
    /* renamed from: nativeGetFrame, reason: merged with bridge method [inline-methods] */
    public native GifFrame getFrame(int i);

    private native int nativeGetFrameCount();

    private native int[] nativeGetFrameDurations();

    private native int nativeGetHeight();

    private native int nativeGetLoopCount();

    private native int nativeGetSizeInBytes();

    private native int nativeGetWidth();

    private native boolean nativeIsAnimated();

    @Override // p000X.InterfaceC164937n0
    public boolean doesRenderSupportScaling() {
        return false;
    }

    public void finalize() {
        int iA03 = C0DX.A03(-535249900);
        nativeFinalize();
        C0DX.A09(-1983417286, iA03);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:3:0x0004, B:14:0x002c, B:15:0x002e, B:12:0x0026, B:13:0x0029), top: B:21:0x0004 }] */
    @Override // p000X.InterfaceC164937n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnonymousClass668 getFrameInfo(int i) {
        AnonymousClass669 anonymousClass669;
        GifFrame frame = getFrame(i);
        try {
            int xOffset = frame.getXOffset();
            int yOffset = frame.getYOffset();
            int width = frame.getWidth();
            int height = frame.getHeight();
            Integer num = C0RG.A00;
            int disposalMode = frame.getDisposalMode();
            if (disposalMode == 0 || disposalMode == 1) {
                anonymousClass669 = AnonymousClass669.DISPOSE_DO_NOT;
            } else if (disposalMode == 2) {
                anonymousClass669 = AnonymousClass669.DISPOSE_TO_BACKGROUND;
            } else if (disposalMode == 3) {
                anonymousClass669 = AnonymousClass669.DISPOSE_TO_PREVIOUS;
            }
            return new AnonymousClass668(anonymousClass669, num, xOffset, yOffset, width, height);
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
        int iNativeGetLoopCount = nativeGetLoopCount();
        if (iNativeGetLoopCount == -1) {
            return 1;
        }
        if (iNativeGetLoopCount != 0) {
            return iNativeGetLoopCount + 1;
        }
        return 0;
    }

    @Override // p000X.InterfaceC164937n0
    public int getSizeInBytes() {
        return nativeGetSizeInBytes();
    }

    @Override // p000X.InterfaceC164937n0
    public int getWidth() {
        return nativeGetWidth();
    }

    public GifImage() {
    }
}
