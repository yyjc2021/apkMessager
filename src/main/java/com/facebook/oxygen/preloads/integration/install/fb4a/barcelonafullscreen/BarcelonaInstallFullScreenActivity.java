package com.facebook.oxygen.preloads.integration.install.fb4a.barcelonafullscreen;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22356AkH;
import p000X.C0X0;
import p000X.C23073Awe;
import p000X.C24750yX;
import p000X.CD2;

/* loaded from: classes6.dex */
public final class BarcelonaInstallFullScreenActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        BH4().A1I(new C23073Awe(this, 14), false);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B == null) {
            finish();
            return;
        }
        C0X0 c0x0BH4 = BH4();
        C24750yX.A0G(c0x0BH4, 0);
        CD2 cd2 = new CD2();
        cd2.setArguments(bundleA0B);
        cd2.A0x(c0x0BH4, "MainEntryBottomSheetDialogFragment");
    }
}
