package com.facebook.rtc.localmediashare.p106ui;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.nux.MigNuxBottomSheet;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22352AkD;
import p000X.AbstractC79973nY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C187868si;
import p000X.C191228zL;
import p000X.C24750yX;
import p000X.C80113nm;

/* loaded from: classes6.dex */
public final class LmsNuxBottomSheetFragment extends MigNuxBottomSheet {
    public Function0 A00;
    public C80113nm A01;
    public final C0K4 A02 = AnonymousClass016.A01(new C191228zL(this, 46));

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-2146052418);
        super.onCreate(bundle);
        String string = requireArguments().getString("local_call_id");
        if (string == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(254759153, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A01 = AbstractC79973nY.A02(string);
        this.overrideColorScheme = AbstractC22352AkD.A0d(this.A02);
        C0DX.A08(1105148994, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(2058541363);
        super.onDestroyView();
        Function0 function0 = this.A00;
        if (function0 != null) {
            function0.invoke();
        }
        C0DX.A08(1726395426, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C80113nm c80113nm = this.A01;
        if (c80113nm == null) {
            C24750yX.A0O("rpStore");
            throw C0RU.createAndThrow();
        }
        this.A00 = c80113nm.A01(new C187868si(this, 16), true);
    }
}
