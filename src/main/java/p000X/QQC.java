package p000X;

import java.nio.ByteBuffer;
import java.util.Deque;
import java.util.List;

/* loaded from: classes10.dex */
public final class QQC {
    public boolean A01;
    public byte[] A02;
    public final int A03;
    public final C132756Mc A04;
    public final boolean A0A;
    public final List A09 = AnonymousClass001.A0t();
    public final List A07 = AnonymousClass001.A0t();
    public final List A08 = AnonymousClass001.A0t();
    public final Deque A05 = AbstractC50863Ofy.A11();
    public final Deque A06 = AbstractC50863Ofy.A11();
    public long A00 = -9223372036854775807L;

    public QQC(C132756Mc c132756Mc, int i, boolean z) {
        this.A03 = i;
        this.A04 = c132756Mc;
        this.A0A = z;
    }

    public int A00() {
        return AbstractC116985ea.A05(this.A04.A0b) ? 48000 : 90000;
    }

    public void A01(QJF qjf, ByteBuffer byteBuffer) {
        AbstractC116205dI.A07(AnonymousClass001.A1O((this.A00 > (-9223372036854775807L) ? 1 : (this.A00 == (-9223372036854775807L) ? 0 : -1))), "Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag");
        if (qjf.A01 == 0 || byteBuffer.remaining() == 0) {
            if ((qjf.A00 & 4) != 0) {
                this.A00 = qjf.A02;
                return;
            }
            return;
        }
        int i = qjf.A00;
        if ((i & 1) > 0) {
            this.A01 = true;
        }
        if (this.A01 || !AbstractC116985ea.A09(this.A04.A0b)) {
            if (this.A0A) {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.remaining());
                byteBufferAllocateDirect.put(byteBuffer);
                byteBufferAllocateDirect.rewind();
                byteBuffer = byteBufferAllocateDirect;
            }
            this.A05.addLast(new QJF(qjf.A02, byteBuffer.remaining(), i));
            this.A06.addLast(byteBuffer);
        }
    }
}
