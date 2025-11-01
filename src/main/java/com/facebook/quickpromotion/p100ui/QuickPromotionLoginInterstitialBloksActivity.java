package com.facebook.quickpromotion.p100ui;

import android.R;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22357AkI;
import p000X.C0A7;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC50470OUh;
import p000X.LT0;
import p000X.NF0;

/* loaded from: classes9.dex */
public final class QuickPromotionLoginInterstitialBloksActivity extends FbFragmentActivity implements InterfaceC50470OUh {
    public final C273418w A00 = C273518x.A00(131680);

    @Override // p000X.InterfaceC50470OUh
    public void CNi() {
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        LT0 lt0A01 = ((NF0) C273418w.A0D(this.A00)).A01(getIntent(), A2g());
        if (lt0A01 == null) {
            finish();
        } else {
            lt0A01.setRetainInstance(true);
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0P(lt0A01, R.id.content);
            c0a7A0F.A06();
        }
        overridePendingTransition(0, 0);
    }
}
