package p000X;

import com.facebook.common.fury.reliability.sapienz.SapienzStacktraceFlowCollector;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.interfaces.GraphQLService;
import java.util.concurrent.Executor;

/* renamed from: X.2y5 */
/* loaded from: classes2.dex */
public final class C65602y5 implements C4JT {
    public final C48G A04 = (C48G) AbstractC272018e.A05(66228);
    public final C0M4 A06 = C271818c.A00(132591);
    public final C30601Or A07 = (C30601Or) AbstractC272018e.A05(16589);
    public final InterfaceC17960lN A02 = (InterfaceC17960lN) C272118f.A01(131160);
    public final C30621Ot A03 = (C30621Ot) AbstractC272018e.A05(66227);
    public final C1IT A01 = (C1IT) C272118f.A01(67028);
    public final C30631Ou A05 = (C30631Ou) C272118f.A01(16590);
    public final C1I7 A00 = (C1I7) AbstractC272018e.A05(67032);

    /* JADX WARN: Type inference failed for: r0v5, types: [X.2y6] */
    private C2y6 A00(final InterfaceC50456OTm interfaceC50456OTm, final InterfaceC162207iM interfaceC162207iM, final InterfaceC93174Yd interfaceC93174Yd, C85063xM c85063xM, final GraphQLService graphQLService, final Executor executor, final boolean z) {
        final GraphQLQuery graphQLQueryBlG = this.A04.BlG(interfaceC93174Yd, c85063xM);
        C1I7 c1i7 = this.A00;
        c1i7.A01 = new Runnable() { // from class: X.4O6
            public static final String __redex_internal_original_name = "LoggedOutGraphServiceQueryExecutor$$ExternalSyntheticLambda4";

            @Override // java.lang.Runnable
            public final void run() {
                C65602y5 c65602y5 = this.A00;
                Executor executor2 = executor;
                GraphQLService graphQLService2 = graphQLService;
                GraphQLQuery graphQLQuery = graphQLQueryBlG;
                InterfaceC93174Yd interfaceC93174Yd2 = interfaceC93174Yd;
                InterfaceC162207iM interfaceC162207iM2 = interfaceC162207iM;
                InterfaceC50456OTm interfaceC50456OTm2 = interfaceC50456OTm;
                boolean z2 = z;
                if (executor2 == null) {
                    executor2 = C1E5.A01;
                }
                graphQLService2.handleQuery(graphQLQuery, new C94314bB(c65602y5.A02, interfaceC50456OTm2, interfaceC162207iM2, interfaceC93174Yd2, c65602y5.A05, z2, graphQLQuery.isLiveQuery(), true), executor2);
            }
        };
        c1i7.A03(((C84783ws) interfaceC93174Yd).A08);
        c1i7.A03 = "GraphQL";
        c1i7.A00 = new C85283yB();
        final C1IR c1irA01 = c1i7.A01();
        this.A01.A03(c1irA01, "None");
        return new InterfaceC44248KtU() { // from class: X.2y6
            @Override // p000X.InterfaceC44248KtU
            public final void cancel() {
                c1irA01.A02.cancel(false);
            }
        };
    }

    public static InterfaceC44248KtU A01(C65602y5 c65602y5, InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx, Executor executor) {
        C2y6 c2y6A00;
        int i;
        C84783ws c84783ws;
        Executor executor2 = executor;
        C3CT c3ct = SapienzStacktraceFlowCollector.A05;
        if (c3ct != null) {
            c3ct.A00(interfaceC89604Fx.getFriendlyName());
        }
        if (((C85033xJ) C272118f.A01(82901)).A00(interfaceC89604Fx)) {
            C49382Nn8 c49382Nn8 = (C49382Nn8) C272118f.A01(132574);
            C4LW c4lwA00 = MdG.A00(interfaceC89604Fx, new C62932t1(interfaceC50456OTm, interfaceC162207iM, 0));
            C44962LEl c44962LEl = new C44962LEl(c4lwA00, 8);
            C49374Nmy c49374Nmy = new C49374Nmy(c4lwA00, 14);
            if (executor == null) {
                executor2 = C1E5.A01;
            }
            return c49382Nn8.ASc(c49374Nmy, c44962LEl, interfaceC89604Fx, executor2);
        }
        if (interfaceC89604Fx.isMutation()) {
            boolean z = interfaceC89604Fx instanceof C99824lL;
            if (z) {
                AbstractC62142rk abstractC62142rk = (AbstractC62142rk) interfaceC89604Fx;
                if (abstractC62142rk.A01 != null || abstractC62142rk.A03 != null || abstractC62142rk.A00 != null || abstractC62142rk.A02 != null) {
                    throw AnonymousClass001.A0q("Logged out GraphService does not support optimistic models on mutations yet");
                }
            }
            if (interfaceC89604Fx.isMutation() && z && (c84783ws = ((AbstractC91064Mx) interfaceC89604Fx).A0N) != null) {
                int i2 = c84783ws.A01;
                if ((i2 & 32) == 32) {
                    throw AnonymousClass001.A0P("This query is not suitable for running in logged out state since it requires a mutationId to be randomly generated");
                }
                if ((i2 & 64) == 64) {
                    throw AnonymousClass001.A0P("This query is not suitable for running in logged out state since it requires an actorId from the viewerContext to be injected");
                }
            }
        }
        AbstractC85003xG.A00(interfaceC89604Fx, AnonymousClass001.A1P(((C84783ws) interfaceC89604Fx.getQuery()).A01 & 512, 512), AnonymousClass001.A1P(((C84783ws) interfaceC89604Fx.getQuery()).A01 & 1024, 1024));
        C02M.A05(((C84783ws) interfaceC89604Fx.getQuery()).A08, 1399125429);
        C85063xM c85063xMA01 = c65602y5.A03.A01(interfaceC89604Fx, false);
        try {
            GraphQLService graphQLService = (GraphQLService) c65602y5.A06.get();
            if (interfaceC89604Fx.isMutation()) {
                c2y6A00 = c65602y5.A00(interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx.getQuery(), c85063xMA01, graphQLService, null, interfaceC89604Fx.isMutation());
                i = -639359548;
            } else {
                c2y6A00 = c65602y5.A00(interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx.getQuery(), c85063xMA01, graphQLService, executor2, interfaceC89604Fx.isMutation());
                i = -1471890122;
            }
            C02M.A00(i);
            return c2y6A00;
        } catch (Throwable th) {
            C02M.A00(2002726507);
            throw th;
        }
    }

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASb(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx) {
        return A01(this, interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx, C1E5.A01);
    }

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASc(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx, Executor executor) {
        return A01(this, interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx, executor);
    }
}
