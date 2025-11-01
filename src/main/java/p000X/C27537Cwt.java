package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cwt */
/* loaded from: classes6.dex */
public final class C27537Cwt {
    public LithoView A00;
    public InterfaceC82763se A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;

    public final void A00(AbstractC89334Eq abstractC89334Eq, FbUserSession fbUserSession, List list, boolean z) {
        String str;
        C24750yX.A0G(abstractC89334Eq, 1);
        MigColorScheme migColorScheme = this.A02;
        if (migColorScheme == null) {
            str = "colorScheme";
        } else {
            InterfaceC36401HRb interfaceC36401HRb = this.A03;
            if (interfaceC36401HRb == null) {
                str = "migOnUpListener";
            } else {
                InterfaceC82763se interfaceC82763se = this.A01;
                if (interfaceC82763se == null) {
                    str = "searchEditTextHandler";
                } else {
                    C24676Bjd c24676Bjd = new C24676Bjd();
                    c24676Bjd.A01 = fbUserSession;
                    c24676Bjd.A03 = migColorScheme;
                    c24676Bjd.A04 = interfaceC36401HRb;
                    c24676Bjd.A00 = abstractC89334Eq;
                    c24676Bjd.A02 = interfaceC82763se;
                    c24676Bjd.A06 = z;
                    c24676Bjd.A05 = list;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    LithoView lithoView = this.A00;
                    if (lithoView != null) {
                        lithoView.A11(c24676Bjd);
                        return;
                    }
                    str = "lithoView";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
