package p000X;

import android.util.Pair;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.O8m, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50018O8m implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverSDKController$5";
    public final /* synthetic */ NQ6 A00;

    public RunnableC50018O8m(NQ6 nq6) {
        this.A00 = nq6;
    }

    @Override // java.lang.Runnable
    public void run() {
        NQ6 nq6 = this.A00;
        List list = nq6.A0P;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NQ6.A06(nq6, (String) ((Pair) it.next()).first, "Failed to fetch player data", "NETWORK_FAILURE");
        }
        list.clear();
        List list2 = nq6.A0O;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            NQ6.A06(nq6, (String) ((Pair) it2.next()).first, "Failed to fetch player data", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        }
        list2.clear();
    }
}
