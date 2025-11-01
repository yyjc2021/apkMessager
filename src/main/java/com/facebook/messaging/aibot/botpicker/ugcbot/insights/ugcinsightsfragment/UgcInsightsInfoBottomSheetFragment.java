package com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22362AkN;
import p000X.AbstractC93734aB;
import p000X.BSX;
import p000X.BTS;
import p000X.C0DX;
import p000X.C0JZ;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C22928Au0;
import p000X.C23108AxF;
import p000X.C24750yX;
import p000X.C24884Bmz;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29676DwV;
import p000X.C29683Dwc;
import p000X.C56332fO;
import p000X.D9Z;
import p000X.InterfaceC34511e5;
import p000X.InterfaceC875145m;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class UgcInsightsInfoBottomSheetFragment extends BaseMigBottomSheetDialogFragment implements InterfaceC34511e5 {
    public InterfaceC875145m A00;
    public LithoView A01;
    public MigColorScheme A02;
    public final C273418w A03 = C273318u.A00(82351);
    public final C0K4 A04 = AbstractC22352AkD.A0C(C29683Dwc.A01(this, 5), C29683Dwc.A01(this, 6), C29676DwV.A00(this, null, 3), AbstractC93734aB.A1G(C23108AxF.class));

    @Override // p000X.InterfaceC34511e5
    public void Cxn(InterfaceC875145m interfaceC875145m) {
        C24750yX.A0G(interfaceC875145m, 0);
        this.A00 = interfaceC875145m;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-2125799102);
        super.onCreate(bundle);
        this.A02 = AbstractC22362AkN.A0k(this);
        C0DX.A08(-884897257, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2058209053);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(1903518970, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        BSX bsx;
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A1V().A0B(3);
        A1V().A0O = false;
        A1V().A0G(new C22928Au0(this, 2));
        D9Z d9z = (D9Z) C273418w.A0D(this.A03);
        BTS btsA00 = C23108AxF.A00(this.A04);
        long j = (btsA00 == null || (bsx = (BSX) btsA00.A01) == null || (str = bsx.A07) == null) ? 0L : Long.parseLong(str);
        C56332fO c56332fOA02 = D9Z.A02(d9z);
        if (C0JZ.A00(c56332fOA02)) {
            AbstractC22362AkN.A1E(c56332fOA02, "insights_info_bottom_sheet_shown", j);
        }
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            FbUserSession fbUserSession = this.fbUserSession;
            MigColorScheme migColorScheme = this.A02;
            if (migColorScheme == null) {
                AbstractC22352AkD.A15();
                throw C0RU.createAndThrow();
            }
            C24750yX.A0G(fbUserSession, 1);
            C24884Bmz c24884Bmz = new C24884Bmz();
            c24884Bmz.A00 = fbUserSession;
            c24884Bmz.A01 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24884Bmz);
        }
    }
}
