package com.facebook.quicksilver.webviewservice;

import p000X.AbstractC08940Hq;
import p000X.AbstractC44811L6q;

/* loaded from: classes9.dex */
public final class QuicksilverStartScreenOverlayActivity extends QuicksilverOverlayBaseActivity {
    @Override // com.facebook.quicksilver.webviewservice.QuicksilverOverlayBaseActivity, com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        QuicksilverOverlayBaseActivity.A1A(this).A0E = AbstractC44811L6q.A0p();
        QuicksilverOverlayBaseActivity.A1A(this).A0F = false;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        QuicksilverOverlayBaseActivity.A1A(this).A06();
        super.onBackPressed();
    }
}
