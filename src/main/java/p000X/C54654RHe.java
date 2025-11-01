package p000X;

import androidx.media3.common.util.Util;

/* renamed from: X.RHe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54654RHe implements InterfaceC55841Rqo {
    public int A00;
    public int A01;
    public C6OJ A02;
    public QS1 A03;

    @Override // p000X.InterfaceC55841Rqo
    public void CSh() {
        this.A02.A0Z(Util.A07, 0);
    }

    @Override // p000X.InterfaceC55841Rqo
    public C53681QWo CuJ(InterfaceC56108Rw8 interfaceC56108Rw8, long j) {
        long jB6d = interfaceC56108Rw8.B6d();
        int iA09 = AbstractC50863Ofy.A09(this.A01, interfaceC56108Rw8.getLength() - jB6d);
        C6OJ c6oj = this.A02;
        boolean zA03 = InterfaceC56108Rw8.A03(c6oj, interfaceC56108Rw8, iA09);
        int i = c6oj.A00;
        long j2 = -1;
        long j3 = -1;
        long j4 = -9223372036854775807L;
        while (c6oj.A05() >= 188) {
            byte[] bArr = c6oj.A02;
            int i2 = c6oj.A01;
            while (i2 < i && bArr[i2] != 71) {
                i2++;
            }
            int i3 = i2 + 188;
            if (i3 > i) {
                break;
            }
            long jA00 = AbstractC53289QAq.A00(c6oj, i2, this.A00);
            if (jA00 != -9223372036854775807L) {
                long jA03 = this.A03.A03(jA00);
                if (jA03 <= j) {
                    j3 = i2;
                    if (100000 + jA03 <= j) {
                        j4 = jA03;
                    }
                } else if (j4 == -9223372036854775807L) {
                    return new C53681QWo(jA03, jB6d, -1);
                }
                return new C53681QWo(-9223372036854775807L, jB6d + j3, zA03 ? 1 : 0);
            }
            c6oj.A0X(i3);
            j2 = i3;
        }
        return j4 != -9223372036854775807L ? new C53681QWo(j4, jB6d + j2, -2) : C53681QWo.A03;
    }
}
