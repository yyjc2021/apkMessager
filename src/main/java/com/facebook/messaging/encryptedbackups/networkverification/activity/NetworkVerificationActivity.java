package com.facebook.messaging.encryptedbackups.networkverification.activity;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationAskQRCodeFragment;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22364AkP;
import p000X.C18N;
import p000X.C18P;
import p000X.C273418w;
import p000X.C30600EVo;

/* loaded from: classes6.dex */
public final class NetworkVerificationActivity extends FbFragmentActivity {
    public final C273418w A00 = AbstractC22354AkF.A0U(this);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Fragment c30600EVo;
        super.A31(bundle);
        C18P.A11(AbstractC22364AkP.A0C(this), AbstractC165627oS.A0o(this.A00));
        boolean booleanExtra = getIntent().getBooleanExtra("is_education_flow", false);
        if (bundle == null) {
            Bundle bundleA0G = C18N.A0G();
            if (booleanExtra) {
                bundleA0G.putString("entrypoint", "inbox_banner");
                c30600EVo = new NetworkVerificationAskQRCodeFragment();
            } else {
                c30600EVo = new C30600EVo();
            }
            c30600EVo.setArguments(bundleA0G);
            AbstractC22364AkP.A0s(c30600EVo, this);
        }
    }
}
