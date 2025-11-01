package com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment;

import android.os.Bundle;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.BCC;
import p000X.C0RU;
import p000X.C18O;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C27856DAm;
import p000X.C28516Dc6;
import p000X.C462621r;
import p000X.C4aJ;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.Cw6;
import p000X.EnumC25999CMt;

/* loaded from: classes6.dex */
public final class EotrPinCodeSetupFragment extends HsmDeleteAndResetPinFragment {
    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment
    public void A1w() {
        String str;
        Bundle bundle = this.mArguments;
        if (bundle != null && bundle.getBoolean("show_success_bottomsheet")) {
            if (C18O.A1W(A1q(), EnumC25999CMt.A0g)) {
                C462621r c462621r = ((HsmPinCodeSetupBaseFragment) this).A06;
                if (c462621r != null) {
                    c462621r.A00 = true;
                }
                str = "pinResetSuccessBottomSheetController";
            } else {
                AbstractC165627oS.A0L().A05(this);
                C462621r c462621r2 = ((HsmPinCodeSetupBaseFragment) this).A06;
                if (c462621r2 != null) {
                    c462621r2.A00(true);
                }
                str = "pinResetSuccessBottomSheetController";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        AbstractC165607oQ.A1D(requireContext(), 2132023640, 0);
        Cw6 cw6 = ((HsmPinCodeSetupBaseFragment) this).A07;
        if (cw6 == null) {
            str = "secureAuthListener";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        cw6.A00();
        if (A22()) {
            C27856DAm c27856DAmA1p = A1p();
            C1E6.A0E(new C28516Dc6(4), AbstractC22360AkL.A0k(c27856DAmA1p.A02, C99824lL.A02(AbstractC93734aB.A0U(), new C84803wu(BCC.class, "EncryptedBackupsPinResetPublishEvent", null, null, "fbandroid", 356010715, 0, 3346560934L, 3346560934L, false, true))), C4aJ.A00);
        }
        A20();
        A1s();
    }
}
