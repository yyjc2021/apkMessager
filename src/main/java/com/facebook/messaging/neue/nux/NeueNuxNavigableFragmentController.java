package com.facebook.messaging.neue.nux;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.C1Y5;
import p000X.C47698Mmi;
import p000X.InterfaceC50462OTv;
import p000X.LSz;
import p000X.MWR;
import p000X.N3U;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class NeueNuxNavigableFragmentController extends LSz {
    public N3U A00;
    public MWR A01;

    @Override // p000X.LSz
    public boolean A1X() {
        LifecycleOwner lifecycleOwnerA0X = getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0cf7);
        if (!((lifecycleOwnerA0X instanceof InterfaceC50462OTv) && ((InterfaceC50462OTv) lifecycleOwnerA0X).Bqr()) && this.A01.A00()) {
            return super.A1X();
        }
        return true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.A00 = (N3U) AbstractC272018e.A07(context, 132369);
        C47698Mmi c47698Mmi = (C47698Mmi) C1Y5.A00("com_facebook_messaging_neue_nux_plugins_interfaces_interactions_NeueNuxOnBackSpec", "All", new Object[]{AbstractC93754aD.A0N(context)});
        MWR mwr = new MWR();
        mwr.A00 = c47698Mmi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = mwr;
    }

    @Override // p000X.LSz, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        if (fragment instanceof NuxFragment) {
            FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(requireContext());
            N3U n3u = this.A00;
            Preconditions.checkNotNull(n3u);
            n3u.A01(fbUserSessionA0N, ((NuxFragment) fragment).A1a());
        }
    }
}
