package com.facebook.messaging.business.ads.orderhistory.p029ui;

import android.os.Bundle;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.C0RU;
import p000X.C18N;
import p000X.C41161r5;
import p000X.DI4;
import p000X.ECE;
import p000X.EVR;

/* loaded from: classes6.dex */
public final class InboxOrderHistorySettingActivity extends MessengerSettingActivity {
    public C41161r5 A00;

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = C41161r5.A03(AbstractC22357AkI.A0E(this), BH4(), new DI4(this, 2), false);
        A3F();
        long jA06 = AbstractC22355AkG.A06(AbstractC22361AkM.A0B(this));
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putLong("consumer_id", jA06);
        bundleA0G.putString("order_history_type", ECE.A00(216));
        EVR evr = new EVR();
        evr.setArguments(bundleA0G);
        c41161r5.DA5(evr, "order_history_fragment_tag");
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        if (c41161r5.A07()) {
            return;
        }
        super.onBackPressed();
    }
}
