package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import redex.C$StoreFenceHelper;

/* renamed from: X.5AJ */
/* loaded from: classes4.dex */
public final class C5AJ implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5AK c5ak = (C5AK) interfaceC163557ke;
        AbstractC93754aD.A1K(fbUserSession, c5ak);
        MigColorScheme migColorScheme = c5ak.A01;
        QuickPromotionDefinition.Creative creative = c5ak.A02;
        C18O.A1M(migColorScheme, 3, creative);
        C195739Ku c195739Ku = new C195739Ku();
        c195739Ku.A00 = fbUserSession;
        c195739Ku.A01 = c5ak;
        c195739Ku.A02 = migColorScheme;
        c195739Ku.A03 = creative;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195739Ku;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5AK.class;
    }
}
