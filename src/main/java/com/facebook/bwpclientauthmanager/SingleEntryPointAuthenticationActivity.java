package com.facebook.bwpclientauthmanager;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC22361AkM;
import p000X.AbstractC47337MgP;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1CO;
import p000X.C46389LzH;

/* loaded from: classes9.dex */
public final class SingleEntryPointAuthenticationActivity extends FbFragmentActivity {
    public FbUserSession A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws JSONException {
        JSONObject jSONObjectA15;
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A00 = fbUserSessionA0B;
        if (fbUserSessionA0B == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (C18N.A1X(C1CO.A08(), 36323427480522959L)) {
            String stringExtra = getIntent().getStringExtra("consent_flow_name");
            String stringExtra2 = getIntent().getStringExtra(AbstractC76793hO.A00(615));
            if (stringExtra != null && stringExtra.length() != 0 && stringExtra2 != null && stringExtra2.length() != 0) {
                try {
                    String stringExtra3 = getIntent().getStringExtra("extra_params");
                    if (stringExtra3 == null) {
                        stringExtra3 = "";
                    }
                    jSONObjectA15 = C18N.A18(URLDecoder.decode(stringExtra3, "UTF-8"));
                } catch (Exception unused) {
                    jSONObjectA15 = AnonymousClass001.A15();
                }
                jSONObjectA15.put("entry_point", "universal_link");
                String strOptString = jSONObjectA15.optString("experience_id", "");
                AbstractC47337MgP.A00(this, new C46389LzH(this, this, strOptString), null, stringExtra, stringExtra2, null, null, jSONObjectA15.toString());
            }
        }
        finish();
    }
}
