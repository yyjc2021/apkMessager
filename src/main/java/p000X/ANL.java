package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANL implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final C206539qt A01;
    public final C166107pN A02;

    @NeverInline
    public ANL(C61Y c61y) {
        C24750yX.A0G(c61y, 1);
        this.A00 = EnumC149266xR.A0V;
        this.A02 = new C166107pN();
        this.A01 = new C206539qt(c61y);
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0J(c1gb, interfaceC21908AcS);
        if (!((C131016Ek) interfaceC21908AcS).A01.A05) {
            return c1gb;
        }
        C206539qt c206539qt = this.A01;
        C24750yX.A0G(c206539qt, 2);
        C24312Bdl c24312Bdl = new C24312Bdl();
        c24312Bdl.A01 = c1gb;
        c24312Bdl.A02 = c206539qt;
        c24312Bdl.A00 = 103.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24312Bdl;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
