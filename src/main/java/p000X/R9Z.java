package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public final class R9Z implements InterfaceC55986Rtn {
    public final InterfaceC55986Rtn A00;
    public final C52709Ps1 A01;

    public R9Z(C52709Ps1 c52709Ps1) {
        C24750yX.A0G(c52709Ps1, 1);
        this.A00 = c52709Ps1.A06;
        this.A01 = c52709Ps1;
    }

    @Override // p000X.InterfaceC55986Rtn
    public C6L5 AYf() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55986Rtn
    public C116065d4 AZy(InterfaceC1518278m interfaceC1518278m, C132016Je c132016Je) {
        return this.A00.AZy(interfaceC1518278m, c132016Je);
    }

    @Override // p000X.InterfaceC55986Rtn
    public InterfaceC56114RwE Ab5() {
        return this.A00.Ab5();
    }

    @Override // p000X.InterfaceC55986Rtn
    public C116065d4 AiO() {
        return this.A00.AiO();
    }

    @Override // p000X.InterfaceC55986Rtn
    public InterfaceC164887mv Awc(C132016Je c132016Je, C115285bb c115285bb, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, boolean z) {
        AbstractC93764aE.A0j(0, c115285bb, atomicBoolean, atomicBoolean2);
        InterfaceC164887mv interfaceC164887mvAwc = this.A00.Awc(c132016Je, c115285bb, atomicBoolean, atomicBoolean2, z);
        C24750yX.A0C(interfaceC164887mvAwc);
        return interfaceC164887mvAwc;
    }

    @Override // p000X.InterfaceC55986Rtn
    public C6N5 Ayg(C132926Mt c132926Mt) {
        C6N5 c6n5 = this.A01.A07;
        if (c6n5 != null) {
            Object obj = c132926Mt.A09.get();
            C24750yX.A0C(obj);
            c6n5.A00.A00 = AnonymousClass001.A07(obj);
        }
        return c6n5;
    }

    @Override // p000X.InterfaceC55986Rtn
    public /* synthetic */ C53751QaI B9O() {
        return null;
    }

    @Override // p000X.InterfaceC55986Rtn
    public C116065d4 BNB(InterfaceC1518278m interfaceC1518278m, C132016Je c132016Je, C6NL c6nl) {
        return this.A00.BNB(interfaceC1518278m, c132016Je, c6nl);
    }

    @Override // p000X.InterfaceC55986Rtn
    public void D0K(boolean z) {
        this.A00.D0K(z);
    }
}
