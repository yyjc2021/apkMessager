package com.facebook.messaging.montage.composer.magicmod.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26204CYl;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0LR;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C22381Akh;
import p000X.C22494AmY;
import p000X.C22615AoZ;
import p000X.C23104AxB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27364CtT;
import p000X.C27784D4a;
import p000X.C27790D4i;
import p000X.C29674DwT;
import p000X.C29691Dwk;
import p000X.C42041JuR;
import p000X.C4g;
import p000X.EnumC39851Ivw;
import p000X.KDA;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MontageMagicModRestyleFragment extends AbstractC48312Ay implements C0LR {
    public C22381Akh A00;
    public LithoView A01;
    public KDA A02;
    public C4g A03;
    public final C273418w A04;
    public final C0K4 A05;
    public final C0K4 A06;

    public MontageMagicModRestyleFragment() {
        Integer num = C0RG.A0C;
        this.A05 = C29674DwT.A00(num, this, 34);
        C29674DwT c29674DwT = new C29674DwT(this, 39);
        C0K4 c0k4A00 = C29674DwT.A00(num, new C29674DwT(this, 35), 36);
        this.A06 = AbstractC22352AkD.A0C(new C29674DwT(c0k4A00, 37), c29674DwT, C29691Dwk.A01(c0k4A00, null, 39), AbstractC93734aB.A1G(C23104AxB.class));
        this.A04 = AbstractC22354AkF.A0W(this);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        A0q(1, C01942._name_removed__res_0x7f1f0500);
        return super.A0y(bundle);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1303876678);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A01 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(1318631166, iA02);
        return frameLayoutA08;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C42041JuR c42041JuR;
        EnumC39851Ivw enumC39851Ivw;
        int iA02 = C0DX.A02(-1276970366);
        super.onDestroyView();
        this.A01 = null;
        C4g c4g = this.A03;
        if (c4g == null) {
            C24750yX.A0O("viewDataBridge");
            throw C0RU.createAndThrow();
        }
        C23104AxB c23104AxB = c4g.A01;
        ((C27784D4a) C273418w.A0D(c23104AxB.A06)).A01();
        if (C27790D4i.A00(c23104AxB.A07) == null) {
            ((C27364CtT) C273418w.A0D(c23104AxB.A03)).A04.D60(C17700kr.A00);
        }
        KDA kda = this.A02;
        if (kda != null && (c42041JuR = kda.A0I.A00) != null && c42041JuR.A0s != (enumC39851Ivw = EnumC39851Ivw.A0I)) {
            C42041JuR.A0H(c42041JuR, enumC39851Ivw);
        }
        C0DX.A08(-992230204, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C23104AxB c23104AxB = (C23104AxB) this.A06.getValue();
        KDA kda = this.A02;
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 89);
        C24750yX.A0G(c23104AxB, 2);
        C4g c4g = new C4g();
        ((AbstractC26204CYl) c4g).A00 = "MontageMagicModRestyleFragment.listener_key";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4g.A01 = c23104AxB;
        c4g.A00 = kda;
        c4g.A02 = c22615AoZA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c4g;
        C22494AmY.A02(this, AbstractC22355AkG.A0E(this), 44);
    }
}
