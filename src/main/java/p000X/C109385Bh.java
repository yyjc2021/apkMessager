package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.5Bh */
/* loaded from: classes4.dex */
public final class C109385Bh implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C196809Oz c196809Oz = new C196809Oz();
        C7KL c7kl = new C7KL(c196809Oz, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "model"};
        c7kl.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kl.A02 = bitSetA1D;
        c7kl.A01 = c196809Oz;
        c7kl.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c196809Oz.A00 = fbUserSession;
        bitSetA1D.set(0);
        AbstractC93744aC.A1G(c7kl, bitSetA1D, strArr, 1, 2);
        return c7kl.A01;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return AbstractC109395Bi.class;
    }
}
