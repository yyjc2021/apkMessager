package com.facebook.xapp.messaging.threadview.overlay;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import p000X.AbstractC144326od;
import p000X.AbstractC22356AkH;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C18P;
import p000X.C22462Am2;
import p000X.C24309Bdi;
import p000X.C41681s6;
import p000X.C93814aK;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DisableTitleBarOverlayFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public final C0K4 A01 = AnonymousClass016.A01(new C22462Am2(this, 42));

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(683611161);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(-173257161, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-406932781);
        ((C93814aK) this.A01.getValue()).A02();
        C41681s6 c41681s6A00 = AbstractC144326od.A00(requireContext());
        Bundle bundleRequireArguments = requireArguments();
        boolean z = bundleRequireArguments.getBoolean(AbstractC93724aA.A00(1260));
        int i = bundleRequireArguments.getInt(AbstractC93724aA.A00(1650));
        String strA00 = AbstractC93724aA.A00(1654);
        Integer numA0h = bundleRequireArguments.containsKey(strA00) ? AbstractC22356AkH.A0h(bundleRequireArguments, strA00) : null;
        C24309Bdi c24309Bdi = new C24309Bdi();
        c24309Bdi.A02 = z;
        c24309Bdi.A00 = i;
        c24309Bdi.A01 = numA0h;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA03 = LithoView.A03(c24309Bdi, c41681s6A00);
        C0DX.A08(-431178921, iA02);
        return lithoViewA03;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(370266991);
        super.onDestroy();
        ((C93814aK) this.A01.getValue()).A05(-1);
        C0DX.A08(-629965506, iA02);
    }
}
