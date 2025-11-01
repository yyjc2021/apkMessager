package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphservice.GraphQLQueryBuilder;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.nativeutil.NativeMap;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.google.common.base.Preconditions;

/* renamed from: X.1Ok */
/* loaded from: classes2.dex */
public final class C30561Ok implements C48G {
    @Override // p000X.C48G
    public GraphQLQuery BlG(InterfaceC93174Yd interfaceC93174Yd, C85063xM c85063xM) {
        C84783ws c84783ws = (C84783ws) interfaceC93174Yd;
        String str = c84783ws.A08;
        C02M.A07("GS.newFromQueryString(%s)", str, 1029983770);
        GraphServiceAsset graphServiceAsset = GraphServiceAsset.getInstance(c84783ws.A07);
        c85063xM.isBackground = BackgroundStartupDetector.Companion.A07();
        try {
            Class cls = c84783ws.A05;
            Preconditions.checkArgument(cls != null, "Query not enabled for GraphService (tree models): %s", str);
            long j = c84783ws.A03;
            Preconditions.checkArgument(j != 0, "Query not enabled for GraphService (tree shape hash): %s", str);
            String strA00 = c84783ws instanceof C84803wu ? "Mutation" : c84783ws instanceof C85253y2 ? AbstractC44809L6o.A00(273) : "Query";
            C02M.A07("GS.newFromQueryString(%s) - getParamsCopy", str, -377854952);
            NativeMap nativeMap = new NativeMap();
            C58472je c58472je = c84783ws.A00.A00;
            GraphQlCallInput.A02(c58472je.A00, c58472je, nativeMap);
            C02M.A00(-472551218);
            GraphQLQueryBuilder graphQLQueryBuilder = GraphQLQueryBuilder.$redex_init_class;
            GraphQLQueryBuilder graphQLQueryBuilder2 = new GraphQLQueryBuilder(c85063xM, strA00, str, j, nativeMap, cls, c84783ws.A02, graphServiceAsset, c84783ws.A0F);
            C92254Sz c92254Sz = c84783ws.A0D;
            if (c92254Sz != null) {
                graphQLQueryBuilder2.setAcsToken(c92254Sz.A03, c92254Sz.A01, c92254Sz.A00, c92254Sz.A02, c92254Sz.A04, c92254Sz.A05);
            }
            C92234Sw c92234Sw = c84783ws.A0E;
            if (c92234Sw != null) {
                graphQLQueryBuilder2.setOhaiConfig(c92234Sw.A03, c92234Sw.A02, c92234Sw.A01, c92234Sw.A00, c92234Sw.A04);
            }
            GraphQLQuery result = graphQLQueryBuilder2.getResult();
            C02M.A00(-748965816);
            return result;
        } catch (Throwable th) {
            C02M.A00(110084162);
            throw th;
        }
    }
}
