package com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22362AkN;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0JZ;
import p000X.C0K4;
import p000X.C22928Au0;
import p000X.C23108AxF;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29037Dlz;
import p000X.C29676DwV;
import p000X.C29683Dwc;
import p000X.C56332fO;
import p000X.D9Z;
import p000X.InterfaceC34511e5;
import p000X.InterfaceC875145m;

/* loaded from: classes6.dex */
public final class UgcInsightsBotFilterBottomSheetFragment extends BaseMigBottomSheetDialogFragment implements InterfaceC34511e5 {
    public InterfaceC875145m A00;
    public LithoView A01;
    public MigColorScheme A02;
    public final C0K4 A04 = AbstractC22352AkD.A0C(C29683Dwc.A01(this, 3), C29683Dwc.A01(this, 4), C29676DwV.A00(this, null, 2), AbstractC93734aB.A1G(C23108AxF.class));
    public final C273418w A03 = C273318u.A00(82351);

    @Override // p000X.InterfaceC34511e5
    public void Cxn(InterfaceC875145m interfaceC875145m) {
        C24750yX.A0G(interfaceC875145m, 0);
        this.A00 = interfaceC875145m;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1213365123);
        super.onCreate(bundle);
        this.A02 = AbstractC22362AkN.A0k(this);
        C0DX.A08(-761345304, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(641640358);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(-702762965, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C56332fO c56332fOA01 = D9Z.A01(this.A03);
        if (C0JZ.A00(c56332fOA01)) {
            AbstractC22352AkD.A1B(c56332fOA01, "insights_ai_selection_bottom_sheet_shown");
            c56332fOA01.Beo();
        }
        A1V().A0B(3);
        A1V().A0O = false;
        A1V().A0G(new C22928Au0(this, 1));
        AbstractC42681u7.A02(null, null, new C29037Dlz(this, null, 36), AbstractC22355AkG.A0E(this), 3);
    }
}
