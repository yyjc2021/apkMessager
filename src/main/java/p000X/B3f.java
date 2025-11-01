package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3f extends C62082rd {
    public static final String __redex_internal_original_name = "CampusCommunityOnboardingFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, C29673DwS.A00(this, 30));

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1924108813);
        View viewA0A = AbstractC22364AkP.A0A(layoutInflater, viewGroup);
        C0DX.A08(416389324, iA02);
        return viewA0A;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        LithoView lithoViewA0D = AbstractC22362AkN.A0D(this.A02);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C28261DSh c28261DShA00 = C28261DSh.A00(this, 48);
        DSI dsiA01 = DSI.A01(this, 32);
        C24750yX.A0G(migColorSchemeA0V, 2);
        C24337BeA c24337BeA = new C24337BeA();
        c24337BeA.A00 = fbUserSession;
        c24337BeA.A02 = migColorSchemeA0V;
        c24337BeA.A03 = c28261DShA00;
        c24337BeA.A01 = dsiA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0D.A10(c24337BeA);
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        View decorView = window.getDecorView();
        C24750yX.A0C(decorView);
        C0B9.A00(decorView, K2U.A00);
        decorView.requestApplyInsets();
    }
}
