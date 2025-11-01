package p000X;

import java.util.List;

/* renamed from: X.70e */
/* loaded from: classes4.dex */
public final class C1508570e implements InterfaceC22152Agc {
    public final InterfaceC21903AcN A00;
    public final InterfaceC44631Kzp A01;
    public final C0K4 A02;

    public C1508570e(InterfaceC21903AcN interfaceC21903AcN, InterfaceC44631Kzp interfaceC44631Kzp, C0K4 c0k4) {
        this.A00 = interfaceC21903AcN;
        this.A01 = interfaceC44631Kzp;
        this.A02 = c0k4;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C24750yX.A0G(list, 4);
        C0K4 c0k4 = this.A02;
        if (c0k4.isInitialized() || this.A01.BZY(interfaceC21908AcS, i)) {
            return ((InterfaceC22152Agc) c0k4.getValue()).Cq3(c44101wk, c6ba, interfaceC21908AcS, list, i);
        }
        return null;
    }
}
