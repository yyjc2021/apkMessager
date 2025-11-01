package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC18000lS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22360AkL;
import p000X.AbstractC26376CcS;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C27127CpJ;
import p000X.C27609CyX;
import p000X.C29671DwQ;
import p000X.C29966E3h;
import p000X.CLG;
import p000X.DGL;
import p000X.EnumC25999CMt;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public class EbSetupRecoveryCodeFragment extends BaseFragment implements InterfaceC50462OTv {
    public C27127CpJ A00;
    public C27609CyX A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public final C0K4 A05 = AnonymousClass016.A01(C29671DwQ.A00(this, 46));

    public static final void A07(EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment) {
        Context contextRequireContext = ebSetupRecoveryCodeFragment.requireContext();
        C27609CyX c27609CyX = ebSetupRecoveryCodeFragment.A01;
        if (c27609CyX == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        AbstractC18000lS.A02(contextRequireContext, c27609CyX.A00, null);
        if (Build.VERSION.SDK_INT < 33) {
            AbstractC165607oQ.A1G(ebSetupRecoveryCodeFragment.requireContext(), ebSetupRecoveryCodeFragment.getText(2132031483), 0);
        }
    }

    public static final void A08(EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment) {
        if (!ebSetupRecoveryCodeFragment.A04) {
            ebSetupRecoveryCodeFragment.A1d().A09("SETUP_ADVANCED_SETUP_40DIGIT_CODE_SETUP_CANCEL_CLICK");
            return;
        }
        C27127CpJ c27127CpJ = ebSetupRecoveryCodeFragment.A00;
        if (c27127CpJ == null) {
            C24750yX.A0O("generateRecoveryCodeFlowLogger");
            throw C0RU.createAndThrow();
        }
        Long l = c27127CpJ.A00;
        if (l != null) {
            AbstractC22360AkL.A1C(c27127CpJ.A01, "GENERATE_NEW_RECOVERY_CODE_BACK_BUTTON_CLICKED", l.longValue());
        }
        Long l2 = c27127CpJ.A00;
        if (l2 != null) {
            AbstractC93744aC.A0O(c27127CpJ.A01).flowEndCancel(l2.longValue(), CancelReason.USER_CANCELLED);
            c27127CpJ.A00 = null;
        }
    }

    public static final void A09(EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment, String str, String str2) {
        if (!ebSetupRecoveryCodeFragment.A04) {
            ebSetupRecoveryCodeFragment.A1d().A09(str2);
            return;
        }
        C27127CpJ c27127CpJ = ebSetupRecoveryCodeFragment.A00;
        if (c27127CpJ == null) {
            C24750yX.A0O("generateRecoveryCodeFlowLogger");
            throw C0RU.createAndThrow();
        }
        Long l = c27127CpJ.A00;
        if (l != null) {
            AbstractC22360AkL.A1C(c27127CpJ.A01, str, l.longValue());
        }
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = A1a().getBoolean("is_generate_new_recovery_code_flow");
        this.A02 = A1a().getString("entry_point_key");
        super.A1S(bundle);
        this.A01 = new C27609CyX(BaseFragment.A02(this, 82376), requireContext());
        C27127CpJ c27127CpJ = (C27127CpJ) AbstractC272018e.A05(82202);
        C24750yX.A0G(c27127CpJ, 0);
        this.A00 = c27127CpJ;
        if (this.A04) {
            EnumC25999CMt enumC25999CMtA00 = AbstractC26376CcS.A00(this.A02);
            if (enumC25999CMtA00 == null) {
                enumC25999CMtA00 = EnumC25999CMt.A0f;
            }
            C0M4 c0m4 = c27127CpJ.A01.A00;
            long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(231356320);
            Long lValueOf = Long.valueOf(jGenerateNewFlowId);
            c27127CpJ.A00 = lValueOf;
            if (lValueOf != null) {
                UserFlowLogger userFlowLoggerA0b = AbstractC22355AkG.A0b(c0m4);
                String string = enumC25999CMtA00.toString();
                AbstractC22355AkG.A1T(userFlowLoggerA0b, string, jGenerateNewFlowId, false);
                AbstractC22360AkL.A17(c0m4, string, jGenerateNewFlowId);
            }
        }
    }

    public final void A1o() {
        A09(this, "GENERATE_NEW_RECOVERY_CODE_SUCCESS", "SETUP_ADVANCED_SETUP_40DIGIT_CODE_SETUP_SUCCESS");
        if (!this.A04) {
            A1d().A05(CLG.A06);
        }
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        A08(this);
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        bundle.putBoolean("KEY_SHOWN_RC_COPIED", this.A03);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C27609CyX c27609CyX = this.A01;
        if (c27609CyX != null) {
            DGL.A00(this, c27609CyX.A02, C29966E3h.A00(this, 38), 68);
            C27609CyX c27609CyX2 = this.A01;
            if (c27609CyX2 != null) {
                c27609CyX2.A00();
                A1g();
                return;
            }
        }
        C24750yX.A0O("viewData");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        int iA02 = C0DX.A02(-1120959267);
        this.A03 = bundle != null ? AbstractC165627oS.A1V(bundle.getBoolean("KEY_SHOWN_RC_COPIED", false) ? 1 : 0) : false;
        super.onViewStateRestored(bundle);
        C0DX.A08(93101458, iA02);
    }
}
