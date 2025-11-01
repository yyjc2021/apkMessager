package com.facebook.ffmpeg;

import java.util.Map;
import p000X.AbstractC93754aD;
import p000X.C117345fP;
import p000X.C1N8;
import p000X.C44Z;

/* loaded from: classes10.dex */
public class FFMpegMediaMuxer {
    public Map A00;
    public boolean A01;
    public final int A02;
    public final C117345fP A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;
    public final NativeWrapper mNativeWrapper;

    public class NativeWrapper implements C44Z {
        public volatile long mFragmentedFormatFlagsFix;
        public volatile long mNativeAudioCodec;
        public volatile long mNativeContext;
        public volatile long mNativeVideoCodec;

        public NativeWrapper(Object obj, long j) {
            this.mFragmentedFormatFlagsFix = j;
            C1N8.A00(this, obj);
        }

        private native void nativeFinalize();

        public native FFMpegAVStream nativeAddStream(FFMpegMediaFormat fFMpegMediaFormat, int i, int i2, boolean z, int i3);

        public native void nativeInit(String str);

        public native void nativeStart(boolean z, String str, Map map, String str2);

        public native void nativeStop();

        @Override // p000X.C44Z
        public void targetDestructed() {
            nativeFinalize();
        }
    }

    public FFMpegMediaMuxer(C117345fP c117345fP, String str, boolean z, String str2, int i, boolean z2, Map map) {
        this(c117345fP, str, z, str2, i, z2, map, null, true);
    }

    public FFMpegAVStream A00(FFMpegMediaFormat fFMpegMediaFormat, int i) {
        return this.mNativeWrapper.nativeAddStream(fFMpegMediaFormat, i, this.A02, this.A08, 0);
    }

    public void A01() {
        this.mNativeWrapper.nativeStart(this.A07, this.A04, this.A00, this.A05);
        this.A01 = true;
    }

    public void A02() {
        if (this.A01) {
            this.mNativeWrapper.nativeStop();
            this.A01 = false;
        }
    }

    public FFMpegMediaMuxer initialize() {
        this.A03.A00();
        this.mNativeWrapper.nativeInit(this.A06);
        return this;
    }

    public FFMpegMediaMuxer(C117345fP c117345fP, String str, boolean z) {
        this(c117345fP, str, z, null, -1, false, null, null, true);
    }

    public FFMpegMediaMuxer(C117345fP c117345fP, String str, boolean z, String str2, int i, boolean z2, Map map, String str3, boolean z3) {
        this.A03 = c117345fP;
        this.A06 = str;
        this.A07 = z;
        this.A04 = str2;
        this.A02 = i;
        this.mNativeWrapper = new NativeWrapper(this, AbstractC93754aD.A07(z2 ? 1 : 0));
        this.A00 = map;
        this.A05 = str3;
        this.A08 = z3;
    }
}
