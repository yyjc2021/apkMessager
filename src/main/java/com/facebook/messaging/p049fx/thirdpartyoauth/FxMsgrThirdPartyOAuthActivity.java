package com.facebook.messaging.p049fx.thirdpartyoauth;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.graphql.enums.EnumHelper;
import p000X.AbstractC18130li;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC76803hP;
import p000X.AbstractC93734aB;
import p000X.C09a;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.MIM;
import p000X.NEi;

/* loaded from: classes9.dex */
public final class FxMsgrThirdPartyOAuthActivity extends AppCompatActivity {
    public boolean A00;

    public FxMsgrThirdPartyOAuthActivity(int i) {
        this.A00 = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String scheme;
        int i;
        int iA00 = C0DX.A00(-1246543015);
        super.onCreate(bundle);
        if (AbstractC44815L6u.A1T(this)) {
            String stringExtra = getIntent().getStringExtra("url_param");
            String strA0i = AbstractC44814L6t.A0i(getIntent(), "browser_type_param");
            if (stringExtra != null) {
                try {
                    if (!AbstractC18130li.A0Q(stringExtra) && (scheme = C0C4.A04(stringExtra).getScheme()) != null && scheme.equals("https")) {
                        MIM mim = (MIM) EnumHelper.A00(strA0i, MIM.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        if (mim == null || mim.ordinal() != 3) {
                            NEi nEi = new NEi();
                            Intent intent = nEi.A01;
                            intent.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", 1);
                            intent.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
                            nEi.A01().A00(this, C0C4.A04(stringExtra));
                        } else {
                            Uri uri = Uri.parse(stringExtra);
                            C24750yX.A0C(uri);
                            C09a.A00().A06().A0B(this, AbstractC93734aB.A0D(uri));
                        }
                        i = 835488831;
                    }
                } catch (Exception unused) {
                    setResult(0);
                    finish();
                    C0DX.A07(1348621524, iA00);
                    return;
                }
            }
            setResult(0);
            finish();
            C0DX.A07(1736288263, iA00);
            return;
        }
        i = 140292795;
        C0DX.A07(i, iA00);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        C24750yX.A0G(intent, 0);
        super.onNewIntent(intent);
        setResult(-1, AbstractC76803hP.A03().putExtra("code", intent.getStringExtra("code")).putExtra("state", intent.getStringExtra("state")).putExtra("error", intent.getStringExtra("error")));
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1873145425);
        super.onResume();
        if (!this.A00) {
            setResult(0);
            finish();
        }
        this.A00 = false;
        C0DX.A07(-510236676, iA00);
    }

    public FxMsgrThirdPartyOAuthActivity() {
        this(0);
    }
}
