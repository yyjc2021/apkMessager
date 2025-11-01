package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Ca */
/* loaded from: classes4.dex */
public final class C109575Ca implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C109585Cb c109585Cb = (C109585Cb) e7d;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c109585Cb, 2);
        C25290Btr c25290Btr = new C25290Btr();
        C7KH c7kh = new C7KH(c25290Btr, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7kh.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kh.A02 = bitSetA1D;
        c7kh.A01 = c25290Btr;
        c7kh.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25290Btr.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25290Btr.A01 = c109585Cb;
        AbstractC93744aC.A1G(c7kh, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C25290Btr c25290Btr2 = c7kh.A01;
        C24750yX.A0C(c25290Btr2);
        return c25290Btr2;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C109585Cb.class;
    }
}
