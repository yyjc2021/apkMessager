package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.58X */
/* loaded from: classes4.dex */
public final class C58X implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C58Y c58y = (C58Y) interfaceC163557ke;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c58y, 2);
        C25299BuN c25299BuN = new C25299BuN();
        C154587Jv c154587Jv = new C154587Jv(c25299BuN, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c154587Jv.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c154587Jv.A02 = bitSetA1D;
        c154587Jv.A01 = c25299BuN;
        c154587Jv.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25299BuN.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25299BuN.A01 = c58y;
        AbstractC93744aC.A1G(c154587Jv, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C25299BuN c25299BuN2 = c154587Jv.A01;
        C24750yX.A0C(c25299BuN2);
        return c25299BuN2;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C58Y.class;
    }
}
