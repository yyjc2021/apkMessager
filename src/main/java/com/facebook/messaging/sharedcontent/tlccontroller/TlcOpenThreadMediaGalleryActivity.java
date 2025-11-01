package com.facebook.messaging.sharedcontent.tlccontroller;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C22605AoO;
import p000X.C24750yX;
import p000X.C34810Gfh;
import p000X.C41161r5;
import p000X.EN4;
import p000X.EVa;
import p000X.InterfaceC877446q;

/* loaded from: classes7.dex */
public final class TlcOpenThreadMediaGalleryActivity extends FbFragmentActivity {
    public C41161r5 A00;
    public final InterfaceC877446q A02 = new EN4(this, 6);
    public final C0K4 A01 = AnonymousClass016.A00(C0RG.A0C, new C22605AoO(this, 46));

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
        AbstractC22357AkI.A17(this, AbstractC22361AkM.A0B(this));
        View viewAVz = this.A02.AVz();
        C24750yX.A0K(viewAVz, "null cannot be cast to non-null type android.view.ViewGroup");
        C41161r5 c41161r5A03 = C41161r5.A03((ViewGroup) viewAVz, BH4(), new C34810Gfh(this, 4), false);
        this.A00 = c41161r5A03;
        if (bundle == null) {
            int i = EVa.A04;
            ThreadKey threadKey = (ThreadKey) this.A01.getValue();
            C24750yX.A0G(threadKey, 1);
            EVa eVa = new EVa();
            eVa.setArguments(AbstractC22359AkK.A0A(threadKey));
            c41161r5A03.DA5(eVa, "tlc_media");
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.A07();
    }
}
