package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes5.dex */
public final class ANG implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00 = EnumC149266xR.A0o;

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C1GB c1gbAJk;
        AbstractC93764aE.A0j(0, c44101wk, c1gb, interfaceC21908AcS);
        C9IU c9iu = (C9IU) ((C131016Ek) interfaceC21908AcS).A00.B09(AM6.A00);
        if (c9iu != null) {
            AbstractC272018e.A05(67287);
            FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c44101wk);
            InterfaceC22206Ahh interfaceC22206AhhA00 = C210159zQ.A00((C200949g7) c9iu.A00);
            if (interfaceC22206AhhA00 != null && (c1gbAJk = interfaceC22206AhhA00.AJk(fbUserSessionA09, c1gb, c44101wk)) != null) {
                return c1gbAJk;
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
