package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5BC */
/* loaded from: classes4.dex */
public final class C5BC implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5BD c5bd = (C5BD) interfaceC162277iT;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c5bd, 2);
        C25302BuQ c25302BuQ = new C25302BuQ();
        C7K9 c7k9 = new C7K9(c25302BuQ, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7k9.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7k9.A02 = bitSetA1D;
        c7k9.A01 = c25302BuQ;
        c7k9.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25302BuQ.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25302BuQ.A01 = c5bd;
        AbstractC93744aC.A1G(c7k9, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C25302BuQ c25302BuQ2 = c7k9.A01;
        C24750yX.A0C(c25302BuQ2);
        return c25302BuQ2;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5BD.class;
    }
}
