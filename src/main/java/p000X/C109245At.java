package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5At */
/* loaded from: classes4.dex */
public final class C109245At implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C25308BuW c25308BuW = new C25308BuW();
        C7KN c7kn = new C7KN(c25308BuW, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "model"};
        c7kn.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kn.A02 = bitSetA1D;
        c7kn.A01 = c25308BuW;
        c7kn.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25308BuW.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25308BuW.A01 = (C109255Au) interfaceC162277iT;
        AbstractC93744aC.A1F(c7kn, bitSetA1D, strArr, 1);
        return c7kn.A01;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C109255Au.class;
    }
}
