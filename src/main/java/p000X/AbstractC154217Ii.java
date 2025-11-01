package p000X;

import com.facebook.graphql.rtgql.graphqllivequeriessdk.GraphQLLiveQueriesSDKProvider;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import com.facebook.realtime.requeststream.api.BaseRequestStreamClient;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Ii */
/* loaded from: classes4.dex */
public abstract class AbstractC154217Ii extends AbstractC878046y {
    public static final C5FJ A00(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C24750yX.A0G(anonymousClass473, 1);
        C5FJ c5fj = new C5FJ();
        C5FK c5fk = (C5FK) C1C7.A05(anonymousClass473, 69562);
        c5fj.A01 = c5fk;
        c5fj.A02 = C273318u.A00(132578);
        C29931Lm c29931Lm = new C29931Lm(anonymousClass473, 49639);
        C5FP c5fp = GraphQLLiveQueriesSDKProvider.Companion;
        c5fj.A00 = new GraphQLLiveQueriesSDKProvider(c5fk.A00, (BaseRequestStreamClient) c29931Lm.get(), new RealtimeConfigSourceProxy((C5FQ) C273418w.A0D(c5fj.A02)));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5fj;
    }
}
