package com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C22832AsQ;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.DMU;

/* loaded from: classes6.dex */
public final class Web2MobileOnboardingFragment extends BaseFragment {
    public final C0K4 A00 = C22832AsQ.A00(C0RG.A0C, this, 6);

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        DMU dmu = (DMU) C272118f.A01(82193);
        C24750yX.A0G(dmu, 0);
        ((BaseFragment) this).A01 = dmu;
    }
}
