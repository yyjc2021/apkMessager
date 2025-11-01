package com.facebook.messaging.reels.viewer;

import android.R;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22356AkH;
import p000X.C0A7;
import p000X.C0X0;
import p000X.C18N;
import p000X.C23321B3q;

/* loaded from: classes6.dex */
public final class MessengerReelsViewerActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        C0X0 c0x0BH4 = BH4();
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B == null) {
            bundleA0B = C18N.A0G();
        }
        C23321B3q c23321B3q = new C23321B3q();
        c23321B3q.setArguments(bundleA0B);
        C0A7 c0a7 = new C0A7(c0x0BH4);
        c0a7.A0P(c23321B3q, R.id.content);
        c0a7.A06();
    }
}
