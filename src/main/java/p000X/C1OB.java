package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.fury.reliability.sapienz.SapienzStacktraceFlowCollector;
import com.facebook.graphql.executor.OfflineMutationsManager;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.p016fb.GraphQLServiceJNI;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.1OB */
/* loaded from: classes2.dex */
public final class C1OB implements C4JT {
    public static volatile ReadWriteLock A0J = new ReentrantReadWriteLock();
    public final FbUserSession A00;
    public final C1I7 A01;
    public final C1IT A02;
    public final C0NH A03;
    public final InterfaceC17960lN A04;
    public final C30641Ov A05;
    public final C30621Ot A06;
    public final C30661Ox A07;
    public final OfflineMutationsManager A08;
    public final C30601Or A09;
    public final C1PV A0A;
    public final C48G A0B;
    public final C30631Ou A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final boolean A0I;

    public C1OB(FbUserSession fbUserSession) {
        this.A0B = (C48G) AbstractC272018e.A05(66228);
        this.A09 = (C30601Or) AbstractC272018e.A05(16589);
        this.A04 = (InterfaceC17960lN) C272118f.A01(131160);
        this.A06 = (C30621Ot) AbstractC272018e.A05(66227);
        this.A02 = (C1IT) C272118f.A01(67028);
        this.A0C = (C30631Ou) C272118f.A01(16590);
        this.A01 = (C1I7) AbstractC272018e.A05(67032);
        this.A03 = (C0NH) C272118f.A01(65727);
        this.A05 = (C30641Ov) C272118f.A01(16591);
        this.A07 = (C30661Ox) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 16592);
        this.A08 = (OfflineMutationsManager) C272118f.A01(16593);
        this.A0E = new C271818c(16407);
        this.A0H = new C271918d(66216);
        this.A00 = fbUserSession;
        this.A0A = (C1PV) C1C7.A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, fbUserSession, 131223);
        this.A0G = new C29931Lm(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, fbUserSession, 132576);
        this.A0F = new C29931Lm(fbUserSession, 81959);
        this.A0D = new C29931Lm(fbUserSession, 132577);
        this.A0I = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324733150713693L);
    }

    private InterfaceC44248KtU A00(final InterfaceC50456OTm interfaceC50456OTm, final InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx, Executor executor, final boolean z) {
        ViewerContext viewerContextBO7;
        final Executor executor2 = executor;
        C3CT c3ct = SapienzStacktraceFlowCollector.A05;
        if (c3ct != null) {
            c3ct.A00(interfaceC89604Fx.getFriendlyName());
        }
        if (interfaceC89604Fx.isMutation()) {
            if (interfaceC89604Fx instanceof C99824lL) {
                AbstractC62142rk abstractC62142rk = (AbstractC62142rk) interfaceC89604Fx;
                if (abstractC62142rk.A01 != null || abstractC62142rk.A03 != null || abstractC62142rk.A00 != null || abstractC62142rk.A02 != null) {
                    throw AnonymousClass001.A0q("GraphService does not support optimistic models on mutations yet");
                }
            }
            A02(interfaceC89604Fx);
        } else {
            this.A09.A00(interfaceC89604Fx.getQuery());
            ((C84993xF) this.A0D.get()).A00(interfaceC89604Fx.getQuery());
        }
        AbstractC85003xG.A00(interfaceC89604Fx, (((C84783ws) interfaceC89604Fx.getQuery()).A01 & 512) == 512, (((C84783ws) interfaceC89604Fx.getQuery()).A01 & 1024) == 1024);
        if (((C85033xJ) this.A0F.get()).A00(interfaceC89604Fx)) {
            C4LW c4lwA00 = MdG.A00(interfaceC89604Fx, new C62932t1(interfaceC50456OTm, interfaceC162207iM, 0));
            C49382Nn8 c49382Nn8 = (C49382Nn8) this.A0G.get();
            C44823L7f c44823L7f = new C44823L7f(c4lwA00, 1);
            C63942v2 c63942v2 = new C63942v2(c4lwA00, 3);
            if (executor == null) {
                executor2 = C1E5.A01;
            }
            return c49382Nn8.ASc(c63942v2, c44823L7f, interfaceC89604Fx, executor2);
        }
        C02M.A05(((C84783ws) interfaceC89604Fx.getQuery()).A08, 1644777641);
        C85063xM c85063xMA01 = this.A06.A01(interfaceC89604Fx, false);
        try {
            if ((interfaceC89604Fx instanceof C4FP) && (viewerContextBO7 = ((C4FP) interfaceC89604Fx).BO7()) != null) {
                String str = viewerContextBO7.mUserId;
                FbUserSession fbUserSession = this.A00;
                String str2 = ((FbUserSessionImpl) fbUserSession).A02;
                if (!str.equals(str2)) {
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) this.A0H.get()).ACl("executor_mismatch", 817904704);
                    interfaceC09250JqACl.A8c("vc_user_id", viewerContextBO7.mUserId);
                    interfaceC09250JqACl.A8c("session_user_id", str2);
                    interfaceC09250JqACl.A8c("session_string", fbUserSession.toString());
                    interfaceC09250JqACl.CxF(new IllegalStateException());
                    interfaceC09250JqACl.report();
                    throw AnonymousClass001.A0P("This session scoped GraphService executor has an incompatible overridden viewerContext.");
                }
            }
            final GraphQLServiceJNI graphQLServiceJNIA00 = C1PV.A00(this.A0A, ((AbstractC91064Mx) interfaceC89604Fx).A0N.A07, true);
            final InterfaceC93174Yd query = interfaceC89604Fx.getQuery();
            final GraphQLQuery graphQLQueryBlG = this.A0B.BlG(query, c85063xMA01);
            C1I7 c1i7 = this.A0I ? this.A01 : (C1I7) AbstractC272018e.A05(67032);
            c1i7.A01 = new Runnable() { // from class: X.3yA
                public static final String __redex_internal_original_name = "BaseGraphServiceQueryExecutor$1";

                @Override // java.lang.Runnable
                public void run() {
                    int i;
                    C1OB c1ob = this.A00;
                    Executor executor3 = executor2;
                    FbUserSession fbUserSession2 = c1ob.A00;
                    if (executor3 == null) {
                        executor3 = C1E5.A01;
                    }
                    if (fbUserSession2 != null && executor3.equals(C1E5.A01)) {
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326180554628073L)) {
                            i = 16413;
                        } else if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326180554693610L)) {
                            i = 16422;
                        } else if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326180554759147L)) {
                            i = 16436;
                        }
                        executor3 = (Executor) C272118f.A01(i);
                    }
                    GraphQLService graphQLService = graphQLServiceJNIA00;
                    GraphQLQuery graphQLQuery = graphQLQueryBlG;
                    InterfaceC93174Yd interfaceC93174Yd = query;
                    InterfaceC162207iM interfaceC162207iM2 = interfaceC162207iM;
                    graphQLService.handleQuery(graphQLQuery, new C94314bB(c1ob.A04, interfaceC50456OTm, interfaceC162207iM2, interfaceC93174Yd, c1ob.A0C, false, graphQLQuery.isLiveQuery(), z), executor3, null);
                }
            };
            c1i7.A03(((C84783ws) query).A08);
            c1i7.A03 = "GraphQL";
            c1i7.A00 = new C85283yB();
            final C1IR c1irA01 = c1i7.A01();
            this.A02.A02(this.A00, c1irA01, "None");
            InterfaceC44248KtU interfaceC44248KtU = new InterfaceC44248KtU() { // from class: X.3yC
                @Override // p000X.InterfaceC44248KtU
                public final void cancel() {
                    c1irA01.A02.cancel(false);
                }
            };
            C02M.A00(-309066979);
            return interfaceC44248KtU;
        } catch (Throwable th) {
            C02M.A00(-725193634);
            throw th;
        }
    }

    public static ListenableFuture A01(C1OB c1ob, final C1081055s c1081055s, final C1081455w c1081455w) {
        try {
            final C99824lL c99824lLA01 = c1081455w.A01();
            if (((C85033xJ) c1ob.A0F.get()).A00(c99824lLA01)) {
                final SettableFuture settableFutureA0f = C18N.A0f();
                final FbUserSession fbUserSession = c1ob.A00;
                final C4LW c4lw = new C4LW(settableFutureA0f) { // from class: X.3V6
                    public final SettableFuture A00;

                    {
                        this.A00 = settableFutureA0f;
                    }

                    @Override // p000X.C4LW
                    public void onFailure(Throwable th) {
                        this.A00.setException(th);
                    }

                    @Override // p000X.C4LW
                    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                        this.A00.set(obj);
                    }
                };
                OfflineMutationsManager offlineMutationsManager = c1ob.A08;
                if (fbUserSession == null || !offlineMutationsManager.A0E) {
                    OfflineMutationsManager.A00(fbUserSession, offlineMutationsManager);
                }
                final AnonymousClass562 anonymousClass562 = (AnonymousClass562) offlineMutationsManager.A09.get(c1081455w);
                if (anonymousClass562 == null) {
                    anonymousClass562 = new AnonymousClass562(c1ob.A05);
                }
                C4LW c4lwA00 = MdG.A00(c99824lLA01, new C4LW(fbUserSession, anonymousClass562, c1081055s, c1081455w, c4lw) { // from class: X.3VH
                    public final FbUserSession A00;
                    public final AnonymousClass562 A01;
                    public final C1081055s A02;
                    public final C1081455w A03;
                    public final C4LW A04;
                    public final C0M4 A05 = C271818c.A00(49617);
                    public final C0M4 A06 = C271818c.A00(16593);

                    {
                        this.A04 = c4lw;
                        this.A02 = c1081055s;
                        this.A00 = fbUserSession;
                        this.A03 = c1081455w;
                        this.A01 = anonymousClass562;
                    }

                    @Override // p000X.C4LW
                    public void onFailure(Throwable th) {
                        FbUserSession fbUserSession2;
                        C1081055s c1081055s2 = this.A02;
                        if (c1081055s2 == C1081055s.A01 || (((fbUserSession2 = this.A00) != null && C18N.A1X(C1CO.A08(), 36315829685266739L)) || !((C1081555x) this.A05.get()).A02(th))) {
                            this.A04.onFailure(th);
                            return;
                        }
                        AnonymousClass562 anonymousClass5622 = this.A01;
                        anonymousClass5622.A00();
                        ((OfflineMutationsManager) this.A06.get()).A02(fbUserSession2, anonymousClass5622, this.A03.A02());
                        if (c1081055s2 instanceof C1081155t) {
                            this.A04.onSuccess(((C1081155t) c1081055s2).A00);
                        }
                    }

                    @Override // p000X.C4LW
                    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                        this.A04.onSuccess(obj);
                    }
                });
                c1ob.A02(c99824lLA01);
                ((C49382Nn8) c1ob.A0G.get()).ASc(new C63942v2(c4lwA00, 1), new C44823L7f(c4lwA00, 3), c99824lLA01, C18N.A14(c1ob.A0E));
                return settableFutureA0f;
            }
            OfflineMutationsManager offlineMutationsManager2 = c1ob.A08;
            final FbUserSession fbUserSession2 = c1ob.A00;
            if (fbUserSession2 == null || !offlineMutationsManager2.A0E) {
                OfflineMutationsManager.A00(fbUserSession2, offlineMutationsManager2);
            }
            final AnonymousClass562 anonymousClass5622 = (AnonymousClass562) offlineMutationsManager2.A09.get(c1081455w);
            if (anonymousClass5622 == null) {
                anonymousClass5622 = new AnonymousClass562(c1ob.A05);
            }
            ViewerContext viewerContext = c99824lLA01.A00;
            if (viewerContext != null && !viewerContext.mUserId.equals(((FbUserSessionImpl) fbUserSession2).A02)) {
                throw AnonymousClass001.A0P("This session scoped GraphService executor has an incompatible overridden viewerContext.");
            }
            final C30661Ox c30661Ox = c1ob.A07;
            final ReadWriteLock readWriteLock = A0J;
            final SettableFuture settableFuture = new SettableFuture();
            c30661Ox.A02.execute(new Runnable() { // from class: X.563
                public static final String __redex_internal_original_name = "MutationRunner$1";

                /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    C30661Ox c30661Ox2 = c30661Ox;
                    C1081455w c1081455w2 = c1081455w;
                    C99824lL c99824lL = c99824lLA01;
                    C1081055s c1081055s2 = c1081055s;
                    AnonymousClass562 anonymousClass5623 = anonymousClass5622;
                    ReadWriteLock readWriteLock2 = readWriteLock;
                    SettableFuture settableFuture2 = settableFuture;
                    try {
                        C30661Ox.A00(fbUserSession2, anonymousClass5623, c30661Ox2, c99824lL, c1081055s2, c1081455w2, settableFuture2, readWriteLock2);
                    } catch (C682339c e) {
                        e = e.getCause();
                        if (!(e instanceof CancellationException)) {
                            settableFuture2.cancel(false);
                            return;
                        }
                        C1081555x c1081555x = (C1081555x) c30661Ox2.A01.get();
                        if (c1081055s2 != C1081055s.A01 && c1081555x.A02(e) && c1081055s2 == C1081055s.A00) {
                            return;
                        }
                        settableFuture2.setException(e);
                    } catch (Exception e2) {
                        e = e2;
                        if (!(e instanceof CancellationException)) {
                        }
                    }
                }
            });
            return new ListenableFuture(anonymousClass5622, c30661Ox, settableFuture) { // from class: X.564
                public final ListenableFuture A00;
                public final /* synthetic */ AnonymousClass562 A01;
                public final /* synthetic */ C30661Ox A02;

                {
                    this.A00 = settableFuture;
                }

                @Override // com.google.common.util.concurrent.ListenableFuture
                public void addListener(Runnable runnable, Executor executor) {
                    this.A00.addListener(runnable, executor);
                }

                @Override // java.util.concurrent.Future
                public boolean cancel(boolean z) {
                    AnonymousClass562 anonymousClass5623;
                    if (z && (anonymousClass5623 = this.A01) != null) {
                        anonymousClass5623.A00();
                    }
                    return this.A00.cancel(z);
                }

                @Override // java.util.concurrent.Future
                public Object get(long j, TimeUnit timeUnit) {
                    return this.A00.get(j, timeUnit);
                }

                @Override // java.util.concurrent.Future
                public boolean isCancelled() {
                    return this.A00.isCancelled();
                }

                @Override // java.util.concurrent.Future
                public boolean isDone() {
                    return this.A00.isDone();
                }

                @Override // java.util.concurrent.Future
                public Object get() {
                    return this.A00.get();
                }
            };
        } catch (Exception e) {
            Throwables.propagate(e);
            throw C0RU.createAndThrow();
        }
    }

    private void A02(InterfaceC89604Fx interfaceC89604Fx) {
        C06T c06t;
        C06T c06t2;
        if (interfaceC89604Fx.isMutation() && (interfaceC89604Fx instanceof C99824lL)) {
            C99824lL c99824lL = (C99824lL) interfaceC89604Fx;
            C84803wu c84803wu = (C84803wu) c99824lL.A0N;
            if (c84803wu != null) {
                int i = c84803wu.A01;
                if ((i & 32) == 32) {
                    GraphQlQueryParamSet graphQlQueryParamSet = ((C84783ws) c84803wu).A00;
                    String str = c84803wu.A00;
                    String strA0e = C18O.A0e();
                    String strA00 = AbstractC22351AkC.A00(134);
                    if (str != null && (c06t2 = graphQlQueryParamSet.A00.A00) != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= c06t2.A00) {
                                break;
                            }
                            if (c06t2.A0G(i2).equals(str)) {
                                Object objA0E = c06t2.A0E(i2);
                                if (objA0E instanceof C06T) {
                                    C06T.A00((C06T) objA0E, strA0e, strA00);
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                if ((i & 64) == 64) {
                    FbUserSession fbUserSessionA06 = this.A00;
                    ViewerContext viewerContext = c99824lL.A00;
                    if (viewerContext != null) {
                        if (fbUserSessionA06 == null) {
                            fbUserSessionA06 = C18O.A0C().A06(viewerContext);
                        } else if (!viewerContext.mUserId.equals(((FbUserSessionImpl) fbUserSessionA06).A02)) {
                            throw AnonymousClass001.A0P("This session scoped GraphService executor has an incompatible overridden viewerContext.");
                        }
                    }
                    GraphQlQueryParamSet graphQlQueryParamSet2 = ((C84783ws) c84803wu).A00;
                    String str2 = c84803wu.A00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Preconditions.checkNotNull(str2);
                    if (str2 == null || (c06t = graphQlQueryParamSet2.A00.A00) == null) {
                        return;
                    }
                    for (int i3 = 0; i3 < c06t.A00; i3++) {
                        if (c06t.A0G(i3).equals(str2)) {
                            Object objA0E2 = c06t.A0E(i3);
                            if (objA0E2 instanceof C06T) {
                                C06T c06t3 = (C06T) objA0E2;
                                for (int i4 = 0; i4 < c06t3.A00; i4++) {
                                    if (c06t3.A0G(i4).equals("actor_id")) {
                                        return;
                                    }
                                }
                                try {
                                    C06T.A00(c06t3, ((FbUserSessionImpl) fbUserSessionA06).A02, "actor_id");
                                    return;
                                } catch (Exception unused) {
                                    return;
                                }
                            }
                            return;
                        }
                    }
                }
            }
        }
    }

    public C85303yD A03(C84793wt c84793wt) {
        return new C85303yD(c84793wt, A06(c84793wt));
    }

    public ListenableFuture A04(C99824lL c99824lL) {
        return A05(c99824lL, C1081055s.A01);
    }

    @NeverInline
    public ListenableFuture A05(C99824lL c99824lL, C1081055s c1081055s) {
        C1081255u c1081255u = new C1081255u();
        c1081255u.A02(c99824lL);
        return A01(this, c1081055s, c1081255u.A00());
    }

    public SettableFuture A06(InterfaceC89604Fx interfaceC89604Fx) {
        SettableFuture settableFuture = new SettableFuture();
        A00(new C63942v2(settableFuture, 2), new C44823L7f(settableFuture, 0), interfaceC89604Fx, null, false);
        return settableFuture;
    }

    @NeverInline
    public SettableFuture A07(InterfaceC89604Fx interfaceC89604Fx, Executor executor) {
        SettableFuture settableFutureA0f = C18N.A0f();
        A00(new C63942v2(settableFutureA0f, 4), new C44823L7f(settableFutureA0f, 2), interfaceC89604Fx, executor, false);
        return settableFutureA0f;
    }

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASb(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx) {
        return ASc(interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx, C1E5.A01);
    }

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASc(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx, Executor executor) {
        return A00(interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx, executor, true);
    }

    public C1OB() {
    }
}
