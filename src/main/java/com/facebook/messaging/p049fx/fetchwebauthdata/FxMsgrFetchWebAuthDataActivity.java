package com.facebook.messaging.p049fx.fetchwebauthdata;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import p000X.AbstractC18130li;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44815L6u;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.NEi;

/* loaded from: classes9.dex */
public final class FxMsgrFetchWebAuthDataActivity extends AppCompatActivity {
    public boolean A00;

    public FxMsgrFetchWebAuthDataActivity(int i) {
        this.A00 = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String scheme;
        int i;
        int iA00 = C0DX.A00(452113450);
        super.onCreate(bundle);
        if (AbstractC44815L6u.A1T(this)) {
            String stringExtra = getIntent().getStringExtra("url_param");
            if (stringExtra != null) {
                try {
                    if (!AbstractC18130li.A0Q(stringExtra) && (scheme = C0C4.A04(stringExtra).getScheme()) != null && scheme.equals("https")) {
                        NEi nEi = new NEi();
                        Intent intent = nEi.A01;
                        intent.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", 1);
                        intent.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
                        nEi.A01().A00(this, C0C4.A04(stringExtra));
                        i = 449482612;
                    }
                } catch (Exception unused) {
                    setResult(0);
                    finish();
                    C0DX.A07(2136905345, iA00);
                    return;
                }
            }
            setResult(0);
            finish();
            C0DX.A07(501798420, iA00);
            return;
        }
        i = 1037874053;
        C0DX.A07(i, iA00);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        String stringExtra;
        C24750yX.A0G(intent, 0);
        super.onNewIntent(intent);
        Uri data = intent.getData();
        if (data == null || (stringExtra = data.toString()) == null) {
            stringExtra = intent.getStringExtra("key_uri");
        }
        setResult(-1, AbstractC44812L6r.A0A("key_uri", stringExtra));
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1451970993);
        super.onResume();
        if (!this.A00) {
            setResult(0);
            finish();
        }
        this.A00 = false;
        C0DX.A07(-1691265006, iA00);
    }

    public FxMsgrFetchWebAuthDataActivity() {
        this(0);
    }
}
