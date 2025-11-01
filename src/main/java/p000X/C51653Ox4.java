package p000X;

import android.media.MediaCodec;

/* renamed from: X.Ox4 */
/* loaded from: classes10.dex */
public final class C51653Ox4 extends AbstractC54342R1p {
    public long A00;
    public Runnable A01;

    public static void A00(MediaCodec mediaCodec, C51653Ox4 c51653Ox4) {
        InterfaceC55786Rpb interfaceC55786Rpb;
        Exception excA0n;
        try {
            if (((AbstractC54342R1p) c51653Ox4).A00 == null) {
                interfaceC55786Rpb = c51653Ox4.A04;
                excA0n = AnonymousClass001.A0P("Unexpected null audio buffer info while attempting to process output buffers");
            } else {
                while (true) {
                    int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(((AbstractC54342R1p) c51653Ox4).A00, 0L);
                    MediaCodec.BufferInfo bufferInfo = ((AbstractC54342R1p) c51653Ox4).A00;
                    if (bufferInfo.size <= 0 && (bufferInfo.flags & 4) != 0) {
                        mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        return;
                    }
                    if (iDequeueOutputBuffer == -1) {
                        return;
                    }
                    if (iDequeueOutputBuffer != -3) {
                        if (iDequeueOutputBuffer == -2) {
                            c51653Ox4.A02 = mediaCodec.getOutputFormat();
                        } else {
                            if (iDequeueOutputBuffer < 0) {
                                interfaceC55786Rpb = c51653Ox4.A04;
                                excA0n = AbstractC50864Ofz.A0n("unexpected result from encoder.dequeueOutputBuffer: %d", null, new Object[]{Integer.valueOf(iDequeueOutputBuffer)});
                                break;
                            }
                            c51653Ox4.A02(mediaCodec, iDequeueOutputBuffer, bufferInfo);
                        }
                    }
                }
            }
            interfaceC55786Rpb.C3K(excA0n);
        } catch (Exception e) {
            c51653Ox4.A04.C3K(e);
        }
    }
}
