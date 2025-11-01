package com.facebook.messaging.encryptedbackups.defaulteb.nux;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupFragment;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.Aws;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C22395Akv;
import p000X.C24750yX;
import p000X.C27349Ct9;
import p000X.C29677DwW;
import p000X.C29687Dwg;
import p000X.CIp;
import p000X.CJT;
import p000X.DGL;
import p000X.NL1;

/* loaded from: classes6.dex */
public final class EbDefaultUpsellPinHardBlockSetupFragment extends HsmPinCodeSetupFragment {
    public C27349Ct9 A00;
    public NL1 A01;
    public Aws A02;

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        super.A1S(bundle);
        NL1 nl1A0b = AbstractC22359AkK.A0b();
        C24750yX.A0G(nl1A0b, 0);
        this.A01 = nl1A0b;
        this.A00 = (C27349Ct9) AbstractC272018e.A05(82373);
        C29687Dwg c29687DwgA01 = C29687Dwg.A01(this, 22);
        C29687Dwg c29687DwgA012 = C29687Dwg.A01(this, 23);
        C0K4 c0k4A00 = C29687Dwg.A00(C0RG.A0C, c29687DwgA01, 20);
        Aws aws = (Aws) AbstractC22358AkJ.A0w(C29687Dwg.A01(c0k4A00, 21), c29687DwgA012, C29677DwW.A00(c0k4A00, null, 19), AbstractC93734aB.A1G(Aws.class));
        this.A02 = aws;
        if (aws == null) {
            str = "viewModel";
        } else {
            aws.A00(bundle, CIp.A03);
            C27349Ct9 c27349Ct9 = this.A00;
            if (c27349Ct9 != null) {
                DGL.A00(this, c27349Ct9.A02, new C22395Akv(this, 43), 53);
                C27349Ct9 c27349Ct92 = this.A00;
                if (c27349Ct92 != null) {
                    DGL.A00(this, c27349Ct92.A01, new C22395Akv(this, 44), 53);
                    return;
                }
            }
            str = "nuxPinSetupViewData";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment
    public void A1r() {
        super.A1r();
        A1d().A03();
    }

    @Override // com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment
    public void A1w() {
        C27349Ct9 c27349Ct9 = this.A00;
        if (c27349Ct9 == null) {
            C24750yX.A0O("nuxPinSetupViewData");
            throw C0RU.createAndThrow();
        }
        AbstractC22357AkI.A0G(c27349Ct9.A04).A01(c27349Ct9.A02, CJT.A04);
    }
}
