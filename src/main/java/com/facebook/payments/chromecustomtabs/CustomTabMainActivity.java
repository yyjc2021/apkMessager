package com.facebook.payments.chromecustomtabs;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import p000X.AbstractC21730s9;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C45074LNr;
import p000X.C6UO;
import p000X.MLA;
import p000X.MZp;
import p000X.NEi;

/* loaded from: classes9.dex */
public class CustomTabMainActivity extends Activity {
    public C0M4 A00;
    public boolean A01 = true;
    public final C0M4 A02 = AbstractC93744aC.A0G();

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        String scheme;
        int iA00 = C0DX.A00(1479545814);
        super.onCreate(bundle);
        this.A00 = C271818c.A00(49324);
        if (AbstractC44815L6u.A1T(this)) {
            if (bundle == null) {
                String stringExtra = getIntent().getStringExtra("extra_url");
                NEi nEi = new NEi();
                Uri uriA08 = AbstractC44815L6u.A08(this.A02, stringExtra);
                if (uriA08 != null && (scheme = uriA08.getScheme()) != null && (scheme.equals("https") || scheme.equals("http"))) {
                    nEi.A01().A00(this, uriA08);
                }
                this.A01 = false;
            }
            i = 1795890110;
        } else {
            finish();
            i = 415572128;
        }
        C0DX.A07(i, iA00);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        AbstractC21730s9.A00(this, intent, AnonymousClass001.A1W("action_custom_tab_redirect", intent) ? -1 : 0);
        finish();
    }

    @Override // android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1138806396);
        super.onResume();
        if (this.A01) {
            setResult(0);
            finish();
            AbstractC44812L6r.A1F(this);
            C6UO c6uo = (C6UO) this.A00.get();
            MZp mZpA04 = C45074LNr.A04("custom");
            mZpA04.A05("cancel_add_paypal");
            mZpA04.A01(MLA.A03);
            c6uo.A06(mZpA04);
        }
        this.A01 = true;
        C0DX.A07(185115811, iA00);
    }
}
