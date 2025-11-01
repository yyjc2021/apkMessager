package com.spotify.sdk.android.auth.browser;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.spotify.sdk.android.auth.LoginActivity;
import p000X.C0DX;
import p000X.C18N;

/* loaded from: classes9.dex */
public class RedirectUriReceiverActivity extends Activity {
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA00 = C0DX.A00(-914284890);
        super.onCreate(bundle);
        Intent intentA0E = C18N.A0E(this, LoginActivity.class);
        intentA0E.setData(getIntent().getData());
        intentA0E.addFlags(603979776);
        startActivity(intentA0E);
        finish();
        C0DX.A07(1727919606, iA00);
    }
}
