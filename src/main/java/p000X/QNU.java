package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class QNU {
    public long A00;
    public long A01;
    public boolean A02;

    public long A00(C132756Mc c132756Mc, C6KI c6ki) {
        if (this.A01 == 0) {
            this.A00 = c6ki.A00;
        }
        if (!this.A02) {
            ByteBuffer byteBuffer = c6ki.A01;
            AbstractC116205dI.A01(byteBuffer);
            int i = 0;
            int i2 = 0;
            do {
                i2 = (i2 << 8) | (byteBuffer.get(i) & 255);
                i++;
            } while (i < 4);
            int iA00 = AbstractC52902PvQ.A00(i2);
            if (iA00 != -1) {
                long j = c132756Mc.A0L;
                long j2 = this.A00;
                long j3 = this.A01;
                long jMax = j2 + Math.max(0L, ((j3 - 529) * 1000000) / j);
                this.A01 = j3 + iA00;
                return jMax;
            }
            this.A02 = true;
            this.A01 = 0L;
            this.A00 = c6ki.A00;
            AbstractC116545dq.A04("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        }
        return c6ki.A00;
    }
}
