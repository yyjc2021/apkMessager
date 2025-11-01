package com.facebook.oxygen.preloads.integration.install.fb4a.barcelonabottomsheet;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22356AkH;
import p000X.C0X0;
import p000X.C18960nH;
import p000X.C23073Awe;
import p000X.C24750yX;
import p000X.CD1;

/* loaded from: classes6.dex */
public final class ThreadsInstallBottomSheetActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        BH4().A1I(new C23073Awe(this, 13), false);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B == null) {
            C18960nH.A0E("ThreadsInstallBottomSheetActivity", "No arguments provided");
            finish();
            return;
        }
        C0X0 c0x0BH4 = BH4();
        C24750yX.A0G(c0x0BH4, 0);
        CD1 cd1 = new CD1();
        cd1.setArguments(bundleA0B);
        cd1.A0x(c0x0BH4, "MainEntryBottomSheetDialogFragment");
    }
}
