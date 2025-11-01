package com.facebook.video.analytics.cache.data;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.AnonymousClass001;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes10.dex */
public final class CacheItemTrackingData {

    @JsonProperty("accessed")
    public boolean accessed;

    @JsonProperty("end_position")
    public long endPosition;

    @JsonProperty("ts_eviction")
    public long evicted;

    @JsonProperty("eviction_reason")
    public String evictionReason;

    @JsonProperty("insertion_reason")
    public String fetchType;

    @JsonProperty("ts_first_access")
    public long firstAccessed;

    @JsonProperty("ts_insertion")
    public long inserted;

    @JsonProperty("is_second_phase_prefetch")
    public boolean isSecondPhasePrefetch;

    @JsonProperty("item_id")
    public String itemId;

    @JsonProperty("item_url")
    public String itemUrl;

    @JsonProperty("ts_last_access")
    public long lastAccessed;

    @JsonProperty("module")
    public String module;

    @JsonProperty("num_hits")
    public int numHits;

    @JsonProperty("player_suborigin")
    public String playerSubOrigin;

    @JsonProperty("start_position")
    public long position;

    @JsonProperty("prefetch_module")
    public String prefetchModule;

    @JsonProperty("prefetch_tag")
    public String prefetchTag;

    @JsonProperty("size")
    public long sizeInBytes;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CacheItemData{module='");
        sbA0k.append(this.module);
        sbA0k.append("', fetchType='");
        sbA0k.append(this.fetchType);
        sbA0k.append("', evictionReason='");
        sbA0k.append(this.evictionReason);
        sbA0k.append("', numHits=");
        sbA0k.append(this.numHits);
        sbA0k.append(", itemId='");
        sbA0k.append(this.itemId);
        sbA0k.append("', itemUrl='");
        sbA0k.append(this.itemUrl);
        sbA0k.append("', prefetchTag='");
        sbA0k.append(this.prefetchTag);
        sbA0k.append("', prefetchModule='");
        sbA0k.append(this.prefetchModule);
        sbA0k.append("', isSecondPhasePrefetch='");
        sbA0k.append(this.isSecondPhasePrefetch);
        return AnonymousClass001.A0e("'}", sbA0k);
    }
}
