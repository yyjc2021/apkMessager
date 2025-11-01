package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.58w */
/* loaded from: classes4.dex */
public final class C1087558w implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1087658x c1087658x = (C1087658x) interfaceC163557ke;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c1087658x, 2);
        C25291Bts c25291Bts = new C25291Bts();
        C7KM c7km = new C7KM(c25291Bts, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7km.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7km.A02 = bitSetA1D;
        c7km.A01 = c25291Bts;
        c7km.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25291Bts.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25291Bts.A01 = c1087658x;
        AbstractC93744aC.A1G(c7km, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C25291Bts c25291Bts2 = c7km.A01;
        C24750yX.A0C(c25291Bts2);
        return c25291Bts2;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1087658x.class;
    }
}
