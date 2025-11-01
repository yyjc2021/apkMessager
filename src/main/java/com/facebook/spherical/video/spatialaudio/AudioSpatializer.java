package com.facebook.spherical.video.spatialaudio;

import com.facebook.jni.HybridData;
import java.nio.ByteBuffer;
import p000X.C20050pB;
import p000X.C203859m6;
import p000X.C7Pc;
import p000X.C9Y4;
import p000X.EnumC51013OiX;

/* loaded from: classes5.dex */
public final class AudioSpatializer {
    public static final C203859m6 Companion = new C203859m6();
    public EnumC51013OiX audioChannelLayout;
    public int engineBufferSamplesPerChannel;
    public C7Pc eventListener;
    public float gain;
    public HybridData mHybridData;
    public C9Y4 playState;
    public int spatQueueSamplesPerChannel;

    static {
        C20050pB.loadLibrary("spatialaudio");
    }

    public static final native HybridData initHybridData();

    private final native void nativeConfigure(float f, int i, int i2, boolean z, boolean z2);

    private final native void nativeDestroy();

    private final native void nativeEnableFocus(boolean z);

    private final native int nativeGetAudioMix(ByteBuffer byteBuffer);

    private final native int nativeGetBufferSize();

    private final native int nativeGetBufferUnderrunCount();

    private final native long nativeGetPlaybackHeadPosition();

    private final native void nativeHandleEndOfStream();

    private final native boolean nativeInitialize();

    private final native boolean nativeIsInitialized();

    private final native void nativePause();

    private final native void nativePlay();

    private final native void nativeReset();

    private final native void nativeSetFocusWidthDegrees(float f);

    private final native void nativeSetListenerOrientation(float[] fArr);

    private final native void nativeSetOffFocusLeveldB(float f);

    private final native void nativeSetVolume(float f);

    private final native int nativeWrite(ByteBuffer byteBuffer, int i, int i2, String str);
}
