package com.facebook.quicksilver.webviewservice;

import android.os.Bundle;
import android.os.PersistableBundle;
import p000X.AbstractC08940Hq;
import p000X.AbstractC44811L6q;

/* loaded from: classes9.dex */
public final class QuicksilverHSShortcutActivity extends QuicksilverOverlayBaseActivity {
    public String A00;

    @Override // com.facebook.quicksilver.webviewservice.QuicksilverOverlayBaseActivity, com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        QuicksilverOverlayBaseActivity.A1A(this).A04 = AbstractC44811L6q.A0p();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        String str = this.A00;
        QuicksilverWebviewService quicksilverWebviewServiceA1B = QuicksilverOverlayBaseActivity.A1B(this);
        if (str == null || str.length() == 0 || quicksilverWebviewServiceA1B == null) {
            return;
        }
        quicksilverWebviewServiceA1B.Cmi(str, "User cancelled", "USER_INPUT");
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super.onCreate(bundle, persistableBundle);
        this.A00 = getIntent().getStringExtra("promiseID");
    }
}
