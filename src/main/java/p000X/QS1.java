package p000X;

import androidx.media3.common.util.Util;
import java.math.RoundingMode;

/* loaded from: classes10.dex */
public final class QS1 {
    public long A00;
    public long A01;
    public long A02;
    public final ThreadLocal A03 = new ThreadLocal();

    public QS1(long j) {
        A05(j);
    }

    public synchronized long A00() {
        long j;
        j = this.A02;
        if (j == Long.MAX_VALUE || j == 9223372036854775806L) {
            j = -9223372036854775807L;
        }
        return j;
    }

    public synchronized long A01() {
        return this.A01;
    }

    public synchronized long A02(long j) {
        long j2;
        j2 = -9223372036854775807L;
        if (j != -9223372036854775807L) {
            if (this.A01 == -9223372036854775807L) {
                long jLongValue = this.A02;
                if (jLongValue == 9223372036854775806L) {
                    Long l = (Long) this.A03.get();
                    AbstractC116205dI.A01(l);
                    jLongValue = l.longValue();
                }
                this.A01 = jLongValue - j;
                notifyAll();
            }
            this.A00 = j;
            j2 = j + this.A01;
        }
        return j2;
    }

    public synchronized long A03(long j) {
        long jA02;
        jA02 = -9223372036854775807L;
        if (j != -9223372036854775807L) {
            long j2 = this.A00;
            if (j2 != -9223372036854775807L) {
                long jA0F = Util.A0F(RoundingMode.DOWN, j2, 90000L, 1000000L);
                long j3 = (4294967296L + jA0F) / 8589934592L;
                long j4 = ((j3 - 1) * 8589934592L) + j;
                j += j3 * 8589934592L;
                if (Math.abs(j4 - jA0F) < Math.abs(j - jA0F)) {
                    j = j4;
                }
            }
            jA02 = A02(Util.A0D(j, 90000L));
        }
        return jA02;
    }

    public synchronized long A04(long j) {
        long jA02;
        jA02 = -9223372036854775807L;
        if (j != -9223372036854775807L) {
            long j2 = this.A00;
            if (j2 != -9223372036854775807L) {
                long jA0F = Util.A0F(RoundingMode.DOWN, j2, 90000L, 1000000L);
                long j3 = jA0F / 8589934592L;
                long j4 = (j3 * 8589934592L) + j;
                j += (j3 + 1) * 8589934592L;
                if (j4 >= jA0F) {
                    j = j4;
                }
            }
            jA02 = A02(Util.A0D(j, 90000L));
        }
        return jA02;
    }

    public synchronized void A05(long j) {
        this.A02 = j;
        this.A01 = j == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.A00 = -9223372036854775807L;
    }
}
