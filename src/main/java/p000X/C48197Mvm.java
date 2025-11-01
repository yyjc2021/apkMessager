package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.p016fb.GraphQLServiceJNI;
import com.facebook.models.DefaultVoltronModuleLoaderImpl;
import com.facebook.models.ModelLoader;
import com.facebook.models.graphql.legacy.GraphQLManifestLoader;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.tigon.nativeservice.NativeTigonServiceHolder;
import java.io.File;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mvm */
/* loaded from: classes9.dex */
public final class C48197Mvm {
    public Context A00;
    public FbUserSession A01;
    public AndroidAsyncExecutorFactory A02;
    public GraphQLServiceJNI A03;
    public GraphQLService A04;
    public C273418w A05;
    public DefaultVoltronModuleLoaderImpl A06;
    public FBCask A07;
    public NativeTigonServiceHolder A08;
    public InterfaceC873644t A09;
    public Map A0A;

    public static final MP7 A00(C48197Mvm c48197Mvm, File file) {
        Class cls = ModelLoader.TAG;
        InterfaceC873644t interfaceC873644t = c48197Mvm.A09;
        NativeTigonServiceHolder nativeTigonServiceHolder = c48197Mvm.A08;
        AndroidAsyncExecutorFactory androidAsyncExecutorFactory = c48197Mvm.A02;
        C64352vo c64352vo = GraphQLManifestLoader.queryString;
        ModelLoader modelLoader = new ModelLoader(interfaceC873644t, nativeTigonServiceHolder, androidAsyncExecutorFactory, new GraphQLManifestLoader(c48197Mvm.A01, c48197Mvm.A03, GraphServiceAsset.getInstance(), androidAsyncExecutorFactory), c48197Mvm.A06, file.getAbsolutePath());
        MP7 mp7 = new MP7();
        mp7.A00 = modelLoader;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mp7;
    }
}
