package com.facebook.messaging.chatheads.interstitialnux;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC48312Ay;
import p000X.C0X0;
import p000X.C18M;
import p000X.C24750yX;
import p000X.C46442M1g;

/* loaded from: classes6.dex */
public final class ChatHeadsInterstitialNuxLauncherActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof ChatHeadsInterstitialNuxFragment) {
            ((AbstractC48312Ay) fragment).A1K(new C46442M1g(this, 1));
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        AbstractC22357AkI.A17(this, AbstractC22361AkM.A0B(this));
        C0X0 c0x0BH4 = BH4();
        String strA00 = C18M.A00(1079);
        if (c0x0BH4.A0a(strA00) == null) {
            new ChatHeadsInterstitialNuxFragment().A0x(c0x0BH4, strA00);
        }
    }
}
