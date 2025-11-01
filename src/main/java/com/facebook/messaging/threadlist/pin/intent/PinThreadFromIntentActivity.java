package com.facebook.messaging.threadlist.pin.intent;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC165627oS;
import p000X.AbstractC29061Hl;
import p000X.C82J;

/* loaded from: classes5.dex */
public final class PinThreadFromIntentActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        long longExtra = getIntent().getLongExtra("thread_id", 0L);
        if (longExtra != 0) {
            ((C82J) AbstractC29061Hl.A06(AbstractC165627oS.A0L().A03(this), 66846)).A04(this, this, longExtra, false);
        } else {
            finish();
        }
    }
}
