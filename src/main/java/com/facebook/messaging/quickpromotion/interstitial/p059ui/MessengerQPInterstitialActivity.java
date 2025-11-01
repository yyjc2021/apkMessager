package com.facebook.messaging.quickpromotion.interstitial.p059ui;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.C0A7;
import p000X.C23342B4n;

/* loaded from: classes6.dex */
public final class MessengerQPInterstitialActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e009c);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B != null) {
            int i = bundleA0B.getInt("qp_template");
            if (Integer.valueOf(i) != null && i == 9) {
                C23342B4n c23342B4n = new C23342B4n(0);
                c23342B4n.setArguments(bundleA0B);
                c23342B4n.setRetainInstance(true);
                C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                c0a7A0F.A0T(c23342B4n, "MessengerInterstitialBaseFragment", R.id._name_removed__res_0x7f0b0588);
                c0a7A0F.A06();
                return;
            }
        }
        finish();
    }
}
