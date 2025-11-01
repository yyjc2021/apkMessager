package com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.BottomSheetState;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC26031CPa;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C1GB;
import p000X.C24600BiP;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27850D9t;
import p000X.CLB;
import p000X.EAA;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbOneTimeCodeVerifiedDevicesBottomSheet extends MigBottomSheetDialogFragment {
    public EAA A00;
    public BottomSheetState A01;
    public C27850D9t A02;
    public FbUserSession A03;
    public final C273418w A05 = AbstractC22354AkF.A0L();
    public final C273418w A04 = AbstractC22354AkF.A0E();

    public static final C1GB A06(EAA eaa, EbOneTimeCodeVerifiedDevicesBottomSheet ebOneTimeCodeVerifiedDevicesBottomSheet, BottomSheetState bottomSheetState) {
        BottomSheetState.Visible visible;
        String str;
        if (bottomSheetState == null || eaa == null) {
            return AbstractC22352AkD.A0P();
        }
        FbUserSession fbUserSession = ebOneTimeCodeVerifiedDevicesBottomSheet.A03;
        if (fbUserSession == null) {
            str = "userSession";
        } else {
            MigColorScheme migColorSchemeA1U = ebOneTimeCodeVerifiedDevicesBottomSheet.A1U();
            C27850D9t c27850D9t = ebOneTimeCodeVerifiedDevicesBottomSheet.A02;
            if (c27850D9t != null) {
                CLB clb = CLB.A04;
                BottomSheetState bottomSheetState2 = ebOneTimeCodeVerifiedDevicesBottomSheet.A01;
                AbstractC26031CPa abstractC26031CPaA03 = c27850D9t.A03(clb, (!(bottomSheetState2 instanceof BottomSheetState.Visible) || (visible = (BottomSheetState.Visible) bottomSheetState2) == null) ? false : visible.A01);
                boolean zA0H = AbstractC22357AkI.A0V(ebOneTimeCodeVerifiedDevicesBottomSheet.A04).A0H();
                C24750yX.A0G(migColorSchemeA1U, 2);
                C24600BiP c24600BiP = new C24600BiP();
                c24600BiP.A00 = fbUserSession;
                c24600BiP.A04 = migColorSchemeA1U;
                c24600BiP.A02 = bottomSheetState;
                c24600BiP.A03 = abstractC26031CPaA03;
                c24600BiP.A01 = eaa;
                c24600BiP.A05 = zA0H;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24600BiP;
            }
            str = "restoreBtnUtil";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4C1
    public void A17() {
        AbstractC22356AkH.A0T(this.A05).A08("OTC_VIEW_ALL_DEVICES_SCREEN");
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-473761177);
        super.onCreate(bundle);
        this.A03 = C18P.A0L(this);
        AbstractC272018e.A05(147779);
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession == null) {
            C24750yX.A0O("userSession");
            throw C0RU.createAndThrow();
        }
        this.A02 = new C27850D9t(fbUserSession);
        C0DX.A08(-227610738, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        EAA eaa = this.A00;
        if (eaa != null) {
            eaa.Bs6();
        }
    }
}
