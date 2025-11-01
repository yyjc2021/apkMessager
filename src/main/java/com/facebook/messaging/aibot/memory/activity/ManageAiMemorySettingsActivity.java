package com.facebook.messaging.aibot.memory.activity;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C34781ei;
import p000X.C41161r5;
import p000X.C6Z;

/* loaded from: classes6.dex */
public final class ManageAiMemorySettingsActivity extends FbFragmentActivity {
    public C41161r5 A00;
    public final C34781ei A01 = AbstractC22359AkK.A0U();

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
    public void A31(Bundle bundle) throws NumberFormatException {
        super.A31(bundle);
        this.A00 = C41161r5.A03(AbstractC22357AkI.A0E(this), BH4(), null, false);
        String stringExtra = getIntent().getStringExtra("THREAD_ID");
        if (stringExtra == null) {
            stringExtra = C34781ei.A0E(A2g());
        }
        long j = Long.parseLong(stringExtra);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        C6Z c6z = new C6Z();
        AbstractC22362AkN.A19(c6z, "thread_ID", Long.valueOf(j));
        c41161r5.DA6(c6z, C0RG.A0u, "ManageAiMemoryFragmentContentTag");
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.Coh("ManageAiMemoryFragmentContentTag");
        finish();
        super.finish();
    }
}
