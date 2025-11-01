package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: X.R1q, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54343R1q implements InterfaceC22332Ajt {
    public MediaCodec.BufferInfo A00;
    public MediaCodec A01;
    public MediaFormat A02;
    public Handler A03;
    public C8EJ A04;
    public InterfaceC55786Rpb A05;
    public C201689hd A06;
    public InterfaceC22331Ajs A07;
    public QFR A08;
    public Runnable A09;
    public boolean A0A;
    public volatile Integer A0B;

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e4, code lost:
    
        r3.A01("pcoAErob");
        r0 = r10.A01;
        com.google.common.base.Preconditions.checkNotNull(r0);
        r0.releaseOutputBuffer(r6, false);
        r3.A01("pcoAErobs");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f7, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f8, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0110, code lost:
    
        r3.C3K(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0113, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0115, code lost:
    
        r3 = r10.A04;
        r3.A01("pcoAEe3");
        r10.A05.C3K(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C54343R1q c54343R1q, boolean z) {
        C8EJ c8ej;
        InterfaceC55786Rpb interfaceC55786Rpb;
        IOException iOExceptionA0n;
        boolean z2 = false;
        try {
            c8ej = c54343R1q.A04;
            c8ej.A01("pcoAEgob");
            MediaCodec mediaCodec = c54343R1q.A01;
            Preconditions.checkNotNull(mediaCodec);
            ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
            c8ej.A01("pcoAEgobs");
            int i = z ? c54343R1q.A06.A02 : 0;
            int i2 = 0;
            while (true) {
                c8ej.A01("pcoAEdqb");
                MediaCodec mediaCodec2 = c54343R1q.A01;
                Preconditions.checkNotNull(mediaCodec2);
                int iDequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(c54343R1q.A00, i);
                c8ej.A01("pcoAEdqbs");
                MediaCodec.BufferInfo bufferInfo = c54343R1q.A00;
                Preconditions.checkNotNull(bufferInfo);
                if (bufferInfo.size <= 0 && (c54343R1q.A00.flags & 4) != 0) {
                    break;
                }
                if (iDequeueOutputBuffer == -1) {
                    if (!z) {
                        return;
                    }
                    int i3 = i2 + 1;
                    if (i2 >= c54343R1q.A06.A03) {
                        break;
                    } else {
                        i2 = i3;
                    }
                } else if (iDequeueOutputBuffer == -3) {
                    c8ej.A01("pcoAEgob1");
                    MediaCodec mediaCodec3 = c54343R1q.A01;
                    Preconditions.checkNotNull(mediaCodec3);
                    outputBuffers = mediaCodec3.getOutputBuffers();
                    c8ej.A01("pcoAEgob1s");
                } else if (iDequeueOutputBuffer == -2) {
                    c8ej.A01("pcoAEgof");
                    MediaCodec mediaCodec4 = c54343R1q.A01;
                    Preconditions.checkNotNull(mediaCodec4);
                    c54343R1q.A02 = mediaCodec4.getOutputFormat();
                    c8ej.A01("pcoAEgofs");
                } else {
                    if (iDequeueOutputBuffer < 0) {
                        c8ej.A01("pcoAEe1");
                        interfaceC55786Rpb = c54343R1q.A05;
                        iOExceptionA0n = AbstractC50864Ofz.A0n("unexpected result from encoder.dequeueOutputBuffer: %d", null, new Object[]{Integer.valueOf(iDequeueOutputBuffer)});
                        break;
                    }
                    MediaCodec.BufferInfo bufferInfo2 = c54343R1q.A00;
                    if ((bufferInfo2.flags & 2) == 0 || !c54343R1q.A0A) {
                        ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                        if (byteBuffer == null) {
                            c8ej.A01("pcoAEe2");
                            interfaceC55786Rpb = c54343R1q.A05;
                            iOExceptionA0n = AbstractC50864Ofz.A0n("encoderOutputBuffer : %d was null", null, new Object[]{Integer.valueOf(iDequeueOutputBuffer)});
                            break;
                        }
                        byteBuffer.position(bufferInfo2.offset).limit(c54343R1q.A00.size);
                        c54343R1q.A05.BzC(c54343R1q.A00, byteBuffer);
                        c8ej.A01("pcoAErob1");
                        c54343R1q.A01.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        c8ej.A01("pcoAErob1s");
                        if ((c54343R1q.A00.flags & 4) != 0) {
                            c8ej.A01("pcoAEeos2");
                            break;
                        }
                    }
                }
            }
            z2 = true;
        } catch (Exception e) {
            e = e;
        }
        if (z || z2) {
            return;
        }
        c8ej.A01("pcoAEe4");
        throw AnonymousClass001.A0P("Codec not in End-Of-Stream stage when stopping");
    }

    @Override // p000X.InterfaceC22332Ajt
    public void Ain(Map map) {
        String strA00 = this.A04.A00();
        if (strA00 != null) {
            map.put("recording_audio_encoder_calls", strA00);
        }
    }

    @Override // p000X.InterfaceC22012AeA
    public MediaFormat B3m() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22332Ajt
    public void BUB(RJS rjs, int i, long j) {
        if (Looper.myLooper() != this.A03.getLooper()) {
            this.A04.A01("idAEe1");
            throw AnonymousClass001.A0P("inputData must be invoked on the same thread as the other methods");
        }
        if (this.A0B == C0RG.A0C) {
            try {
                rjs.A00 = i;
                rjs.A01 = j;
                rjs.A00();
                A00(this, false);
            } catch (Exception e) {
                this.A04.A01("idAEe2");
                this.A05.C3K(e);
            }
        }
    }

    @Override // p000X.InterfaceC22332Ajt
    public void BUC(long j, int i, byte[] bArr) {
        C8EJ c8ej;
        int i2 = i;
        if (Looper.myLooper() != this.A03.getLooper()) {
            this.A04.A01("idAEe1");
            throw AnonymousClass001.A0P("inputData must be invoked on the same thread as the other methods");
        }
        if (this.A0B == C0RG.A0C) {
            try {
                c8ej = this.A04;
                c8ej.A01("idAE");
                e = null;
                if (i < 0) {
                    e = AbstractC50864Ofz.A0n(AbstractC165597oP.A00(336), null, new Object[]{Integer.valueOf(i2)});
                    i2 = 0;
                }
                MediaCodec mediaCodec = this.A01;
                Preconditions.checkNotNull(mediaCodec);
                ByteBuffer[] inputBuffers = mediaCodec.getInputBuffers();
                c8ej.A01("idAEdqb");
                int iDequeueInputBuffer = this.A01.dequeueInputBuffer(-1L);
                c8ej.A01("idAEdqbs");
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
                    byteBuffer.clear();
                    byteBuffer.put(bArr, 0, i2);
                    c8ej.A01("idAEqb");
                    MediaCodec mediaCodec2 = this.A01;
                    Preconditions.checkNotNull(mediaCodec2);
                    mediaCodec2.queueInputBuffer(iDequeueInputBuffer, 0, i2, j, 0);
                    c8ej.A01("idAEqbs");
                }
                A00(this, false);
                c8ej.A01("idAEs");
                if (e == null) {
                    return;
                }
            } catch (Exception e) {
                e = e;
                c8ej = this.A04;
                c8ej.A01("idAEs");
            } catch (Throwable th) {
                this.A04.A01("idAEs");
                throw th;
            }
            c8ej.A01("idAEe2");
            this.A05.C3K(e);
        }
    }

    @Override // p000X.InterfaceC22332Ajt
    public void CiW(Handler handler, InterfaceC22086AfT interfaceC22086AfT) {
        this.A04.A01("pAE");
        this.A00 = new MediaCodec.BufferInfo();
        this.A03.post(new RunnableC54919RSy(handler, this, interfaceC22086AfT));
    }

    @Override // p000X.InterfaceC22332Ajt
    public void DBj(Handler handler, InterfaceC22086AfT interfaceC22086AfT) {
        this.A04.A01("stAE");
        this.A03.post(new RunnableC54920RSz(handler, this, interfaceC22086AfT));
    }

    @Override // p000X.InterfaceC22332Ajt
    public void DDC(Handler handler, InterfaceC22086AfT interfaceC22086AfT) {
        this.A04.A01("sAE");
        this.A03.post(new RT0(handler, this, interfaceC22086AfT));
    }
}
