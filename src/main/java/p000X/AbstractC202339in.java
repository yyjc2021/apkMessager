package p000X;

import android.os.Bundle;
import com.facebook.messaging.communitymessaging.threadedreplies.p038qp.SidechatsQpBottomSheetFragment;

/* renamed from: X.9in */
/* loaded from: classes5.dex */
public abstract class AbstractC202339in {
    public static final void A00(C0X0 c0x0, CL9 cl9, long j) {
        C24750yX.A0G(c0x0, 0);
        SidechatsQpBottomSheetFragment sidechatsQpBottomSheetFragment = new SidechatsQpBottomSheetFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putLong("argument_thread_key", j);
        bundleA0G.putSerializable("argument_entry_point", cl9);
        sidechatsQpBottomSheetFragment.setArguments(bundleA0G);
        sidechatsQpBottomSheetFragment.A0x(c0x0, "SidechatsQpBottomSheetFragment");
    }
}
