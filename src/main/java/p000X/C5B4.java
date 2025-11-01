package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5B4 */
/* loaded from: classes4.dex */
public final class C5B4 implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5B5 c5b5 = (C5B5) interfaceC162277iT;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c5b5, 2);
        C25305BuT c25305BuT = new C25305BuT();
        C7KC c7kc = new C7KC(c25305BuT, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7kc.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kc.A02 = bitSetA1D;
        c7kc.A01 = c25305BuT;
        c7kc.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25305BuT.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25305BuT.A01 = c5b5;
        AbstractC93744aC.A1G(c7kc, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C25305BuT c25305BuT2 = c7kc.A01;
        C24750yX.A0C(c25305BuT2);
        return c25305BuT2;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5B5.class;
    }
}
