package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.Or7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51343Or7 extends MediaCodec.Callback {
    public final /* synthetic */ C51652Ox3 A00;

    public C51343Or7(C51652Ox3 c51652Ox3) {
        this.A00 = c51652Ox3;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        this.A00.A04.C3K(codecException);
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.A00.A01(mediaCodec, i);
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        this.A00.A02(mediaCodec, i, bufferInfo);
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        this.A00.A02 = mediaFormat;
    }
}
