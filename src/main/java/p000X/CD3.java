package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.oxygen.sdk.app.installapi.contract.OxInstallSdkException;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CD3 extends CD4 {
    public static final String __redex_internal_original_name = "FbSilverstoneFullScreenInstallFragment";
    public final BSZ A00;
    public final InterfaceC30052E6p A01;
    public final InterfaceC30053E6q A02;
    public final AbstractC26202CYj A03 = new C25799CDl(8);
    public final String A04 = __redex_internal_original_name;
    public final C0K4 A05;
    public final C0K4 A06;
    public final AbstractC12040Wu A07;

    public CD3() {
        C22377Akd c22377Akd = new C22377Akd(this, 45);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = AnonymousClass016.A00(num, new C22377Akd(c22377Akd, 46));
        C08O c08oA1G = AbstractC93734aB.A1G(C23131Axi.class);
        this.A06 = AbstractC22352AkD.A0C(new C22377Akd(c0k4A00, 47), new C22371AkX(48, c0k4A00, this), new C22371AkX(47, null, c0k4A00), c08oA1G);
        C22377Akd c22377Akd2 = new C22377Akd(this, 44);
        C0K4 c0k4A002 = AnonymousClass016.A00(num, new C22377Akd(new C22377Akd(this, 48), 49));
        this.A05 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A002, 0), c22377Akd2, new C22371AkX(49, null, c0k4A002), AbstractC93734aB.A1G(C23135Axm.class));
        this.A01 = new C28300DTu(this, 2);
        BSh bSh = new BSh(C01932._name_removed__res_0x7f1e0362, C01942._name_removed__res_0x7f1f001f, R.id._name_removed__res_0x7f0b08f6, 2);
        C23911BQo c23911BQo = new C23911BQo(Integer.valueOf(R.id._name_removed__res_0x7f0b01e1), C01932._name_removed__res_0x7f1e0728, 96);
        C23913BQq c23913BQq = new C23913BQq(null, C01932._name_removed__res_0x7f1e0729, 768);
        BSP bsp = new BSP(C01932._name_removed__res_0x7f1e0727);
        C23930BRh c23930BRh = new C23930BRh();
        C23929BRg c23929BRgA07 = CHM.A07(this);
        P1K p1k = new P1K(2132019750, 2132019748, 2132019746, 2132019745, 1);
        C23887BPo c23887BPo = new C23887BPo();
        c23887BPo.A02 = R.id._name_removed__res_0x7f0b080b;
        c23887BPo.A01 = R.id._name_removed__res_0x7f0b080a;
        c23887BPo.A00 = R.id._name_removed__res_0x7f0b0695;
        c23887BPo.A03 = 2132033165;
        c23887BPo.A04 = 2132033166;
        c23887BPo.A05 = 2132033167;
        c23887BPo.A06 = 2132033168;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = new BSZ(bSh, p1k, c23929BRgA07, c23930BRh, bsp, c23887BPo, c23911BQo, c23913BQq, 128);
        this.A02 = new C28302DTw();
        this.A07 = new C23073Awe(this, 15);
    }

    @Override // p000X.CHM, p000X.C09Z, androidx.fragment.app.Fragment
    public void onAttach(Context context) throws OxInstallSdkException {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        getChildFragmentManager().A1I(this.A07, false);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(105187929);
        super.onDetach();
        getChildFragmentManager().A1H(this.A07);
        C0DX.A08(953065742, iA02);
    }

    @Override // p000X.CHM, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(this.A05);
        C22689App.A01(viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 10);
    }
}
