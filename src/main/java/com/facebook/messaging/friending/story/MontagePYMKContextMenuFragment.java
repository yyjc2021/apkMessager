package com.facebook.messaging.friending.story;

import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigActionMenuDialogFragment;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.C0RU;
import p000X.C18N;
import p000X.C21D;
import p000X.C22833AsR;
import p000X.C24750yX;
import p000X.C25692C4n;
import p000X.C26897ClM;
import p000X.C26898ClN;
import p000X.C2KL;
import p000X.C2KN;
import p000X.C2KO;
import p000X.C2KS;
import p000X.EnumC131656Hr;
import p000X.EnumC81693qi;

/* loaded from: classes6.dex */
public final class MontagePYMKContextMenuFragment extends MigActionMenuDialogFragment {
    public C26898ClN A00;
    public boolean A01;

    public static final void A06(EnumC81693qi enumC81693qi, MontagePYMKContextMenuFragment montagePYMKContextMenuFragment) {
        montagePYMKContextMenuFragment.A01 = true;
        montagePYMKContextMenuFragment.A0z();
        C26898ClN c26898ClN = montagePYMKContextMenuFragment.A00;
        if (c26898ClN != null) {
            C25692C4n c25692C4n = c26898ClN.A00;
            c25692C4n.A1e();
            C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c25692C4n.A0G);
            C2KL c2kl = C2KL.SINGLE_CLICK;
            C2KN c2kn = C2KN.A0V;
            EnumC131656Hr enumC131656Hr = c25692C4n.A02;
            C2KS c2ks = C2KS.A06;
            C21D c21d = c25692C4n.A04;
            if (c21d == null) {
                C24750yX.A0O("pymkRepository");
                throw C0RU.createAndThrow();
            }
            c22833AsRA0R.A06(enumC81693qi, enumC131656Hr, c2kn, C2KO.A0z, c2ks, c2kl, Long.valueOf(c25692C4n.A00), null, null, "PYMK_MESSENGER_STORY", c21d.A02);
        }
    }

    public static final void A0B(MontagePYMKContextMenuFragment montagePYMKContextMenuFragment) {
        Bundle bundle = montagePYMKContextMenuFragment.mArguments;
        String string = bundle != null ? bundle.getString("param_origin") : null;
        Bundle bundle2 = montagePYMKContextMenuFragment.mArguments;
        Long lA0j = bundle2 != null ? AbstractC22356AkH.A0j(bundle2, "abs_position") : null;
        Bundle bundle3 = montagePYMKContextMenuFragment.mArguments;
        String string2 = bundle3 != null ? bundle3.getString("entry_point") : null;
        MontagePYMKSeeMoreBottomSheetFragment montagePYMKSeeMoreBottomSheetFragment = new MontagePYMKSeeMoreBottomSheetFragment();
        Bundle bundleA0G = C18N.A0G();
        if (string != null) {
            bundleA0G.putString("param_origin", string);
        }
        if (lA0j != null) {
            AbstractC22353AkE.A19(bundleA0G, lA0j, "abs_position");
        }
        if (string2 != null) {
            bundleA0G.putString("entry_point", string2);
        }
        montagePYMKSeeMoreBottomSheetFragment.setArguments(bundleA0G);
        montagePYMKSeeMoreBottomSheetFragment.A02 = new C26897ClM(montagePYMKContextMenuFragment);
        montagePYMKSeeMoreBottomSheetFragment.A0x(montagePYMKContextMenuFragment.getParentFragmentManager(), "MontagePYMKSeeMoreBottomSheetFragment");
    }
}
