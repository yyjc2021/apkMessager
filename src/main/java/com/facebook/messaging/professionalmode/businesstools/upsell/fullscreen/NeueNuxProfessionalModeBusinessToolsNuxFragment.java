package com.facebook.messaging.professionalmode.businesstools.upsell.fullscreen;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC44809L6o;
import p000X.C0DX;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C27824D8e;
import p000X.C28177DPb;
import p000X.C3LW;
import p000X.C41681s6;
import p000X.EnumC25969CLp;
import p000X.InterfaceC30121E9h;

/* loaded from: classes6.dex */
public final class NeueNuxProfessionalModeBusinessToolsNuxFragment extends NuxFragment implements INeueNuxMilestoneFragment {
    public LithoView A00;
    public final InterfaceC30121E9h A01 = new C28177DPb(this, 2);

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public String A1b() {
        return AbstractC44809L6o.A00(151);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1572805495);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A00 = lithoViewA0Q;
        C0DX.A08(-1350514855, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A00;
        if (lithoView != null) {
            FbUserSession fbUserSessionA0L = C18P.A0L(this);
            C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
            AbstractC272018e.A05(82108);
            lithoView.A10(C27824D8e.A01(fbUserSessionA0L, c41681s6A0O, this.A01, AbstractC22361AkM.A0V(this), "full_screen_nux"));
            if (requireArguments().getBoolean("arg_nux_flow_active", true)) {
                ((C3LW) AbstractC272018e.A05(67245)).A01(fbUserSessionA0L, EnumC25969CLp.A07);
            }
        }
    }
}
