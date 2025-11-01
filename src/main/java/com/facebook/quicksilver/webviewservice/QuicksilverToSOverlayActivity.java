package com.facebook.quicksilver.webviewservice;

import p000X.AbstractC44811L6q;
import p000X.C28231Dh;
import p000X.MZ2;

/* loaded from: classes9.dex */
public final class QuicksilverToSOverlayActivity extends QuicksilverOverlayBaseActivity {
    @Override // com.facebook.quicksilver.webviewservice.QuicksilverOverlayBaseActivity, com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        MZ2 mz2;
        QuicksilverWebviewService quicksilverWebviewServiceA1B = QuicksilverOverlayBaseActivity.A1B(this);
        if (quicksilverWebviewServiceA1B != null && (mz2 = (MZ2) C28231Dh.A01(quicksilverWebviewServiceA1B, 132800)) != null) {
            mz2.A00("ToS Closed without acceptance");
        }
        super.A2n();
        QuicksilverOverlayBaseActivity.A1A(this).A0A = AbstractC44811L6q.A0p();
    }
}
