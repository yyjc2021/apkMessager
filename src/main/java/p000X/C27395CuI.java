package p000X;

import android.os.Bundle;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.communitymessaging.threadedreplies.p038qp.SidechatsGenericNuxFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.CuI */
/* loaded from: classes6.dex */
public final class C27395CuI {
    public final void A00(C0X0 c0x0, CL9 cl9, ThreadKey threadKey) {
        C24750yX.A0G(c0x0, 0);
        SidechatsGenericNuxFragment sidechatsGenericNuxFragment = new SidechatsGenericNuxFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(AbstractC93724aA.A00(8), new OpaqueParcelable(threadKey));
        bundleA0G.putSerializable("entry_point", cl9);
        bundleA0G.putBoolean("is_first_time_nux", false);
        sidechatsGenericNuxFragment.setArguments(bundleA0G);
        sidechatsGenericNuxFragment.A0x(c0x0, "SidechatsGenericNuxFragment");
    }
}
