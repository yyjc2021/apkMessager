package com.facebook.messaging.wellbeing.ondevicenudity.banners.bottomsheet;

import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AIF;
import p000X.C0DX;
import p000X.C142566lf;
import p000X.InterfaceC22035AeX;
import p000X.InterfaceC22212Ahp;

/* loaded from: classes4.dex */
public final class ODNCBottomSheetFragment extends MigBottomSheetDialogFragment {
    public InterfaceC22212Ahp A00;
    public C142566lf A01;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1214918193);
        if (bundle != null || this.A01 == null) {
            A10();
        }
        super.onCreate(bundle);
        C0DX.A08(-129086198, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        AIF aif;
        InterfaceC22035AeX interfaceC22035AeX;
        int iA02 = C0DX.A02(-1104648774);
        super.onDestroy();
        C142566lf c142566lf = this.A01;
        if (c142566lf != null && (aif = (AIF) c142566lf.A00().A00(AIF.A02)) != null && (interfaceC22035AeX = aif.A00) != null) {
            interfaceC22035AeX.Br7(0L);
        }
        C0DX.A08(834212824, iA02);
    }
}
