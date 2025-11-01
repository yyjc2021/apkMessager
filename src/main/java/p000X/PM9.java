package p000X;

import android.util.Log;
import java.util.List;

/* loaded from: classes10.dex */
public class PM9 extends AbstractC54000QlN implements InterfaceC56096Rvl {
    public PMD A00;

    @Override // p000X.InterfaceC56096Rvl
    public long Aag(long j, long j2) {
        long jA01 = this.A00.A01(j);
        return jA01 == -1 ? (int) (r4.A04((j2 - r4.A04) + r4.A01, j) - r4.A03(j, j2)) : jA01;
    }

    @Override // p000X.InterfaceC56096Rvl
    public long Akt(long j, long j2) {
        return this.A00.A05(j, j2);
    }

    @Override // p000X.InterfaceC56096Rvl
    public long Aou(long j, long j2) {
        return this.A00.A03(j, j2);
    }

    @Override // p000X.InterfaceC56096Rvl
    public long Aow() {
        return this.A00.A05;
    }

    @Override // p000X.InterfaceC56096Rvl
    public long B23(long j, long j2) {
        PMD pmd = this.A00;
        if (pmd.A07 != null) {
            return -9223372036854775807L;
        }
        long jA03 = pmd.A03(j, j2);
        long jA01 = pmd.A01(j);
        if (jA01 == -1) {
            jA01 = (int) (pmd.A04((j2 - pmd.A04) + pmd.A01, j) - pmd.A03(j, j2));
        }
        long j3 = jA03 + jA01;
        return (pmd.A02(j3) + pmd.A05(j3, j)) - pmd.A01;
    }

    @Override // p000X.InterfaceC56096Rvl
    public int B6o(long j) {
        return this.A00.A00(j);
    }

    @Override // p000X.InterfaceC56096Rvl
    public long BCc(long j) {
        return this.A00.A01(j);
    }

    @Override // p000X.InterfaceC56096Rvl
    public long BCe(long j, long j2) {
        return this.A00.A04(j, j2);
    }

    @Override // p000X.InterfaceC56096Rvl
    public long BCf(long j) {
        int i;
        long j2;
        long j3;
        PMD pmd = this.A00;
        if (!(pmd instanceof PMB)) {
            return -1L;
        }
        PMB pmb = (PMB) pmd;
        long jA01 = pmb.A01(-9223372036854775807L);
        long j4 = pmb.A05;
        if (jA01 <= 0 || j4 < 0) {
            return -1L;
        }
        List list = pmb.A07;
        if (jA01 == list.size()) {
            j3 = ((j4 + jA01) - 1) + j;
            i = pmb.A00.A01;
        } else {
            i = ((C52873Put) list.get(list.size() - 1)).A00;
            if (j < i) {
                C52873Put c52873Put = (C52873Put) list.get(0);
                if (j < c52873Put.A00 - (c52873Put.A02 - 1)) {
                    return -1L;
                }
                int iA05 = AbstractC22353AkE.A05(list, 1);
                int i2 = 0;
                while (i2 <= iA05) {
                    int i3 = (i2 + iA05) / 2;
                    C52873Put c52873Put2 = (C52873Put) list.get(i3);
                    int i4 = c52873Put2.A00;
                    int i5 = i4 + 1;
                    int i6 = i4 - (c52873Put2.A02 - 1);
                    if (i5 <= j) {
                        i2 = i3 + 1;
                    } else {
                        if (i5 <= j || i3 == 0 || i6 <= j) {
                            if (i5 <= j || (i3 != 0 && i6 > j)) {
                                throw new IndexOutOfBoundsException("Segment Index out of Segment Timeline bounds");
                            }
                            j2 = c52873Put2.A00 - j;
                            if (j2 >= c52873Put2.A02) {
                                return -1L;
                            }
                            j3 = j4 + c52873Put2.A01 + (r9 - 1);
                            return j3 - j2;
                        }
                        iA05 = i3 - 1;
                    }
                }
                Log.w("SegmentTemplate", String.format("Search Fail; Index: %d, Start predicted num: %d, End predicted num: %d, Segment Timeline Size: %d", Long.valueOf(j), Integer.valueOf(list.size() > 0 ? ((C52873Put) list.get(0)).A00 : -1), Integer.valueOf(list.size() > 0 ? ((C52873Put) AbstractC50864Ofz.A0z(list)).A00 : -1), Integer.valueOf(list.size())));
                return -1L;
            }
            j3 = ((j4 + jA01) - 1) + j;
        }
        j2 = i;
        return j3 - j2;
    }

    @Override // p000X.InterfaceC56096Rvl
    public C53607QRo BCg(long j) {
        long j2;
        C52773Pt9 c52773Pt9;
        long jA00 = j;
        PMD pmd = this.A00;
        if (!(pmd instanceof PMB)) {
            PMA pma = (PMA) pmd;
            return (C53607QRo) pma.A00.get((int) (j - pma.A05));
        }
        PMB pmb = (PMB) pmd;
        if (pmb.A07 != null) {
            C52612PqJ c52612PqJ = pmb.A00;
            j2 = 0;
            if ((c52612PqJ != null && pmb.A03) || (pmb.A06((int) (j - pmb.A05)).A05 && c52612PqJ != null)) {
                jA00 = pmb.A00(j);
                c52773Pt9 = c52612PqJ.A03;
                C132756Mc c132756Mc = this.A03;
                return new C53607QRo(c52773Pt9.A00(c132756Mc.A0Y, c132756Mc.A05, jA00, j2), 0L, -1L);
            }
            j2 = pmb.A06((int) (j - pmb.A05)).A04;
        } else {
            j2 = (j - pmb.A05) * ((PMD) pmb).A02;
        }
        c52773Pt9 = pmb.A02;
        C132756Mc c132756Mc2 = this.A03;
        return new C53607QRo(c52773Pt9.A00(c132756Mc2.A0Y, c132756Mc2.A05, jA00, j2), 0L, -1L);
    }

    @Override // p000X.InterfaceC56096Rvl
    public long BJk(long j) {
        return this.A00.A02(j);
    }

    @Override // p000X.InterfaceC56096Rvl
    public boolean BXI() {
        PMD pmd = this.A00;
        return (pmd instanceof PMA) || pmd.A07 != null;
    }
}
