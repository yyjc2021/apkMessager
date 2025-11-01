package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.listview.EmptyListViewItem;

/* renamed from: X.Lum, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46245Lum extends AbstractC25831CFz implements CallerContextable {
    public static final String __redex_internal_original_name = "SwitchAccountsSilentFragment";
    public C34425GQr A00;
    public AuthenticationResult A01;
    public FbUserSession A02;
    public NOy A03;
    public final C273418w A06 = C273318u.A00(101291);
    public final C273418w A04 = C273318u.A00(132363);
    public final C273418w A05 = C18N.A0L();
    public final MMk A07 = new C46211LtP(this, 20);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A02 = C18P.A0L(this);
        NOy nOy = new NOy(this, null, null, this.A07, "auth_switch_accounts", "account_switch_operation", "extra_auth_complete_auth_result", true);
        NOy.A03(nOy);
        this.A03 = nOy;
        C273418w.A0G(this.A06);
        Context contextRequireContext = requireContext();
        C0X0 childFragmentManager = getChildFragmentManager();
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = GEO.A00(contextRequireContext, childFragmentManager, fbUserSession);
        this.A01 = (AuthenticationResult) requireArguments().getParcelable("extra_auth_complete_auth_result");
    }

    @Override // p000X.AbstractC25831CFz, p000X.InterfaceC876245z
    public boolean Bqr() {
        return true;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-811749051);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e058a, viewGroup, false);
        C0DX.A08(-509511510, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1591880609);
        super.onStart();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("extra_auth_complete_auth_result", this.A01);
        NOy nOy = this.A03;
        if (nOy != null) {
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(-1907196283, iA02);
                throw illegalStateExceptionA0O;
            }
            LL8 ll8 = nOy.A07;
            if (!ll8.A1T()) {
                String str = nOy.A08;
                if (!str.isEmpty()) {
                    NOy.A04(nOy, "action_login_silent", 0);
                    ll8.A1Q(bundleA0G, fbUserSession, null, str, false);
                }
            }
        }
        C0DX.A08(-1317115984, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b149e);
        C24750yX.A0K(viewRequireViewById, "null cannot be cast to non-null type com.facebook.widget.listview.EmptyListViewItem");
        ((EmptyListViewItem) viewRequireViewById).A0G(true);
    }
}
