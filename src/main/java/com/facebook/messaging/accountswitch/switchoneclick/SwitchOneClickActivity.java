package com.facebook.messaging.accountswitch.switchoneclick;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.AbstractC08940Hq;
import p000X.C18N;
import p000X.F4N;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC83863v3;

/* loaded from: classes7.dex */
public final class SwitchOneClickActivity extends MessengerSettingActivity implements InterfaceC83863v3, InterfaceC33671cR {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        A3F();
        Intent intent = getIntent();
        if (intent == null || intent.getParcelableExtra("auth_identify_user") == null) {
            finish();
            return;
        }
        Parcelable parcelableExtra = getIntent().getParcelableExtra("auth_identify_user");
        F4N f4n = new F4N();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("auth_identify_user", parcelableExtra);
        f4n.setArguments(bundleA0G);
        A3H(f4n, false);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts_one_click";
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
    }
}
