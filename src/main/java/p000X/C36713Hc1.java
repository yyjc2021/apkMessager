package p000X;

import com.facebook.pando.IPandoGraphQLService;
import com.facebook.pando.PandoGraphQLRequest;
import com.facebook.pando.PandoRealtimeInfoJNI;
import com.facebook.pando.TreeJNI;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Hc1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36713Hc1 {
    public static final Executor A01 = new LBA(2);
    public final HXX A00;

    public C36713Hc1(HXX hxx) {
        this.A00 = hxx;
    }

    public static Object A00(String str, Map map) {
        if (map.get("metadata") == null) {
            return null;
        }
        Map mapA12 = C18N.A12("metadata", map);
        if (!mapA12.containsKey("graphql")) {
            return null;
        }
        Map mapA122 = C18N.A12("graphql", mapA12);
        if (mapA122.containsKey(str)) {
            return mapA122.get(str);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C40175J3p A01(C118825ig c118825ig, C36624HaZ c36624HaZ, HYP hyp, C36526HXd c36526HXd) {
        C40175J3p c40175J3p;
        PandoRealtimeInfoJNI pandoRealtimeInfoJNIForLiveQuery;
        IPandoGraphQLService iPandoGraphQLService = (IPandoGraphQLService) this.A00.A00();
        Map map = c36526HXd.A03;
        String strA0c = AnonymousClass001.A0c("data", map);
        if (strA0c == null || iPandoGraphQLService.graphQLConsistency() == null) {
            c40175J3p = new C40175J3p();
            c40175J3p.A00 = null;
            c40175J3p.A01 = null;
        } else {
            String str = c36526HXd.A01;
            C42627KEw c42627KEw = new C42627KEw();
            c42627KEw.A01 = AbstractC93734aB.A1C(hyp);
            c42627KEw.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int i = PandoGraphQLRequest.INJECT_ACTOR_ID;
            Object objA00 = A00("query_name", map);
            String str2 = objA00 == null ? "" : (String) objA00;
            Object objA002 = A00("doc_id", map);
            String strValueOf = objA002 == null ? "" : String.valueOf(objA002);
            C24750yX.A0G(str2, 1);
            K91 k91 = new K91();
            k91.A02 = str2;
            k91.A03 = null;
            k91.A00 = null;
            k91.A01 = strValueOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object objA003 = A00("query_name", map);
            String str3 = objA003 == null ? "" : (String) objA003;
            Map mapA12 = C18N.A12("variables", map);
            if (mapA12 == null) {
                String strA0c2 = AnonymousClass001.A0c("variables_expr", map);
                if (strA0c2 != null) {
                    try {
                        mapA12 = (Map) AbstractC36681HbU.A00(c36624HaZ, C44871L9k.A01, new HY9(null, strA0c2, null, -1));
                    } catch (C43276Kc6 unused) {
                    }
                    if (mapA12 == null) {
                        mapA12 = Collections.emptyMap();
                    }
                }
            }
            Map mapEmptyMap = Collections.emptyMap();
            if (map.get("metadata") != null) {
                Map mapA122 = C18N.A12("metadata", map);
                if (mapA122.containsKey("live_query")) {
                    Map mapA123 = C18N.A12("live_query", mapA122);
                    pandoRealtimeInfoJNIForLiveQuery = PandoRealtimeInfoJNI.forLiveQuery(mapA123.containsKey(FalcoACSProvider.CONFIG_ID) ? AbstractC93744aC.A0t(FalcoACSProvider.CONFIG_ID, mapA123) : null, mapA123.containsKey("digest") ? AnonymousClass001.A0c("digest", mapA123) : "");
                } else {
                    pandoRealtimeInfoJNIForLiveQuery = null;
                }
                PandoGraphQLRequest pandoGraphQLRequest = new PandoGraphQLRequest(k91, str3, mapA12, mapEmptyMap, TreeJNI.class, null, false, pandoRealtimeInfoJNIForLiveQuery, 0, null, null, Collections.emptyList());
                Map map2 = (Map) A00("cache_config", map);
                if (map2 != null) {
                    Number numberA0m = C18N.A0m("fresh_cache_ttl_secs", map2);
                    if (numberA0m != null) {
                        pandoGraphQLRequest.setFreshCacheAgeMs(numberA0m.longValue() * 1000);
                    }
                    Number numberA0m2 = C18N.A0m("cache_ttl_secs", map2);
                    if (numberA0m2 != null) {
                        pandoGraphQLRequest.setMaxToleratedCacheAgeMs(numberA0m2.longValue() * 1000);
                    }
                }
                pandoGraphQLRequest.setManuallyManageActiveFieldUpdates(true);
                IPandoGraphQLService.Result resultInitiate = iPandoGraphQLService.initiate(strA0c, pandoGraphQLRequest, c42627KEw, A01);
                IPandoGraphQLService.Token token = resultInitiate.cancelToken;
                KQG kqg = new KQG();
                kqg.A00 = token;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                HYP hypA04 = HYL.A04(c118825ig);
                C42734KJh c42734KJh = new C42734KJh(this, str);
                if (!hypA04.A0O) {
                    List list = hypA04.A0F;
                    synchronized (list) {
                        list.add(c42734KJh);
                    }
                }
                C42736KJj c42736KJj = new C42736KJj(c42627KEw, this, iPandoGraphQLService, kqg, str);
                if (!hypA04.A0O) {
                    List list2 = hypA04.A0G;
                    synchronized (list2) {
                        list2.add(c42736KJj);
                    }
                }
                Object obj = resultInitiate.tree;
                c40175J3p = new C40175J3p();
                c40175J3p.A00 = obj;
                c40175J3p.A01 = kqg;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40175J3p;
    }
}
