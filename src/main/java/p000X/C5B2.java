package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5B2 */
/* loaded from: classes4.dex */
public final class C5B2 implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5B3 c5b3 = (C5B3) interfaceC162277iT;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c5b3, 2);
        C25304BuS c25304BuS = new C25304BuS();
        C7KB c7kb = new C7KB(c25304BuS, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7kb.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kb.A02 = bitSetA1D;
        c7kb.A01 = c25304BuS;
        c7kb.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25304BuS.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25304BuS.A01 = c5b3;
        AbstractC93744aC.A1G(c7kb, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C25304BuS c25304BuS2 = c7kb.A01;
        C24750yX.A0C(c25304BuS2);
        return c25304BuS2;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5B3.class;
    }
}
