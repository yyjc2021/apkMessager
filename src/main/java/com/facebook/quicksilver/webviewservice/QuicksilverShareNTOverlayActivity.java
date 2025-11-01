package com.facebook.quicksilver.webviewservice;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22361AkM;
import p000X.AbstractC44811L6q;
import p000X.C40965JZu;
import p000X.C48412N3v;

/* loaded from: classes9.dex */
public final class QuicksilverShareNTOverlayActivity extends QuicksilverOverlayBaseActivity {
    public FbUserSession A00;

    @Override // com.facebook.quicksilver.webviewservice.QuicksilverOverlayBaseActivity, com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C48412N3v c48412N3vA1A = QuicksilverOverlayBaseActivity.A1A(this);
        c48412N3vA1A.A08 = AbstractC44811L6q.A0p();
        WeakReference weakReference = c48412N3vA1A.A0D;
        if (weakReference != null) {
            weakReference.get();
        }
    }

    @Override // com.facebook.quicksilver.webviewservice.QuicksilverOverlayBaseActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        this.A00 = AbstractC22361AkM.A0B(this);
        super.A31(bundle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        QuicksilverWebviewService quicksilverWebviewService;
        C40965JZu c40965JZu;
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        C48412N3v c48412N3vA1A = QuicksilverOverlayBaseActivity.A1A(this);
        A2g();
        WeakReference weakReference = c48412N3vA1A.A0D;
        if (weakReference == null || (quicksilverWebviewService = (QuicksilverWebviewService) weakReference.get()) == null || (c40965JZu = quicksilverWebviewService.A0G) == null) {
            return;
        }
        c40965JZu.A01();
    }
}
