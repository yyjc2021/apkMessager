package com.facebook.quicksilver.webviewservice;

import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC08940Hq;
import p000X.AbstractC44811L6q;
import p000X.AbstractC93734aB;
import p000X.C0M4;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C48412N3v;
import p000X.C79Y;
import p000X.EnumC46668MKu;
import p000X.NP2;

/* loaded from: classes9.dex */
public final class QuicksilverZeroRatedInterstitialActivity extends FbFragmentActivity {
    public C79Y A00;
    public NP2 A01;
    public final C273418w A02 = C273518x.A00(132789);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        ((C48412N3v) C273418w.A0D(this.A02)).A0C = AbstractC44811L6q.A0p();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws Resources.NotFoundException {
        super.A31(bundle);
        C0M4 c0m4 = this.A02.A00;
        ((C48412N3v) c0m4.get()).A0C = AbstractC93734aB.A1C(this);
        setContentView(C01932._name_removed__res_0x7f1e069a);
        QuicksilverWebviewService quicksilverWebviewServiceA00 = ((C48412N3v) c0m4.get()).A00();
        if (quicksilverWebviewServiceA00 == null) {
            finish();
            return;
        }
        this.A00 = (C79Y) C273418w.A0D(quicksilverWebviewServiceA00.A1B);
        this.A01 = (NP2) C273418w.A0D(quicksilverWebviewServiceA00.A12);
        C79Y c79y = this.A00;
        if (c79y != null) {
            c79y.A06(quicksilverWebviewServiceA00.A0d, "instant_games_interstitial", getResources().getString(2132031294));
        }
        C79Y c79y2 = this.A00;
        if (c79y2 != null) {
            c79y2.A05(BH4(), "instant_games_interstitial");
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        NP2 np2 = this.A01;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A07);
        }
        C79Y c79y = this.A00;
        if (c79y != null) {
            c79y.A00.remove("instant_games_interstitial");
        }
        super.onBackPressed();
    }
}
