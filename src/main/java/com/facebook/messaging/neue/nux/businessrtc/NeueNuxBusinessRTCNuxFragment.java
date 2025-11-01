package com.facebook.messaging.neue.nux.businessrtc;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.business.bizrtc.nux.BusinessRTCNuxView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C40461pg;
import p000X.GwR;

/* loaded from: classes7.dex */
public final class NeueNuxBusinessRTCNuxFragment extends NuxFragment implements INeueNuxMilestoneFragment {
    public BusinessRTCNuxView A00;

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public String A1b() {
        return "business_rtc_upsell";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(410020521);
        super.onActivityCreated(bundle);
        this.A00 = (BusinessRTCNuxView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0fb5);
        GwR.A00(this, (C40461pg) C272118f.A01(16690), 5);
        C0DX.A08(-1045799059, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-476636803);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03a9, false);
        C0DX.A08(1074220868, iA02);
        return viewA0F;
    }
}
