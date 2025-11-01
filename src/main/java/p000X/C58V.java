package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.58V */
/* loaded from: classes4.dex */
public final class C58V implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C58W c58w = (C58W) interfaceC163557ke;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c58w, 2);
        C25300BuO c25300BuO = new C25300BuO();
        C154597Jw c154597Jw = new C154597Jw(c25300BuO, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c154597Jw.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c154597Jw.A02 = bitSetA1D;
        c154597Jw.A01 = c25300BuO;
        c154597Jw.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25300BuO.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25300BuO.A01 = c58w;
        AbstractC93744aC.A1G(c154597Jw, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C25300BuO c25300BuO2 = c154597Jw.A01;
        C24750yX.A0C(c25300BuO2);
        return c25300BuO2;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C58W.class;
    }
}
