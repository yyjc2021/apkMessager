package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.p016fb.GraphQLServiceDecorator;
import com.facebook.graphservice.p016fb.GraphQLServiceJNI;
import com.facebook.models.DefaultVoltronModuleLoaderImpl;
import com.facebook.models.ModelLoader;
import com.facebook.models.graphql.legacy.GraphQLManifestLoader;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.tigon.iface.TigonServiceHolder;
import java.io.File;

/* renamed from: X.Lp9 */
/* loaded from: classes9.dex */
public abstract class AbstractC46060Lp9 extends AbstractC878046y {
    public static final ModelLoader A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC873644t interfaceC873644t = (InterfaceC873644t) AbstractC272018e.A05(66224);
        TigonServiceHolder tigonServiceHolder = (TigonServiceHolder) C272118f.A01(49160);
        GraphQLService graphQLService = (GraphQLService) C1C7.A05(fbUserSession, 131257);
        AndroidAsyncExecutorFactory androidAsyncExecutorFactory = (AndroidAsyncExecutorFactory) C272118f.A01(65786);
        FBCask fBCaskA0q = AbstractC44812L6r.A0q();
        DefaultVoltronModuleLoaderImpl defaultVoltronModuleLoaderImpl = (DefaultVoltronModuleLoaderImpl) C272118f.A01(49443);
        C24750yX.A0K(graphQLService, "null cannot be cast to non-null type com.facebook.graphservice.fb.GraphQLServiceDecorator");
        GraphQLService graphQLService2 = ((GraphQLServiceDecorator) graphQLService).A00;
        C24750yX.A0K(graphQLService2, "null cannot be cast to non-null type com.facebook.graphservice.fb.GraphQLServiceJNI");
        File fileA03 = fBCaskA0q.A03(fbUserSession, null, 420392075);
        C64352vo c64352vo = GraphQLManifestLoader.queryString;
        GraphQLManifestLoader graphQLManifestLoader = new GraphQLManifestLoader(fbUserSession, (GraphQLServiceJNI) graphQLService2, GraphServiceAsset.getInstance(), androidAsyncExecutorFactory);
        Class cls = ModelLoader.TAG;
        return new ModelLoader(interfaceC873644t, tigonServiceHolder, androidAsyncExecutorFactory, graphQLManifestLoader, defaultVoltronModuleLoaderImpl, fileA03.getAbsolutePath());
    }
}
