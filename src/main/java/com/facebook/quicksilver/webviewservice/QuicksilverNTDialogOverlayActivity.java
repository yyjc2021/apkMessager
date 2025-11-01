package com.facebook.quicksilver.webviewservice;

import java.lang.ref.WeakReference;
import p000X.AbstractC08940Hq;
import p000X.AbstractC44811L6q;
import p000X.C0DX;
import p000X.C40294J8p;
import p000X.N1m;

/* loaded from: classes9.dex */
public final class QuicksilverNTDialogOverlayActivity extends QuicksilverOverlayBaseActivity {
    @Override // com.facebook.quicksilver.webviewservice.QuicksilverOverlayBaseActivity, com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        QuicksilverOverlayBaseActivity.A1A(this).A06 = AbstractC44811L6q.A0p();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        QuicksilverWebviewService quicksilverWebviewService;
        C40294J8p c40294J8p;
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        WeakReference weakReference = QuicksilverOverlayBaseActivity.A1A(this).A0D;
        if (weakReference == null || (quicksilverWebviewService = (QuicksilverWebviewService) weakReference.get()) == null || (c40294J8p = quicksilverWebviewService.A0L) == null || c40294J8p.A07.getVisibility() != 0) {
            return;
        }
        String str = c40294J8p.A08;
        if (str != null && str.length() != 0) {
            ((N1m) c40294J8p.A09.get()).A01(c40294J8p.A08, "The player dismissed the dialog", "USER_INPUT");
            c40294J8p.A08 = null;
        }
        c40294J8p.A00();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(1589198585);
        super.onStart();
        C0DX.A07(-414949491, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(1701559796);
        super.onStop();
        C0DX.A07(1670360484, iA00);
    }
}
