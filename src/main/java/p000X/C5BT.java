package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5BT */
/* loaded from: classes4.dex */
public final class C5BT implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C154797Kq c154797Kq = new C154797Kq();
        C154537Jq c154537Jq = new C154537Jq(c154797Kq, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "model"};
        c154537Jq.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c154537Jq.A02 = bitSetA1D;
        c154537Jq.A01 = c154797Kq;
        c154537Jq.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c154797Kq.A00 = fbUserSession;
        bitSetA1D.set(0);
        c154797Kq.A01 = (C5BU) interfaceC162277iT;
        AbstractC93744aC.A1F(c154537Jq, bitSetA1D, strArr, 1);
        return c154537Jq.A01;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5BU.class;
    }
}
