package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.58y */
/* loaded from: classes4.dex */
public final class C1087758y implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        AnonymousClass578 anonymousClass578 = (AnonymousClass578) interfaceC163557ke;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(anonymousClass578, 2);
        C154837Ku c154837Ku = new C154837Ku();
        C7KS c7ks = new C7KS(c154837Ku, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7ks.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7ks.A02 = bitSetA1D;
        c7ks.A01 = c154837Ku;
        c7ks.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c154837Ku.A00 = fbUserSession;
        bitSetA1D.set(0);
        c154837Ku.A01 = anonymousClass578;
        AbstractC93744aC.A1G(c7ks, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C154837Ku c154837Ku2 = c7ks.A01;
        C24750yX.A0C(c154837Ku2);
        return c154837Ku2;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return AnonymousClass578.class;
    }
}
