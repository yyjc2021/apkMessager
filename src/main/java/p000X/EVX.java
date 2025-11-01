package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVX extends C62082rd {
    public static final String __redex_internal_original_name = "ToolsTabFragment";
    public FbUserSession A00;
    public LithoView A01;
    public final C273418w A02 = AbstractC22354AkF.A0V(this);
    public final HNJ A03 = new C35226Gnl(this);

    @NeverInline
    public EVX() {
    }

    public static final void A01(EVX evx) {
        String str;
        LithoView lithoView = evx.A01;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            FbUserSession fbUserSession = evx.A00;
            if (fbUserSession != null) {
                C41681s6 c41681s6 = lithoView.A0A;
                C24750yX.A0C(c41681s6);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(evx.A02);
                HNJ hnj = evx.A03;
                AbstractC22360AkL.A1O(migColorSchemeA0o, hnj);
                C31901EvS c31901EvS = new C31901EvS();
                c31901EvS.A00 = fbUserSession;
                c31901EvS.A01 = c41681s6;
                c31901EvS.A03 = migColorSchemeA0o;
                c31901EvS.A02 = hnj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c31901EvS);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(189594732);
        this.A00 = C18P.A0L(this);
        LithoView lithoViewA0J = ECI.A0J(this);
        this.A01 = lithoViewA0J;
        C0DX.A08(-60089233, iA02);
        return lithoViewA0J;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A01(this);
    }
}
