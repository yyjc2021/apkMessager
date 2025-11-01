package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R6T implements InterfaceC55802Rpw {
    @Override // p000X.InterfaceC55802Rpw
    public InterfaceC55974Rta AKP(InterfaceC55992Rtt interfaceC55992Rtt, int i, int i2, boolean z) {
        boolean z2 = false;
        try {
            if ((interfaceC55992Rtt.Akx().A00 & 32) != 0) {
                z2 = true;
            }
        } catch (UnsupportedOperationException unused) {
        }
        C54441R5z c54441R5z = new C54441R5z();
        QZg qZg = new QZg(i, i2, z2);
        c54441R5z.A00 = qZg;
        c54441R5z.A01 = qZg.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z) {
            qZg.A00();
        }
        return c54441R5z;
    }

    @Override // p000X.InterfaceC55802Rpw
    public QPw ALH() {
        return C53901QiH.A00();
    }
}
