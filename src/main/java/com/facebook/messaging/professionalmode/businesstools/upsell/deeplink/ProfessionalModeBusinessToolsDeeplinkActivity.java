package com.facebook.messaging.professionalmode.businesstools.upsell.deeplink;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.professionalmode.businesstools.upsell.fullscreen.NeueNuxProfessionalModeBusinessToolsNuxFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.C0A7;
import p000X.C18N;

/* loaded from: classes6.dex */
public final class ProfessionalModeBusinessToolsDeeplinkActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        AbstractC22357AkI.A17(this, AbstractC22361AkM.A0B(this));
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(this);
        frameLayoutA08.setId(View.generateViewId());
        setContentView(frameLayoutA08);
        NeueNuxProfessionalModeBusinessToolsNuxFragment neueNuxProfessionalModeBusinessToolsNuxFragment = new NeueNuxProfessionalModeBusinessToolsNuxFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("arg_nux_flow_active", false);
        neueNuxProfessionalModeBusinessToolsNuxFragment.setArguments(bundleA0G);
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0P(neueNuxProfessionalModeBusinessToolsNuxFragment, frameLayoutA08.getId());
        c0a7A0F.A06();
    }
}
