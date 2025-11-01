package p000X;

import android.view.View;

/* renamed from: X.Hcq */
/* loaded from: classes8.dex */
public final class C36760Hcq implements C4FA {
    public final C2G5 A00;
    public final boolean A01;

    public C36760Hcq(C2G5 c2g5, boolean z) {
        C24750yX.A0G(c2g5, 1);
        this.A00 = c2g5;
        this.A01 = z;
    }

    @Override // p000X.C4FA
    /* renamed from: BX5 */
    public boolean isEquivalentTo(C4FA c4fa) {
        return AbstractC114055Wq.A00(this, c4fa);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        long jA04;
        int iMax;
        C24750yX.A0G(c2hh, 0);
        if (!this.A01) {
            jA04 = AbstractC49512Gc.A04(0, C49502Gb.A01(j), 0, Integer.MAX_VALUE);
        } else if (C49502Gb.A05(j)) {
            int iA00 = AbstractC49512Gc.A00(j);
            int iA002 = C49502Gb.A00(j);
            int iMin = Math.min(iA00, iA002);
            if (iMin != iA002) {
                AbstractC82113rT.A00(C1HA.A02, "SizeConstraintViolation", new C29705Dwy(j, this, 2), -1);
            }
            jA04 = AbstractC36439HSu.A0B(j, iMin, Integer.MAX_VALUE);
        } else {
            jA04 = AbstractC36439HSu.A0B(j, 0, C49502Gb.A00(j));
        }
        int iA03 = C49502Gb.A03(jA04);
        int iA01 = C49502Gb.A01(jA04);
        int iA032 = AbstractC49512Gc.A03(j);
        int i = AbstractC44311x6.A00;
        C03R c03rA02 = AbstractC53732aN.A02(iA03, iA01, View.MeasureSpec.getMode(iA032));
        int iA04 = AbstractC22357AkI.A04(c03rA02);
        int iA042 = AbstractC22356AkH.A04(c03rA02);
        C4A7 c4a7A00 = C2H7.A00((int) jA04);
        C2HB c2hbA00 = C2y1.A00((C2HB) c2hh.A02, this.A00, AbstractC49512Gc.A04(iA04, iA042, c4a7A00.A02(jA04), c4a7A00.A00(jA04)));
        int iA033 = C49502Gb.A03(j);
        C2I8 c2i8 = c2hbA00.A09;
        int iMax2 = Math.max(iA033, c2i8.A03);
        if (C49502Gb.A07(j)) {
            iMax = C49502Gb.A00(j);
        } else {
            iMax = Math.max(C49502Gb.A02(j), C49502Gb.A05(j) ? Math.min(C49502Gb.A00(j), c2i8.A00) : c2i8.A00);
        }
        c2hbA00.A01();
        return new C2HS(iMax2, iMax, c2hbA00);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC114055Wq.A00(this, (C4FA) obj);
    }
}
