package com.facebook.messaging.fxcal.cds.settings;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC08940Hq;
import p000X.AnonymousClass001;
import p000X.C0C4;
import p000X.C18N;
import p000X.C23073Awe;
import p000X.C24750yX;
import p000X.C34163GAb;
import p000X.C37754Hwu;
import p000X.GPN;
import p000X.InterfaceC50494OVh;

/* loaded from: classes7.dex */
public abstract class FxCdsSettingsBaseActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e014c);
        if (bundle != null) {
            finish();
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("app_id", A3F());
        bundleA0G.putSerializable("params", A3G(getIntent()));
        bundleA0G.putBoolean("should_set_window_not_touchable", false);
        C37754Hwu c37754Hwu = new C37754Hwu();
        c37754Hwu.setArguments(bundleA0G);
        C34163GAb c34163GAb = new C34163GAb(this);
        c34163GAb.A01 = c37754Hwu;
        c34163GAb.A00 = R.id._name_removed__res_0x7f0b0589;
        c34163GAb.A00();
        BH4().A1I(new C23073Awe(this, 6), false);
        overridePendingTransition(0, 0);
    }

    public String A3F() {
        return "com.bloks.www.fx.settings.individual_setting.async";
    }

    public HashMap A3G(Intent intent) {
        C24750yX.A0G(intent, 0);
        String stringExtra = intent.getStringExtra("launch_uri");
        if (stringExtra == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(stringExtra);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 == null) {
            return AnonymousClass001.A0w();
        }
        String queryParameter = uriA04.getQueryParameter("entrypoint");
        if (queryParameter == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String queryParameter2 = uriA04.getQueryParameter("node_identifier");
        if (queryParameter2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator<String> it = uriA04.getQueryParameterNames().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (!C24750yX.areEqual(strA0h, "entrypoint") && !C24750yX.areEqual(strA0h, "node_identifier")) {
                String queryParameter3 = uriA04.getQueryParameter(strA0h);
                if (queryParameter3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                mapA0w.put(strA0h, queryParameter3);
            }
        }
        return GPN.A00(queryParameter, queryParameter2, mapA0w);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        List listA0B = BH4().A0U.A0B();
        C24750yX.A0C(listA0B);
        if (!(listA0B instanceof Collection) || !listA0B.isEmpty()) {
            Iterator it = listA0B.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof InterfaceC50494OVh) {
                    return;
                }
            }
        }
        finish();
    }
}
