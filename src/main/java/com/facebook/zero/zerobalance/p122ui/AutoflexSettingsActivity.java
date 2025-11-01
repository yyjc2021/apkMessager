package com.facebook.zero.zerobalance.p122ui;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C271918d;
import p000X.C42039JuN;
import p000X.ECF;
import p000X.JXO;
import p000X.KIY;

/* loaded from: classes8.dex */
public class AutoflexSettingsActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        Intent intent = getIntent();
        String stringExtra = (intent == null || intent.getStringExtra("location") == null) ? "bookmark" : intent.getStringExtra("location");
        C271918d c271918dA0J = AbstractC22352AkD.A0J(this, 115181);
        this.A01 = c271918dA0J;
        this.A02 = ECF.A0U(this, 115187);
        AnonymousClass066.A00(c271918dA0J);
        JXO jxo = (JXO) c271918dA0J.get();
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        jxo.A01(this, fbUserSession, new KIY(this), stringExtra, "", false);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(1158671729);
        super.onPause();
        C0M4 c0m4 = this.A02;
        AnonymousClass066.A00(c0m4);
        ((C42039JuN) c0m4.get()).A02.DGl();
        C0DX.A07(-63720679, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(287857393);
        super.onResume();
        C0M4 c0m4 = this.A02;
        AnonymousClass066.A00(c0m4);
        C42039JuN c42039JuN = (C42039JuN) c0m4.get();
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        c42039JuN.A0I(fbUserSession);
        C0DX.A07(-691194338, iA00);
    }
}
