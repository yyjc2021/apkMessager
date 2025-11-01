package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes5.dex */
public final class ANJ implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final FbUserSession A01;

    @NeverInline
    public ANJ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = EnumC149266xR.A0m;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93764aE.A0j(0, c44101wk, c1gb, interfaceC21908AcS);
        if (!C166887qz.A00.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        C26u c26uA00 = C26D.A00(c44101wk);
        c26uA00.A2S(EnumC49622Gn.FLEX_END);
        c26uA00.A2P(c1gb);
        boolean z = AbstractC165607oQ.A0w(interfaceC21908AcS).A0F;
        FbUserSession fbUserSession = this.A01;
        C9K7 c9k7 = new C9K7();
        c9k7.A01 = z;
        c9k7.A00 = fbUserSession;
        return AbstractC165617oR.A0G(c26uA00, c9k7);
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
