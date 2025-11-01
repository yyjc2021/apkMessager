package com.facebook.messaging.encryptedbackups.passkey.p046ui.setup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C22378Ake;
import p000X.C22448Alo;
import p000X.C22452Als;
import p000X.C23088Awu;
import p000X.C24750yX;
import p000X.C27583Cy1;
import p000X.C28562Dcq;
import p000X.C29677DwW;
import p000X.C33841cs;
import p000X.EnumC25999CMt;
import p000X.EnumC26000CMu;
import p000X.NL1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbPasskeySetupFragment extends BaseFragment {
    public C23088Awu A00;
    public NL1 A01;

    public static final void A07(EbPasskeySetupFragment ebPasskeySetupFragment) {
        String str;
        C23088Awu c23088Awu = ebPasskeySetupFragment.A00;
        if (c23088Awu == null) {
            str = "viewModel";
        } else {
            C27583Cy1 c27583Cy1 = c23088Awu.A03;
            if (c27583Cy1 != null) {
                c27583Cy1.A01.flowEndCancel(c27583Cy1.A00, CancelReason.USER_CANCELLED);
            }
            if (!ebPasskeySetupFragment.A1n()) {
                FragmentActivity activity = ebPasskeySetupFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            NL1 nl1 = ebPasskeySetupFragment.A01;
            if (nl1 != null) {
                Intent intentA02 = nl1.A02(Bundle.EMPTY, ebPasskeySetupFragment.A1b(), ebPasskeySetupFragment, EnumC26000CMu.A0X.key, ebPasskeySetupFragment.A1n());
                if (intentA02 != null) {
                    ebPasskeySetupFragment.A1Y(intentA02);
                    return;
                }
                return;
            }
            str = "intentBuilder";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        C22452Als c22452AlsA00 = C22452Als.A00(this, 26);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C22452Als.A00(C22452Als.A00(this, 23), 24));
        this.A00 = (C23088Awu) AbstractC22358AkJ.A0w(C22452Als.A00(c0k4A00, 25), c22452AlsA00, C29677DwW.A00(c0k4A00, null, 38), AbstractC93734aB.A1G(C23088Awu.class));
        this.A01 = AbstractC22359AkK.A0b();
        C23088Awu c23088Awu = this.A00;
        if (c23088Awu == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        if (bundle == null) {
            UserFlowLogger userFlowLogger = c23088Awu.A05;
            C24750yX.A0G(userFlowLogger, 0);
            long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(231346147);
            C27583Cy1 c27583Cy1 = new C27583Cy1();
            c27583Cy1.A01 = userFlowLogger;
            c27583Cy1.A00 = jGenerateNewFlowId;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C28562Dcq c28562Dcq = new C28562Dcq();
            c28562Dcq.A00 = c27583Cy1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C33841cs c33841cs = c23088Awu.impl;
            if (c33841cs != null) {
                c33841cs.A01(c28562Dcq);
            }
            C27583Cy1 c27583Cy12 = c28562Dcq.A00;
            c23088Awu.A03 = c27583Cy12;
            if (c27583Cy12 != null) {
                c27583Cy12.A01.flowStart(c27583Cy12.A00, new UserFlowConfig(EnumC25999CMt.A0L.toString(), false));
            }
            C27583Cy1 c27583Cy13 = c23088Awu.A03;
            if (c27583Cy13 != null) {
                c27583Cy13.A00("PASSKEY_UPSELL_SCREEN_IMPRESSION");
            }
        }
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C23088Awu c23088Awu = this.A00;
        if (c23088Awu == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        AbstractC22362AkN.A1C(this, C22378Ake.A0I(view, this, null, 7), c23088Awu.A08);
        C22448Alo.A02(this, AbstractC22355AkG.A0E(this), 35);
    }
}
