package com.facebook.graphservice.asset;

import android.content.Context;
import com.facebook.graphservice.nativeconfigloader.GraphServiceNativeConfigLoader;
import com.facebook.jni.HybridData;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16240gi;
import p000X.AbstractC28831Gk;
import p000X.AbstractC59872nh;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C06A;
import p000X.C0EM;
import p000X.C0EP;
import p000X.C0EQ;
import p000X.C0RU;
import p000X.C14280dL;
import p000X.C17950lL;
import p000X.C59862ng;

/* loaded from: classes2.dex */
public class GraphServiceAsset {
    public static Context sApplicationContext;
    public static final Map sAssets;
    public static String sDefaultConfigName;
    public final GraphQLServiceConfig mConfig;
    public final HybridData mHybridData;

    public class GraphQLServiceConfig {
        public final String assetFilename;
        public final String cacheNamespace;
        public final String rootBuildConfigName;
        public final String serverEndpoint;

        public GraphQLServiceConfig(String str, String str2, String str3, String str4) {
            this.rootBuildConfigName = str;
            this.assetFilename = str2;
            this.cacheNamespace = str3;
            this.serverEndpoint = str4;
        }
    }

    static {
        C17950lL.loadLibrary("fb");
        C17950lL.loadLibrary("graphservice-jni-asset");
        sAssets = new C06A(1);
    }

    public GraphServiceAsset(String str, GraphQLServiceConfig graphQLServiceConfig, boolean z) {
        this.mHybridData = initHybridData(graphQLServiceConfig.rootBuildConfigName, str, graphQLServiceConfig.serverEndpoint, z);
        this.mConfig = graphQLServiceConfig;
        GraphServiceNativeConfigLoader.loadNativeConfigs();
    }

    @NeverInline
    public static synchronized String getDefaultConfigName() {
        String defaultConfigNameNative;
        defaultConfigNameNative = sDefaultConfigName;
        if (defaultConfigNameNative == null) {
            GraphServiceNativeConfigLoader.loadNativeConfigs();
            defaultConfigNameNative = getDefaultConfigNameNative();
            sDefaultConfigName = defaultConfigNameNative;
        }
        return defaultConfigNameNative;
    }

    public static native String getDefaultConfigNameNative();

    public static synchronized GraphServiceAsset getInstance(String str) {
        boolean zBooleanValue;
        GraphServiceAsset graphServiceAsset;
        Map map = sAssets;
        if (map.containsKey(str)) {
            graphServiceAsset = (GraphServiceAsset) map.get(str);
            if (graphServiceAsset == null) {
                AnonymousClass066.A00(graphServiceAsset);
                throw C0RU.createAndThrow();
            }
        } else {
            try {
                GraphServiceNativeConfigLoader.loadNativeConfigs();
                GraphQLServiceConfig graphQLServiceConfigResolveBuildConfig = resolveBuildConfig(str);
                if (map.containsKey(graphQLServiceConfigResolveBuildConfig.rootBuildConfigName)) {
                    map.put(str, (GraphServiceAsset) map.get(graphQLServiceConfigResolveBuildConfig.rootBuildConfigName));
                    graphServiceAsset = (GraphServiceAsset) map.get(str);
                    AnonymousClass066.A00(graphServiceAsset);
                } else {
                    Context contextA00 = sApplicationContext;
                    if (contextA00 == null) {
                        contextA00 = C14280dL.A00();
                        sApplicationContext = contextA00;
                    }
                    String str2 = graphQLServiceConfigResolveBuildConfig.assetFilename;
                    File file = new File(AbstractC28831Gk.A00(contextA00).AZT(null, 709674273), graphQLServiceConfigResolveBuildConfig.cacheNamespace);
                    File file2 = new File(file, str2);
                    ArrayList arrayList = new ArrayList();
                    Executor executor = C0EM.A07;
                    arrayList.add(new C0EP(AbstractC10760Rg.A0Z(str2, ".checksum"), AbstractC10760Rg.A0k("uncompressed_", str2, ".checksum")));
                    arrayList.add(new C0EQ(AbstractC10760Rg.A0Z(str2, ".xzs"), str2));
                    for (int i = 0; i < arrayList.size(); i++) {
                        AbstractC16240gi abstractC16240gi = (AbstractC16240gi) arrayList.get(i);
                        abstractC16240gi.A00 = new File(file, abstractC16240gi.A01);
                    }
                    new C0EM(contextA00, file, "GraphServiceUnpacker", arrayList, executor).A03();
                    try {
                        C59862ng<C59862ng> c59862ng = new C59862ng(sApplicationContext, 7);
                        c59862ng.A00 = 0;
                    } catch (NoClassDefFoundError unused) {
                        zBooleanValue = false;
                    }
                    for (C59862ng c59862ng2 : c59862ng) {
                        if (c59862ng2 != null) {
                            c59862ng2.A00();
                            zBooleanValue = AbstractC59872nh.A00(c59862ng2, 7, c59862ng2.A01 << 8).booleanValue();
                            GraphServiceAsset graphServiceAsset2 = new GraphServiceAsset(file2.getCanonicalPath(), graphQLServiceConfigResolveBuildConfig, zBooleanValue);
                            map.put(str, graphServiceAsset2);
                            map.put(graphQLServiceConfigResolveBuildConfig.rootBuildConfigName, graphServiceAsset2);
                            return graphServiceAsset2;
                        }
                    }
                    throw AnonymousClass001.A0T("Found no IGraphServiceAssetSocket implementation");
                }
            } catch (IOException e) {
                throw AnonymousClass001.A0U(e);
            }
        }
        return graphServiceAsset;
    }

    public static native HybridData initHybridData(String str, String str2, String str3, boolean z);

    public static native GraphQLServiceConfig resolveBuildConfig(String str);

    public static synchronized void useContext(Context context) {
        if (sApplicationContext == null) {
            sApplicationContext = context.getApplicationContext();
        }
    }

    @NeverInline
    public static synchronized GraphServiceAsset getInstance() {
        return getInstance(getDefaultConfigName());
    }
}
