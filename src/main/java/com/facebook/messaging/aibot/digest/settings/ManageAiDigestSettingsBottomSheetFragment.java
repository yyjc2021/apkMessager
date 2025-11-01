package com.facebook.messaging.aibot.digest.settings;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C22602AoL;
import p000X.C22782ArZ;
import p000X.C23127Axe;
import p000X.C24750yX;
import p000X.C27633Cz0;
import p000X.C29211Dow;
import p000X.C29676DwV;
import p000X.C29683Dwc;

/* loaded from: classes6.dex */
public final class ManageAiDigestSettingsBottomSheetFragment extends MigBottomSheetDialogFragment {
    public C27633Cz0 A00;
    public final C0K4 A01;

    public ManageAiDigestSettingsBottomSheetFragment() {
        C29683Dwc c29683DwcA01 = C29683Dwc.A01(this, 49);
        C29211Dow c29211Dow = C29211Dow.A00;
        C0K4 c0k4A00 = C22782ArZ.A00(C0RG.A0C, c29683DwcA01, 0);
        this.A01 = AbstractC22352AkD.A0C(C22782ArZ.A01(c0k4A00, 1), c29211Dow, C29676DwV.A00(c0k4A00, null, 15), AbstractC93734aB.A1G(C23127Axe.class));
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1885458707);
        super.onDestroy();
        ((C23127Axe) this.A01.getValue()).A00();
        C0DX.A08(1096385449, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(684624913);
        super.onResume();
        C27633Cz0 c27633Cz0 = this.A00;
        if (c27633Cz0 != null) {
            c27633Cz0.A02();
        }
        C0DX.A08(664371399, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ((C23127Axe) this.A01.getValue()).A01();
        C27633Cz0 c27633Cz0 = new C27633Cz0(this, C22602AoL.A01(this, 21));
        this.A00 = c27633Cz0;
        c27633Cz0.A01();
    }
}
