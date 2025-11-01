package p000X;

import com.facebook.graphqlrealtimeservice.interfaces.GraphQLRealtimeService;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes9.dex */
public final class LAK {
    public final GraphQLRealtimeService A00;
    public final C48G A01;
    public final ExecutorService A02;

    @NeverInline
    public LAK(GraphQLRealtimeService graphQLRealtimeService, C48G c48g, ExecutorService executorService) {
        this.A00 = graphQLRealtimeService;
        this.A02 = executorService;
        this.A01 = c48g;
    }

    @NeverInline
    public C118805ie A00(InterfaceC89604Fx interfaceC89604Fx, InterfaceC50458OTo interfaceC50458OTo, C4LW c4lw) {
        return A01(interfaceC89604Fx, interfaceC50458OTo, c4lw, this.A02);
    }

    public C118805ie A01(InterfaceC89604Fx interfaceC89604Fx, InterfaceC50458OTo interfaceC50458OTo, C4LW c4lw, Executor executor) {
        C118805ie c118805ie = new C118805ie(interfaceC89604Fx, interfaceC50458OTo, c4lw, executor);
        LAL lal = new LAL(c118805ie);
        InterfaceC93174Yd query = interfaceC89604Fx.getQuery();
        GraphQLRealtimeService graphQLRealtimeService = this.A00;
        C48G c48g = this.A01;
        C85063xM c85063xM = new C85063xM();
        c85063xM.shouldBatchStream = interfaceC89604Fx.getIsStreamBatchingEnabled();
        c118805ie.A04.set(graphQLRealtimeService.handleQuery(c48g.BlG(query, c85063xM), lal, executor));
        return c118805ie;
    }
}
