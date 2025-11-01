package com.facebook.dialtone.activity;

import android.os.Bundle;
import com.facebook.base.activity.DeliverOnNewIntentWhenFinishing;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC36436HSr;
import p000X.AbstractC93734aB;
import p000X.C0M4;

@DeliverOnNewIntentWhenFinishing
/* loaded from: classes8.dex */
public class DialtoneUriIntentHandlerActivity extends FbFragmentActivity {
    public final C0M4 A00 = AbstractC36436HSr.A0d();

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        AbstractC93734aB.A0S(this.A00).A0V(this, getIntent());
        finish();
    }
}
