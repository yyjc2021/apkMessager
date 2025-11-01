package com.facebook.dialtone.activity;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.C0M4;
import p000X.C18M;
import p000X.C18O;
import p000X.C271918d;
import p000X.C79Y;
import p000X.K9I;

/* loaded from: classes8.dex */
public class DialtoneIntentInterstitialActivity extends FbFragmentActivity {
    public int A00;
    public Intent A01;
    public boolean A02;
    public final C0M4 A05 = C271918d.A00(65780);
    public final C0M4 A03 = AbstractC36436HSr.A0d();
    public final C0M4 A04 = AbstractC36439HSu.A0Q();

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        Intent intent = getIntent();
        Intent intent2 = (Intent) intent.getParcelableExtra("destination_intent");
        this.A01 = intent2;
        intent2.setExtrasClassLoader(C18O.A0Q(this));
        this.A02 = intent.getBooleanExtra("start_for_result", false);
        this.A00 = intent.getIntExtra("request_code", 0);
        C0M4 c0m4 = this.A05;
        C79Y c79y = (C79Y) c0m4.get();
        String string = getString(2132021638);
        String string2 = getString(2132021637);
        K9I k9i = new K9I(this);
        String strA00 = C18M.A00(400);
        c79y.A07(k9i, strA00, string, string2);
        ((C79Y) c0m4.get()).A0A(BH4(), null, strA00);
    }
}
