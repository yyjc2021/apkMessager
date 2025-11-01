package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.58Z */
/* loaded from: classes4.dex */
public final class C58Z implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1085458a c1085458a = (C1085458a) interfaceC163557ke;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c1085458a, 2);
        C154807Kr c154807Kr = new C154807Kr();
        C154607Jx c154607Jx = new C154607Jx(c154807Kr, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c154607Jx.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c154607Jx.A02 = bitSetA1D;
        c154607Jx.A01 = c154807Kr;
        c154607Jx.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c154807Kr.A00 = fbUserSession;
        bitSetA1D.set(0);
        c154807Kr.A01 = c1085458a;
        AbstractC93744aC.A1G(c154607Jx, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C154807Kr c154807Kr2 = c154607Jx.A01;
        C24750yX.A0C(c154807Kr2);
        return c154807Kr2;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1085458a.class;
    }
}
