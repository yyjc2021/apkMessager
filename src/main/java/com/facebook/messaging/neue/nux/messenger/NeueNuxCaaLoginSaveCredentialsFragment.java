package com.facebook.messaging.neue.nux.messenger;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.orca.R$layout.C01932;
import p000X.C0DX;
import p000X.ECF;
import p000X.NL0;

/* loaded from: classes9.dex */
public final class NeueNuxCaaLoginSaveCredentialsFragment extends NuxFragment implements CallerContextable, INeueNuxMilestoneFragment {
    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(380631509);
        super.onActivityCreated(bundle);
        Context context = getContext();
        if (context == null || !NL0.A01()) {
            A1e(null, null);
        } else {
            NL0.A00(((NuxFragment) this).A00, context);
        }
        C0DX.A08(1671427923, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1828948187);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e00f0);
        C0DX.A08(1121784985, iA02);
        return viewA0C;
    }
}
