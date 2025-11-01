package com.facebook.video.analytics.cache.data;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes10.dex */
public class CacheItemTrackingDataSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new CacheItemTrackingDataSerializer(), CacheItemTrackingData.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        CacheItemTrackingData cacheItemTrackingData = (CacheItemTrackingData) obj;
        if (cacheItemTrackingData == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        long j = cacheItemTrackingData.inserted;
        c4mk.A16("ts_insertion");
        c4mk.A0u(j);
        long j2 = cacheItemTrackingData.evicted;
        c4mk.A16("ts_eviction");
        c4mk.A0u(j2);
        long j3 = cacheItemTrackingData.firstAccessed;
        c4mk.A16("ts_first_access");
        c4mk.A0u(j3);
        long j4 = cacheItemTrackingData.lastAccessed;
        c4mk.A16("ts_last_access");
        c4mk.A0u(j4);
        AbstractC39481nm.A0E(c4mk, "module", cacheItemTrackingData.module);
        long j5 = cacheItemTrackingData.sizeInBytes;
        c4mk.A16("size");
        c4mk.A0u(j5);
        AbstractC39481nm.A0E(c4mk, "insertion_reason", cacheItemTrackingData.fetchType);
        AbstractC39481nm.A0E(c4mk, "eviction_reason", cacheItemTrackingData.evictionReason);
        int i = cacheItemTrackingData.numHits;
        c4mk.A16("num_hits");
        c4mk.A0q(i);
        boolean z = cacheItemTrackingData.accessed;
        c4mk.A16("accessed");
        c4mk.A1D(z);
        long j6 = cacheItemTrackingData.position;
        c4mk.A16("start_position");
        c4mk.A0u(j6);
        long j7 = cacheItemTrackingData.endPosition;
        c4mk.A16("end_position");
        c4mk.A0u(j7);
        AbstractC39481nm.A0E(c4mk, "item_id", cacheItemTrackingData.itemId);
        AbstractC39481nm.A0E(c4mk, "item_url", cacheItemTrackingData.itemUrl);
        AbstractC39481nm.A0E(c4mk, "prefetch_tag", cacheItemTrackingData.prefetchTag);
        AbstractC39481nm.A0E(c4mk, "prefetch_module", cacheItemTrackingData.prefetchModule);
        boolean z2 = cacheItemTrackingData.isSecondPhasePrefetch;
        c4mk.A16("is_second_phase_prefetch");
        c4mk.A1D(z2);
        AbstractC39481nm.A0E(c4mk, "player_suborigin", cacheItemTrackingData.playerSubOrigin);
        c4mk.A0j();
    }
}
