package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.5Df */
/* loaded from: classes4.dex */
public final class C109885Df implements InterfaceC163607kj {
    @Override // p000X.InterfaceC163607kj
    public /* bridge */ /* synthetic */ C1GB AKk(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162297iV interfaceC162297iV, C5CH c5ch) {
        C109895Dg c109895Dg = (C109895Dg) interfaceC162297iV;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c109895Dg, 2);
        C24750yX.A0G(c5ch, 3);
        C53672aH c53672aH = new C53672aH(c41681s6, new C53662aG());
        C53662aG c53662aG = c53672aH.A01;
        c53662aG.A07 = fbUserSession;
        BitSet bitSet = c53672aH.A02;
        bitSet.set(zA0Q ? 1 : 0);
        c53662aG.A09 = new C53062Yh(c109895Dg.A00, null);
        bitSet.set(0);
        c53662aG.A02 = ((AbstractC88894Cm) c53672aH).A02.A02(c5ch.A01);
        bitSet.set(3);
        c53662aG.A01 = c5ch.A00;
        bitSet.set(2);
        c53662aG.A06 = AbstractC109225Ar.A00(C41681s6.A00(c41681s6));
        return c53672aH.A2N();
    }

    @Override // p000X.InterfaceC163607kj
    public Class BH9() {
        return C109895Dg.class;
    }
}
