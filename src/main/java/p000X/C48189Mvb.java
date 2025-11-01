package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.ardelivery.model.XplatAssetType;
import com.facebook.cameracore.ardelivery.xplat.async.XplatAsyncMetadataFetcher;
import com.facebook.cameracore.ardelivery.xplat.cacheprovider.XplatFileCacheCreator;
import com.facebook.cameracore.ardelivery.xplat.cacheprovider.XplatFileCacheDescriptor;
import com.facebook.cameracore.ardelivery.xplat.connectioninfo.XplatDataConnectionManager;
import com.facebook.cameracore.ardelivery.xplat.effectmanager.AREngineMaskEffectAdapter;
import com.facebook.cameracore.ardelivery.xplat.effectmanager.XplatEffectManager;
import com.facebook.cameracore.ardelivery.xplat.effectmanager.XplatFeaturesConfig;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.XplatModelMetadataFetcher;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.XplatRemoteModelVersionFetcher;
import com.facebook.cameracore.ardelivery.xplat.scripting.XplatScriptingMetadataFetcher;
import com.facebook.cameracore.ardelivery.xplat.sparkvision.SparkVisionMetadataDownloader;
import com.facebook.cameracore.fbspecific.voltron.FbVoltronModuleLoader;
import com.facebook.cameracore.logging.spars.xplatimpl.XplatRawEventLogger;
import com.facebook.cameracore.logging.spars.xplatimpl.XplatSparsLogger;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.inject.FbInjector;
import com.facebook.onecamera.components.logging.functionalcorrectness.cppimpl.QPLUserFlowImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.tigon.TigonXplatService;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mvb */
/* loaded from: classes9.dex */
public final class C48189Mvb {
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public C40370JBn A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public boolean A07;
    public volatile NjK A08;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r48v0 X.Mvb) */
    public static synchronized void A00(OTX otx, MS1 ms1, C48189Mvb c48189Mvb, InterfaceC22254Aia interfaceC22254Aia) {
        MOY moy;
        synchronized (c48189Mvb) {
            if (c48189Mvb.A08 == null) {
                c48189Mvb.A05.get();
                AbstractC93744aC.A17(FbInjector.A00());
                if (C18N.A1X(C1CO.A08(), 2342161093754893667L)) {
                    MZZ mzz = ((C46894MVb) C1C7.A02(c48189Mvb.A01, c48189Mvb.A02, 131790)).A01;
                    C24750yX.A0G(mzz, 1);
                    moy = new MOY();
                    MOV mov = new MOV();
                    mov.A00 = mzz;
                    mzz.A00();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    moy.A00 = mov;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    moy = null;
                }
                AndroidAsyncExecutorFactory androidAsyncExecutorFactory = (AndroidAsyncExecutorFactory) C272118f.A01(65786);
                C271818c c271818cA00 = C271818c.A00(131131);
                C50222OHi c50222OHi = new C50222OHi();
                c50222OHi.A00 = c271818cA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                XplatModelMetadataFetcher xplatModelMetadataFetcher = new XplatModelMetadataFetcher((NiQ) AbstractC272018e.A05(131744));
                NiY niY = (NiY) AbstractC272018e.A05(99726);
                List<C47908MqJ> listBH6 = otx.BH6();
                Context context = c48189Mvb.A00;
                MQD mqd = new MQD();
                mqd.A00 = context.getSharedPreferences("fb_ard_nmlml_migration_version_schema", 0);
                mqd.A01 = AbstractC44812L6r.A1D();
                for (C47908MqJ c47908MqJ : listBH6) {
                    SharedPreferences sharedPreferences = mqd.A00;
                    VersionedCapability versionedCapability = c47908MqJ.A01;
                    String serverValue = versionedCapability.toServerValue();
                    MH8 mh8 = MH8.ARD;
                    String string = sharedPreferences.getString(serverValue, mh8.toString());
                    Map map = mqd.A01;
                    if (string != null) {
                        MH8 mh82 = MH8.NMLML;
                        if (!mh82.enumInStr.equals(string)) {
                            mh82 = mh8;
                            if (!mh8.enumInStr.equals(string)) {
                                mh82 = MH8.INVALID;
                            }
                        }
                        mh8 = mh82;
                    }
                    map.put(versionedCapability, mh8);
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession = c48189Mvb.A02;
                C4JT c4jt = (C4JT) C1C7.A02(context, fbUserSession, 16586);
                C18P.A1I(c4jt, niY);
                NiZ niZ = new NiZ();
                niZ.A02 = c4jt;
                niZ.A00 = niY;
                niZ.A01 = mqd;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                XplatRemoteModelVersionFetcher xplatRemoteModelVersionFetcher = new XplatRemoteModelVersionFetcher(niZ, C18N.A0I(c48189Mvb.A04));
                C4JT c4jt2 = (C4JT) C1C7.A02(context, fbUserSession, 16586);
                C18O.A1L(c4jt2, 1, interfaceC22254Aia);
                Ni4 ni4 = new Ni4();
                ni4.A01 = c4jt2;
                ni4.A00 = context;
                ni4.A02 = interfaceC22254Aia;
                Map mapA1D = AbstractC44812L6r.A1D();
                C24750yX.A0C(mapA1D);
                ni4.A03 = mapA1D;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                XplatAsyncMetadataFetcher xplatAsyncMetadataFetcher = new XplatAsyncMetadataFetcher(ni4);
                C40370JBn c40370JBn = c48189Mvb.A03;
                C4JT c4jt3 = (C4JT) C1C7.A02(context, fbUserSession, 16586);
                int iA04 = AbstractC93754aD.A04(c40370JBn, c4jt3, 1);
                NiT niT = new NiT();
                niT.A00 = c40370JBn;
                niT.A01 = c4jt3;
                Map mapA1D2 = AbstractC44812L6r.A1D();
                C24750yX.A0C(mapA1D2);
                niT.A02 = mapA1D2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                XplatScriptingMetadataFetcher xplatScriptingMetadataFetcher = new XplatScriptingMetadataFetcher(niT);
                SparkVisionMetadataDownloader sparkVisionMetadataDownloader = new SparkVisionMetadataDownloader((C4JT) C1C7.A02(context, fbUserSession, 16586));
                XplatDataConnectionManager xplatDataConnectionManager = new XplatDataConnectionManager((Ni5) AbstractC272018e.A05(131747));
                boolean z = c48189Mvb.A07;
                C0M4 c0m4 = c48189Mvb.A05;
                c0m4.get();
                XplatFeaturesConfig xplatFeaturesConfig = new XplatFeaturesConfig(z, true, false, true, false);
                TigonXplatService tigonXplatService = (TigonXplatService) C272118f.A01(65859);
                XplatFileCacheDescriptor xplatFileCacheDescriptor = new XplatFileCacheDescriptor(XplatAssetType.AREffect.getValue(), "AREffect", ((LVw) c0m4.get()).A00() << 20);
                XplatFileCacheDescriptor xplatFileCacheDescriptor2 = new XplatFileCacheDescriptor(XplatAssetType.SparkVision.getValue(), "SparkVision", ((LVw) c0m4.get()).A00() << 20);
                int value = XplatAssetType.Async.getValue();
                c0m4.get();
                XplatFileCacheDescriptor xplatFileCacheDescriptor3 = new XplatFileCacheDescriptor(value, "Async", C18N.A0B(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552)), 36592060506308982L) << 20);
                int value2 = XplatAssetType.Remote.getValue();
                c0m4.get();
                XplatFileCacheDescriptor xplatFileCacheDescriptor4 = new XplatFileCacheDescriptor(value2, "Remote", C18N.A0B(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC93744aC.A0b(65552)), 36592060506571130L) << 20);
                int value3 = XplatAssetType.ScriptingPackage.getValue();
                c0m4.get();
                XplatFileCacheDescriptor xplatFileCacheDescriptor5 = new XplatFileCacheDescriptor(value3, "ScriptingPackage", C18N.A0B(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC93744aC.A0b(65552)), 36592412693300051L) << 20);
                int value4 = XplatAssetType.FaceTrackerModel.getValue();
                c0m4.get();
                XplatFileCacheDescriptor xplatFileCacheDescriptor6 = new XplatFileCacheDescriptor(value4, "FaceTrackerModel", C18N.A0B(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC93744aC.A0b(65552)), 36592412692448073L) << 20);
                int value5 = XplatAssetType.SegmentationModel.getValue();
                c0m4.get();
                XplatFileCacheDescriptor xplatFileCacheDescriptor7 = new XplatFileCacheDescriptor(value5, "SegmentationModel", C18N.A0B(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC93744aC.A0b(65552)), 36592412692513610L) << 20);
                int value6 = XplatAssetType.HairSegmentationModel.getValue();
                c0m4.get();
                XplatFileCacheDescriptor xplatFileCacheDescriptor8 = new XplatFileCacheDescriptor(value6, "HairSegmentationModel", C18N.A0B(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC93744aC.A0b(65552)), 36592412692906830L) << 20);
                int value7 = XplatAssetType.MSuggestionsCoreModel.getValue();
                c0m4.get();
                ArrayList arrayListA0v = AnonymousClass001.A0v(Arrays.asList(xplatFileCacheDescriptor, xplatFileCacheDescriptor2, xplatFileCacheDescriptor3, xplatFileCacheDescriptor4, xplatFileCacheDescriptor5, xplatFileCacheDescriptor6, xplatFileCacheDescriptor7, xplatFileCacheDescriptor8, new XplatFileCacheDescriptor(value7, "MSuggestionsCoreModel", C18N.A0B(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC93744aC.A0b(65552)), 36592610260943885L) << 20)));
                AbstractC272018e.A05(164245);
                NiX niX = new NiX();
                C271818c c271818cA002 = C271818c.A00(67578);
                NCZ ncz = (NCZ) C272118f.A01(131775);
                niX.A02 = ncz;
                C271818c c271818cA0E = AbstractC44811L6q.A0E();
                LVw lVw = (LVw) AbstractC272018e.A05(131777);
                niX.A03 = lVw;
                niX.A00 = fbUserSession;
                MOW mow = new MOW();
                mow.A00 = c271818cA0E;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                NiW niW = new NiW();
                niW.A03 = c271818cA002;
                niW.A02 = ncz;
                niW.A01 = mow;
                niW.A00 = lVw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                niX.A01 = niW;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                QPLUserFlowImpl qPLUserFlowImpl = null;
                XplatFileCacheCreator xplatFileCacheCreator = new XplatFileCacheCreator(niX, null, (MYQ) c0m4.get());
                MZV mzv = (MZV) C272118f.A01(131745);
                c48189Mvb.A06.get();
                if (AbstractC272018e.A07(c48189Mvb.A01, 66270) != null) {
                    AbstractC272018e.A05(66334);
                    qPLUserFlowImpl = new QPLUserFlowImpl(false);
                }
                C1MV c1mv = (C1MV) C273418w.A0D(((C47680MmQ) AbstractC272018e.A05(131776)).A00);
                C24750yX.A0G(c1mv, 1);
                C49180Nij c49180Nij = new C49180Nij();
                c49180Nij.A00 = c1mv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                new XplatSparsLogger(new XplatRawEventLogger(c49180Nij));
                C47909MqK c47909MqK = c50222OHi.get();
                Preconditions.checkNotNull(c47909MqK);
                String absolutePath = c47909MqK.A01.getAbsolutePath();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16427);
                MYQ myq = (MYQ) c0m4.get();
                FbVoltronModuleLoader fbVoltronModuleLoader = new FbVoltronModuleLoader();
                c0m4.get();
                long jA0B = C18N.A0B(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC93744aC.A0b(65552)), 36592412693168977L);
                List<C47908MqJ> listBH62 = otx.BH6();
                c0m4.get();
                MYQ myq2 = (MYQ) c0m4.get();
                C48089MtR c48089MtR = new C48089MtR();
                c48089MtR.A03 = new WeakHashMap(iA04);
                c48089MtR.A02 = qPLUserFlowImpl;
                c48089MtR.A01 = myq2;
                c48089MtR.A00 = (ActivityManager) context.getSystemService("activity");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C24750yX.A0G(absolutePath, 0);
                C24750yX.A0G(androidAsyncExecutorFactory, 1);
                C24750yX.A0G(tigonXplatService, 10);
                C24750yX.A0G(ms1, 13);
                C24750yX.A0G(scheduledExecutorService, 14);
                C24750yX.A0G(myq, 15);
                C24750yX.A0G(mzv, 17);
                int iA00 = C03S.A00(AnonymousClass177.A1Q(listBH62, 10));
                if (iA00 < 16) {
                    iA00 = 16;
                }
                LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(iA00);
                for (C47908MqJ c47908MqJ2 : listBH62) {
                    C18N.A1N(Integer.valueOf(c47908MqJ2.A01.getXplatValue()), linkedHashMapA0s, c47908MqJ2.A00);
                }
                XplatEffectManager xplatEffectManager = new XplatEffectManager(androidAsyncExecutorFactory, absolutePath, xplatModelMetadataFetcher, xplatRemoteModelVersionFetcher, xplatAsyncMetadataFetcher, xplatScriptingMetadataFetcher, sparkVisionMetadataDownloader, xplatDataConnectionManager, iA04, xplatFeaturesConfig, tigonXplatService, arrayListA0v, xplatFileCacheCreator, jA0B, linkedHashMapA0s, false, true);
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                NjK njK = new NjK();
                njK.A07 = xplatEffectManager;
                njK.A0H = scheduledExecutorService;
                njK.A04 = myq;
                njK.A0G = listBH62;
                njK.A0D = absolutePath;
                njK.A03 = c48089MtR;
                njK.A08 = mqd;
                njK.A09 = moy;
                njK.A0F = mapA0w;
                njK.A0E = mapA0w2;
                njK.A02 = new NiN();
                njK.A01 = new NiI(3);
                njK.A06 = new AREngineMaskEffectAdapter();
                C48134MuM c48134MuM = new C48134MuM();
                c48134MuM.A01 = myq;
                c48134MuM.A00 = mzv;
                c48134MuM.A02 = ms1;
                c48134MuM.A03 = fbVoltronModuleLoader;
                c48134MuM.A04 = scheduledExecutorService;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                njK.A05 = c48134MuM;
                QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                njK.A0B = qPLInstance;
                njK.A0A = qPLInstance != null ? new C8Cj() : null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c48189Mvb.A08 = njK;
            }
        }
    }
}
