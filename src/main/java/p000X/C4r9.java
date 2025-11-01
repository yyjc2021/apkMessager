package p000X;

import android.net.ConnectivityManager;

/* renamed from: X.4r9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C4r9 implements OXT {
    public final ConnectivityManager A00;

    public C4r9(ConnectivityManager connectivityManager) {
        C24750yX.A0G(connectivityManager, 1);
        this.A00 = connectivityManager;
    }

    @Override // p000X.OXT
    public boolean BRG(C101824pG c101824pG) {
        C24750yX.A0G(c101824pG, 0);
        return c101824pG.A0B.A02.A00 != null;
    }

    @Override // p000X.OXT
    public boolean BWG(C101824pG c101824pG) {
        if (BRG(c101824pG)) {
            throw AnonymousClass001.A0P("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        }
        return false;
    }

    @Override // p000X.OXT
    public C0G7 DFR(C101884pM c101884pM) {
        C24750yX.A0G(c101884pM, 0);
        return C0G6.A00(new C22389Akp(this, c101884pM, (InterfaceC09350Kg) null, 20, 42));
    }
}
