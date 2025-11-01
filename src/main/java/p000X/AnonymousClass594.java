package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.594 */
/* loaded from: classes4.dex */
public final class AnonymousClass594 implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        AnonymousClass595 anonymousClass595 = (AnonymousClass595) interfaceC163557ke;
        AbstractC93764aE.A13(fbUserSession, c41681s6, anonymousClass595);
        C271918d c271918d = new C271918d(C41681s6.A00(c41681s6), 66203);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C29T c29t = C25234Bsl.A06;
        return new C25234Bsl(fbUserSession, c45761zkA0O, anonymousClass595.A00, (MigColorScheme) c271918d.get(), null);
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return AnonymousClass595.class;
    }
}
