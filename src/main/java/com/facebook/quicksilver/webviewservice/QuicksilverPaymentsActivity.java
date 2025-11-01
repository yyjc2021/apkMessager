package com.facebook.quicksilver.webviewservice;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import java.lang.ref.WeakReference;
import p000X.AbstractC22361AkM;
import p000X.AbstractC44811L6q;
import p000X.AbstractC93734aB;
import p000X.C0M4;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C48407N3n;
import p000X.C48412N3v;
import p000X.MI7;

/* loaded from: classes9.dex */
public final class QuicksilverPaymentsActivity extends FbFragmentActivity {
    public String A00;
    public String A01;
    public String A02;
    public FbUserSession A03;
    public C48407N3n A04;
    public final C273418w A05 = C273518x.A00(132789);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        ((C48412N3v) C273418w.A0D(this.A05)).A07 = AbstractC44811L6q.A0p();
        super.A2n();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        QuicksilverWebviewService quicksilverWebviewService;
        super.A31(bundle);
        this.A03 = AbstractC22361AkM.A0B(this);
        C0M4 c0m4 = this.A05.A00;
        ((C48412N3v) c0m4.get()).A07 = AbstractC93734aB.A1C(this);
        if (bundle == null) {
            this.A00 = getIntent().getStringExtra("productID");
            this.A01 = getIntent().getStringExtra("promiseID");
            this.A02 = getIntent().getStringExtra("developerPayload");
            WeakReference weakReference = ((C48412N3v) c0m4.get()).A0D;
            C48407N3n c48407N3n = (weakReference == null || (quicksilverWebviewService = (QuicksilverWebviewService) weakReference.get()) == null) ? null : (C48407N3n) C273418w.A0D(quicksilverWebviewService.A0x);
            this.A04 = c48407N3n;
            String str = this.A01;
            String str2 = this.A00;
            FbUserSession fbUserSession = this.A03;
            if (fbUserSession == null || str == null || str2 == null || c48407N3n == null) {
                finish();
            } else {
                c48407N3n.A01(this, fbUserSession, str, str2, this.A02);
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == MI7.A0G.code) {
            finish();
        }
    }
}
