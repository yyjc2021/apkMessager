package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphqlrealtimeservice.subscription.GraphQLSubscriptionQueryBuilder;
import com.facebook.graphservice.GraphQLQueryBuilder;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.nativeutil.NativeMap;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LAJ implements C48G {
    public final GraphServiceAsset A00;

    public LAJ(GraphServiceAsset graphServiceAsset) {
        this.A00 = graphServiceAsset;
    }

    @Override // p000X.C48G
    public GraphQLQuery BlG(InterfaceC93174Yd interfaceC93174Yd, C85063xM c85063xM) {
        C84783ws c84783ws = (C84783ws) interfaceC93174Yd;
        Class cls = c84783ws.A05;
        boolean zA1S = AnonymousClass001.A1S(cls);
        String str = c84783ws.A08;
        Preconditions.checkArgument(zA1S, "Query not enabled for GraphService (tree models): %s", str);
        NativeMap nativeMap = new NativeMap();
        C58472je c58472je = c84783ws.A00.A00;
        GraphQlCallInput.A02(c58472je.A00, c58472je, nativeMap);
        GraphQLQueryBuilder graphQLQueryBuilder = new GraphQLQueryBuilder(c85063xM, "Subscription", str, c84783ws.A03, nativeMap, cls, c84783ws.A02, this.A00, c84783ws.A0F);
        synchronized (interfaceC93174Yd) {
        }
        synchronized (interfaceC93174Yd) {
        }
        synchronized (interfaceC93174Yd) {
        }
        return new GraphQLSubscriptionQueryBuilder(graphQLQueryBuilder, "", "", 0).getResult();
    }
}
