package com.facebook.messaging.aibot.memu.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.memu.intent.MemuOnboardingIntentHandler;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import p000X.AbstractC10200Or;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC25831CFz;
import p000X.AbstractC31971Xk;
import p000X.AbstractC42014Jtp;
import p000X.AbstractC44921yC;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.AnonymousClass050;
import p000X.AnonymousClass209;
import p000X.AnonymousClass473;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18O;
import p000X.C22436Ala;
import p000X.C22782ArZ;
import p000X.C23098Ax4;
import p000X.C24750yX;
import p000X.C27799D4w;
import p000X.C28556Dck;
import p000X.C29215Dp0;
import p000X.C29676DwV;
import p000X.C29786DyT;
import p000X.C2M9;
import p000X.C4AH;
import p000X.EnumC40075Izp;
import p000X.EnumC56830SXs;
import p000X.InterfaceC875145m;

/* loaded from: classes6.dex */
public final class MemuSettingFragment extends AbstractC25831CFz implements C4AH {
    public InterfaceC875145m A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;

    public MemuSettingFragment() {
        Integer num = C0RG.A0C;
        this.A07 = C22782ArZ.A00(num, this, 40);
        this.A09 = AbstractC22352AkD.A0C(C22782ArZ.A01(this, 41), C22782ArZ.A01(this, 42), C29676DwV.A00(this, null, 36), AbstractC93734aB.A1G(C23098Ax4.class));
        this.A08 = AnonymousClass016.A00(num, C29215Dp0.A00);
    }

    public static final void A01(MemuSettingFragment memuSettingFragment, boolean z) {
        if (AbstractC31971Xk.A00(memuSettingFragment.requireContext())) {
            AbstractC10200Or.A0A(memuSettingFragment.requireContext(), MemuOnboardingIntentHandler.A00);
            return;
        }
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) memuSettingFragment.A07.getValue();
        C24750yX.A0G(anonymousClass473, 0);
        Context contextRequireContext = memuSettingFragment.requireContext();
        EnumC56830SXs enumC56830SXs = EnumC56830SXs.A06;
        String str = ((C23098Ax4) memuSettingFragment.A09.getValue()).A03;
        AbstractC42014Jtp.A05(contextRequireContext, anonymousClass473, new ImagineMEmuParams(enumC56830SXs, null, null, z ? C0RG.A0C : C0RG.A00, null, str, null, null, null, null, C17700kr.A00, C18O.A0x("thread_type", C2M9.A03.toString()), false, false, false, false, true, true), new C28556Dck(memuSettingFragment, 0));
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(this.A09);
        C22436Ala.A03(viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 32);
        Bundle bundle2 = this.mArguments;
        this.A06 = C24750yX.areEqual(bundle2 != null ? bundle2.getString("args_source") : null, "MIFU");
        ((C27799D4w) this.A08.getValue()).A00 = this.A06 ? EnumC56830SXs.A03 : EnumC56830SXs.A06;
        Bundle bundle3 = this.mArguments;
        this.A02 = bundle3 != null ? bundle3.getString("args_mifu_session_id") : null;
        Bundle bundle4 = this.mArguments;
        this.A01 = bundle4 != null ? bundle4.getString("args_mifu_media_id") : null;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(493265671);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(lithoViewA08);
        anonymousClass209A0a.A08 = AnonymousClass050.A00(null, AnonymousClass050.defaultInstance, null, null, null, null, null, null, null, null, null, -33, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        AbstractC22354AkF.A1L(anonymousClass209A0a, lithoViewA08);
        C0DX.A08(59419659, iA02);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1878933143);
        super.onResume();
        A1d();
        C0DX.A08(2143325516, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        InterfaceC875145m interfaceC875145m;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC44921yC.A00(view);
        C27799D4w c27799D4w = (C27799D4w) this.A08.getValue();
        String str = ((C23098Ax4) this.A09.getValue()).A03;
        C24750yX.A0G(str, 0);
        C27799D4w.A00(EnumC40075Izp.A0c, c27799D4w, str, null);
        C22436Ala.A03(this, AbstractC22355AkG.A0E(this), 26);
        C22436Ala.A03(this, AbstractC22355AkG.A0E(this), 28);
        if (!this.A06 || (interfaceC875145m = this.A00) == null) {
            return;
        }
        C29786DyT c29786DyT = C29786DyT.A00;
        if (interfaceC875145m.Baj()) {
            c29786DyT.invoke(interfaceC875145m);
        }
    }
}
