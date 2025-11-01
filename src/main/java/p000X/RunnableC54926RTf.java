package p000X;

import android.util.ArrayMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.analytics.cache.data.CacheItemTrackingData;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* renamed from: X.RTf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54926RTf implements Runnable {
    public static final String __redex_internal_original_name = "CacheInstrumentationEventHandler$handleEventBatch$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C111215Jj A01;
    public final /* synthetic */ P5H A02;

    public RunnableC54926RTf(FbUserSession fbUserSession, C111215Jj c111215Jj, P5H p5h) {
        this.A01 = c111215Jj;
        this.A00 = fbUserSession;
        this.A02 = p5h;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public final void run() {
        ExecutorService executorServiceA18;
        Runnable runnableC54964RUr;
        CacheItemTrackingData cacheItemTrackingDataA00;
        CacheItemTrackingData cacheItemTrackingDataA002;
        C111215Jj c111215Jj = this.A01;
        FbUserSession fbUserSession = this.A00;
        Iterator itA0z = C18N.A0z(this.A02.mCacheInstrumentationEvents);
        while (itA0z.hasNext()) {
            C54708RJn c54708RJn = (C54708RJn) itA0z.next();
            if (c54708RJn != null) {
                C02M.A05("CacheInstrumentationEventHandler.handleEvent", -862549798);
                try {
                    EnumC52179Pek enumC52179Pek = c54708RJn.mOperation;
                    if (enumC52179Pek != null) {
                        switch (enumC52179Pek) {
                            case SPAN_ADDED:
                                String strA01 = C111215Jj.A01(c111215Jj, c54708RJn);
                                if (strA01 != null && C111215Jj.A00(c111215Jj, strA01) != null) {
                                    EnumC115975cr enumC115975crValueOf = EnumC115975cr.UNKNOWN;
                                    String str = c54708RJn.mRequestType;
                                    if (str != null) {
                                        try {
                                            enumC115975crValueOf = EnumC115975cr.valueOf(str);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }
                                    long j = c54708RJn.mTimestamp;
                                    String str2 = c54708RJn.mKey;
                                    String str3 = c54708RJn.mAssetUrl;
                                    String str4 = c54708RJn.mSourceModule;
                                    String string = enumC115975crValueOf.toString();
                                    long j2 = c54708RJn.mPosition;
                                    long j3 = j2 + c54708RJn.mLength;
                                    boolean zA1W = C18O.A1W(enumC115975crValueOf, EnumC115975cr.PREFETCH);
                                    String str5 = c54708RJn.mPrefetchTag;
                                    boolean z = c54708RJn.mIsSecondPhasePrefetch;
                                    String str6 = c54708RJn.mSubOrigin;
                                    long j4 = !zA1W ? j : -1L;
                                    String strA04 = str4 != null ? C24750yX.A04(str4) : str4;
                                    CacheItemTrackingData cacheItemTrackingData = new CacheItemTrackingData();
                                    cacheItemTrackingData.inserted = j;
                                    cacheItemTrackingData.evicted = -1L;
                                    cacheItemTrackingData.firstAccessed = j4;
                                    cacheItemTrackingData.lastAccessed = j4;
                                    cacheItemTrackingData.module = strA04;
                                    cacheItemTrackingData.sizeInBytes = j3 - j2;
                                    cacheItemTrackingData.fetchType = string;
                                    cacheItemTrackingData.evictionReason = null;
                                    cacheItemTrackingData.numHits = 0;
                                    cacheItemTrackingData.accessed = !zA1W;
                                    cacheItemTrackingData.position = j2;
                                    cacheItemTrackingData.endPosition = j3;
                                    cacheItemTrackingData.itemId = str2;
                                    cacheItemTrackingData.itemUrl = str3;
                                    cacheItemTrackingData.prefetchTag = str5;
                                    cacheItemTrackingData.prefetchModule = str4;
                                    cacheItemTrackingData.isSecondPhasePrefetch = z;
                                    cacheItemTrackingData.playerSubOrigin = str6;
                                    executorServiceA18 = ECH.A18(c111215Jj.A05);
                                    runnableC54964RUr = new RunnableC54964RUr(fbUserSession, c111215Jj, cacheItemTrackingData, strA01);
                                    executorServiceA18.execute(runnableC54964RUr);
                                }
                                C02M.A00(-236420617);
                                break;
                            case SPAN_REMOVED:
                                String strA012 = C111215Jj.A01(c111215Jj, c54708RJn);
                                if (strA012 != null && (cacheItemTrackingDataA00 = C111215Jj.A00(c111215Jj, strA012)) != null) {
                                    long j5 = c54708RJn.mTimestamp;
                                    String str7 = c54708RJn.mEvictionReason;
                                    cacheItemTrackingDataA00.evicted = j5;
                                    cacheItemTrackingDataA00.evictionReason = str7;
                                    ArrayMap arrayMap = new ArrayMap();
                                    arrayMap.put("ts_insertion", Long.valueOf(cacheItemTrackingDataA00.inserted));
                                    arrayMap.put("ts_eviction", Long.valueOf(cacheItemTrackingDataA00.evicted));
                                    arrayMap.put("ts_first_access", Long.valueOf(cacheItemTrackingDataA00.firstAccessed));
                                    arrayMap.put("ts_last_access", Long.valueOf(cacheItemTrackingDataA00.lastAccessed));
                                    String str8 = cacheItemTrackingDataA00.module;
                                    if (str8 != null) {
                                        arrayMap.put("insertion_module", str8);
                                    }
                                    arrayMap.put("item_size", Long.valueOf(cacheItemTrackingDataA00.sizeInBytes));
                                    String str9 = cacheItemTrackingDataA00.fetchType;
                                    String str10 = XplatRemoteAsset.UNKNOWN;
                                    String str11 = XplatRemoteAsset.UNKNOWN;
                                    if (str9 == null) {
                                        str9 = XplatRemoteAsset.UNKNOWN;
                                    }
                                    arrayMap.put("insertion_reason", str9);
                                    String str12 = cacheItemTrackingDataA00.evictionReason;
                                    if (str12 == null) {
                                        str12 = XplatRemoteAsset.UNKNOWN;
                                    }
                                    arrayMap.put("eviction_reason", str12);
                                    arrayMap.put("cache_hits", Integer.valueOf(cacheItemTrackingDataA00.numHits));
                                    String str13 = cacheItemTrackingDataA00.itemId;
                                    if (str13 != null) {
                                        arrayMap.put("asset_id", str13);
                                    }
                                    String str14 = cacheItemTrackingDataA00.prefetchTag;
                                    if (str14 != null) {
                                        arrayMap.put("prefetch_tag", str14);
                                    }
                                    String str15 = cacheItemTrackingDataA00.prefetchModule;
                                    if (str15 != null) {
                                        arrayMap.put("prefetch_module", str15);
                                    }
                                    arrayMap.put("is_second_phase_prefetch", Boolean.valueOf(cacheItemTrackingDataA00.isSecondPhasePrefetch));
                                    String str16 = cacheItemTrackingDataA00.playerSubOrigin;
                                    if (str16 != null) {
                                        str10 = str16;
                                    }
                                    arrayMap.put("player_suborigin", str10);
                                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                    if (!mobileConfigUnsafeContext.Ac4(36310864734520944L)) {
                                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "fb_video_cache_item_evicted");
                                        if (c62112rgA0A.isSampled()) {
                                            c62112rgA0A.A5g("ts_insertion", Double.valueOf(cacheItemTrackingDataA00.inserted));
                                            c62112rgA0A.A5g("ts_eviction", Double.valueOf(cacheItemTrackingDataA00.evicted));
                                            c62112rgA0A.A7f(AbstractC56223RyW.A00(2), c54708RJn.mCacheName);
                                            String str17 = cacheItemTrackingDataA00.fetchType;
                                            if (str17 == null) {
                                                str17 = str11;
                                            }
                                            c62112rgA0A.A7f("insertion_reason", str17);
                                            String str18 = cacheItemTrackingDataA00.evictionReason;
                                            if (str18 != null) {
                                                str11 = str18;
                                            }
                                            c62112rgA0A.A7f("eviction_reason", str11);
                                            c62112rgA0A.A6X("cache_hits", C18N.A0l(cacheItemTrackingDataA00.numHits));
                                            c62112rgA0A.A5N("is_second_phase_prefetch", Boolean.valueOf(cacheItemTrackingDataA00.isSecondPhasePrefetch));
                                            c62112rgA0A.A7f("prefetch_module", cacheItemTrackingDataA00.prefetchModule);
                                            c62112rgA0A.A7f("prefetch_tag", cacheItemTrackingDataA00.prefetchTag);
                                            c62112rgA0A.A7f("asset_id", cacheItemTrackingDataA00.itemId);
                                            c62112rgA0A.A7f("insertion_module", cacheItemTrackingDataA00.module);
                                            c62112rgA0A.A6X("item_size", Long.valueOf(cacheItemTrackingDataA00.sizeInBytes));
                                            c62112rgA0A.A5g("ts_first_access", Double.valueOf(cacheItemTrackingDataA00.firstAccessed));
                                            c62112rgA0A.A5g("ts_last_access", Double.valueOf(cacheItemTrackingDataA00.lastAccessed));
                                            c62112rgA0A.Beo();
                                        }
                                    } else if (mobileConfigUnsafeContext.Ac4(36310864734652018L)) {
                                        C24750yX.A0F(((InterfaceC88614Az) C273418w.A0D(c111215Jj.A02)).DDo(C0RG.A0C, C0RG.A01, new RRN(arrayMap, c54708RJn), "DelayedCacheEvictionLog"));
                                    } else if (mobileConfigUnsafeContext.Ac4(36310864734586481L)) {
                                        C273418w.A0E(c111215Jj.A03).execute(new RRM(arrayMap, c54708RJn));
                                    }
                                    executorServiceA18 = ECH.A18(c111215Jj.A05);
                                    runnableC54964RUr = new RRO(c111215Jj, strA012);
                                    executorServiceA18.execute(runnableC54964RUr);
                                }
                                C02M.A00(-236420617);
                                break;
                            case SPAN_TOUCHED:
                                String strA013 = C111215Jj.A01(c111215Jj, c54708RJn);
                                if (strA013 != null && (cacheItemTrackingDataA002 = C111215Jj.A00(c111215Jj, strA013)) != null) {
                                    long j6 = c54708RJn.mTimestamp;
                                    cacheItemTrackingDataA002.numHits++;
                                    if (!cacheItemTrackingDataA002.accessed) {
                                        cacheItemTrackingDataA002.accessed = true;
                                        cacheItemTrackingDataA002.firstAccessed = j6;
                                    }
                                    cacheItemTrackingDataA002.lastAccessed = j6;
                                    executorServiceA18 = ECH.A18(c111215Jj.A05);
                                    runnableC54964RUr = new RunnableC54964RUr(fbUserSession, c111215Jj, cacheItemTrackingDataA002, strA013);
                                    executorServiceA18.execute(runnableC54964RUr);
                                }
                                C02M.A00(-236420617);
                                break;
                            case CACHE_PARTIAL_HIT:
                            case CACHE_PARTIAL_MISS:
                            case CACHE_HIT:
                            case CACHE_MISS:
                            case CACHE_UNKNOWN:
                                C02M.A00(-236420617);
                                break;
                        }
                    }
                    throw AnonymousClass002.A05(enumC52179Pek, AbstractC44809L6o.A00(286), AnonymousClass001.A0k());
                } catch (Throwable th) {
                    C02M.A00(1864824129);
                    throw th;
                }
            }
        }
    }
}
