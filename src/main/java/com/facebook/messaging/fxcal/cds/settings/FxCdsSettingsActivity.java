package com.facebook.messaging.fxcal.cds.settings;

import android.content.Intent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2L6;
import p000X.C38941mF;
import p000X.C47P;
import p000X.C4MQ;
import p000X.ECE;
import p000X.ECG;
import p000X.ECI;
import p000X.NjM;

/* loaded from: classes9.dex */
public final class FxCdsSettingsActivity extends FxCdsSettingsBaseActivity {
    public final String A03 = ECE.A00(455);
    public final C273418w A00 = C273318u.A00(98420);
    public final C273418w A01 = C273318u.A01(this, 131401);
    public final C273418w A02 = ECG.A0M();

    @Override // com.facebook.messaging.fxcal.cds.settings.FxCdsSettingsBaseActivity
    public String A3F() {
        return this.A03;
    }

    @Override // com.facebook.messaging.fxcal.cds.settings.FxCdsSettingsBaseActivity
    public HashMap A3G(Intent intent) {
        String string;
        C24750yX.A0G(intent, 0);
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w.A0r("entrypoint", intent.getStringExtra("entrypoint"));
        c2l6A0w.A0r("deeplink_destination", intent.getStringExtra("deeplink_destination"));
        String strA00 = ECE.A00(480);
        String stringExtra = intent.getStringExtra("deeplink_params_json");
        c2l6A0w.A0i(stringExtra == null ? null : ((C47P) C273418w.A0D(this.A00)).A0F(stringExtra), strA00);
        if (((C4MQ) C273418w.A0D(this.A02)).Ac4(18305206450142686L)) {
            NjM njM = (NjM) C273418w.A0D(this.A01);
            A2g();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.addAll(NjM.A00(njM));
            arrayListA0t.addAll(njM.A08("", "fx_access__facebook_android_access_library_bloks_native_auth"));
            arrayListA0t.addAll(NjM.A01(njM));
            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C24750yX.A0K(next, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                Map map = (Map) next;
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                try {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        AbstractC44813L6s.A1C(itA12, jSONObjectA15);
                    }
                    jSONArrayA12.put(jSONObjectA15);
                } catch (JSONException unused) {
                    string = AbstractC44810L6p.A12().toString();
                }
            }
            string = jSONArrayA12.toString();
            c2l6A0w.A0r("native_auth_tokens", string);
        }
        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w2.A0i(c2l6A0w, "server_params");
        return ECI.A15("params", c2l6A0w2.toString());
    }
}
