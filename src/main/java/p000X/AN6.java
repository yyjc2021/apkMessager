package p000X;

import androidx.lifecycle.LifecycleOwner;
import java.util.List;

/* loaded from: classes5.dex */
public final class AN6 implements InterfaceC22152Agc {
    public final LifecycleOwner A00;
    public final AnonymousClass709 A01 = AnonymousClass709.A0Z;
    public final InterfaceC21904AcO A02;
    public final InterfaceC22290AjA A03;
    public final InterfaceC147926v3 A04;
    public final boolean A05;
    public final C0K4 A06;
    public final C0K4 A07;

    public AN6(LifecycleOwner lifecycleOwner, InterfaceC21904AcO interfaceC21904AcO, InterfaceC22290AjA interfaceC22290AjA, InterfaceC147926v3 interfaceC147926v3, boolean z) {
        this.A03 = interfaceC22290AjA;
        this.A04 = interfaceC147926v3;
        this.A05 = z;
        this.A00 = lifecycleOwner;
        this.A02 = interfaceC21904AcO;
        Integer num = C0RG.A01;
        this.A07 = AnonymousClass016.A00(num, new C187728sQ(this, 39));
        this.A06 = AnonymousClass016.A00(num, new C187728sQ(this, 38));
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93764aE.A13(c44101wk, c6ba, interfaceC21908AcS);
        C24750yX.A0G(list, 4);
        C21428AMi c21428AMi = (C21428AMi) this.A06.getValue();
        return (!C24750yX.areEqual(((C6EA) ((C131016Ek) interfaceC21908AcS).A00).A00.A0F, "text/json") || c21428AMi == null) ? ((AN0) this.A07.getValue()).Cq3(c44101wk, c6ba, interfaceC21908AcS, list, i) : c21428AMi.Cq3(c44101wk, c6ba, interfaceC21908AcS, list, i);
    }
}
