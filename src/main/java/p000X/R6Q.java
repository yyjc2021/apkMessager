package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R6Q implements InterfaceC55801Rpv {
    public static final Q68 A02 = new Q68();
    public QYK A00;
    public boolean A01;

    @Override // p000X.InterfaceC55801Rpv
    public /* bridge */ /* synthetic */ InterfaceC56154Rwt ALZ() {
        QYK qyk = this.A00;
        boolean z = this.A01;
        C51785P2q c51785P2q = new C51785P2q(null);
        c51785P2q.A00 = qyk;
        c51785P2q.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51785P2q;
    }

    @Override // p000X.InterfaceC55801Rpv
    public Q68 Aus() {
        return A02;
    }
}
