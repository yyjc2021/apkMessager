package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.58k */
/* loaded from: classes4.dex */
public final class C1086358k implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1086458l c1086458l = (C1086458l) interfaceC163557ke;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c1086458l, 2);
        C5CM c5cm = new C5CM(c41681s6, new C5CL());
        C5CL c5cl = c5cm.A01;
        c5cl.A00 = fbUserSession;
        BitSet bitSet = c5cm.A02;
        bitSet.set(0);
        c5cl.A01 = c1086458l;
        bitSet.set(1);
        c5cm.A27(AbstractC10760Rg.A0W("two_line_list_item_view_tag", c1086458l.A00));
        AbstractC88894Cm.A05(bitSet, c5cm.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c5cm.A0D();
        }
        return c5cl;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1086458l.class;
    }
}
