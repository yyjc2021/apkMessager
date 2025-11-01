package p000X;

import java.util.List;

/* renamed from: X.86S */
/* loaded from: classes5.dex */
public final class C86S implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00 = EnumC149266xR.A0Y;
    public final InterfaceC22181AhA A01;

    public C86S(InterfaceC22181AhA interfaceC22181AhA) {
        this.A01 = interfaceC22181AhA;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        InterfaceC22181AhA interfaceC22181AhA = this.A01;
        return !interfaceC22181AhA.BVO(interfaceC21908AcS) ? c1gb : new C9N7(AbstractC93764aE.A09(c44101wk), c1gb, interfaceC22181AhA, interfaceC21908AcS);
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
