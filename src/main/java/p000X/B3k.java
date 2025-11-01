package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3k extends C62082rd {
    public static final String __redex_internal_original_name = "SafetyTipsResourcesFragment";
    public FbUserSession A00;
    public C27026Cnc A01;
    public LithoView A02;
    public final C273418w A03 = C18N.A0L();

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1150618333);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(layoutInflater.getContext());
        C0DX.A08(2139329858, iA05);
        return lithoViewA0N;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = (LithoView) view;
        this.A02 = lithoView;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A03);
            FbUserSession fbUserSession = this.A00;
            str = "fbUserSession";
            if (fbUserSession != null) {
                boolean zAc7 = fbSharedPreferencesA0B.Ac7(C28061Ce.A01.A03(AbstractC28041Cc.A0A.A06(ECE.A00(172)), ((FbUserSessionImpl) fbUserSession).A02), false);
                MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
                C30379EKm c30379EKm = new C30379EKm(this, 30);
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    C27026Cnc c27026Cnc = this.A01;
                    C24750yX.A0G(migColorSchemeA0V, 1);
                    C24552Bhd c24552Bhd = new C24552Bhd();
                    c24552Bhd.A02 = migColorSchemeA0V;
                    c24552Bhd.A03 = c30379EKm;
                    c24552Bhd.A00 = fbUserSession2;
                    c24552Bhd.A01 = c27026Cnc;
                    c24552Bhd.A04 = zAc7;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A10(c24552Bhd);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
