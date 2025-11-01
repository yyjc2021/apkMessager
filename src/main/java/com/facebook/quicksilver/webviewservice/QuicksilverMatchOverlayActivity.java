package com.facebook.quicksilver.webviewservice;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import p000X.AbstractC07540Bh;
import p000X.AbstractC08940Hq;
import p000X.AbstractC44811L6q;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class QuicksilverMatchOverlayActivity extends QuicksilverOverlayBaseActivity {
    @Override // com.facebook.quicksilver.webviewservice.QuicksilverOverlayBaseActivity, com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        QuicksilverOverlayBaseActivity.A1A(this).A05 = AbstractC44811L6q.A0p();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        QuicksilverWebviewService quicksilverWebviewServiceA1B = QuicksilverOverlayBaseActivity.A1B(this);
        if (quicksilverWebviewServiceA1B != null) {
            quicksilverWebviewServiceA1B.A08();
        }
        super.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(-1121801503);
        super.onStart();
        QuicksilverWebviewService quicksilverWebviewServiceA1B = QuicksilverOverlayBaseActivity.A1B(this);
        if (quicksilverWebviewServiceA1B != null) {
            View viewA00 = AbstractC07540Bh.A00(this, R.id._name_removed__res_0x7f0b127e);
            C24750yX.A0K(viewA00, "null cannot be cast to non-null type android.view.ViewGroup");
            quicksilverWebviewServiceA1B.A04 = (ViewGroup) viewA00;
        }
        C0DX.A07(-270549768, iA00);
    }
}
