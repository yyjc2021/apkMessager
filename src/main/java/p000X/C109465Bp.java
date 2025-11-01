package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Bp */
/* loaded from: classes4.dex */
public final class C109465Bp implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C9P1 c9p1 = new C9P1();
        C7K7 c7k7 = new C7K7(c9p1, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "model"};
        c7k7.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7k7.A02 = bitSetA1D;
        c7k7.A01 = c9p1;
        c7k7.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9p1.A00 = fbUserSession;
        bitSetA1D.set(0);
        c9p1.A01 = (AnonymousClass579) interfaceC162277iT;
        AbstractC93744aC.A1F(c7k7, bitSetA1D, strArr, 1);
        return c7k7.A01;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return AnonymousClass579.class;
    }
}
