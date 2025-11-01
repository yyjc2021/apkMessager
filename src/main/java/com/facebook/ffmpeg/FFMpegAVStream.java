package com.facebook.ffmpeg;

import java.nio.ByteBuffer;
import p000X.C0CO;
import p000X.C0DX;

/* loaded from: classes10.dex */
public class FFMpegAVStream {
    public boolean mIsInterleaved;
    public long mNativeContext;

    public FFMpegAVStream(long j, boolean z) {
        this.mNativeContext = j;
        this.mIsInterleaved = z;
    }

    private native void nativeFinalize();

    private native void nativeSetOrientationHint(int i);

    private native void nativeWriteFrame(int i, long j, int i2, int i3, boolean z, boolean z2, ByteBuffer byteBuffer);

    public void finalize() {
        int iA03 = C0DX.A03(938803378);
        nativeFinalize();
        C0DX.A09(770821678, iA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setOrientationHint(int i) {
        boolean z;
        if (i == 0 || i == 90 || i == 180) {
            z = true;
        } else {
            z = false;
            if (i == 270) {
            }
        }
        C0CO.A01(Boolean.valueOf(z));
        nativeSetOrientationHint(i);
    }

    public void writeFrame(FFMpegBufferInfo fFMpegBufferInfo, ByteBuffer byteBuffer) {
        C0CO.A02(fFMpegBufferInfo);
        C0CO.A02(byteBuffer);
        nativeWriteFrame(fFMpegBufferInfo.offset, fFMpegBufferInfo.presentationTimeUs, fFMpegBufferInfo.size, fFMpegBufferInfo.flags, fFMpegBufferInfo.largePtsTimeFix, this.mIsInterleaved, byteBuffer);
    }
}
