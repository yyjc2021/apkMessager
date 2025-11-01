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

/* renamed from: X.LuL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46227LuL extends AbstractC42536KBi {
    public FbUserSession A00;

    @Override // p000X.AbstractC42536KBi
    public /* bridge */ /* synthetic */ View A01(ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 0);
        Context contextA0B = AbstractC93734aB.A0B(viewGroup);
        C46225LuD c46225LuD = new C46225LuD(contextA0B, null, 0);
        c46225LuD.A00 = C273318u.A01(contextA0B, 66203);
        M28 m28 = new M28(contextA0B);
        C273418w c273418wA01 = C273318u.A01(contextA0B, 66203);
        m28.A01 = c273418wA01;
        m28.A00 = C273318u.A00(131714);
        m28.A04 = AbstractC165627oS.A0o(c273418wA01);
        m28.A0T(C01932._name_removed__res_0x7f1e00e4);
        m28.A02 = (LithoView) AbstractC07540Bh.A02(m28, R.id._name_removed__res_0x7f0b033c);
        M28.A00(C1BN.A08(AbstractC272018e.A07(contextA0B, 65552)), m28);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c46225LuD.A02 = m28;
        LithoView lithoView = (LithoView) AbstractC22353AkE.A0G(m28, R.id._name_removed__res_0x7f0b033d);
        c46225LuD.A01 = lithoView;
        c46225LuD.A03 = AbstractC165627oS.A0o(c46225LuD.A00);
        c46225LuD.A0Z(c46225LuD.A02, lithoView);
        AbstractC44810L6p.A1I(AbstractC272018e.A07(contextA0B, 65552));
        C46225LuD.A00(c46225LuD);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46225LuD;
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean Bqr() {
        View view = super.A00;
        if (view != null) {
            return ((AbstractC39182Ii6) view).A0f();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CxQ(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        ((AbstractC39182Ii6) view).A0c(migColorScheme);
    }
}
