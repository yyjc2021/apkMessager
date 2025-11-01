package com.facebook.messaging.neue.nux.messenger;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import p000X.AbstractC44811L6q;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C114775aW;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C40461pg;
import p000X.C48099Mtg;
import p000X.C49627Nrn;
import p000X.ECF;
import p000X.ECI;
import p000X.InterfaceC12750aj;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class NuxAccountSwitchCompleteFragment extends NuxFragment implements CallerContextable, INeueNuxMilestoneFragment {
    public static final CallerContext A08 = CallerContext.A06(NuxAccountSwitchCompleteFragment.class);
    public FbUserSession A00;
    public LithoView A01;
    public C48099Mtg A02;
    public InterfaceC12750aj A03;
    public final C114775aW A07 = (C114775aW) C272118f.A01(68226);
    public final C0M4 A05 = ECF.A0V(this, 16682);
    public final C0M4 A06 = AbstractC44811L6q.A0G();
    public final View.OnClickListener A04 = ViewOnClickListenerC48818NbV.A00(this, 88);

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-1085789470);
        super.onActivityCreated(bundle);
        if (bundle == null) {
            C114775aW c114775aW = this.A07;
            AnonymousClass066.A00(this.A00);
            if (C114775aW.A03(c114775aW)) {
                C273418w.A0G(c114775aW.A05);
                c114775aW.A0A(AbstractC76793hO.A00(83));
            }
        }
        C0DX.A08(1556112133, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-815343821);
        this.A01 = ECI.A0J(this);
        ((C40461pg) C272118f.A01(16690)).A01(this, new C49627Nrn(this, 1));
        LithoView lithoView = this.A01;
        C0DX.A08(1791937965, iA02);
        return lithoView;
    }
}
