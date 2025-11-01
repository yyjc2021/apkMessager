package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.58m */
/* loaded from: classes4.dex */
public final class C1086558m implements InterfaceC163577kg {
    public static C25292Btt A00(FbUserSession fbUserSession, C41681s6 c41681s6, C1086658n c1086658n) {
        C25292Btt c25292Btt = new C25292Btt();
        C7KQ c7kq = new C7KQ(c25292Btt, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "model"};
        c7kq.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kq.A02 = bitSetA1D;
        c7kq.A01 = c25292Btt;
        c7kq.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25292Btt.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25292Btt.A01 = c1086658n;
        AbstractC93744aC.A1F(c7kq, bitSetA1D, strArr, 1);
        return c7kq.A01;
    }

    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        return A00(fbUserSession, c41681s6, (C1086658n) interfaceC163557ke);
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1086658n.class;
    }
}
