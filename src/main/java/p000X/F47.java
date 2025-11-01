package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F47 extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "M4AboutPreferenceFragment";
    public FbUserSession A00;
    public C34008Fzy A01;
    public final C273418w A02 = C273318u.A00(147643);
    public final C273418w A03 = C273318u.A00(147642);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        C273418w.A0G(this.A02);
        Context contextRequireContext = requireContext();
        C34008Fzy c34008Fzy = new C34008Fzy();
        c34008Fzy.A00 = contextRequireContext;
        c34008Fzy.A01 = AbstractC22354AkF.A09();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c34008Fzy;
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        String str;
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        Context context = getContext();
        if (lithoView == null || context == null) {
            return;
        }
        C41681s6 c41681s6A07 = AbstractC25831CFz.A07(context, this);
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132030725;
        C27357CtL c27357CtLA00 = c27605CyS.A00();
        C273418w.A0G(this.A03);
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
        C34008Fzy c34008Fzy = this.A01;
        if (c34008Fzy == null) {
            str = "launchHelper";
        } else {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                C31889EvG c31889EvG = new C31889EvG();
                c31889EvG.A02 = migColorSchemeA0k;
                c31889EvG.A01 = c34008Fzy;
                c31889EvG.A00 = fbUserSession;
                AbstractC25831CFz.A0B(c31889EvG, c41681s6A07, lithoView, this, c27357CtLA00);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -606922316);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-90337444, iA05);
        return lithoViewA08;
    }
}
