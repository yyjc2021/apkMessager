package com.facebook.messaging.interstitial;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import p000X.C0A7;
import p000X.C0X0;
import p000X.ECF;
import p000X.ECH;
import p000X.EVS;
import p000X.InterfaceC50571OZg;
import p000X.ViewOnClickListenerC34508Gag;

/* loaded from: classes7.dex */
public class InstallFb4aInterstitialActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e035f);
        String stringExtra = getIntent().getStringExtra("extra_user_id");
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b171f);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        KeyEvent.Callback callbackFindViewById = findViewById(R.id._name_removed__res_0x7f0b171c);
        C0X0 c0x0BH4 = BH4();
        Preconditions.checkNotNull(callbackFindViewById);
        ((InterfaceC50571OZg) callbackFindViewById).CwY(new ViewOnClickListenerC34508Gag(this, c0x0BH4, 27));
        C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
        EVS evs = new EVS();
        evs.setArguments(ECH.A04("extra_user_id", stringExtra));
        c0a7A0F.A0P(evs, R.id._name_removed__res_0x7f0b08f6);
        c0a7A0F.A06();
    }
}
