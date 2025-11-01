package p000X;

import android.view.View;

/* renamed from: X.DVb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28333DVb implements C4FA {
    public static final C28333DVb A00 = new C28333DVb();

    @Override // p000X.C4FA
    /* renamed from: BX5 */
    public boolean isEquivalentTo(C4FA c4fa) {
        return AbstractC22359AkK.A1Z(c4fa, this);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        C24750yX.A0G(c2hh, 0);
        View viewAJp = AbstractC26626Cgr.A00.AJp(c2hh.A00.A04);
        viewAJp.measure(AbstractC49512Gc.A03(j), AbstractC49512Gc.A02(j));
        return AbstractC22356AkH.A0b(C2HJ.A00(Math.max(C49502Gb.A03(j), viewAJp.getMeasuredWidth()), Math.max(C49502Gb.A02(j), viewAJp.getMeasuredHeight())));
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC22359AkK.A1Z(obj, this);
    }
}
