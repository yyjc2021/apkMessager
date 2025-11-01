package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sync.delta.PrefetchedSyncData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GG3 {
    public static PrefetchedSyncData A00(Bundle bundle, PrefetchedSyncData prefetchedSyncData) {
        ArrayList parcelableArrayList;
        Parcelable parcelable;
        if (bundle.containsKey("threadSummary") && bundle.containsKey("threadSummaries")) {
            C18960nH.A0F("PrefetchedSyncDataUtil", "bundle contains multiple updated thread summary keys");
        } else {
            if (bundle.containsKey("threadSummary") && (parcelable = bundle.getParcelable("threadSummary")) != null) {
                prefetchedSyncData = A01(prefetchedSyncData, AbstractC29301Ir.A03((ThreadSummary) parcelable));
            }
            if (bundle.containsKey("threadSummaries") && (parcelableArrayList = bundle.getParcelableArrayList("threadSummaries")) != null) {
                return A01(prefetchedSyncData, parcelableArrayList);
            }
        }
        return prefetchedSyncData;
    }

    public static PrefetchedSyncData A01(PrefetchedSyncData prefetchedSyncData, List list) {
        HashMap map = new HashMap(prefetchedSyncData.A01);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(it);
            ThreadKey threadKey = threadSummaryA0M.A0i;
            if (map.containsKey(threadKey)) {
                map.put(threadKey, threadSummaryA0M);
            }
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) map);
        ImmutableList immutableList = prefetchedSyncData.A00;
        ImmutableSet immutableSet = prefetchedSyncData.A02;
        PrefetchedSyncData prefetchedSyncData2 = new PrefetchedSyncData();
        prefetchedSyncData2.A01 = immutableMapCopyOf;
        prefetchedSyncData2.A00 = immutableList;
        prefetchedSyncData2.A02 = immutableSet;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return prefetchedSyncData2;
    }
}
