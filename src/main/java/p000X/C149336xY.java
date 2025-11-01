package p000X;

import java.util.List;

/* renamed from: X.6xY */
/* loaded from: classes4.dex */
public final class C149336xY implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final InterfaceC44631Kzp A01;
    public final C0K4 A02;

    public C149336xY(InterfaceC21901AcL interfaceC21901AcL, InterfaceC44631Kzp interfaceC44631Kzp, C0K4 c0k4) {
        this.A00 = interfaceC21901AcL;
        this.A01 = interfaceC44631Kzp;
        this.A02 = c0k4;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        C0K4 c0k4 = this.A02;
        return (c0k4.isInitialized() || this.A01.BZY(interfaceC21908AcS, i)) ? ((InterfaceC165467o1) c0k4.getValue()).ANG(c1gb, c44101wk, c6ba, interfaceC21908AcS, list, i) : c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
