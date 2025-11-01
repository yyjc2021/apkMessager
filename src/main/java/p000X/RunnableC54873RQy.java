package p000X;

import android.media.MediaCodec;
import android.os.Handler;

/* renamed from: X.RQy */
/* loaded from: classes10.dex */
public final class RunnableC54873RQy implements Runnable {
    public static final String __redex_internal_original_name = "AsyncSurfaceVideoEncoderImpl$1";
    public final /* synthetic */ R5Z A00;
    public final /* synthetic */ R7C A01;

    public RunnableC54873RQy(R5Z r5z, R7C r7c) {
        this.A01 = r7c;
        this.A00 = r5z;
    }

    @Override // java.lang.Runnable
    public void run() {
        R7C r7c = this.A01;
        R5Z r5z = this.A00;
        Handler handlerA00 = r5z.A00();
        r7c.A0B.append("asyncStop, ");
        r7c.A06 = r5z;
        r7c.A05 = handlerA00;
        MediaCodec mediaCodec = r7c.A02;
        if (mediaCodec != null) {
            try {
                mediaCodec.signalEndOfInputStream();
            } catch (IllegalStateException unused) {
                R7C.A00(handlerA00, r5z, r7c);
            }
        }
    }
}
