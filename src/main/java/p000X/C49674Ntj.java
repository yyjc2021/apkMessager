package p000X;

import com.facebook.pando.IPandoGraphQLService;
import com.facebook.pando.PandoGraphQLConsistencyJNI;
import com.facebook.pando.PandoGraphQLRequest;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ntj */
/* loaded from: classes9.dex */
public final class C49674Ntj implements IPandoGraphQLService {
    public IPandoGraphQLService A00;

    @Override // com.facebook.pando.IPandoGraphQLService
    public PandoGraphQLConsistencyJNI graphQLConsistency() {
        return this.A00.graphQLConsistency();
    }

    @Override // com.facebook.pando.IPandoGraphQLService
    public IPandoGraphQLService.Result initiate(String str, PandoGraphQLRequest pandoGraphQLRequest, InterfaceC50510OWb interfaceC50510OWb, Executor executor) {
        C24750yX.A0G(pandoGraphQLRequest, 1);
        IPandoGraphQLService iPandoGraphQLService = this.A00;
        C49671Ntf c49671Ntf = new C49671Ntf();
        c49671Ntf.A00 = AbstractC93734aB.A1C(interfaceC50510OWb);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        IPandoGraphQLService.Result resultInitiate = iPandoGraphQLService.initiate(str, pandoGraphQLRequest, c49671Ntf, executor);
        Object obj = resultInitiate.tree;
        IPandoGraphQLService.Token token = resultInitiate.cancelToken;
        C49673Nti c49673Nti = new C49673Nti();
        c49673Nti.A00 = token;
        c49673Nti.strongCallbacks = interfaceC50510OWb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new IPandoGraphQLService.Result(obj, c49673Nti);
    }
}
