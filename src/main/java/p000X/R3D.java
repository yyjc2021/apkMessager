package p000X;

/* loaded from: classes10.dex */
public final class R3D implements InterfaceC55638Rm1 {
    public final /* synthetic */ R6G A00;

    public R3D(R6G r6g) {
        this.A00 = r6g;
    }

    @Override // p000X.InterfaceC55638Rm1
    public final void D78(C8DN c8dn) {
        R6G r6g = this.A00;
        synchronized (r6g.A05) {
            InterfaceC55992Rtt interfaceC55992Rtt = r6g.A0F;
            if (interfaceC55992Rtt != null) {
                c8dn.A0C(interfaceC55992Rtt.Akx(), 1);
            }
        }
    }
}
