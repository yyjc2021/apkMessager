package p000X;

/* renamed from: X.Nll, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49306Nll implements InterfaceC90424Jx {
    public N3K A00;
    public final C273418w A01 = C273518x.A00(67668);

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(3);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        C24750yX.A0G(c4gi, 0);
        if (c4gi.AVp() == 3) {
            C49300Nlf c49300Nlf = (C49300Nlf) c4gi;
            C24750yX.A0G(c49300Nlf, 0);
            int iIntValue = c49300Nlf.A00.intValue();
            if (iIntValue == 0) {
                N3K n3k = this.A00;
                if (n3k != null) {
                    n3k.A08 = true;
                    return;
                }
                return;
            }
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            N3K n3k2 = this.A00;
            if (n3k2 != null) {
                n3k2.A02(null);
            }
        }
    }
}
