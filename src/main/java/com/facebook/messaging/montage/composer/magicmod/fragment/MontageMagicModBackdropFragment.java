package com.facebook.messaging.montage.composer.magicmod.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelKt;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.orca.R$style.C01942;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26204CYl;
import p000X.AbstractC42831uN;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.BSY;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0LR;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0WC;
import p000X.C131586Hi;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C22379Akf;
import p000X.C22494AmY;
import p000X.C22615AoZ;
import p000X.C24750yX;
import p000X.C25687C4h;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27364CtT;
import p000X.C27784D4a;
import p000X.C27790D4i;
import p000X.C29353DrG;
import p000X.C29674DwT;
import p000X.C29691Dwk;
import p000X.C2D2;
import p000X.C2M9;
import p000X.C42041JuR;
import p000X.CU1;
import p000X.EnumC39851Ivw;
import p000X.JEY;
import p000X.KDA;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MontageMagicModBackdropFragment extends AbstractC48312Ay implements C0LR {
    public float A00 = 1.0f;
    public LithoView A01;
    public KDA A02;
    public C22379Akf A03;
    public C25687C4h A04;
    public Integer A05;
    public Function0 A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C0K4 A09;
    public final C0K4 A0A;

    public MontageMagicModBackdropFragment() {
        Integer num = C0RG.A0C;
        this.A09 = C29674DwT.A00(num, this, 29);
        this.A07 = C273518x.A00(68199);
        C29674DwT c29674DwT = new C29674DwT(this, 33);
        C0K4 c0k4A00 = C29674DwT.A00(num, new C29674DwT(this, 30), 31);
        this.A0A = AbstractC22352AkD.A0C(new C29674DwT(c0k4A00, 32), c29674DwT, C29691Dwk.A01(c0k4A00, null, 37), AbstractC93734aB.A1G(MagicModBackdropFragmentViewModel.class));
        this.A08 = AbstractC22354AkF.A0W(this);
        this.A05 = C0RG.A00;
        this.A06 = C29353DrG.A00;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        A0q(1, C01942._name_removed__res_0x7f1f0500);
        return super.A0y(bundle);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(42150532);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A01 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(1824521280, iA02);
        return frameLayoutA08;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C42041JuR c42041JuR;
        EnumC39851Ivw enumC39851Ivw;
        int iA02 = C0DX.A02(988416348);
        super.onDestroyView();
        this.A01 = null;
        C25687C4h c25687C4h = this.A04;
        if (c25687C4h == null) {
            C24750yX.A0O("viewDataBridge");
            throw C0RU.createAndThrow();
        }
        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = c25687C4h.A02;
        C0WC c0wc = ((C27364CtT) C273418w.A0D(magicModBackdropFragmentViewModel.A07)).A05;
        C2D2 c2d2 = (C2D2) c0wc.getValue();
        if (c2d2 != null) {
            c2d2.close();
        }
        c0wc.D60(null);
        if (C27790D4i.A00(magicModBackdropFragmentViewModel.A0C) == null) {
            ((C27364CtT) C273418w.A0D(magicModBackdropFragmentViewModel.A07)).A04.D60(C17700kr.A00);
            ((C27784D4a) C273418w.A0D(magicModBackdropFragmentViewModel.A0B)).A01();
        }
        if (((C27790D4i) C273418w.A0D(magicModBackdropFragmentViewModel.A0C)).A07.getValue() == null) {
            BSY.A00(magicModBackdropFragmentViewModel);
        }
        AbstractC42831uN.A04(null, ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel));
        KDA kda = this.A02;
        if (kda != null && (c42041JuR = kda.A0I.A00) != null && c42041JuR.A0s != (enumC39851Ivw = EnumC39851Ivw.A0I)) {
            C42041JuR.A0H(c42041JuR, enumC39851Ivw);
        }
        C0DX.A08(-1612356697, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        KDA kda;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C0K4 c0k4 = this.A0A;
        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) c0k4.getValue();
        KDA kda2 = this.A02;
        Integer num = this.A05;
        Integer num2 = C0RG.A01;
        boolean zA1W = C18O.A1W(num, num2);
        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel2 = (MagicModBackdropFragmentViewModel) c0k4.getValue();
        boolean z = magicModBackdropFragmentViewModel2.A0I == num2 && C18N.A1X(MagicModBackdropFragmentViewModel.A00(magicModBackdropFragmentViewModel2), 36324170510062942L);
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 88);
        C24750yX.A0G(magicModBackdropFragmentViewModel, 2);
        C25687C4h c25687C4h = new C25687C4h();
        ((AbstractC26204CYl) c25687C4h).A00 = "MontageMagicModBackdropFragment.listener_key";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25687C4h.A02 = magicModBackdropFragmentViewModel;
        c25687C4h.A01 = kda2;
        c25687C4h.A05 = zA1W;
        c25687C4h.A04 = z;
        c25687C4h.A03 = c22615AoZA0w;
        c25687C4h.A00 = C273518x.A00(82880);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c25687C4h;
        C22494AmY.A02(this, AbstractC22355AkG.A0E(this), 42);
        if (this.A05 != num2 || (kda = this.A02) == null) {
            return;
        }
        C24750yX.A0G(this.A09.getValue(), 0);
        CU1 cu1 = kda.A0O;
        C2M9 c2m9 = cu1.A01;
        if (c2m9 != null) {
            ((C131586Hi) C273418w.A0D(cu1.A00)).A03(c2m9, C0RG.A0C, JEY.A00(cu1.A02), cu1.A03);
        }
    }
}
