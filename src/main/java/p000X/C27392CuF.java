package p000X;

import android.os.Bundle;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.DirectAddDisclosureBottomSheetFragment;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.model.DisclosureBottomSheetParentSurface;

/* renamed from: X.CuF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27392CuF {
    public final void A00(C0X0 c0x0, E7O e7o, DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface, Long l, String str, long j) {
        C24750yX.A0G(c0x0, 0);
        DirectAddDisclosureBottomSheetFragment directAddDisclosureBottomSheetFragment = new DirectAddDisclosureBottomSheetFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("parent_surface", disclosureBottomSheetParentSurface);
        bundleA0G.putLong("community_id", j);
        bundleA0G.putString("thread_id", str);
        if (l != null) {
            AbstractC22353AkE.A19(bundleA0G, l, "community_group_id");
        }
        directAddDisclosureBottomSheetFragment.setArguments(bundleA0G);
        directAddDisclosureBottomSheetFragment.A02 = e7o;
        directAddDisclosureBottomSheetFragment.A0x(c0x0, "DirectAddDisclosureBottomSheetFragment");
    }
}
