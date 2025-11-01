package com.facebook.messaging.business.customerfeedback.view;

import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.common.calltoaction.model.CTACustomerFeedback;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPageData;
import com.facebook.widget.LithoAwareNestedScrollView;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass067;
import p000X.BAJ;
import p000X.C06T;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1OB;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C41681s6;
import p000X.C45187LWh;
import p000X.C5LB;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.DialogC39082Ift;
import p000X.HU6;

/* loaded from: classes6.dex */
public final class CustomerFeedbackActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public boolean A01;
    public final C273418w A05 = C273318u.A00(49277);
    public final C273418w A02 = C273318u.A00(82571);
    public final C273418w A03 = AbstractC22354AkF.A0U(this);
    public final C273418w A04 = AbstractC165607oQ.A0L();

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String str;
        CustomerFeedbackPageData customerFeedbackPageData;
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        C273418w.A0C(this.A04).markerStart(508638616);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B == null || bundleA0B.getParcelable("arg_customer_feedback_cta_data") == null) {
            return;
        }
        CTACustomerFeedback cTACustomerFeedback = (CTACustomerFeedback) bundleA0B.getParcelable("arg_customer_feedback_cta_data");
        LithoView lithoView = new LithoView(this, (AttributeSet) null);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(this, 0);
        HU6 hu6 = new HU6(lithoView);
        LithoAwareNestedScrollView lithoAwareNestedScrollView = new LithoAwareNestedScrollView(this, null);
        lithoAwareNestedScrollView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        lithoAwareNestedScrollView.addView(lithoView);
        dialogC39082Ift.setContentView(lithoAwareNestedScrollView);
        Window window = dialogC39082Ift.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        if (cTACustomerFeedback == null || (str = cTACustomerFeedback.A05) == null) {
            return;
        }
        int length = str.length();
        if (length != 15 && length != 16 && (customerFeedbackPageData = cTACustomerFeedback.A03) != null && (str = customerFeedbackPageData.A03) == null) {
            str = "";
        }
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        if (str == null) {
            str = "-1";
        }
        C06T c06tA02 = anonymousClass067.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "form_id");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
        C5LB c5lb = (C5LB) C273418w.A0D(this.A05);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c5lb.A04(new C45187LWh(0, hu6, cTACustomerFeedback, this, dialogC39082Ift, c41681s6A0L, lithoView), ((C1OB) C1C7.A02(null, fbUserSession, 16586)).A06(C84793wt.A00(C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(BAJ.class, null, "MessengerFeedbackFormStateQuery", null, "fbandroid", null, 2101317420, 0, 1962428008L, 1962428008L, false, true)).A0N)), "customer_feedback_form_status_query");
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
    }
}
