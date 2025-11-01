package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5BM */
/* loaded from: classes4.dex */
public final class C5BM implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5BN c5bn = (C5BN) interfaceC162277iT;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c5bn, 2);
        C25289Btq c25289Btq = new C25289Btq();
        C7KG c7kg = new C7KG(c25289Btq, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7kg.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kg.A02 = bitSetA1D;
        c7kg.A01 = c25289Btq;
        c7kg.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25289Btq.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25289Btq.A01 = c5bn;
        AbstractC93744aC.A1G(c7kg, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C25289Btq c25289Btq2 = c7kg.A01;
        C24750yX.A0C(c25289Btq2);
        return c25289Btq2;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5BN.class;
    }
}
