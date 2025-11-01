package com.facebook.messaging.encryptedbackups.networkverification.qrcode.displayqrcode.activity;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.displayqrcode.p044ui.NetworkVerificationDisplayQrCodeFragment;
import com.facebook.orca.R;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22364AkP;
import p000X.C0A7;
import p000X.C18P;
import p000X.C273418w;

/* loaded from: classes6.dex */
public final class NetworkVerificationDisplayQrCodeActivity extends FbFragmentActivity {
    public final C273418w A00 = AbstractC22354AkF.A0U(this);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        C18P.A11(AbstractC22364AkP.A0C(this), AbstractC165627oS.A0o(this.A00));
        if (bundle == null) {
            NetworkVerificationDisplayQrCodeFragment networkVerificationDisplayQrCodeFragment = new NetworkVerificationDisplayQrCodeFragment();
            AbstractC22360AkL.A12(networkVerificationDisplayQrCodeFragment, this);
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0S(networkVerificationDisplayQrCodeFragment, "Setup", R.id._name_removed__res_0x7f0b07af);
            c0a7A0F.A06();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }
}
