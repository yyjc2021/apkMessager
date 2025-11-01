package com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.activity;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.p045ui.NetworkVerificationEnterOtcFragment;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22364AkP;
import p000X.C18P;
import p000X.C273418w;

/* loaded from: classes6.dex */
public final class NetworkVerificationEnterOtcActivity extends FbFragmentActivity {
    public final C273418w A00 = AbstractC22354AkF.A0U(this);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        C18P.A11(AbstractC22364AkP.A0C(this), AbstractC165627oS.A0o(this.A00));
        if (bundle == null) {
            NetworkVerificationEnterOtcFragment networkVerificationEnterOtcFragment = new NetworkVerificationEnterOtcFragment();
            AbstractC22360AkL.A12(networkVerificationEnterOtcFragment, this);
            AbstractC22364AkP.A0s(networkVerificationEnterOtcFragment, this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }
}
