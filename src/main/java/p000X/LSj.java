package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbRadioButton;

/* loaded from: classes9.dex */
public final class LSj extends C62082rd {
    public static final String __redex_internal_original_name = "MessengerSecureAccountFragment";
    public InterfaceC50414ORp A00;
    public FbRadioButton A01;
    public FbRadioButton A02;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-823771986);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0433);
        C0DX.A08(-1742610396, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c33);
        this.A01 = (FbRadioButton) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c32);
        View viewA072 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0cf0);
        this.A02 = (FbRadioButton) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0cef);
        this.A01.setChecked(true);
        this.A02.setChecked(false);
        ViewOnClickListenerC48818NbV.A01(viewA07, this, 62);
        ViewOnClickListenerC48818NbV.A01(viewA072, this, 63);
        ViewOnClickListenerC48818NbV.A01(AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05a8), this, 64);
    }
}
