package com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.C0A7;

/* loaded from: classes7.dex */
public final class BackgroundAccountNotificationNuxActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e009c);
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0T(new BackgroundAccountNotificationNuxFragment(), "BackgroundAccountNotificationNuxFragment", R.id._name_removed__res_0x7f0b0588);
        c0a7A0F.A06();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC882149b
    public boolean AON() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
    }
}
