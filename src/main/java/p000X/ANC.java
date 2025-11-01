package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes5.dex */
public final class ANC implements InterfaceC165467o1 {
    public InterfaceC21901AcL A00;
    public C71W A01;

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C1GB c1gbAKh;
        AbstractC93764aE.A0j(0, c44101wk, c1gb, interfaceC21908AcS);
        C9IU c9iu = (C9IU) ((C131016Ek) interfaceC21908AcS).A00.B09(AM6.A00);
        if (c9iu == null) {
            return c1gb;
        }
        AbstractC272018e.A05(67287);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c44101wk);
        C200949g7 c200949g7 = (C200949g7) c9iu.A00;
        InterfaceC22206Ahh interfaceC22206AhhA00 = C210159zQ.A00(c200949g7);
        if (interfaceC22206AhhA00 == null || (c1gbAKh = interfaceC22206AhhA00.AKh(fbUserSessionA09, c1gb, c44101wk)) == null) {
            return c1gb;
        }
        if (!c200949g7.A00().isAvatarType) {
            return c1gbAKh;
        }
        C2GO c2goA0e = AbstractC165607oQ.A0e(c1gbAKh, c44101wk);
        c2goA0e.A1l(AbstractC165607oQ.A0b(new C22829AsN(i, 14, fbUserSessionA09, this, c9iu)));
        return c2goA0e.A2N();
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
