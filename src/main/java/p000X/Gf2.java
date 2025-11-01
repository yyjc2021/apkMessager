package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;

/* loaded from: classes7.dex */
public final class Gf2 implements HMM {
    public final FbUserSession A00;
    public final /* synthetic */ EXs A01;

    public Gf2(FbUserSession fbUserSession, EXs eXs) {
        this.A01 = eXs;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HMM
    public Intent ACc(Context context, Bundle bundle) {
        String string = bundle.getString("cta_id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Intent intentA0C = AbstractC93734aB.A0C();
        C33712FuM c33712FuM = this.A01.A00;
        FbUserSession fbUserSession = this.A00;
        C77873ja c77873ja = new C77873ja();
        c77873ja.A0E = string;
        CallToAction callToAction = new CallToAction(c77873ja);
        String str = callToAction.A0E;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "postback_call_to_action_id");
        C06T.A00(c06tA0Q, null, "message_id");
        PlatformRefParams platformRefParams = callToAction.A09;
        if (platformRefParams != null) {
            String str2 = platformRefParams.A00;
            if (!TextUtils.isEmpty(str2)) {
                C06T.A00(c06tA0Q, str2, "postback_ref");
            }
            String str3 = platformRefParams.A01;
            if (!TextUtils.isEmpty(str3)) {
                C06T.A00(c06tA0Q, str3, AbstractC93724aA.A00(1492));
            }
            String str4 = platformRefParams.A02;
            if (!TextUtils.isEmpty(str4)) {
                C06T.A00(c06tA0Q, str4, "source_id");
            }
        }
        C30642EZc c30642EZc = new C30642EZc();
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c30642EZc).A00, "input");
        ((C5LB) c33712FuM.A00.get()).A08(new EWn(1, context, fbUserSession, c33712FuM), str, new HGL(0, context, fbUserSession, c30642EZc, c33712FuM));
        return intentA0C;
    }
}
