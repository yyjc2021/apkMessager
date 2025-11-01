package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class KGH implements C4FA {
    public C2G5 A00;
    public boolean A01;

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
            jA04 = AbstractC49512Gc.A04(0, Integer.MAX_VALUE, 0, C49502Gb.A00(j));
        } else if (C49502Gb.A06(j)) {
            int iA01 = AbstractC49512Gc.A01(j);
            int iA012 = C49502Gb.A01(j);
            int iMin = Math.min(iA01, iA012);
            if (iMin != iA012) {
                AbstractC82113rT.A00(C1HA.A02, "SizeConstraintViolation", new C29705Dwy(j, this, 1), -1);
            }
            C4A7 c4a7A00 = C2H7.A00((int) j);
            jA04 = AbstractC49512Gc.A04(iMin, Integer.MAX_VALUE, c4a7A00.A02(j), c4a7A00.A00(j));
        } else {
            int iA013 = C49502Gb.A01(j);
            C4A7 c4a7A002 = C2H7.A00((int) j);
            jA04 = AbstractC49512Gc.A04(0, iA013, c4a7A002.A02(j), c4a7A002.A00(j));
        }
        int iA02 = C49502Gb.A02(jA04);
        int iA00 = C49502Gb.A00(jA04);
        int iA022 = AbstractC49512Gc.A02(j);
        int i = AbstractC44311x6.A00;
        C03R c03rA02 = AbstractC53732aN.A02(iA02, iA00, View.MeasureSpec.getMode(iA022));
        C2HB c2hbA00 = C2y1.A00((C2HB) c2hh.A02, this.A00, AbstractC36439HSu.A0B(jA04, AbstractC22357AkI.A04(c03rA02), AbstractC22356AkH.A04(c03rA02)));
        int iA023 = C49502Gb.A02(j);
        C2I8 c2i8 = c2hbA00.A09;
        int iMax2 = Math.max(iA023, c2i8.A00);
        if (C49502Gb.A08(j)) {
            iMax = C49502Gb.A01(j);
        } else {
            iMax = Math.max(C49502Gb.A03(j), C49502Gb.A06(j) ? Math.min(C49502Gb.A01(j), c2i8.A03) : c2i8.A03);
        }
        c2hbA00.A01();
        return new C2HS(iMax, iMax2, c2hbA00);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC114055Wq.A00(this, (C4FA) obj);
    }
}
