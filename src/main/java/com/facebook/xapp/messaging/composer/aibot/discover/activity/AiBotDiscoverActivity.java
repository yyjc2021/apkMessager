package com.facebook.xapp.messaging.composer.aibot.discover.activity;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC76793hO;
import p000X.C273418w;
import p000X.C27410CuX;
import p000X.C29993E4i;
import p000X.HXU;

/* loaded from: classes6.dex */
public final class AiBotDiscoverActivity extends FbFragmentActivity {
    public final C273418w A00 = AbstractC22354AkF.A0C();

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA0J = AbstractC22360AkL.A0J(this, this.A00);
        C27410CuX c27410CuX = (C27410CuX) AbstractC272018e.A05(81943);
        if (getIntent().getBooleanExtra(AbstractC76793hO.A00(424), false)) {
            HXU.A00(this);
        }
        c27410CuX.A00(this, fbUserSessionA0J, null, C29993E4i.A00);
    }
}
