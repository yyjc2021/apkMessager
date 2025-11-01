package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5B6 */
/* loaded from: classes4.dex */
public final class C5B6 implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5B7 c5b7 = (C5B7) interfaceC162277iT;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c5b7, 2);
        C154847Kv c154847Kv = new C154847Kv();
        C7KD c7kd = new C7KD(c154847Kv, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7kd.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kd.A02 = bitSetA1D;
        c7kd.A01 = c154847Kv;
        c7kd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c154847Kv.A00 = fbUserSession;
        bitSetA1D.set(0);
        c154847Kv.A01 = c5b7;
        AbstractC93744aC.A1G(c7kd, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C154847Kv c154847Kv2 = c7kd.A01;
        C24750yX.A0C(c154847Kv2);
        return c154847Kv2;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5B7.class;
    }
}
