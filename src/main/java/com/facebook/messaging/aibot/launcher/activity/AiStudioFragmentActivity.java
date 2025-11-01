package com.facebook.messaging.aibot.launcher.activity;

import android.os.Bundle;
import android.view.Window;
import com.facebook.base.activity.FbFragmentActivity;
import java.io.Serializable;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18O;
import p000X.C22367AkT;
import p000X.C24750yX;
import p000X.C2ON;
import p000X.C41161r5;

/* loaded from: classes6.dex */
public final class AiStudioFragmentActivity extends FbFragmentActivity {
    public C41161r5 A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.A06();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = C41161r5.A03(AbstractC22357AkI.A0E(this), BH4(), null, false);
        Serializable serializableExtra = getIntent().getSerializableExtra("AiStudioFragmentActivity.entry_point");
        C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.analytics.structuredlogger.enums.AIAgentEntryPoint");
        C2ON c2on = (C2ON) serializableExtra;
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(AbstractC22352AkD.A06(0));
        }
        AbstractC22357AkI.A17(this, A2g());
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            C0X0 c0x0BH4 = BH4();
            C41161r5 c41161r5 = this.A00;
            if (c41161r5 == null) {
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            }
            c22367AkTA0G.A08(this, c0x0BH4, c2on, c41161r5, true, false);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (BH4().A0T() != 1) {
            C41161r5 c41161r5 = this.A00;
            if (c41161r5 == null) {
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            }
            if (!c41161r5.A07()) {
                super.onBackPressed();
                return;
            }
        }
        finish();
    }
}
