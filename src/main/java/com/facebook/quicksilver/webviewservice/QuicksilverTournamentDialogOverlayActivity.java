package com.facebook.quicksilver.webviewservice;

import p000X.AbstractC08940Hq;
import p000X.AbstractC44811L6q;
import p000X.C48412N3v;

/* loaded from: classes9.dex */
public final class QuicksilverTournamentDialogOverlayActivity extends QuicksilverOverlayBaseActivity {
    @Override // com.facebook.quicksilver.webviewservice.QuicksilverOverlayBaseActivity, com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        QuicksilverOverlayBaseActivity.A1A(this).A0B = AbstractC44811L6q.A0p();
        QuicksilverOverlayBaseActivity.A1A(this).A0G = false;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        C48412N3v c48412N3vA1A = QuicksilverOverlayBaseActivity.A1A(this);
        A2g();
        c48412N3vA1A.A05();
    }
}
