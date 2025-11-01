package com.facebook.messaging.health.lowdiskspaceblockpage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22364AkP;
import p000X.AbstractC44809L6o;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24238BcZ;
import p000X.C24750yX;
import p000X.C26907ClW;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C273518x;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class LowDiskSpaceBlockPageFragment extends NuxFragment implements INeueNuxMilestoneFragment {
    public FbUserSession A00;
    public LithoView A01;
    public final C273418w A02 = C273518x.A00(82171);

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public String A1b() {
        return AbstractC44809L6o.A00(133);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-1558917618);
        super.onActivityCreated(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(818823532, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-889135369);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A01 = lithoViewA0Q;
        C0DX.A08(-1580906121, iA02);
        return lithoViewA0Q;
    }

    @Override // com.facebook.base.fragment.AbstractNavigableFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(942613216);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(-795025666, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            C24750yX.A0C(lithoView.A0A);
            C271918d c271918dA0K = AbstractC22364AkP.A0K(this);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            MigColorScheme migColorSchemeA0j = AbstractC22354AkF.A0j(c271918dA0K);
            C26907ClW c26907ClW = new C26907ClW(this);
            C24750yX.A0G(migColorSchemeA0j, 2);
            C24238BcZ c24238BcZ = new C24238BcZ();
            c24238BcZ.A00 = fbUserSession;
            c24238BcZ.A02 = migColorSchemeA0j;
            c24238BcZ.A01 = c26907ClW;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24238BcZ);
        }
    }
}
