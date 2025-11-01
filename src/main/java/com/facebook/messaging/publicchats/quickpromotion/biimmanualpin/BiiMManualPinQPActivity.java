package com.facebook.messaging.publicchats.quickpromotion.biimmanualpin;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC165627oS;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1C7;
import p000X.C82J;

/* loaded from: classes5.dex */
public final class BiiMManualPinQPActivity extends FbFragmentActivity {
    public FbUserSession A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC165627oS.A0L().A03(this);
        long longExtra = getIntent().getLongExtra("channel_id", 0L);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ((C82J) C1C7.A05(fbUserSession, 66846)).A04(this, this, longExtra, false);
    }
}
