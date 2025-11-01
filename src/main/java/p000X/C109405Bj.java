package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.5Bj */
/* loaded from: classes4.dex */
public final class C109405Bj implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C25307BuV c25307BuV = new C25307BuV();
        C7KK c7kk = new C7KK(c25307BuV, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "model"};
        c7kk.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kk.A02 = bitSetA1D;
        c7kk.A01 = c25307BuV;
        c7kk.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25307BuV.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25307BuV.A01 = (C109415Bk) interfaceC162277iT;
        AbstractC93744aC.A1F(c7kk, bitSetA1D, strArr, 1);
        return c7kk.A01;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C109415Bk.class;
    }
}
