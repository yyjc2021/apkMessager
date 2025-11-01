package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5BS */
/* loaded from: classes4.dex */
public final class C5BS implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C1083556v c1083556v = (C1083556v) interfaceC162277iT;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c1083556v, 2);
        C154827Kt c154827Kt = new C154827Kt();
        C7KP c7kp = new C7KP(c154827Kt, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7kp.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kp.A02 = bitSetA1D;
        c7kp.A01 = c154827Kt;
        c7kp.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c154827Kt.A00 = fbUserSession;
        bitSetA1D.set(0);
        c154827Kt.A01 = c1083556v;
        AbstractC93744aC.A1G(c7kp, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C154827Kt c154827Kt2 = c7kp.A01;
        C24750yX.A0C(c154827Kt2);
        return c154827Kt2;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C1083556v.class;
    }
}
