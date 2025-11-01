package com.facebook.messaging.hdmediasends.nux;

import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.C0X0;
import p000X.C18N;

/* loaded from: classes6.dex */
public final class HdVideosNuxFragment extends MigBottomSheetDialogFragment {
    public static final void A06(HdVideosNuxFragment hdVideosNuxFragment) {
        C0X0 parentFragmentManager = hdVideosNuxFragment.getParentFragmentManager();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("hd_videos_try_it", true);
        parentFragmentManager.A1P("hd_videos_nux_dismissed", bundleA0G);
        super.A0z();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z
    public void A0z() {
        C0X0 parentFragmentManager = getParentFragmentManager();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("hd_videos_try_it", false);
        parentFragmentManager.A1P("hd_videos_nux_dismissed", bundleA0G);
        super.A0z();
    }
}
