package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.58o */
/* loaded from: classes4.dex */
public final class C1086758o implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1086858p c1086858p = (C1086858p) interfaceC163557ke;
        AbstractC93764aE.A13(fbUserSession, c41681s6, c1086858p);
        C271918d c271918d = new C271918d(C41681s6.A00(c41681s6), 66203);
        C41321rL c41321rL = (C41321rL) C272118f.A01(66086);
        MigColorScheme migColorScheme = (MigColorScheme) c271918d.get();
        C41321rL.A00(c41321rL);
        boolean zA1X = C18N.A1X(C1CO.A08(), 2342164061584639087L);
        C41321rL.A00(c41321rL);
        C1BN.A0A();
        long jMin = Math.min(Math.max(10L, C18N.A0B(C1CO.A08(), 36602527347710237L)), 500L);
        C24750yX.A0G(migColorScheme, 3);
        C25255BtB c25255BtB = new C25255BtB();
        c25255BtB.A01 = fbUserSession;
        c25255BtB.A02 = c1086858p;
        c25255BtB.A03 = migColorScheme;
        c25255BtB.A04 = zA1X;
        c25255BtB.A00 = jMin;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25255BtB;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1086858p.class;
    }
}
