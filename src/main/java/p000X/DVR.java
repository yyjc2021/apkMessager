package p000X;

import android.view.View;

/* loaded from: classes6.dex */
public final class DVR implements C4FA {
    public C2TK A00;

    @Override // p000X.C4FA
    /* renamed from: BX5 */
    public boolean isEquivalentTo(C4FA c4fa) {
        return AbstractC22359AkK.A1Z(c4fa, this);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        C24750yX.A0G(c2hh, 0);
        View viewAJp = this.A00.AJp(c2hh.A00.A04);
        viewAJp.measure(AbstractC49512Gc.A03(j), AbstractC49512Gc.A02(j));
        return new C2HS(viewAJp.getMeasuredWidth(), viewAJp.getMeasuredHeight(), null);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC22359AkK.A1Z(obj, this);
    }
}
