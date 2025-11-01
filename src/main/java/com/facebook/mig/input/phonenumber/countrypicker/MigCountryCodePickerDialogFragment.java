package com.facebook.mig.input.phonenumber.countrypicker;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$style.C01942;
import java.util.BitSet;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22360AkL;
import p000X.AbstractC35491g3;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.BYF;
import p000X.C0DX;
import p000X.C25361BvN;
import p000X.C26D;
import p000X.C26u;
import p000X.C28260DSg;
import p000X.C28925Dj0;
import p000X.C41681s6;
import p000X.C49332Fj;
import p000X.C89744Gn;
import p000X.InterfaceC90234Iy;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public class MigCountryCodePickerDialogFragment extends AbstractC48312Ay {
    public C89744Gn A00;
    public FbUserSession A01;
    public LithoView A02;

    @Override // p000X.C09Z
    public int A0w() {
        return C01942._name_removed__res_0x7f1f0101;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-247784448);
        super.onCreate(bundle);
        this.A01 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
        C0DX.A08(1938710289, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1353127042);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A02 = lithoViewA0Q;
        C0DX.A08(-511813053, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("colorScheme");
        AnonymousClass066.A00(parcelable);
        MigColorScheme migColorScheme = (MigColorScheme) parcelable;
        Parcelable parcelable2 = bundleRequireArguments.getParcelable("countryIsos");
        AnonymousClass066.A00(parcelable2);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(getContext());
        LithoView lithoView = this.A02;
        C26u c26uA01 = C26D.A01(c41681s6A0L, null, 0);
        C25361BvN c25361BvN = new C25361BvN();
        BYF byf = new BYF(c25361BvN, c41681s6A0L, 0, 0);
        byf.A03 = new String[]{"availableCountryIsos", "colorScheme", "fbUserSession", "navButtonPressedListener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        byf.A02 = bitSetA1D;
        byf.A01 = c25361BvN;
        byf.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        C25361BvN c25361BvN2 = byf.A01;
        c25361BvN2.A00 = fbUserSession;
        BitSet bitSet = byf.A02;
        bitSet.set(2);
        c25361BvN2.A03 = migColorScheme;
        bitSet.set(1);
        c25361BvN2.A02 = (CountryIsoList) parcelable2;
        bitSet.set(0);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C28925Dj0(this, 3));
        C25361BvN c25361BvN3 = byf.A01;
        c25361BvN3.A01 = c49332FjA0b;
        c25361BvN3.A04 = C28260DSg.A00(this, 65);
        byf.A02.set(3);
        c26uA01.A2O(byf);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        lithoView.A10(c26uA01.A00);
    }
}
