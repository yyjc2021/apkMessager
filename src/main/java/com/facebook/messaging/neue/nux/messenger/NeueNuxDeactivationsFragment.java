package com.facebook.messaging.neue.nux.messenger;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C27428Cuv;
import p000X.DFH;
import p000X.N3U;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC22584Ao3;

/* loaded from: classes6.dex */
public final class NeueNuxDeactivationsFragment extends NuxFragment implements INeueNuxMilestoneFragment {
    public View A00;
    public View A01;
    public View A02;
    public C27428Cuv A03;
    public N3U A04;
    public FbSharedPreferences A05;
    public final C0M4 A06 = C271818c.A00(3);

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public String A1b() {
        return "deactivations_info";
    }

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public void A1c(Bundle bundle) {
        this.A03 = (C27428Cuv) AbstractC272018e.A05(82517);
        this.A04 = (N3U) AbstractC272018e.A07(requireContext(), 132369);
        this.A05 = (FbSharedPreferences) C272118f.A01(65663);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-861949651);
        super.onActivityCreated(bundle);
        this.A01 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0663);
        this.A02 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0666);
        C27428Cuv c27428Cuv = this.A03;
        Preconditions.checkNotNull(c27428Cuv);
        View view = this.A00;
        getResources();
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC22584Ao3(1, view, c27428Cuv, ImmutableList.m411of((Object) Integer.valueOf(R.id._name_removed__res_0x7f0b0664))));
        DFH.A02(this.A01, this, 56);
        DFH.A02(this.A02, this, 57);
        C0DX.A08(-1923637996, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1751503240);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e05a4, viewGroup, false);
        this.A00 = viewInflate;
        C0DX.A08(274578472, iA02);
        return viewInflate;
    }
}
