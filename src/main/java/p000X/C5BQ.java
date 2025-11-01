package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5BQ */
/* loaded from: classes4.dex */
public final class C5BQ implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5BR c5br = (C5BR) interfaceC162277iT;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c5br, 2);
        C154857Kw c154857Kw = new C154857Kw();
        C7KE c7ke = new C7KE(c154857Kw, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7ke.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7ke.A02 = bitSetA1D;
        c7ke.A01 = c154857Kw;
        c7ke.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c154857Kw.A00 = fbUserSession;
        bitSetA1D.set(0);
        c154857Kw.A01 = c5br;
        AbstractC93744aC.A1G(c7ke, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C154857Kw c154857Kw2 = c7ke.A01;
        C24750yX.A0C(c154857Kw2);
        return c154857Kw2;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5BR.class;
    }
}
