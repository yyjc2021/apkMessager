package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5BI */
/* loaded from: classes4.dex */
public final class C5BI implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5BJ c5bj = (C5BJ) interfaceC162277iT;
        C18P.A1I(c41681s6, c5bj);
        C25282Btj c25282Btj = new C25282Btj();
        C7KI c7ki = new C7KI(c25282Btj, c41681s6, 0, 0);
        String[] strArr = {"model"};
        c7ki.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c7ki.A02 = bitSetA1D;
        c7ki.A01 = c25282Btj;
        c7ki.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25282Btj.A00 = c5bj;
        bitSetA1D.set(0);
        AbstractC88894Cm.A01(bitSetA1D, strArr);
        c7ki.A0D();
        C25282Btj c25282Btj2 = c7ki.A01;
        C24750yX.A0C(c25282Btj2);
        return c25282Btj2;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5BJ.class;
    }
}
