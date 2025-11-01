package com.facebook.messaging.location.addresspicker;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.messaging.location.picker.LocationPickerDialogFragment;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C186188pa;
import p000X.C24750yX;
import p000X.C42543KBp;
import p000X.C93814aK;
import p000X.Fx1;
import p000X.InterfaceC55677Rme;

/* loaded from: classes7.dex */
public final class AddressPickerLocationDialogFragment extends LocationPickerDialogFragment {
    public InputMethodManager A00;
    public Fx1 A01;
    public C93814aK A02;
    public final InterfaceC55677Rme A03 = new C42543KBp(this, 3);

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1686239466);
        super.onCreate(bundle);
        this.A00 = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        A0q(2, C01942._name_removed__res_0x7f1f04ef);
        C0DX.A08(-1306980220, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1243769765);
        super.onDestroyView();
        C93814aK c93814aK = this.A02;
        if (c93814aK == null) {
            C24750yX.A0O("viewOrientationLockHelper");
            throw C0RU.createAndThrow();
        }
        c93814aK.A05(-1);
        C0DX.A08(829865190, iA02);
    }

    @Override // com.facebook.messaging.location.picker.LocationPickerDialogFragment, com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = ((C186188pa) AbstractC272018e.A05(65538)).A00(getContext());
        Activity activityA1J = A1J();
        if (activityA1J != null) {
            activityA1J.setRequestedOrientation(1);
        }
        C93814aK c93814aK = this.A02;
        if (c93814aK == null) {
            C24750yX.A0O("viewOrientationLockHelper");
            throw C0RU.createAndThrow();
        }
        c93814aK.A02();
    }
}
