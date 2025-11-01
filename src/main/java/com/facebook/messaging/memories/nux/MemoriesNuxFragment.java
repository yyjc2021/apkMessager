package com.facebook.messaging.memories.nux;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC44921yC;
import p000X.AbstractC48312Ay;
import p000X.C0B9;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C29680DwZ;
import p000X.DG1;
import p000X.InterfaceC875145m;

/* loaded from: classes6.dex */
public final class MemoriesNuxFragment extends AbstractC48312Ay {
    public static boolean A03;
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public final C0K4 A02 = C29680DwZ.A01(C0RG.A0C, this, 29);

    public static final void A06(MemoriesNuxFragment memoriesNuxFragment) {
        InterfaceC875145m interfaceC875145m = memoriesNuxFragment.A01;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            memoriesNuxFragment.requireActivity().BH4().A1P("memory_nux_dismissed_result", Bundle.EMPTY);
            InterfaceC875145m interfaceC875145m2 = memoriesNuxFragment.A01;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh("MemoriesNuxFragment");
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1695307003);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(592835342, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-726421516);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03fe, false);
        C0DX.A08(611974916, iA02);
        return viewA0F;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-396122887);
        requireActivity().BH4().A1P("memory_nux_dismissed_result", Bundle.EMPTY);
        super.onDestroyView();
        C0DX.A08(184081830, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C0B9.A00(view, new DG1(this, 2));
        AbstractC22354AkF.A17(this);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
