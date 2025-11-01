package p000X;

import android.content.Context;

/* loaded from: classes8.dex */
public final class KGG implements C4FA {
    public Context A00;
    public C6J9 A01;

    @Override // p000X.C4FA
    public boolean BX5(C4FA c4fa) {
        return AbstractC114055Wq.A00(this, c4fa);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        C44301x5 c44301x5 = new C44301x5();
        AbstractC36439HSu.A1Q(c44301x5, this.A01, AbstractC49512Gc.A03(j), AbstractC49512Gc.A02(j));
        Context context = this.A00;
        int iA02 = (C0CS.A02(context, 14.0f) * 4) + (C0CS.A00(context, 20.0f) * 2);
        c44301x5.A00 = iA02;
        return new C2HS(c44301x5.A01, iA02, null);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC114055Wq.A00(this, (C4FA) obj);
    }
}
