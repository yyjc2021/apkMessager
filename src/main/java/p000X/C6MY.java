package p000X;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;

/* renamed from: X.6MY */
/* loaded from: classes4.dex */
public final class C6MY extends Timeline {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public C132516Le A07;
    public C6LV A08;
    public C6NL A09;

    @Override // androidx.media3.common.Timeline
    public C6LS A0E(C6LS c6ls, int i, boolean z) {
        String str;
        AbstractC116205dI.A00(i, A01());
        Integer numValueOf = null;
        if (z) {
            str = C6NL.A00(this.A09, i).A02;
            int i2 = this.A00;
            AbstractC116205dI.A00(i, A01());
            numValueOf = Integer.valueOf(i2 + i);
        } else {
            str = null;
        }
        C6NL c6nl = this.A09;
        c6ls.A02(str, numValueOf, c6nl.A02(i), Util.A0B(C6NL.A00(c6nl, i).A00 - C6NL.A00(c6nl, 0).A00) - this.A02);
        return c6ls;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0082 A[PHI: r0
      0x0082: PHI (r0v3 long) = (r0v1 long), (r0v6 long) binds: [B:46:0x0026, B:48:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.media3.common.Timeline
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6LW A0F(C6LW c6lw, int i, long j) {
        boolean z;
        InterfaceC56096Rvl interfaceC56096RvlA03;
        AbstractC116205dI.A00(i, 1);
        long jBJk = this.A04;
        C6NL c6nl = this.A09;
        if (c6nl.A0Q && c6nl.A09 != -9223372036854775807L && c6nl.A04 == -9223372036854775807L) {
            if (j > 0) {
                jBJk += j;
                if (jBJk > this.A05) {
                    jBJk = -9223372036854775807L;
                } else {
                    long j2 = this.A02 + jBJk;
                    long jA02 = c6nl.A02(0);
                    int i2 = 0;
                    while (i2 < AnonymousClass001.A05(c6nl.A0P) && j2 >= jA02) {
                        j2 -= jA02;
                        i2++;
                        jA02 = c6nl.A02(i2);
                    }
                    QOF qofA00 = C6NL.A00(c6nl, i2);
                    int iA00 = qofA00.A00(2);
                    if (iA00 != -1 && (interfaceC56096RvlA03 = ((AbstractC54000QlN) AbstractC93744aC.A0Q(qofA00, iA00).A0D.get(0)).A03()) != null && interfaceC56096RvlA03.BCc(jA02) != 0) {
                        jBJk = (jBJk + interfaceC56096RvlA03.BJk(interfaceC56096RvlA03.BCe(j2, jA02))) - j2;
                    }
                }
            }
        }
        Object obj = C6LW.A0G;
        C6LV c6lv = this.A08;
        C6NL c6nl2 = this.A09;
        long j3 = this.A03;
        long j4 = this.A06;
        long j5 = this.A01;
        if (!c6nl2.A0Q || c6nl2.A09 == -9223372036854775807L) {
            z = false;
        } else {
            z = true;
            if (c6nl2.A04 != -9223372036854775807L) {
            }
        }
        c6lw.A00(this.A07, c6lv, obj, c6nl2, A01() - 1, j3, j4, j5, jBJk, this.A05, this.A02, true, z);
        return c6lw;
    }
}
