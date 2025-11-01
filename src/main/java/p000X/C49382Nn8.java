package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.pandographstore.FBPandoFromGraphQLQueryJNI;
import com.facebook.graphql.executor.pandographstore.FBPandoOptimisticMutationInfo;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.tree.PandoGraphServiceLegacyModel;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.pando.IPandoGraphQLService;
import com.facebook.pando.NativeCallbacks;
import com.facebook.pando.PandoBuildConfigFlatbufferAssetReaderJNI;
import com.facebook.pando.PandoGraphQLRequest;
import com.facebook.pando.PandoGraphQLServiceJNI;
import com.facebook.pando.TreeWithGraphQL;
import com.google.common.base.Preconditions;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nn8 */
/* loaded from: classes9.dex */
public final class C49382Nn8 implements C4JT {
    public final FbUserSession A00;
    public final C273418w A05;
    public final C273418w A01 = C273518x.A00(132582);
    public final C273418w A02 = AbstractC93734aB.A0d();
    public final C273418w A04 = AbstractC93754aD.A0Q(66228);
    public final C273418w A03 = AbstractC93754aD.A0Q(66227);

    public C49382Nn8(FbUserSession fbUserSession, C273418w c273418w) {
        this.A05 = c273418w;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x003d, code lost:
    
        r0 = (java.lang.String) r7.call();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0043, code lost:
    
        if (r0 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0045, code lost:
    
        r2.put(r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0049, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(String str, String str2, Map map, Callable callable) {
        Preconditions.checkNotNull(map);
        if (str != null) {
            Iterator itA0v = C18O.A0v(map);
            while (true) {
                if (!itA0v.hasNext()) {
                    break;
                }
                String strA0h = AnonymousClass001.A0h(itA0v);
                if (strA0h.equals(str)) {
                    Object obj = map.get(strA0h);
                    if (obj instanceof TreeMap) {
                        AbstractMap abstractMap = (AbstractMap) obj;
                        Iterator itA10 = AnonymousClass001.A10(abstractMap);
                        while (true) {
                            if (!itA10.hasNext()) {
                                try {
                                    break;
                                } catch (Exception unused) {
                                    return false;
                                }
                            }
                            if (AnonymousClass001.A0j(AnonymousClass001.A13(itA10)).equals(str2)) {
                                break;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASb(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx) {
        AbstractC93764aE.A13(interfaceC89604Fx, interfaceC162207iM, interfaceC50456OTm);
        return ASc(interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx, C1E5.A01);
    }

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASc(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx, Executor executor) {
        int i;
        AbstractC62142rk abstractC62142rk;
        boolean zA00;
        C24750yX.A0G(interfaceC89604Fx, 0);
        AbstractC93764aE.A0j(1, interfaceC162207iM, interfaceC50456OTm, executor);
        L9u l9uA00 = L9u.A00(interfaceC162207iM, interfaceC50456OTm, 15);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(this.A02);
        C24750yX.A0G(interfaceC17960lN, 2);
        C49672Ntg c49672Ntg = new C49672Ntg();
        c49672Ntg.A01 = l9uA00;
        c49672Ntg.A00 = interfaceC17960lN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FBPandoOptimisticMutationInfo fBPandoOptimisticMutationInfo = null;
        if (interfaceC89604Fx instanceof PandoGraphQLRequest) {
            PandoGraphQLRequest pandoGraphQLRequest = (PandoGraphQLRequest) interfaceC89604Fx;
            if (pandoGraphQLRequest.isMutation()) {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null || !pandoGraphQLRequest.shouldInjectActorId()) {
                    zA00 = false;
                } else {
                    Map map = pandoGraphQLRequest.params;
                    String str = pandoGraphQLRequest.rootCallVariable;
                    OGs oGs = new OGs();
                    oGs.A00 = fbUserSession;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    zA00 = A00(str, "actor_id", map, oGs);
                }
                boolean zA002 = pandoGraphQLRequest.shouldInjectClientMutationId() ? A00(pandoGraphQLRequest.rootCallVariable, "client_mutation_id", pandoGraphQLRequest.params, AbstractC47498Mj7.A00) : false;
                if (zA00 || zA002) {
                    pandoGraphQLRequest.setQueryVariables(pandoGraphQLRequest.params, pandoGraphQLRequest.transientParams);
                }
            }
            return ((IPandoGraphQLService) C273418w.A0D(this.A05)).initiate(null, pandoGraphQLRequest, c49672Ntg, executor).cancelToken;
        }
        if ((interfaceC89604Fx instanceof C99824lL) && (abstractC62142rk = (AbstractC62142rk) interfaceC89604Fx) != null) {
            C47154MdI c47154MdI = FBPandoOptimisticMutationInfo.Companion;
            TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) abstractC62142rk.A03;
            TreeJNI treeJNI = (TreeJNI) abstractC62142rk.A01;
            TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) abstractC62142rk.A02;
            TreeJNI treeJNI2 = (TreeJNI) abstractC62142rk.A00;
            if (treeBuilderJNI != null || treeJNI != null || treeBuilderJNI2 != null || treeJNI2 != null) {
                fBPandoOptimisticMutationInfo = new FBPandoOptimisticMutationInfo(treeBuilderJNI, treeJNI, treeBuilderJNI2, treeJNI2);
            }
        }
        GraphQLQuery graphQLQueryBlG = ((C48G) C273418w.A0D(this.A04)).BlG(interfaceC89604Fx.getQuery(), ((C30621Ot) C273418w.A0D(this.A03)).A01(interfaceC89604Fx, true));
        C24750yX.A0C(graphQLQueryBlG);
        InterfaceC93174Yd query = interfaceC89604Fx.getQuery();
        C24750yX.A0K(query, "null cannot be cast to non-null type com.facebook.graphql.query.TypedGraphQLQueryString<*>");
        Class<PandoGraphServiceLegacyModel> cls = ((C84783ws) query).A04;
        if (cls == null) {
            cls = PandoGraphServiceLegacyModel.class;
            i = PandoGraphServiceLegacyModel.TYPE_TAG;
        } else {
            i = 0;
        }
        InterfaceC93174Yd query2 = interfaceC89604Fx.getQuery();
        C24750yX.A0K(query2, "null cannot be cast to non-null type com.facebook.graphql.query.TypedGraphQLQueryString<T of com.facebook.graphql.executor.pando.FBPandoGraphQLQueryExecutor.execute?>");
        Function1 function1 = ((C84783ws) query2).A09;
        C07260Aa.A04(function1, 1);
        NativeCallbacks nativeCallbacks = new NativeCallbacks(c49672Ntg, function1);
        InterfaceC93174Yd query3 = interfaceC89604Fx.getQuery();
        C24750yX.A0K(query3, "null cannot be cast to non-null type com.facebook.graphql.query.TypedGraphQLQueryString<*>");
        GraphServiceAsset graphServiceAsset = GraphServiceAsset.getInstance(((C84783ws) query3).A07);
        C24750yX.A0C(graphServiceAsset);
        C47153MdH c47153MdH = FBPandoFromGraphQLQueryJNI.Companion;
        Object objA0D = C273418w.A0D(this.A05);
        C24750yX.A0K(objA0D, C18M.A00(515));
        return FBPandoFromGraphQLQueryJNI.initiate(graphQLQueryBlG, (PandoGraphQLServiceJNI) objA0D, nativeCallbacks, executor, cls, i, graphServiceAsset, fBPandoOptimisticMutationInfo, cls.equals(TreeWithGraphQL.class) ? (PandoBuildConfigFlatbufferAssetReaderJNI) ((C27254CrS) C273418w.A0D(this.A01)).A02.getValue() : null);
    }
}
