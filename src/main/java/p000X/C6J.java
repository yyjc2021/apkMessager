package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class C6J extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "AccessibilitySettingFragment";
    public C27357CtL A00;
    public FbUserSession A01;
    public C0M4 A02;
    public final C273418w A03 = C273318u.A00(67730);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A01 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A02 = AbstractC29061Hl.A02(fbUserSessionA0L, 82387);
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132017791;
        this.A00 = c27605CyS.A00();
    }

    @Override // p000X.AbstractC25831CFz
    public void A1b() {
        AbstractC22359AkK.A1C(this);
        C0M4 c0m4 = this.A02;
        if (c0m4 == null) {
            throw AnonymousClass001.A0O();
        }
        D8L d8l = (D8L) c0m4.get();
        if (this.A01 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8l.A00), C18M.A00(1873));
        if (c62112rgA0A.isSampled()) {
            D8L.A01(c62112rgA0A, d8l);
            C62112rg.A07(c62112rgA0A, "setting_value", D8L.A00(migColorSchemeA0k));
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -770220554);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(1010296373, iA05);
        return lithoViewA08;
    }
}
