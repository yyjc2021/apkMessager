package com.facebook.messaging.aibot.launcher.activity;

import android.os.Bundle;
import android.util.AttributeSet;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import java.io.Serializable;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C23326B3v;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26u;
import p000X.C41161r5;

/* loaded from: classes6.dex */
public final class AiStudioImmersiveThreadFirstBloksActivity extends FbFragmentActivity {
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
        LithoView lithoView = new LithoView(this, (AttributeSet) null);
        C26u c26uA00 = C26D.A00(lithoView.A0A);
        c26uA00.A15(-16777216);
        c26uA00.A0K();
        lithoView.A10(c26uA00.A00);
        setContentView(lithoView);
        Serializable serializableExtra = getIntent().getSerializableExtra("AiStudioImmersiveThreadFirstBloksActivity.entry_point");
        C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.analytics.structuredlogger.enums.AIAgentEntryPoint");
        A2g();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        C23326B3v c23326B3v = new C23326B3v();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("UgcAiBotPickerImmersiveThreadFirstBloksFragment.finish_activity_on_close", true);
        if (serializableExtra != null) {
            bundleA0G.putSerializable("UgcAiBotPickerImmersiveThreadFirstBloksFragment.entry_point", serializableExtra);
        }
        c23326B3v.setArguments(bundleA0G);
        c41161r5.DA6(c23326B3v, C0RG.A0Y, C23326B3v.__redex_internal_original_name);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC882149b
    public boolean AOM() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC882149b
    public boolean AON() {
        return true;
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
