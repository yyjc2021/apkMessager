package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.O1n, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49861O1n implements OVC {
    public final /* synthetic */ M7Q A00;

    public C49861O1n(M7Q m7q) {
        this.A00 = m7q;
    }

    @Override // p000X.OVC
    public final void CQ7(Object obj, Throwable th) {
        MX4 mx4A01;
        M7Q m7q = this.A00;
        if (obj != null) {
            C46811MRb c46811MRb = new C46811MRb();
            c46811MRb.A00 = obj;
            c46811MRb.A01 = th;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mx4A01 = N6Z.A00(c46811MRb);
        } else {
            mx4A01 = N6Z.A01(th);
        }
        m7q.A04.set(mx4A01);
        ((AbstractC49868O1u) m7q).A00.notifyObservers(mx4A01);
    }
}
