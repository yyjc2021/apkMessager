package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes5.dex */
public final class ANK implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final C7q8 A01;
    public final C166057pI A02;

    @NeverInline
    public ANK(InterfaceC22270Aiq interfaceC22270Aiq, InterfaceC22290AjA interfaceC22290AjA) {
        C18P.A1I(interfaceC22290AjA, interfaceC22270Aiq);
        this.A00 = EnumC149266xR.A03;
        this.A01 = new C7q8();
        this.A02 = new C166057pI(C29W.A02, interfaceC22270Aiq, null, null, interfaceC22290AjA, null, false, false);
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC187088rA abstractC187088rA;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list, 5);
        if (this.A01.BZY(interfaceC21908AcS, i)) {
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
            C9IU c9iu = (C9IU) c131016Ek.A00.B09(C6A6.A00);
            if (c9iu != null && (abstractC187088rA = (AbstractC187088rA) c9iu.A00) != null) {
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                anonymousClass273A01.A0K();
                anonymousClass273A01.A2V();
                C26u c26uA01 = C26D.A01(c44101wk, null, 0);
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c44101wk, null);
                anonymousClass273A012.A0G();
                anonymousClass273A012.A2P(this.A02.Cq3(c44101wk, c6ba, new C131016Ek(abstractC187088rA, c131016Ek.A01), list, i));
                anonymousClass273A012.A11(4.0f);
                anonymousClass273A012.A0x(16.0f);
                AbstractC165607oQ.A1K(c26uA01, anonymousClass273A012);
                anonymousClass273A01.A2P(AbstractC165607oQ.A0X(c26uA01, c1gb));
                return anonymousClass273A01.A00;
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
