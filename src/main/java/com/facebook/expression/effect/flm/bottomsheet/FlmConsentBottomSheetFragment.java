package com.facebook.expression.effect.flm.bottomsheet;

import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.BitSet;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC165617oR;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C18P;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26u;
import p000X.C41681s6;
import p000X.C43769Kkr;
import p000X.C50366OOc;
import p000X.C55321RfK;
import p000X.EnumC39760IuT;
import p000X.EnumC39896Iwf;
import p000X.FU1;
import p000X.IGC;
import p000X.Ls8;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class FlmConsentBottomSheetFragment extends MigBottomSheetDialogFragment {
    public final C0K4 A02 = AnonymousClass016.A01(new C50366OOc(this, 1));
    public final C0K4 A00 = AnonymousClass016.A01(new C55321RfK(this, 49));
    public final C0K4 A01 = AnonymousClass016.A01(new C50366OOc(this, 0));

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        Ls8 ls8 = new Ls8();
        IGC igc = new IGC(ls8, c41681s6, 0, 0);
        igc.A03 = new String[]{"fbUserSession", "forceDarkMode", Property.SYMBOL_Z_ORDER_SOURCE, "viewModel"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        igc.A02 = bitSetA1D;
        igc.A00 = ls8;
        igc.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ls8.A00 = this.fbUserSession;
        bitSetA1D.set(0);
        igc.A00.A01 = (FU1) this.A02.getValue();
        igc.A02.set(3);
        igc.A00.A03 = C18P.A1Z(this.A01);
        igc.A02.set(1);
        igc.A00.A02 = (EnumC39896Iwf) this.A00.getValue();
        igc.A02.set(2);
        C26u c26uA00 = C26D.A00(c41681s6);
        igc.A0b(70.0f);
        igc.A0T();
        c26uA00.A2O(igc);
        return c26uA00.A00;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        Function1 function1 = ((FU1) this.A02.getValue()).A00.A0A;
        if (function1 != null) {
            function1.invoke(EnumC39760IuT.A03);
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1281846652);
        super.onCreate(bundle);
        if (C18P.A1Z(this.A01)) {
            this.overrideColorScheme = (MigColorScheme) AbstractC165617oR.A0l(this, 66204);
        }
        ((FU1) this.A02.getValue()).A01 = new C43769Kkr(this, 40);
        C0DX.A08(2033535370, iA02);
    }
}
