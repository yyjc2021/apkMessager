package com.facebook.messaging.location.nearbyplacespicker;

import android.os.Bundle;
import com.facebook.messaging.location.picker.LocationPickerDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC22361AkM;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C40759JRe;
import p000X.C42543KBp;
import p000X.InterfaceC55677Rme;

/* loaded from: classes7.dex */
public final class NearbyPlacesPickerDialogFragment extends LocationPickerDialogFragment {
    public C40759JRe A00;
    public MigColorScheme A01;
    public final InterfaceC55677Rme A02 = new C42543KBp(this, 4);

    @Override // p000X.AbstractC48312Ay
    public boolean A1P() {
        return false;
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1932342024);
        super.onCreate(bundle);
        A0q(2, C01942._name_removed__res_0x7f1f04f4);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        this.A01 = migColorSchemeA0V;
        if (migColorSchemeA0V == null) {
            C24750yX.A0O("migColorScheme");
            throw C0RU.createAndThrow();
        }
        if (migColorSchemeA0V.BHB() == -16777216) {
            A0q(2, C01942._name_removed__res_0x7f1f04f5);
        } else {
            A0q(2, C01942._name_removed__res_0x7f1f04f4);
        }
        C0DX.A08(-144997863, iA02);
    }
}
