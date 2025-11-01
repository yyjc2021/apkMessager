package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5BG */
/* loaded from: classes4.dex */
public final class C5BG implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5BH c5bh = (C5BH) interfaceC162277iT;
        C18P.A1I(c41681s6, c5bh);
        BuL buL = new BuL();
        C7KJ c7kj = new C7KJ(buL, c41681s6, 0, 0);
        String[] strArr = {"model"};
        c7kj.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c7kj.A02 = bitSetA1D;
        c7kj.A01 = buL;
        c7kj.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        buL.A00 = c5bh;
        bitSetA1D.set(0);
        AbstractC88894Cm.A01(bitSetA1D, strArr);
        c7kj.A0D();
        BuL buL2 = c7kj.A01;
        C24750yX.A0C(buL2);
        return buL2;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5BH.class;
    }
}
