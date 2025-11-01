package com.facebook.cameracore.mediapipeline.arengineservices.messengereffectservicehost;

import android.content.Context;
import com.facebook.cameracore.fbspecific.voltron.FbVoltronModuleLoader;
import com.facebook.cameracore.logging.crashmetadatalogger.implementation.CameraARCrashMetadataLogger;
import com.facebook.cameracore.mediapipeline.arclass.common.ARClass;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectManifest;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHostConfig;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule;
import com.facebook.cameracore.mediapipeline.arengineservices.modules.DynamicServiceModule;
import com.facebook.cameracore.mediapipeline.dataproviders.location.implementation.LocationDataProviderModule;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.implementation.WorldTrackerDataProviderModule;
import com.facebook.cameracore.mediapipeline.services.analyticslogger.implementation.AnalyticsLoggerImpl;
import com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger;
import com.facebook.cameracore.mediapipeline.services.audio.implementation.AudioServiceModule;
import com.facebook.cameracore.mediapipeline.services.experimentconfig.implementation.common.ARExperimentConfigImpl;
import com.facebook.cameracore.mediapipeline.services.experimentconfig.interfaces.ARExperimentConfig;
import com.facebook.cameracore.mediapipeline.services.graphql.implementation.GraphQLServiceModule;
import com.facebook.cameracore.mediapipeline.services.multipeer.implementation.MultipeerServiceModule;
import com.facebook.cameracore.mediapipeline.services.networking.implementation.NetworkClientImpl;
import com.facebook.cameracore.mediapipeline.services.networking.interfaces.NetworkClient;
import com.facebook.cameracore.mediapipeline.services.participant.implementation.ParticipantServiceModule;
import com.facebook.cameracore.mediapipeline.services.persistence.implementation.PersistenceServiceModule;
import com.facebook.cameracore.mediapipeline.snapshotter.interfaces.EffectDataSnapshotterCreatorFactory;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.jni.HybridData;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.Executors;
import p000X.AbstractC165597oP;
import p000X.AbstractC47562MkS;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0NH;
import p000X.C174838Ec;
import p000X.C174898El;
import p000X.C18960nH;
import p000X.C20050pB;
import p000X.C273518x;
import p000X.C46945MXm;
import p000X.C47118Mce;
import p000X.C48619NCr;
import p000X.C49189Niw;
import p000X.C8Ea;
import p000X.C9YP;
import p000X.C9Z9;
import p000X.LW6;
import p000X.MH1;
import p000X.Nil;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class MessengerEffectServiceHost extends EffectServiceHost {
    public static volatile boolean sIsLibraryLoaded;
    public ARExperimentConfig mARExperimentConfig;
    public AnalyticsLogger mAnalyticsLogger;
    public NetworkClient mNetworkClient;

    public MessengerEffectServiceHost(Context context, C174838Ec c174838Ec, C8Ea c8Ea, ARClass aRClass, C0NH c0nh, EffectServiceHostConfig effectServiceHostConfig, String str, C174898El c174898El, EffectDataSnapshotterCreatorFactory effectDataSnapshotterCreatorFactory) {
        C47118Mce c47118Mce = new C47118Mce();
        ensureLibraryLoaded();
        FbVoltronModuleLoader fbVoltronModuleLoader = new FbVoltronModuleLoader();
        ImmutableList.Builder builder = ImmutableList.builder();
        GraphQLServiceModule graphQLServiceModule = new GraphQLServiceModule();
        MultipeerServiceModule multipeerServiceModule = new MultipeerServiceModule();
        PersistenceServiceModule persistenceServiceModule = new PersistenceServiceModule();
        WorldTrackerDataProviderModule worldTrackerDataProviderModule = new WorldTrackerDataProviderModule();
        LocationDataProviderModule locationDataProviderModule = new LocationDataProviderModule();
        AudioServiceModule audioServiceModule = new AudioServiceModule();
        ParticipantServiceModule participantServiceModule = new ParticipantServiceModule();
        C48619NCr c48619NCr = LW6.A04;
        C46945MXm c46945MXmA00 = fbVoltronModuleLoader.A00(AnonymousClass000.A00(115));
        Nil nil = new Nil();
        nil.A00 = c48619NCr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        DynamicServiceModule dynamicServiceModule = new DynamicServiceModule(nil, c46945MXmA00, c0nh);
        C48619NCr c48619NCr2 = LW6.A03;
        C46945MXm c46945MXmA002 = fbVoltronModuleLoader.A00("arhairsegmentation");
        Nil nil2 = new Nil();
        nil2.A00 = c48619NCr2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object[]) new ServiceModule[]{graphQLServiceModule, multipeerServiceModule, persistenceServiceModule, worldTrackerDataProviderModule, locationDataProviderModule, audioServiceModule, participantServiceModule, dynamicServiceModule, new DynamicServiceModule(nil2, c46945MXmA002, c0nh), new DynamicServiceModule(AbstractC47562MkS.A01, fbVoltronModuleLoader.A00("arservicesforruntimerigmapping"), c0nh)});
        if (c8Ea.A00(C9Z9.A04, false)) {
            builder.add((Object) new DynamicServiceModule(AbstractC47562MkS.A00, fbVoltronModuleLoader.A00("arservicesforexpressionfitting"), c0nh));
        }
        ImmutableList immutableListBuild = builder.build();
        this.mServiceConfigurations = AnonymousClass001.A0t();
        this.mEffectManifest = new EffectManifest();
        this.mDestroyed = false;
        this.mContext = context;
        this.mEffectServiceHostConfig = effectServiceHostConfig;
        this.mServiceConfigurationHybridBuilder = c47118Mce;
        this.mServiceModules = AnonymousClass001.A0v(immutableListBuild);
        this.mProductSessionId = str;
        this.mArExperimentUtil = c8Ea;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C49189Niw c49189Niw = new C49189Niw();
        c49189Niw.A00 = C273518x.A00(16900);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.mNetworkClient = new NetworkClientImpl(c49189Niw);
        MH1 mh1 = MH1.USE_DEFAULT;
        AndroidAsyncExecutorFactory androidAsyncExecutorFactory = AndroidAsyncExecutorFactory.$redex_init_class;
        AndroidAsyncExecutorFactory androidAsyncExecutorFactory2 = new AndroidAsyncExecutorFactory(Executors.newScheduledThreadPool(1));
        AnalyticsLoggerImpl analyticsLoggerImpl = new AnalyticsLoggerImpl();
        analyticsLoggerImpl.mAsyncExecutorFactory = androidAsyncExecutorFactory2;
        analyticsLoggerImpl.mCameraARAnalyticsLogger = c174898El;
        analyticsLoggerImpl.mProductName = c174898El.A00;
        analyticsLoggerImpl.mCameraARBugReportLogger = c174838Ec;
        analyticsLoggerImpl.mCrashMetadataLogger = new CameraARCrashMetadataLogger();
        analyticsLoggerImpl.mEffectStartIntent = C9YP.NONE;
        analyticsLoggerImpl.mOptimizedPerfLoggerOption = mh1;
        analyticsLoggerImpl.mHybridData = analyticsLoggerImpl.initHybrid(androidAsyncExecutorFactory2, mh1.mCppValue);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.mAnalyticsLogger = analyticsLoggerImpl;
        ARExperimentConfigImpl aRExperimentConfigImpl = new ARExperimentConfigImpl(c8Ea);
        this.mARExperimentConfig = aRExperimentConfigImpl;
        this.mHybridData = initHybrid(effectServiceHostConfig, this.mAnalyticsLogger, this.mNetworkClient, aRExperimentConfigImpl, aRClass, this.mServiceModules, null);
    }

    public static synchronized void ensureLibraryLoaded() {
        if (!sIsLibraryLoaded) {
            C20050pB.loadLibrary("graphicsengine-arengineservices-messengereffectservicehost-native");
            try {
                C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
                C20050pB.loadLibrary("torch-code-gen", 16);
                C20050pB.loadLibrary("pytorch_jni_lite", 16);
                C20050pB.loadLibrary("aten_vulkan", 16);
            } catch (Throwable th) {
                C18960nH.A0J("MessengerEffectServiceHost", AbstractC165597oP.A00(70), th);
            }
            sIsLibraryLoaded = true;
        }
    }

    private native HybridData initHybrid(EffectServiceHostConfig effectServiceHostConfig, AnalyticsLogger analyticsLogger, NetworkClient networkClient, ARExperimentConfig aRExperimentConfig, ARClass aRClass, List list, EffectDataSnapshotterCreatorFactory effectDataSnapshotterCreatorFactory);

    @Override // com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost
    public void destroy() {
        HybridData hybridData;
        super.destroy();
        HybridData hybridData2 = this.mARExperimentConfig.mHybridData;
        if (hybridData2 != null) {
            hybridData2.resetNative();
        }
        AnalyticsLogger analyticsLogger = this.mAnalyticsLogger;
        if (analyticsLogger != null) {
            AnalyticsLoggerImpl analyticsLoggerImpl = (AnalyticsLoggerImpl) analyticsLogger;
            analyticsLoggerImpl.mHybridData.resetNative();
            analyticsLoggerImpl.mCameraARAnalyticsLogger = null;
        }
        NetworkClient networkClient = this.mNetworkClient;
        if (networkClient != null && (hybridData = networkClient.mHybridData) != null) {
            hybridData.resetNative();
        }
        this.mNetworkClient = null;
        this.mAnalyticsLogger = null;
    }
}
