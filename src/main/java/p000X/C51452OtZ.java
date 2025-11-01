package p000X;

import androidx.media3.common.util.Util;

/* renamed from: X.OtZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51452OtZ extends C7AS {
    public long A00;
    public long A01;
    public long A02;
    public boolean A03;

    @Override // p000X.C7AS, androidx.media3.common.Timeline
    public C6LS A0E(C6LS c6ls, int i, boolean z) {
        super.A00.A0E(c6ls, 0, z);
        long j = c6ls.A02 - this.A02;
        long j2 = this.A00;
        c6ls.A02(c6ls.A04, c6ls.A05, j2 == -9223372036854775807L ? -9223372036854775807L : j2 - j, j);
        return c6ls;
    }

    @Override // p000X.C7AS, androidx.media3.common.Timeline
    public C6LW A0F(C6LW c6lw, int i, long j) {
        super.A00.A0F(c6lw, 0, 0L);
        long j2 = c6lw.A05;
        long j3 = this.A02;
        c6lw.A05 = j2 + j3;
        c6lw.A03 = this.A00;
        c6lw.A0D = this.A03;
        long j4 = c6lw.A02;
        if (j4 != -9223372036854775807L) {
            long jMax = Math.max(j4, j3);
            c6lw.A02 = jMax;
            long j5 = this.A01;
            if (j5 != -9223372036854775807L) {
                jMax = Math.min(jMax, j5);
            }
            c6lw.A02 = jMax;
            c6lw.A02 = jMax - j3;
        }
        long jA0C = Util.A0C(j3);
        long j6 = c6lw.A06;
        if (j6 != -9223372036854775807L) {
            c6lw.A06 = j6 + jA0C;
        }
        long j7 = c6lw.A07;
        if (j7 != -9223372036854775807L) {
            c6lw.A07 = j7 + jA0C;
        }
        return c6lw;
    }
}
