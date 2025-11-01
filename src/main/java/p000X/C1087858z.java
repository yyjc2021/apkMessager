package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.58z */
/* loaded from: classes4.dex */
public final class C1087858z implements InterfaceC163577kg {
    public static C5CD A00(FbUserSession fbUserSession, C41681s6 c41681s6, AnonymousClass574 anonymousClass574) {
        C5CE c5ce = new C5CE(c41681s6, new C5CD());
        C5CD c5cd = c5ce.A01;
        c5cd.A00 = fbUserSession;
        BitSet bitSet = c5ce.A02;
        bitSet.set(0);
        c5cd.A01 = anonymousClass574;
        bitSet.set(1);
        AbstractC88894Cm.A05(bitSet, c5ce.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c5ce.A0D();
        }
        return c5cd;
    }

    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        return A00(fbUserSession, c41681s6, (AnonymousClass574) interfaceC163557ke);
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return AnonymousClass574.class;
    }
}
