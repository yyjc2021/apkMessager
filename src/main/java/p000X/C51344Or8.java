package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.facebook.proxygen.TraceFieldType;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* renamed from: X.Or8 */
/* loaded from: classes10.dex */
public final class C51344Or8 extends MediaCodec.Callback {
    public final /* synthetic */ R7C A00;

    public C51344Or8(R7C r7c) {
        this.A00 = r7c;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        HashMap mapA0w = AnonymousClass001.A0w();
        R7C r7c = this.A00;
        mapA0w.put(TraceFieldType.CurrentState, Q6G.A00(r7c.A0E));
        mapA0w.put("method_invocation", r7c.A0B.toString());
        AbstractC50865Og0.A1J(codecException, mapA0w);
        r7c.A0A.C3L(codecException, mapA0w);
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        if ((bufferInfo.flags & 4) == 0 || bufferInfo.size > 0) {
            if (i < 0) {
                this.A00.A0A.C3L(AbstractC50864Ofz.A0n("Unexpected result from encoder.dequeueOutputBuffer: %d", null, AnonymousClass001.A1Z(i)), null);
                return;
            }
            ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i);
            if (outputBuffer == null) {
                R7C r7c = this.A00;
                if (r7c.A07.BXU(119)) {
                    mediaCodec.releaseOutputBuffer(i, false);
                }
                r7c.A0A.C3L(AbstractC50864Ofz.A0n("onOutputBufferAvailable ByteBuffer %d was null", null, AnonymousClass001.A1Z(i)), null);
                return;
            }
            if ((bufferInfo.flags & 2) != 0) {
                bufferInfo.flags = 2;
            }
            if (bufferInfo.size > 0) {
                try {
                    this.A00.A0A.BzC(bufferInfo, outputBuffer);
                } catch (IllegalArgumentException e) {
                    R7C r7c2 = this.A00;
                    if (r7c2.A07.BXU(119)) {
                        mediaCodec.releaseOutputBuffer(i, false);
                    }
                    InterfaceC55865RrJ interfaceC55865RrJ = r7c2.A0A;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    AbstractC36438HSt.A1W("IllegalArgumentException - ", sbA0k, e);
                    interfaceC55865RrJ.C3L(AbstractC50865Og0.A0e(bufferInfo, ". BufferInfo: ", sbA0k), null);
                    return;
                }
            }
            mediaCodec.releaseOutputBuffer(i, false);
            if ((bufferInfo.flags & 4) == 0 || bufferInfo.size <= 0) {
                return;
            }
        }
        R7C r7c3 = this.A00;
        R7C.A00(r7c3.A05, r7c3.A06, r7c3);
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        this.A00.A03 = mediaFormat;
    }
}
