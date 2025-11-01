package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CTACustomerFeedback;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.customerfeedback.view.CustomerFeedbackActivity;

/* renamed from: X.DKc */
/* loaded from: classes6.dex */
public final class C28057DKc implements InterfaceC36336HOl {
    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A05;
    }

    @Override // p000X.InterfaceC36336HOl
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        C24750yX.A0H(context, 0, callToAction);
        CTACustomerFeedback cTACustomerFeedback = callToAction.A02;
        if (cTACustomerFeedback == null) {
            return false;
        }
        Intent intentA0E = C18N.A0E(context, CustomerFeedbackActivity.class);
        intentA0E.putExtra("arg_customer_feedback_cta_data", cTACustomerFeedback);
        AbstractC10200Or.A09(context, intentA0E);
        return true;
    }
}
