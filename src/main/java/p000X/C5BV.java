package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5BV */
/* loaded from: classes4.dex */
public final class C5BV implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C25280Bth c25280Bth = new C25280Bth();
        C154527Jp c154527Jp = new C154527Jp(c25280Bth, c41681s6, 0, 0);
        String[] strArr = {"model"};
        c154527Jp.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c154527Jp.A02 = bitSetA1D;
        c154527Jp.A01 = c25280Bth;
        c154527Jp.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25280Bth.A00 = (C5BW) interfaceC162277iT;
        bitSetA1D.set(0);
        AbstractC88894Cm.A01(bitSetA1D, strArr);
        c154527Jp.A0D();
        return c154527Jp.A01;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5BW.class;
    }
}
