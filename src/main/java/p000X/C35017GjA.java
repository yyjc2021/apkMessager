package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CTAInformationIdentify;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.informationidentify.activity.PIIActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GjA */
/* loaded from: classes7.dex */
public final class C35017GjA implements InterfaceC36336HOl {
    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A0B;
    }

    @Override // p000X.InterfaceC36336HOl
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        AbstractC93764aE.A0j(0, context, callToAction, callToActionContextParams);
        CTAInformationIdentify cTAInformationIdentify = callToAction.A03;
        if (cTAInformationIdentify == null) {
            return false;
        }
        Intent intentA0E = C18N.A0E(context, PIIActivity.class);
        ThreadKey threadKey = callToActionContextParams.A06;
        intentA0E.putExtra("page_id", String.valueOf(threadKey != null ? Long.valueOf(threadKey.A02) : null));
        ThreadKey threadKey2 = callToActionContextParams.A06;
        intentA0E.putExtra("user_id", String.valueOf(threadKey2 != null ? Long.valueOf(threadKey2.A05) : null));
        intentA0E.putExtra("information_identify", cTAInformationIdentify);
        C3jX c3jX = callToAction.A07;
        if (c3jX != null) {
            intentA0E.putExtra("cta_type", c3jX.name());
        }
        AbstractC10200Or.A09(context, intentA0E);
        return true;
    }
}
