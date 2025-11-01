package com.facebook.messaging.friending.seemore.bottomsheet;

import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigActionMenuDialogFragment;
import p000X.C18N;
import p000X.C23352B4y;
import p000X.CK9;
import p000X.E9T;
import p000X.InterfaceC875145m;

/* loaded from: classes6.dex */
public final class PeopleYouMayKnowOptionsBottomSheetFragment extends MigActionMenuDialogFragment {
    public E9T A00;

    public static final void A06(InterfaceC875145m interfaceC875145m, PeopleYouMayKnowOptionsBottomSheetFragment peopleYouMayKnowOptionsBottomSheetFragment) {
        if (interfaceC875145m.Baj()) {
            Bundle bundle = peopleYouMayKnowOptionsBottomSheetFragment.mArguments;
            Object obj = bundle != null ? bundle.get("surface_key") : null;
            CK9 ck9 = obj instanceof CK9 ? (CK9) obj : null;
            C23352B4y c23352B4y = new C23352B4y();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putSerializable("PeopleYouMayKnowSeeMoreFragmentSurfaceKey", ck9);
            c23352B4y.setArguments(bundleA0G);
            interfaceC875145m.DA5(c23352B4y, C23352B4y.__redex_internal_original_name);
        }
        E9T e9t = peopleYouMayKnowOptionsBottomSheetFragment.A00;
        if (e9t != null) {
            e9t.CSe();
        }
    }
}
