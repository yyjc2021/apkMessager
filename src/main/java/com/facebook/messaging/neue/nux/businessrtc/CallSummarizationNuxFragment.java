package com.facebook.messaging.neue.nux.businessrtc;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.bizrtc.nux.callsummary.CallSummarizationNuxView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.A2P;
import p000X.AbstractC119455kA;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C06T;
import p000X.C0DX;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CL;
import p000X.C1DM;
import p000X.C22415AlF;
import p000X.C24750yX;
import p000X.C24987Boe;
import p000X.C62112rg;
import p000X.C99824lL;
import p000X.ECJ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CallSummarizationNuxFragment extends NuxFragment {
    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public String A1b() {
        return "call_summarization_nux";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-583266667);
        super.onActivityCreated(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0fb5);
        C24750yX.A0K(viewA07, "null cannot be cast to non-null type com.facebook.messaging.business.bizrtc.nux.callsummary.CallSummarizationNuxView");
        CallSummarizationNuxView callSummarizationNuxView = (CallSummarizationNuxView) viewA07;
        C22415AlF c22415AlF = new C22415AlF(this, 30);
        C22415AlF c22415AlF2 = new C22415AlF(this, 31);
        C22415AlF c22415AlF3 = new C22415AlF(this, 32);
        C24750yX.A0G(fbUserSessionA0L, 0);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(AbstractC93734aB.A0B(callSummarizationNuxView), 66203);
        LithoView lithoView = callSummarizationNuxView.A00;
        C24750yX.A0G(migColorScheme, 2);
        C24987Boe c24987Boe = new C24987Boe();
        c24987Boe.A00 = fbUserSessionA0L;
        c24987Boe.A01 = migColorScheme;
        c24987Boe.A04 = c22415AlF;
        c24987Boe.A03 = c22415AlF2;
        c24987Boe.A02 = c22415AlF3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c24987Boe);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AbstractC272018e.A05(99642);
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA0L;
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, fbUserSessionImpl.A02, "page_id");
            String str = fbUserSessionImpl.A01;
            C06T.A00(c06tA0Q, str, "admin_id");
            C06T.A00(c06tA0Q, "business_calling_call_summarization_onboarding_nux", "feature_name");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, true, "has_seen_nux");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, ECJ.A0E(graphQlQueryParamSetA0E));
            c99824lLA02.A00 = C1CL.A02(fbUserSessionA0L);
            AbstractC119455kA.A00(AbstractC93744aC.A0T(fbUserSessionA0L, c99824lLA02));
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(((A2P) AbstractC272018e.A07(activity, 69059)).A00), C18M.A00(2089));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("page_id", str);
                c62112rgA0A.Beo();
            }
            C18N.A1I(C18P.A0W().edit(), C1DM.A7F, true);
        }
        C0DX.A08(-1682267673, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-656143018);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03b7, false);
        C0DX.A08(-76563994, iA02);
        return viewA0F;
    }
}
