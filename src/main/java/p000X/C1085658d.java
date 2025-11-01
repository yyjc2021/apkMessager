package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.58d */
/* loaded from: classes4.dex */
public final class C1085658d implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1085758e c1085758e = (C1085758e) interfaceC163557ke;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c1085758e, 2);
        IHP ihpA05 = C38655ITw.A05(c41681s6);
        C38655ITw c38655ITw = ihpA05.A01;
        c38655ITw.A00 = fbUserSession;
        BitSet bitSet = ihpA05.A02;
        bitSet.set(0);
        c38655ITw.A03 = c1085758e.A02;
        bitSet.set(zA0Q ? 1 : 0);
        c38655ITw.A04 = c1085758e.A03;
        c38655ITw.A02 = c1085758e.A01;
        c38655ITw.A01 = c1085758e.A00;
        ihpA05.A0T();
        AbstractC88894Cm.A05(bitSet, ihpA05.A03, 2);
        ihpA05.A0D();
        C38655ITw c38655ITw2 = ihpA05.A01;
        C24750yX.A0C(c38655ITw2);
        return c38655ITw2;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1085758e.class;
    }
}
