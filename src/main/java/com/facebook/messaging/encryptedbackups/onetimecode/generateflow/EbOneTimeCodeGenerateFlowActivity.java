package com.facebook.messaging.encryptedbackups.onetimecode.generateflow;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22357AkI;
import p000X.C26857Ckh;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27611CyZ;
import p000X.CJU;

/* loaded from: classes6.dex */
public final class EbOneTimeCodeGenerateFlowActivity extends FbFragmentActivity {
    public final C273418w A00 = C273318u.A00(164078);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        overridePendingTransition(0, 0);
        AbstractC22357AkI.A17(this, A2g());
        C273418w.A0G(this.A00);
        new C27611CyZ(A2g(), this).A01(this, new C26857Ckh(this), getIntent().getBooleanExtra("is_push_notif_off", false) ? CJU.A03 : CJU.A04);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }
}
