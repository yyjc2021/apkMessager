package com.facebook.messaging.bubbles.inbox.activity;

import android.os.Bundle;
import android.view.ViewGroup;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.C0RU;
import p000X.C272118f;
import p000X.C34810Gfh;
import p000X.C41161r5;
import p000X.C5RF;
import p000X.ECF;
import p000X.EVi;
import p000X.HMH;
import p000X.InterfaceC50415ORq;

/* loaded from: classes7.dex */
public final class BubblesInboxActivity extends FbFragmentActivity implements InterfaceC50415ORq, HMH {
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
        ((C5RF) C272118f.A01(69035)).A09(AbstractC22361AkM.A0B(this), this);
        this.A00 = C41161r5.A03((ViewGroup) ECF.A0B(this), BH4(), new C34810Gfh(this, 1), false);
        EVi eVi = new EVi();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.DA5(eVi, "BubblesInboxActivity");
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
