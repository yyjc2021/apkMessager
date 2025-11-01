package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5B1 */
/* loaded from: classes4.dex */
public final class C5B1 implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        AnonymousClass576 anonymousClass576 = (AnonymousClass576) interfaceC162277iT;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(anonymousClass576, 2);
        C25303BuR c25303BuR = new C25303BuR();
        C7KA c7ka = new C7KA(c25303BuR, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7ka.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7ka.A02 = bitSetA1D;
        c7ka.A01 = c25303BuR;
        c7ka.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25303BuR.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25303BuR.A01 = anonymousClass576;
        AbstractC93744aC.A1G(c7ka, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C25303BuR c25303BuR2 = c7ka.A01;
        C24750yX.A0C(c25303BuR2);
        return c25303BuR2;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return AnonymousClass576.class;
    }
}
