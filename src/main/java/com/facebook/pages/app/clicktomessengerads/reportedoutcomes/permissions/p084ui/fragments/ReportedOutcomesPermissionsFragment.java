package com.facebook.pages.app.clicktomessengerads.reportedoutcomes.permissions.p084ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C06T;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C29681Dwa;
import p000X.C31448Emn;
import p000X.C31451Emq;
import p000X.C31959EwP;
import p000X.C33988FzR;
import p000X.C62082rd;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.ECI;
import p000X.ED8;
import p000X.InterfaceC876245z;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ReportedOutcomesPermissionsFragment extends C62082rd implements InterfaceC876245z {
    public static String A02 = "UNKNOWN";
    public static Function0 A03;
    public FbUserSession A00;
    public LithoView A01;

    @NeverInline
    public static final void A01(ReportedOutcomesPermissionsFragment reportedOutcomesPermissionsFragment) {
        AbstractC22359AkK.A1C(reportedOutcomesPermissionsFragment);
        Function0 function0 = A03;
        if (function0 != null) {
            function0.invoke();
        }
        A03 = null;
        A02 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
    }

    public static final void A02(ReportedOutcomesPermissionsFragment reportedOutcomesPermissionsFragment, boolean z) {
        Executor executorA17;
        ListenableFuture listenableFutureA0t;
        int i;
        String string;
        if (reportedOutcomesPermissionsFragment.getContext() != null) {
            AbstractC272018e.A05(115117);
            String strValueOf = String.valueOf(-1L);
            if (reportedOutcomesPermissionsFragment.A00 != null) {
                boolean zA1X = C18N.A1X(C1CO.A08(), 36321610709354214L);
                FbUserSession fbUserSession = reportedOutcomesPermissionsFragment.A00;
                if (zA1X) {
                    if (fbUserSession != null) {
                        Bundle bundle = reportedOutcomesPermissionsFragment.mArguments;
                        if (bundle != null && (string = bundle.getString("entry_point")) != null) {
                            A02 = string;
                        }
                        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, Boolean.valueOf(z), "opt_in_status");
                        C06T.A00(c06tA0Q, strValueOf, "business_owned_presence_asset_id");
                        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, A02, "entry_point");
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31448Emn.class, "AdsEventSharingSettingsSetBusinessOptInStatusMutation", null, "data", "fbandroid", -333508737, 384, 2671452578L, 2671452578L, false, true));
                        executorA17 = ECI.A17();
                        listenableFutureA0t = AbstractC22359AkK.A0t(fbUserSession, c99824lLA02);
                        i = 74;
                        ED8.A03(listenableFutureA0t, reportedOutcomesPermissionsFragment, fbUserSession, executorA17, i);
                        return;
                    }
                } else if (fbUserSession != null) {
                    C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, Boolean.valueOf(z), "opt_in_status");
                    GraphQlQueryParamSet graphQlQueryParamSetA0E2 = AbstractC93744aC.A0E(c06tA0Q2, strValueOf, "page_id");
                    GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0E2, "data");
                    C99824lL c99824lLA022 = C99824lL.A02(graphQlQueryParamSetA0E2, new C84803wu(C31451Emq.class, "ReportedOutcomesAdsSettingsPageOptInStatusMutation", null, "data", "fbandroid", 1240917398, 384, 1203893589L, 1203893589L, false, true));
                    executorA17 = ECI.A17();
                    listenableFutureA0t = AbstractC22359AkK.A0t(fbUserSession, c99824lLA022);
                    i = 73;
                    ED8.A03(listenableFutureA0t, reportedOutcomesPermissionsFragment, fbUserSession, executorA17, i);
                    return;
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(1);
        }
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1533713595);
        C33988FzR c33988FzR = (C33988FzR) C272118f.A01(99260);
        String str = "fbUserSession";
        if (this.A00 != null) {
            C273418w.A0G(c33988FzR.A00);
            C29681Dwa c29681Dwa = new C29681Dwa(this, 12);
            C29681Dwa c29681Dwa2 = new C29681Dwa(this, 13);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                C31959EwP c31959EwP = new C31959EwP();
                c31959EwP.A01 = c29681Dwa;
                c31959EwP.A02 = c29681Dwa2;
                c31959EwP.A00 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LithoView lithoViewA0J = ECI.A0J(this);
                this.A01 = lithoViewA0J;
                lithoViewA0J.A10(c31959EwP);
                LithoView lithoView = this.A01;
                if (lithoView != null) {
                    C0DX.A08(-1066469817, iA02);
                    return lithoView;
                }
                str = "lithoView";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
