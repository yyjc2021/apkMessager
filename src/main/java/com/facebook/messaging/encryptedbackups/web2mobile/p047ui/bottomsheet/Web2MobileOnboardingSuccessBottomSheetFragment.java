package com.facebook.messaging.encryptedbackups.web2mobile.p047ui.bottomsheet;

import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC22353AkE;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C26886ClA;
import p000X.C273418w;
import p000X.C273518x;
import p000X.CLG;

/* loaded from: classes6.dex */
public final class Web2MobileOnboardingSuccessBottomSheetFragment extends MigBottomSheetDialogFragment {
    public final C273418w A00 = C273518x.A00(82193);
    public final C26886ClA A01 = new C26886ClA(this);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1491607371);
        super.onCreate(bundle);
        A1Z(true);
        C0M4 c0m4 = this.A00.A00;
        AbstractC22353AkE.A0b(c0m4).AV3("WEB_TO_MOBILE_ONBOARDING_FLOW_SUCCESS_SCREEN_IMPRESSION");
        AbstractC22353AkE.A0b(c0m4).A05(CLG.A05);
        C0DX.A08(1345591454, iA02);
    }
}
