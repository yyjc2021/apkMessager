package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C71 extends AbstractC25831CFz implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "AiCustomizationModesFragment";
    public InterfaceC30151EAl A00;
    public final C0K4 A01;
    public final C0K4 A02;

    public C71() {
        Integer num = C0RG.A0C;
        this.A01 = C29683Dwc.A00(num, this, 43);
        this.A02 = C29683Dwc.A00(num, this, 44);
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A00 = interfaceC30151EAl;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1633938387);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-317996844, iA05);
        return lithoViewA08;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(-1044495302);
        super.onDetach();
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(this.A02);
        C22436Ala.A03(viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 8);
        C0DX.A08(-1634509314, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1461621225);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A00;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132034346);
        }
        C0DX.A08(-840535329, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(this.A02);
        AbstractC42681u7.A02(null, null, new C22938AuA(viewModelA0J, null, 16), ViewModelKt.getViewModelScope(viewModelA0J), 3);
        C22436Ala.A03(this, AbstractC22355AkG.A0E(this), 6);
    }
}
