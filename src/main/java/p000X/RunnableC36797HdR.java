package p000X;

import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.HdR */
/* loaded from: classes8.dex */
public final class RunnableC36797HdR implements Runnable {
    public static final String __redex_internal_original_name = "QPLDataNavigationLogger$13";
    public final /* synthetic */ C4N1 A00;
    public final /* synthetic */ C36791HdL A01;
    public final /* synthetic */ C152567Br A02;
    public final /* synthetic */ C96114ek A03;

    public RunnableC36797HdR(C4N1 c4n1, C36791HdL c36791HdL, C152567Br c152567Br, C96114ek c96114ek) {
        this.A03 = c96114ek;
        this.A00 = c4n1;
        this.A02 = c152567Br;
        this.A01 = c36791HdL;
    }

    @Override // java.lang.Runnable
    public void run() {
        C4N1 c4n1 = this.A00;
        int iA00 = C96114ek.A00(c4n1);
        String strA03 = c4n1.A03();
        C96114ek c96114ek = this.A03;
        Set set = (Set) c96114ek.A03.get(iA00);
        if (set == null || set.isEmpty()) {
            return;
        }
        C152567Br c152567Br = this.A02;
        set.remove(c152567Br);
        C84783ws c84783ws = c152567Br.A0C;
        String strA00 = c84783ws != null ? c84783ws.A08 : c152567Br.A00();
        C36791HdL c36791HdL = this.A01;
        C96114ek.A03(c96114ek, AbstractC10760Rg.A0Z(strA00, " firstFetchStarting"), iA00, c36791HdL.A02);
        C96114ek.A03(c96114ek, AbstractC10760Rg.A0Z(strA00, " firstCachedResultReceived"), iA00, c36791HdL.A01);
        C96114ek.A03(c96114ek, AbstractC10760Rg.A0Z(strA00, " firstNetworkResultReceived"), iA00, c36791HdL.A03);
        Summary summary = c36791HdL.A04;
        if (summary != null) {
            boolean zEquals = summary.source.equals("cache");
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U = C18N.A0U(c96114ek.A06);
            if (zEquals) {
                LDN.A01(summary, lightweightQuickPerformanceLoggerA0U, strA00, 25821186, iA00);
            } else {
                LDN.A00(summary, lightweightQuickPerformanceLoggerA0U, strA00, 25821186, iA00);
            }
            if (c36791HdL.A00 == 3) {
                C145986rb c145986rb = (C145986rb) C1C7.A04(C1BN.A01(), 49380);
                if (AbstractC29281Ij.A0A(summary.prefetchPredictionID)) {
                    return;
                }
                ConcurrentHashMap concurrentHashMap = c145986rb.A03;
                List listA0t = (List) concurrentHashMap.get(strA03);
                if (listA0t == null) {
                    listA0t = AnonymousClass001.A0t();
                }
                GraphQLQuery graphQLQuery = summary.query;
                if (graphQLQuery != null) {
                    graphQLQuery.queryName();
                }
                c145986rb.hashCode();
                listA0t.add(summary);
                concurrentHashMap.put(strA03, listA0t);
            }
        }
    }
}
