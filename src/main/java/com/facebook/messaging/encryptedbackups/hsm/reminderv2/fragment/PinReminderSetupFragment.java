package com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupFragment;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C27645CzG;
import p000X.C29966E3h;
import p000X.DGL;

/* loaded from: classes6.dex */
public final class PinReminderSetupFragment extends HsmPinCodeSetupFragment {
    public C27645CzG A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String string;
        super.A1S(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (string = bundle2.getString("pr_entrypoint")) == null) {
            string = "";
        }
        this.A03 = !string.equals("bottomsheet");
        this.A00 = (C27645CzG) BaseFragment.A03(this, 82203);
        DGL.A00(this, A1p().A05, C29966E3h.A00(this, 3), 55);
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment
    public void A1w() {
        C27645CzG c27645CzG;
        String str;
        boolean z = this.A03;
        boolean z2 = this.A02;
        if (z) {
            if (z2) {
                C27645CzG c27645CzG2 = this.A00;
                if (c27645CzG2 != null) {
                    c27645CzG2.A01("HIGH_FRICTION_PIN_RESET_CONFIRM_SUCCESS");
                    c27645CzG = this.A00;
                    if (c27645CzG != null) {
                        str = "HIGH";
                        c27645CzG.A04(str, "PIN_RESET");
                    }
                }
                C24750yX.A0O("logger");
                throw C0RU.createAndThrow();
            }
        } else if (z2) {
            C27645CzG c27645CzG3 = this.A00;
            if (c27645CzG3 != null) {
                c27645CzG3.A01("LOW_FRICTION_PIN_RESET_CONFIRM_SUCCESS");
                c27645CzG = this.A00;
                if (c27645CzG != null) {
                    str = "LOW";
                    c27645CzG.A04(str, "PIN_RESET");
                }
            }
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        super.A1w();
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment
    public void A1x() {
        C27645CzG c27645CzG;
        String str;
        boolean z = this.A03;
        boolean z2 = this.A02;
        if (z) {
            c27645CzG = this.A00;
            if (z2) {
                if (c27645CzG != null) {
                    str = "HIGH_FRICTION_PIN_RESET_CONFIRM_NAVIGATE_BACK";
                    c27645CzG.A01(str);
                    super.A1x();
                    return;
                }
                C24750yX.A0O("logger");
                throw C0RU.createAndThrow();
            }
            if (c27645CzG != null) {
                str = "HIGH_FRICTION_PIN_RESET_CREATE_NAVIGATE_BACK";
                c27645CzG.A01(str);
                super.A1x();
                return;
            }
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        c27645CzG = this.A00;
        if (z2) {
            if (c27645CzG != null) {
                str = "LOW_FRICTION_PIN_RESET_CONFIRM_NAVIGATE_BACK";
                c27645CzG.A01(str);
                super.A1x();
                return;
            }
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        if (c27645CzG != null) {
            str = "LOW_FRICTION_PIN_RESET_CREATE_NAVIGATE_BACK";
            c27645CzG.A01(str);
            super.A1x();
            return;
        }
        C24750yX.A0O("logger");
        throw C0RU.createAndThrow();
    }
}
