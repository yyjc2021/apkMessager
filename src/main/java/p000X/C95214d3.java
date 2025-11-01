package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.fury.reliability.sapienz.SapienzStacktraceFlowCollector;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.executor.pandographstore.FBPandoFromGraphQLQueryJNI;
import com.facebook.graphservice.interfaces.GraphQLBaseConsistency;
import com.facebook.graphservice.interfaces.GraphQLConsistency;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.pando.IPandoGraphQLService;
import com.facebook.pando.PandoGraphQLConsistencyJNI;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.4d3 */
/* loaded from: classes4.dex */
public final class C95214d3 {
    public boolean A00;
    public final C0NH A01;
    public final InterfaceC17960lN A02;
    public final C30621Ot A03;
    public final C30601Or A04;
    public final C95194cy A05;
    public final GraphQLConsistency A06;
    public final C48G A07;
    public final Map A08;
    public final Context A09;
    public final Integer A0A;
    public final Map A0B;
    public final InterfaceC12750aj A0C;
    public final InterfaceC12750aj A0D;
    public final InterfaceC12750aj A0E;

    public C95214d3(Context context, C0NH c0nh, InterfaceC17960lN interfaceC17960lN, C30621Ot c30621Ot, C30601Or c30601Or, C95194cy c95194cy, GraphQLConsistency graphQLConsistency, C48G c48g, Integer num, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3) {
        this();
        this.A05 = c95194cy;
        this.A06 = graphQLConsistency;
        this.A07 = c48g;
        this.A02 = interfaceC17960lN;
        this.A04 = c30601Or;
        this.A03 = c30621Ot;
        this.A01 = c0nh;
        this.A0D = interfaceC12750aj;
        this.A0E = interfaceC12750aj2;
        this.A0C = interfaceC12750aj3;
        this.A09 = context;
        this.A0A = num;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x009c A[PHI: r11
      0x009c: PHI (r11v5 boolean) = (r11v1 boolean), (r11v2 boolean), (r11v1 boolean) binds: [B:142:0x00c0, B:158:0x00fa, B:137:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC44248KtU A00(FbUserSession fbUserSession, C95214d3 c95214d3, InterfaceC89604Fx interfaceC89604Fx, L8K l8k, C85063xM c85063xM, String str, Executor executor, boolean z) {
        GraphQLService graphQLServiceA01;
        Object objA01;
        int i;
        ViewerContext viewerContextBO7;
        boolean z2;
        Executor executor2 = executor;
        C3CT c3ct = SapienzStacktraceFlowCollector.A05;
        if (c3ct != null) {
            c3ct.A00(interfaceC89604Fx.getFriendlyName());
        }
        c95214d3.A04.A00(interfaceC89604Fx.getQuery());
        c95214d3.A05(fbUserSession).A00(interfaceC89604Fx.getQuery());
        if (!z) {
            AbstractC056702i.A00();
            if (!c95214d3.A01().booleanValue()) {
                C95194cy c95194cy = c95214d3.A05;
                if (!(interfaceC89604Fx instanceof AbstractC91064Mx)) {
                    throw AnonymousClass001.A0L("Expected GraphServices request to be of type BaseGraphQLRequest");
                }
                C4FP c4fp = interfaceC89604Fx instanceof C4FP ? (C4FP) interfaceC89604Fx : null;
                C1P8 c1p8 = ((C99584kx) c95194cy.A01.get()).A00;
                z2 = true;
                if ((c4fp != null ? c4fp.BO7() : null) == null || c4fp.BO7() == ViewerContext.A01) {
                    InterfaceC90234Iy interfaceC90234Iy = c1p8.A02;
                    if (interfaceC90234Iy.B40() == null) {
                        ThreadLocal threadLocal = ViewerContext.A02;
                        Object obj = threadLocal.get();
                        threadLocal.set(false);
                        try {
                            if (interfaceC90234Iy.BO7() != null) {
                                ViewerContext viewerContextBO72 = interfaceC90234Iy.BO7();
                                if (viewerContextBO72 == null) {
                                    C24750yX.A0F(viewerContextBO72);
                                }
                                if (!viewerContextBO72.A02() || c1p8.A00.BYw()) {
                                    if (interfaceC90234Iy.BO7() == ViewerContext.A01) {
                                        z2 = false;
                                    }
                                    if (z2) {
                                    }
                                } else {
                                    threadLocal.set(obj);
                                    z2 = false;
                                }
                            } else if (z2) {
                                if (C02P.A0D == ((C99594ky) AbstractC272018e.A09(c95194cy.A00, 148091)).A00.A00.get()) {
                                    C272118f.A01(148090);
                                }
                            }
                        } finally {
                            threadLocal.set(obj);
                        }
                    }
                }
            } else {
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("FbUserSession is null");
                }
                z2 = !((FbUserSessionImpl) fbUserSession).A04;
            }
            if (!Boolean.valueOf(z2).booleanValue()) {
                l8k.onError(AbstractC47156MdK.A00(new GraphQLError(null, null, "User-scope request is initiated when user is not logged in", null, null, null, 190, -1, 0L, false, false, false)));
                c95214d3.A01.DBI("GraphServiceObserverHolder", "GraphQL request is initiated while no user logged in");
                return new InterfaceC44248KtU() { // from class: X.7cK
                    @Override // p000X.InterfaceC44248KtU
                    public final void cancel() {
                    }
                };
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        AbstractC056702i.A00();
        boolean zBooleanValue = c95214d3.A01().booleanValue();
        boolean zBooleanValue2 = boolValueOf.booleanValue();
        if (!zBooleanValue) {
            C95194cy c95194cy2 = c95214d3.A05;
            if (zBooleanValue2) {
                objA01 = c95194cy2.A02.get();
                graphQLServiceA01 = (GraphQLService) objA01;
            } else {
                if (!(interfaceC89604Fx instanceof AbstractC91064Mx)) {
                    throw AnonymousClass001.A0L("Expected GraphServices request to be of type BaseGraphQLRequest");
                }
                graphQLServiceA01 = ((C99584kx) c95194cy2.A01.get()).A01(interfaceC89604Fx instanceof C4FP ? (C4FP) interfaceC89604Fx : null, ((AbstractC91064Mx) interfaceC89604Fx).A0N.A07);
                Preconditions.checkNotNull(graphQLServiceA01);
            }
        } else if (zBooleanValue2) {
            objA01 = C272118f.A01(132591);
            graphQLServiceA01 = (GraphQLService) objA01;
        } else {
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("FbUserSession is null");
            }
            if ((interfaceC89604Fx instanceof C4FP) && (viewerContextBO7 = ((C4FP) interfaceC89604Fx).BO7()) != null && !viewerContextBO7.mUserId.equals(((FbUserSessionImpl) fbUserSession).A02)) {
                throw AnonymousClass001.A0P("This session scoped GraphService ObserverHolder has an incompatible overridden viewerContext.");
            }
            graphQLServiceA01 = C1PV.A00((C1PV) C1C7.A04(fbUserSession, 131223), ((AbstractC91064Mx) interfaceC89604Fx).A0N.A07, true);
        }
        C02M.A07("GS.fetchAndSubscribeInternal(%s)", ((C84783ws) interfaceC89604Fx.getQuery()).A08, -102729352);
        try {
            GraphQLQuery graphQLQueryBlG = c95214d3.A07.BlG(interfaceC89604Fx.getQuery(), c85063xM);
            if (executor2.equals(C1E5.A01)) {
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326180554628073L)) {
                    i = 16413;
                } else if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326180554693610L)) {
                    i = 16422;
                } else if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326180554759147L)) {
                    i = 16436;
                }
                executor2 = (Executor) C272118f.A01(i);
            }
            final C99624l1 c99624l1 = new C99624l1(l8k, graphQLServiceA01.handleQuery(graphQLQueryBlG, new C99614l0(l8k), executor2));
            c95214d3.A04(c99624l1, str);
            C02M.A00(1163162600);
            return new InterfaceC44248KtU() { // from class: X.4l2
                @Override // p000X.InterfaceC44248KtU
                public final void cancel() {
                    c99624l1.cancel();
                }
            };
        } catch (Throwable th) {
            C02M.A00(-2053202332);
            throw th;
        }
    }

    private Boolean A01() {
        C4A5 c4a5A03;
        long j;
        boolean zAc4;
        switch (this.A0A.intValue()) {
            case 0:
                c4a5A03 = C1CO.A03();
                j = 72339588708042925L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 1:
                c4a5A03 = C1CO.A03();
                j = 72339588708108462L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 2:
                c4a5A03 = C1CO.A03();
                j = 72339588708173999L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 3:
                c4a5A03 = C1CO.A03();
                j = 72339588708239536L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 4:
                c4a5A03 = C1CO.A03();
                j = 72339588708305073L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 5:
                c4a5A03 = C1CO.A03();
                j = 72339588708370610L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 6:
                c4a5A03 = C1CO.A03();
                j = 72339588708436147L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 7:
                c4a5A03 = C1CO.A03();
                j = 72339588708501684L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 8:
            default:
                zAc4 = false;
                break;
            case 9:
                c4a5A03 = C1CO.A03();
                j = 72339588708567221L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 10:
                c4a5A03 = C1CO.A03();
                j = 72339588708632758L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 11:
                c4a5A03 = C1CO.A03();
                j = 72339588708698295L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 12:
                c4a5A03 = C1CO.A03();
                j = 72339588708763832L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 13:
                c4a5A03 = C1CO.A03();
                j = 72339588708829369L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 14:
                c4a5A03 = C1CO.A03();
                j = 72339588708894906L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 15:
                c4a5A03 = C1CO.A03();
                j = 72339588708960443L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 16:
                c4a5A03 = C1CO.A03();
                j = 72339588709025980L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
            case 17:
                c4a5A03 = C1CO.A03();
                j = 72339588709091517L;
                zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
                break;
        }
        return Boolean.valueOf(zAc4);
    }

    public static void A02(GraphQLResult graphQLResult, C95214d3 c95214d3, InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, String str, Throwable th, Executor executor) {
        Map map = c95214d3.A08;
        C7RU c7ru = new C7RU();
        c7ru.A02 = interfaceC162207iM;
        c7ru.A01 = interfaceC50456OTm;
        c7ru.A00 = graphQLResult;
        c7ru.A03 = th;
        c7ru.A04 = executor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(str, c7ru);
    }

    public static void A03(GraphQLResult graphQLResult, C95214d3 c95214d3, C4LW c4lw, String str, Throwable th, Executor executor) {
        Map map = c95214d3.A08;
        L9K l9k = new L9K(c4lw, 8);
        C44881L9x c44881L9x = new C44881L9x(c4lw, 9);
        C7RU c7ru = new C7RU();
        c7ru.A02 = l9k;
        c7ru.A01 = c44881L9x;
        c7ru.A00 = graphQLResult;
        c7ru.A03 = th;
        c7ru.A04 = executor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(str, c7ru);
    }

    private void A04(InterfaceC44248KtU interfaceC44248KtU, String str) {
        Map map = this.A0B;
        synchronized (map) {
            if (map.containsKey(str)) {
                ((InterfaceC44248KtU) map.get(str)).cancel();
            }
            map.put(str, interfaceC44248KtU);
        }
    }

    private C84993xF A05(FbUserSession fbUserSession) {
        Object objA04;
        AbstractC056702i.A00();
        if (!A01().booleanValue()) {
            objA04 = this.A0C.get();
        } else {
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("FbUserSession is null");
            }
            objA04 = C1C7.A04(fbUserSession, 132577);
        }
        return (C84993xF) objA04;
    }

    private C46954MXw A06(FbUserSession fbUserSession) {
        Object objA04;
        AbstractC056702i.A00();
        if (!A01().booleanValue()) {
            objA04 = this.A0E.get();
        } else {
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("FbUserSession is null");
            }
            objA04 = C1C7.A04(fbUserSession, 132575);
        }
        return (C46954MXw) objA04;
    }

    private C85033xJ A07(FbUserSession fbUserSession) {
        Object objA04;
        AbstractC056702i.A00();
        if (!A01().booleanValue()) {
            objA04 = this.A0D.get();
        } else {
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("FbUserSession is null");
            }
            objA04 = C1C7.A04(fbUserSession, 81959);
        }
        return (C85033xJ) objA04;
    }

    @NeverInline
    public InterfaceC44248KtU A08(FbUserSession fbUserSession, InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx) {
        return A0A(fbUserSession, interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx, C1E5.A01);
    }

    public InterfaceC44248KtU A09(FbUserSession fbUserSession, InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx, String str, Executor executor) {
        if (!A07(fbUserSession).A00(interfaceC89604Fx)) {
            return A00(fbUserSession, this, interfaceC89604Fx, new C99574kw(this.A02, this, interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx.getQuery(), str, executor), this.A03.A01(interfaceC89604Fx, true), str, executor, false);
        }
        C4LW c4lwA00 = MdG.A00(interfaceC89604Fx, new C62932t1(interfaceC50456OTm, interfaceC162207iM, 0));
        IPandoGraphQLService.Token tokenA00 = A06(fbUserSession).A00(this.A04, A05(fbUserSession), interfaceC89604Fx, new C49922O4h(this, c4lwA00, str, executor), executor);
        A04(tokenA00, str);
        return tokenA00;
    }

    public InterfaceC44248KtU A0A(FbUserSession fbUserSession, InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx, Executor executor) {
        return A09(fbUserSession, interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx, AbstractC066106z.A00().toString(), executor);
    }

    @Deprecated
    public SettableFuture A0B(FbUserSession fbUserSession, InterfaceC89604Fx interfaceC89604Fx, C4LW c4lw, String str, Executor executor) {
        boolean zA00 = A07(fbUserSession).A00(interfaceC89604Fx);
        SettableFuture settableFutureA0f = C18N.A0f();
        if (zA00) {
            A04(A06(fbUserSession).A00(this.A04, A05(fbUserSession), interfaceC89604Fx, MdG.A00(interfaceC89604Fx, new C49929O4o(this, c4lw, settableFutureA0f, str, executor)), executor), str);
            return settableFutureA0f;
        }
        Preconditions.checkNotNull(str);
        A00(fbUserSession, this, interfaceC89604Fx, new C45425Ldj(this.A02, this, interfaceC89604Fx.getQuery(), c4lw, settableFutureA0f, str, executor), this.A03.A01(interfaceC89604Fx, true), str, executor, false);
        return settableFutureA0f;
    }

    @NeverInline
    public void A0C() {
        Map map = this.A0B;
        synchronized (map) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((InterfaceC44248KtU) it.next()).cancel();
            }
            map.clear();
        }
    }

    public void A0D(FbUserSession fbUserSession, C4LW c4lw, Object obj, String str, Executor executor, boolean z) {
        InterfaceC44248KtU interfaceC44248KtUSubscribe;
        GraphQLBaseConsistency graphQLBaseConsistency;
        C99614l0 c99614l0;
        GraphQLService.Token tokenSubscribe;
        Preconditions.checkNotNull(str);
        if (obj instanceof Tree) {
            Tree tree = (Tree) obj;
            if (tree.isValidGraphServicesJNIModel()) {
                if (tree.isPandoBacked() || A07(fbUserSession).A03) {
                    C46954MXw c46954MXwA06 = A06(fbUserSession);
                    C45424Ldi c45424Ldi = new C45424Ldi(this.A02, this, c4lw, str, executor);
                    PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNIGraphQLConsistency = ((IPandoGraphQLService) C273418w.A0D(c46954MXwA06.A05)).graphQLConsistency();
                    if (pandoGraphQLConsistencyJNIGraphQLConsistency == null) {
                        throw AnonymousClass001.A0P("Pando consistency is null!");
                    }
                    No6 no6 = new No6(c45424Ldi);
                    C47153MdH c47153MdH = FBPandoFromGraphQLQueryJNI.Companion;
                    TreeJNI treeJNI = (TreeJNI) tree;
                    interfaceC44248KtUSubscribe = FBPandoFromGraphQLQueryJNI.subscribe(pandoGraphQLConsistencyJNIGraphQLConsistency, treeJNI, no6, executor, tree.getClass(), treeJNI.getTypeTag());
                    if (interfaceC44248KtUSubscribe == null) {
                        return;
                    }
                } else {
                    C45424Ldi c45424Ldi2 = new C45424Ldi(this.A02, this, c4lw, str, executor);
                    AbstractC056702i.A00();
                    if (!A01().booleanValue()) {
                        graphQLBaseConsistency = this.A06;
                    } else {
                        if (fbUserSession == null) {
                            throw AnonymousClass001.A0P("FbUserSession is null");
                        }
                        graphQLBaseConsistency = (GraphQLBaseConsistency) C1C7.A04(fbUserSession, 132589);
                    }
                    if (z) {
                        c99614l0 = new C99614l0(c45424Ldi2);
                        tokenSubscribe = graphQLBaseConsistency.subscribeWithFullConsistency(tree, c99614l0, executor);
                    } else {
                        c99614l0 = new C99614l0(c45424Ldi2);
                        tokenSubscribe = graphQLBaseConsistency.subscribe(tree, c99614l0, executor);
                    }
                    interfaceC44248KtUSubscribe = new C99624l1(c45424Ldi2, tokenSubscribe);
                }
                A04(interfaceC44248KtUSubscribe, str);
            }
        }
    }

    public void A0E(String str) {
        if (str != null) {
            Map map = this.A0B;
            synchronized (map) {
                if (map.containsKey(str)) {
                    ((InterfaceC44248KtU) map.get(str)).cancel();
                    map.remove(str);
                }
            }
        }
    }

    public boolean A0F(String str) {
        boolean zContainsKey;
        if (str == null) {
            return false;
        }
        Map map = this.A0B;
        synchronized (map) {
            zContainsKey = map.containsKey(str);
        }
        return zContainsKey;
    }

    public void finalize() {
        int iA03 = C0DX.A03(-752378558);
        A0C();
        C0DX.A09(-468720674, iA03);
    }

    public C95214d3() {
        this.A0B = new HashMap();
        this.A08 = new ConcurrentHashMap();
    }
}
