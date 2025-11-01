package p000X;

import android.os.Bundle;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;

/* renamed from: X.Fif, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33027Fif {
    public static final void A00(InterfaceC875145m interfaceC875145m, CommunityMessagingFbGroupType communityMessagingFbGroupType, ThreadKey threadKey, ThreadSummary threadSummary, Integer num, String str, String str2, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        C18O.A1M(str, 2, num);
        EW3 ew3 = new EW3();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("session_id", str2);
        ECF.A1K(bundleA0G, threadKey);
        bundleA0G.putString("group_id", str);
        bundleA0G.putInt("realtime_search_surface_type", AbstractC33070FjS.A00(num));
        bundleA0G.putParcelable("thread_summary", threadSummary);
        bundleA0G.putParcelableArrayList("selected_members", arrayList);
        bundleA0G.putParcelableArrayList("selected_group_threads", arrayList2);
        if (communityMessagingFbGroupType != null) {
            bundleA0G.putInt("fb_group_type", communityMessagingFbGroupType.value);
        }
        bundleA0G.putBoolean("is_direct_message_invites_enabled", z);
        ew3.setArguments(bundleA0G);
        interfaceC875145m.DA6(ew3, C0RG.A0N, "REALTIME_SEARCH");
    }
}
