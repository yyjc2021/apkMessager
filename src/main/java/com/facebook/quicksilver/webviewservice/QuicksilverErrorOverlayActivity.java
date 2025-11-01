package com.facebook.quicksilver.webviewservice;

import p000X.AbstractC08940Hq;
import p000X.AbstractC44811L6q;
import p000X.N6M;

/* loaded from: classes9.dex */
public final class QuicksilverErrorOverlayActivity extends QuicksilverOverlayBaseActivity {
    @Override // com.facebook.quicksilver.webviewservice.QuicksilverOverlayBaseActivity, com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        QuicksilverOverlayBaseActivity.A1A(this).A03 = AbstractC44811L6q.A0p();
        N6M.A01("Exception when trying to close overlay dialog activity", QuicksilverOverlayBaseActivity.A1A(this).A02);
        super.A2n();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        QuicksilverWebviewService quicksilverWebviewServiceA1B = QuicksilverOverlayBaseActivity.A1B(this);
        if (quicksilverWebviewServiceA1B != null) {
            quicksilverWebviewServiceA1B.stopSelf();
        }
        super.onBackPressed();
    }
}
