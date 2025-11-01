package com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment;

import com.facebook.messaging.encryptedbackups.defaulteb.nux.EbDefaultUpsellPinHardBlockSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment;
import p000X.AbstractC23750vr;
import p000X.C27856DAm;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public class HsmPinCodeSetupFragment extends HsmPinCodeSetupBaseFragment implements InterfaceC50462OTv {
    public boolean A23() {
        boolean zA04;
        if (this instanceof EbNuxPinSetupFragment) {
            EbNuxPinSetupFragment ebNuxPinSetupFragment = (EbNuxPinSetupFragment) this;
            if (ebNuxPinSetupFragment instanceof AutoEbNuxPinSetupFragment) {
                return false;
            }
            zA04 = C27856DAm.A04(ebNuxPinSetupFragment);
        } else {
            if (this instanceof EotrPinCodeSetupFragment) {
                return A22() && !C27856DAm.A04(this);
            }
            if (!(this instanceof EbDefaultUpsellPinHardBlockSetupFragment)) {
                return false;
            }
            zA04 = C27856DAm.A04(this);
        }
        return !zA04;
    }

    public final boolean A24() {
        return AbstractC23750vr.A07("DefaultEbUpsell", "DefaultEbUpsellPinHardBlock").contains(A1a().getString("nux_type", ""));
    }
}
