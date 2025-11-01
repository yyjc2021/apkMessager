package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import redex.C$StoreFenceHelper;

/* renamed from: X.5AH */
/* loaded from: classes4.dex */
public final class C5AH implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5AI c5ai = (C5AI) interfaceC163557ke;
        AbstractC93754aD.A1K(fbUserSession, c5ai);
        MigColorScheme migColorScheme = c5ai.A01;
        QuickPromotionDefinition.Creative creative = c5ai.A02;
        C33331bj c33331bj = C9N9.A04;
        C18O.A1M(migColorScheme, 3, creative);
        C9N9 c9n9 = new C9N9();
        c9n9.A00 = fbUserSession;
        c9n9.A01 = c5ai;
        c9n9.A02 = migColorScheme;
        c9n9.A03 = creative;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9n9;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5AI.class;
    }
}
