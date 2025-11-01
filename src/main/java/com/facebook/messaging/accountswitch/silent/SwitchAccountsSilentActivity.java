package com.facebook.messaging.accountswitch.silent;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C46245Lum;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC83863v3;

/* loaded from: classes7.dex */
public final class SwitchAccountsSilentActivity extends MessengerSettingActivity implements InterfaceC83863v3, InterfaceC33671cR {
    public C46245Lum A00;

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        A3F();
        Intent intent = getIntent();
        String strA00 = AbstractC44809L6o.A00(408);
        if (intent == null || intent.getParcelableExtra(strA00) == null) {
            finish();
            return;
        }
        Parcelable parcelableExtra = intent.getParcelableExtra(strA00);
        if (parcelableExtra == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C46245Lum c46245Lum = new C46245Lum();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(strA00, parcelableExtra);
        c46245Lum.setArguments(bundleA0G);
        this.A00 = c46245Lum;
        A3H(c46245Lum, false);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_caa_silent";
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
    }
}
