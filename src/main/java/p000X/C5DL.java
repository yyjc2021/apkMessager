package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.5DL */
/* loaded from: classes4.dex */
public final class C5DL implements InterfaceC163597ki {
    @Override // p000X.InterfaceC163597ki
    public /* bridge */ /* synthetic */ C1GB AKj(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162287iU interfaceC162287iU, C5CG c5cg) {
        C5DM c5dm = (C5DM) interfaceC162287iU;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c5dm, 2);
        C24750yX.A0G(c5cg, 3);
        C53672aH c53672aH = new C53672aH(c41681s6, new C53662aG());
        C53662aG c53662aG = c53672aH.A01;
        c53662aG.A07 = fbUserSession;
        BitSet bitSet = c53672aH.A02;
        bitSet.set(zA0Q ? 1 : 0);
        c53662aG.A09 = c5dm.A00;
        bitSet.set(0);
        c53662aG.A00 = c5cg.A01;
        c53662aG.A05 = c5cg.A04;
        c53662aG.A02 = ((AbstractC88894Cm) c53672aH).A02.A02(c5cg.A02);
        bitSet.set(3);
        c53662aG.A01 = c5cg.A00;
        bitSet.set(2);
        c53662aG.A03 = c5cg.A03;
        c53662aG.A06 = AbstractC109225Ar.A00(C41681s6.A00(c41681s6));
        return c53672aH.A2N();
    }

    @Override // p000X.InterfaceC163597ki
    public Class BH9() {
        return C5DM.class;
    }
}
