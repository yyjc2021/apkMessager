package com.facebook.video.analytics.cache.data;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes10.dex */
public class CacheItemTrackingDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public CacheItemTrackingDataDeserializer() {
        this.A00 = CacheItemTrackingData.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (CacheItemTrackingDataDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -2146436861:
                        if (str.equals("accessed")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "accessed");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1889128359:
                        if (str.equals("num_hits")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "numHits");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1789617261:
                        if (str.equals("ts_first_access")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "firstAccessed");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1576859635:
                        if (str.equals("end_position")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "endPosition");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1519987610:
                        if (str.equals("start_position")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "position");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1309355667:
                        if (str.equals("ts_last_access")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "lastAccessed");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1068784020:
                        if (str.equals("module")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "module");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1026712238:
                        if (str.equals("prefetch_tag")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "prefetchTag");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -275651345:
                        if (str.equals("ts_insertion")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "inserted");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3403144:
                        if (str.equals("player_suborigin")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "playerSubOrigin");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3530753:
                        if (str.equals("size")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "sizeInBytes");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 510512596:
                        if (str.equals("insertion_reason")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "fetchType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 662899217:
                        if (str.equals("is_second_phase_prefetch")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "isSecondPhasePrefetch");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1177857603:
                        if (str.equals("item_url")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "itemUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1355827423:
                        if (str.equals("ts_eviction")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "evicted");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1562367844:
                        if (str.equals("eviction_reason")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "evictionReason");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1785351604:
                        if (str.equals("prefetch_module")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "prefetchModule");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2116204999:
                        if (str.equals("item_id")) {
                            fbJsonFieldA0B = C18Q.A0A(CacheItemTrackingData.class, "itemId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
