package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes5.dex */
public final class ANQ implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final C166317pp A01;
    public final boolean A02;

    @NeverInline
    public ANQ(C166317pp c166317pp, boolean z) {
        C24750yX.A0G(c166317pp, 1);
        this.A01 = c166317pp;
        this.A02 = z;
        this.A00 = EnumC149266xR.A0G;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C18O.A1L(c1gb, 2, interfaceC21908AcS);
        if (!new C7sG().BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        AbstractC165637oT.A12(c44101wk.A0C);
        InterfaceC118405he interfaceC118405heB09 = abstractC187088rA.B09(C6RH.A00);
        if (interfaceC118405heB09 == null) {
            throw C18N.A0j();
        }
        C1GB c1gbA00 = C2YR.A00(c44101wk, (C2YN) C166317pp.A01.getValue(), interfaceC118405heB09, abstractC187088rA);
        C6ER c6er = c131016Ek.A01.A02;
        float fA00 = this.A02 ? 12.0f : (c6er == C6ER.A02 || c6er == C6ER.A04) ? 0.0f : (EnumC45451zD.A04.A00() * 2) + 28;
        C23950we c23950we = new C23950we();
        C23950we c23950we2 = new C23950we();
        C26u c26uA01 = C26D.A01(c44101wk, null, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
        anonymousClass273A01.A2P(c1gb);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        anonymousClass273A01.A1t(anonymousClass277, fA00);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c44101wk, null);
        anonymousClass273A012.A2P(c1gbA00);
        anonymousClass273A012.A0s(2.0f);
        anonymousClass273A012.A1s(anonymousClass277, fA00 - 60.0f);
        anonymousClass273A012.A0t(8.0f - 20.0f);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(anonymousClass273A012, C61692qy.A01(null, C0RG.A02, C187128rE.A00(c23950we2, c23950we, 36), 2));
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A012);
        c26uA01.A0K();
        return c26uA01.A00;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
