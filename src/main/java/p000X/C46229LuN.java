package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* renamed from: X.LuN, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46229LuN extends AbstractC42536KBi {
    @Override // p000X.AbstractC42536KBi
    public /* bridge */ /* synthetic */ View A01(ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 0);
        Context contextA0B = AbstractC93734aB.A0B(viewGroup);
        C46226LuE c46226LuE = new C46226LuE(contextA0B, null, 0);
        c46226LuE.A02 = C273318u.A01(contextA0B, 66203);
        FbUserSession fbUserSessionA0B = AbstractC22362AkN.A0B(contextA0B);
        c46226LuE.A01 = fbUserSessionA0B;
        C24750yX.A0G(fbUserSessionA0B, 1);
        M27 m27 = new M27(contextA0B);
        m27.A00 = fbUserSessionA0B;
        m27.A02 = (MigColorScheme) AbstractC22352AkD.A0J(contextA0B, 66203).get();
        m27.A0T(C01932._name_removed__res_0x7f1e00e5);
        m27.A01 = (LithoView) AbstractC07540Bh.A02(m27, R.id._name_removed__res_0x7f0b033e);
        M27.A00(fbUserSessionA0B, m27);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c46226LuE.A05 = m27;
        LithoView lithoView = (LithoView) AbstractC22353AkE.A0G(m27, R.id._name_removed__res_0x7f0b033f);
        c46226LuE.A03 = lithoView;
        c46226LuE.A06 = AbstractC165627oS.A0o(c46226LuE.A02);
        C46226LuE.A01(c46226LuE);
        M27 m272 = c46226LuE.A05;
        m272.A03 = new C188458uW(c46226LuE, 46);
        c46226LuE.A0Z(m272, lithoView);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46226LuE;
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean Bqr() {
        View view = this.A00;
        if (view != null) {
            return ((AbstractC39182Ii6) view).A0f();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CxQ(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        View view = this.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        ((AbstractC39182Ii6) view).A0c(migColorScheme);
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean D84() {
        return true;
    }
}
