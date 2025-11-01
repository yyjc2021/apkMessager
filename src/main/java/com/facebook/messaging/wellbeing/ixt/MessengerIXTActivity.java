package com.facebook.messaging.wellbeing.ixt;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36766Hcw;
import p000X.AbstractC44889LAi;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C44871L9k;
import p000X.C47782MoA;
import p000X.C48345Mzi;
import p000X.JT1;

/* loaded from: classes9.dex */
public final class MessengerIXTActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        ((C48345Mzi) AbstractC29061Hl.A06(AbstractC22361AkM.A0B(this), 131657)).A00();
        super.A2n();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        C48345Mzi c48345Mzi = (C48345Mzi) AbstractC29061Hl.A06(fbUserSessionA0B, 131657);
        JT1 jt1 = c48345Mzi.A01;
        if (jt1 == null) {
            C18960nH.A02(MessengerIXTActivity.class, "Empty parse result from ixt in-memory store");
            finish();
        } else {
            c48345Mzi.A00 = new C47782MoA(this);
            AbstractC36766Hcw.A02(this, jt1, AbstractC44889LAi.A00(this, fbUserSessionA0B), C44871L9k.A01, AnonymousClass001.A0w());
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
    }
}
