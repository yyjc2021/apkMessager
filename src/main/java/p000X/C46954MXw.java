package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.pandographstore.FBPandoFromGraphQLQueryJNI;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.tree.PandoGraphServiceLegacyModel;
import com.facebook.pando.IPandoGraphQLService;
import com.facebook.pando.NativeCallbacks;
import com.facebook.pando.PandoBuildConfigFlatbufferAssetReaderJNI;
import com.facebook.pando.PandoGraphQLRequest;
import com.facebook.pando.PandoGraphQLServiceJNI;
import com.facebook.pando.PandoToken;
import com.facebook.pando.TreeWithGraphQL;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.MXw */
/* loaded from: classes9.dex */
public final class C46954MXw {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public final IPandoGraphQLService.Token A00(C30601Or c30601Or, C84993xF c84993xF, InterfaceC89604Fx interfaceC89604Fx, C4LW c4lw, Executor executor) {
        int i;
        C24750yX.A0G(interfaceC89604Fx, 0);
        AbstractC22360AkL.A1O(c30601Or, c84993xF);
        c84993xF.A00(interfaceC89604Fx.getQuery());
        c30601Or.A00(interfaceC89604Fx.getQuery());
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(this.A01);
        C24750yX.A0G(interfaceC17960lN, 2);
        C49672Ntg c49672Ntg = new C49672Ntg();
        c49672Ntg.A01 = c4lw;
        c49672Ntg.A00 = interfaceC17960lN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (interfaceC89604Fx instanceof PandoGraphQLRequest) {
            return ((IPandoGraphQLService) C273418w.A0D(this.A05)).initiate(null, (PandoGraphQLRequest) interfaceC89604Fx, c49672Ntg, executor).cancelToken;
        }
        C49671Ntf c49671Ntf = new C49671Ntf();
        c49671Ntf.A00 = AbstractC93734aB.A1C(c49672Ntg);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        GraphQLQuery graphQLQueryBlG = ((C48G) C273418w.A0D(this.A04)).BlG(interfaceC89604Fx.getQuery(), ((C30621Ot) C273418w.A0D(this.A02)).A01(interfaceC89604Fx, true));
        C24750yX.A0C(graphQLQueryBlG);
        InterfaceC93174Yd query = interfaceC89604Fx.getQuery();
        C24750yX.A0K(query, "null cannot be cast to non-null type com.facebook.graphql.query.TypedGraphQLQueryString<T of com.facebook.graphql.executor.pando.FBPandoGraphQLObserverHolder.fetchAndSubscribe?>");
        Class<PandoGraphServiceLegacyModel> cls = ((C84783ws) query).A04;
        if (cls == null) {
            cls = PandoGraphServiceLegacyModel.class;
            i = PandoGraphServiceLegacyModel.TYPE_TAG;
        } else {
            i = 0;
        }
        InterfaceC93174Yd query2 = interfaceC89604Fx.getQuery();
        C24750yX.A0K(query2, "null cannot be cast to non-null type com.facebook.graphql.query.TypedGraphQLQueryString<T of com.facebook.graphql.executor.pando.FBPandoGraphQLObserverHolder.fetchAndSubscribe?>");
        Function1 function1 = ((C84783ws) query2).A09;
        C07260Aa.A04(function1, 1);
        NativeCallbacks nativeCallbacks = new NativeCallbacks(c49671Ntf, function1);
        InterfaceC93174Yd query3 = interfaceC89604Fx.getQuery();
        C24750yX.A0K(query3, "null cannot be cast to non-null type com.facebook.graphql.query.TypedGraphQLQueryString<*>");
        GraphServiceAsset graphServiceAsset = GraphServiceAsset.getInstance(((C84783ws) query3).A07);
        C24750yX.A0C(graphServiceAsset);
        C47153MdH c47153MdH = FBPandoFromGraphQLQueryJNI.Companion;
        Object objA0D = C273418w.A0D(this.A05);
        C24750yX.A0K(objA0D, "null cannot be cast to non-null type com.facebook.pando.WeakCallbackGraphQLService");
        IPandoGraphQLService iPandoGraphQLService = ((C49674Ntj) objA0D).A00;
        C24750yX.A0K(iPandoGraphQLService, C18M.A00(515));
        PandoToken pandoTokenInitiate = FBPandoFromGraphQLQueryJNI.initiate(graphQLQueryBlG, (PandoGraphQLServiceJNI) iPandoGraphQLService, nativeCallbacks, executor, cls, i, graphServiceAsset, null, cls.equals(TreeWithGraphQL.class) ? (PandoBuildConfigFlatbufferAssetReaderJNI) ((C27254CrS) C273418w.A0D(this.A03)).A02.getValue() : null);
        C49673Nti c49673Nti = new C49673Nti();
        c49673Nti.A00 = pandoTokenInitiate;
        c49673Nti.strongCallbacks = c49672Ntg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49673Nti;
    }
}
