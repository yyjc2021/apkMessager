package p000X;

import android.app.ActivityManager;
import android.os.Handler;
import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARCapabilityMinVersionModeling;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.ardelivery.xplat.effectmanager.AREngineMaskEffectAdapter;
import com.facebook.cameracore.ardelivery.xplat.effectmanager.XplatEffectManager;
import com.facebook.cameracore.ardelivery.xplat.models.XplatEffectLoggingInfo;
import com.facebook.cameracore.ardelivery.xplat.models.XplatEffectModel;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.cameracore.mediapipeline.arengineservices.utils.ManifestUtils;
import com.facebook.cameracore.mediapipeline.services.experimentconfig.implementation.common.ARExperimentConfigImpl;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class NjK implements CallerContextable {
    public static final String __redex_internal_original_name = "XplatCameraCoreEffectManager";
    public OTU A00;
    public OTU A01;
    public OW7 A02;
    public C48089MtR A03;
    public MYQ A04;
    public C48134MuM A05;
    public AREngineMaskEffectAdapter A06;
    public XplatEffectManager A07;
    public MQD A08;
    public MOY A09;
    public InterfaceC22251AiW A0A;
    public QuickPerformanceLogger A0B;
    public String A0C;
    public String A0D;
    public HashMap A0E;
    public HashMap A0F;
    public List A0G;
    public ScheduledExecutorService A0H;

    /* JADX WARN: Code restructure failed: missing block: B:229:0x0203, code lost:
    
        if (r1 == null) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0205, code lost:
    
        r17.add(r1);
        r7 = r7 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final OTU A00(Handler handler, OW7 ow7, AREngineMaskEffectAdapter aREngineMaskEffectAdapter, NjK njK, C48168MvA c48168MvA, List list, boolean z) {
        Runnable ode;
        ScheduledExecutorService scheduledExecutorService;
        HashSet hashSetA0x;
        String str;
        c48168MvA.A04 = z;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ARRequestAsset aRRequestAsset = (ARRequestAsset) it.next();
            if (aRRequestAsset.A02.A02 == ARAssetType.EFFECT) {
                arrayListA0t.add(aRRequestAsset);
            }
        }
        if (arrayListA0t.size() != 1) {
            C48338MzY c48338MzY = new C48338MzY();
            c48338MzY.A00 = EnumC46609MHr.REQUEST_ASSET_CREATION_FAILURE;
            c48338MzY.A01 = arrayListA0t.isEmpty() ? "effect asset is missing" : "can't load more than one effect at once";
            ode = new RunnableC50143OEd(ow7, c48338MzY, njK, c48168MvA);
        } else {
            MOY moy = njK.A09;
            if (moy != null) {
                ARRequestAsset aRRequestAsset2 = (ARRequestAsset) arrayListA0t.get(0);
                C24750yX.A0G(aRRequestAsset2, 0);
                MOV mov = moy.A00;
                if (aRRequestAsset2.A0C) {
                    EnumC40006IyV enumC40006IyV = mov.A00.A04;
                    if (enumC40006IyV == null) {
                        enumC40006IyV = EnumC40006IyV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                    }
                    if (enumC40006IyV == EnumC40006IyV.WITHDRAWN) {
                        C48338MzY c48338MzY2 = new C48338MzY();
                        c48338MzY2.A00 = EnumC46609MHr.INVALID_EFFECT;
                        ode = new RunnableC50144OEe(ow7, c48338MzY2, njK, c48168MvA);
                    }
                } else {
                    ARRequestAsset aRRequestAsset3 = (ARRequestAsset) arrayListA0t.get(0);
                    if (!c48168MvA.A04 && njK.A00 != null && (str = njK.A0C) != null) {
                        njK.A05(str);
                    }
                    if (!list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        ARRequestAsset aRRequestAsset4 = null;
                        while (true) {
                            if (it2.hasNext()) {
                                ARRequestAsset aRRequestAsset5 = (ARRequestAsset) it2.next();
                                if (aRRequestAsset5.A02.A02 == ARAssetType.EFFECT) {
                                    if (aRRequestAsset4 != null) {
                                        break;
                                    }
                                    aRRequestAsset4 = aRRequestAsset5;
                                }
                            } else if (aRRequestAsset4 != null) {
                                XplatEffectModel xplatEffectModel = new XplatEffectModel(aRRequestAsset4);
                                XplatEffectLoggingInfo xplatEffectLoggingInfo = new XplatEffectLoggingInfo(c48168MvA, aRRequestAsset3);
                                C48089MtR c48089MtR = njK.A03;
                                if (!c48168MvA.A04 && c48168MvA.A05) {
                                    C48089MtR.A00(c48089MtR);
                                    InterfaceC22251AiW interfaceC22251AiW = c48089MtR.A02;
                                    if (interfaceC22251AiW != null) {
                                        String str2 = c48168MvA.A00;
                                        long instanceIdWithString = interfaceC22251AiW.getInstanceIdWithString(16321564, str2);
                                        String str3 = c48168MvA.A01;
                                        String str4 = c48168MvA.A03;
                                        LBB lbb = aRRequestAsset3.A02;
                                        interfaceC22251AiW.startWithFlowInstanceId(instanceIdWithString, str2, str3, null, str4, lbb.A09, lbb.A0A, c48168MvA.A02);
                                        interfaceC22251AiW.markPoint(instanceIdWithString, 0, str2);
                                        interfaceC22251AiW.annotate(instanceIdWithString, "oc_ar_xlogger", "false", str2);
                                    }
                                    String str5 = c48168MvA.A00;
                                    QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                                    ActivityManager activityManager = c48089MtR.A00;
                                    if (activityManager != null && qPLInstance != null) {
                                        int iHashCode = str5.hashCode();
                                        if (qPLInstance.isMarkerOn(16323880, iHashCode)) {
                                            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                            activityManager.getMemoryInfo(memoryInfo);
                                            qPLInstance.markerAnnotateCrucialForUserFlow(16323880, iHashCode, "ann_avail_mem_at_start", AbstractC10760Rg.A0W("", memoryInfo.availMem));
                                        }
                                    }
                                }
                                AbstractC08010Dg abstractC08010Dg = AbstractC08010Dg.A01;
                                int iA03 = abstractC08010Dg.A03();
                                xplatEffectLoggingInfo.arEffectDownloadQPLInstanceKey = iA03;
                                njK.A02(xplatEffectLoggingInfo, 404359357, iA03);
                                QuickPerformanceLogger quickPerformanceLogger = njK.A0B;
                                if (quickPerformanceLogger != null) {
                                    quickPerformanceLogger.markerAnnotate(404359357, iA03, "effect::is::remote::asset::delivery", false);
                                }
                                C0CN c0cn = new C0CN();
                                int iA032 = abstractC08010Dg.A03();
                                c0cn.element = iA032;
                                InterfaceC22251AiW interfaceC22251AiW2 = njK.A0A;
                                if (interfaceC22251AiW2 != null) {
                                    iA032 = (int) interfaceC22251AiW2.getInstanceIdWithString(404361354, xplatEffectLoggingInfo.effectSessionID);
                                    c0cn.element = iA032;
                                }
                                njK.A02(xplatEffectLoggingInfo, 404361354, iA032);
                                if (quickPerformanceLogger != null) {
                                    quickPerformanceLogger.markerAnnotate(404361354, c0cn.element, "effect::is::remote::asset::delivery", false);
                                    quickPerformanceLogger.markerAnnotate(404361354, c0cn.element, "effect::is::cache::without::download", false);
                                }
                                C48134MuM c48134MuM = njK.A05;
                                C24750yX.A0G(aRRequestAsset3, 0);
                                MS1 ms1 = c48134MuM.A02;
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                LBB lbb2 = aRRequestAsset3.A02;
                                if (lbb2.A02 == ARAssetType.EFFECT) {
                                    String str6 = aRRequestAsset3.A08;
                                    String str7 = lbb2.A09;
                                    if (str6 == null || str6.length() <= 0) {
                                        hashSetA0x = AnonymousClass001.A0x();
                                        Iterator itA0u = C18O.A0u(ms1.A02);
                                        while (itA0u.hasNext()) {
                                            hashSetA0x.addAll((Collection) itA0u.next());
                                        }
                                    } else {
                                        hashSetA0x = AnonymousClass001.A0x();
                                        List list2 = ms1.A01;
                                        C8Ea c8Ea = ms1.A00;
                                        boolean z2 = ManifestUtils.forceSOLoad;
                                        AbstractC93764aE.A0j(1, str7, list2, c8Ea);
                                        if (!ManifestUtils.forceSOLoad) {
                                            ManifestUtils.forceSOLoad = true;
                                        }
                                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                        ARExperimentConfigImpl aRExperimentConfigImpl = new ARExperimentConfigImpl(c8Ea);
                                        int[] iArr = new int[list2.size()];
                                        int size = list2.size();
                                        for (int i = 0; i < size; i++) {
                                            iArr[i] = ((EnumC52240Phk) list2.get(i)).mCppValue;
                                        }
                                        int[] iArrFilterNeededServicesNative = ManifestUtils.filterNeededServicesNative(str6, str7, iArr, aRExperimentConfigImpl);
                                        int length = iArrFilterNeededServicesNative.length;
                                        int i2 = 0;
                                        loop3: while (i2 < length) {
                                            int i3 = iArrFilterNeededServicesNative[i2];
                                            Iterator it3 = list2.iterator();
                                            while (true) {
                                                if (!it3.hasNext()) {
                                                    break loop3;
                                                }
                                                Object next = it3.next();
                                                if (((EnumC52240Phk) next).mCppValue == i3) {
                                                    break;
                                                }
                                            }
                                            throw AnonymousClass001.A0O();
                                        }
                                        Iterator it4 = arrayListA0t3.iterator();
                                        while (it4.hasNext()) {
                                            Object next2 = it4.next();
                                            Map map = ms1.A02;
                                            if (map.containsKey(next2)) {
                                                hashSetA0x.addAll((Collection) map.get(next2));
                                            }
                                        }
                                    }
                                    arrayListA0t2.addAll(hashSetA0x);
                                }
                                ListenableFuture listenableFutureA00 = C48134MuM.A00(c48134MuM, c48168MvA, arrayListA0t2);
                                AbstractC93744aC.A17(FbInjector.A00());
                                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                if (C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36320635751776883L) && (scheduledExecutorService = c48134MuM.A04) != null) {
                                    scheduledExecutorService.schedule(new RunnableC50055OAt(c48134MuM, arrayListA0t2), (int) C18N.A0A(r12, AbstractC93764aE.A0K(), 36602110729066613L), TimeUnit.MILLISECONDS);
                                }
                                XplatEffectManager xplatEffectManager = njK.A07;
                                List<ARCapabilityMinVersionModeling> list3 = xplatEffectModel.capabilitiesMinVersionModels;
                                if (list3 != null) {
                                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                    for (ARCapabilityMinVersionModeling aRCapabilityMinVersionModeling : list3) {
                                        MQD mqd = njK.A08;
                                        VersionedCapability versionedCapability = aRCapabilityMinVersionModeling.mCapability;
                                        C24750yX.A0C(versionedCapability);
                                        mqd.A01.get(versionedCapability);
                                        arrayListA0t4.add(aRCapabilityMinVersionModeling);
                                    }
                                    xplatEffectModel.capabilitiesMinVersionModels = arrayListA0t4;
                                }
                                NiK niK = new NiK(xplatEffectManager.loadEffect(xplatEffectModel, xplatEffectLoggingInfo, new LVx(handler, ow7, aRRequestAsset4, aREngineMaskEffectAdapter, njK, c48168MvA, listenableFutureA00, c0cn, iA03)), njK, c48168MvA, c0cn, iA03);
                                if (c48168MvA.A04) {
                                    return niK;
                                }
                                njK.A00 = niK;
                                njK.A0C = lbb2.A09;
                                return niK;
                            }
                        }
                    }
                    ode = new ODE(ow7, njK, c48168MvA);
                }
            }
        }
        McS.A00(handler, ode);
        return njK.A01;
    }

    public static final void A01(OW7 ow7, MMH mmh, NjK njK, C48168MvA c48168MvA) {
        C48089MtR c48089MtR = njK.A03;
        if (!c48168MvA.A04) {
            C48089MtR.A00(c48089MtR);
            InterfaceC22251AiW interfaceC22251AiW = c48089MtR.A02;
            if (interfaceC22251AiW != null) {
                interfaceC22251AiW.endFail(interfaceC22251AiW.getInstanceIdWithString(16321564, c48168MvA.A00), "ar_delivery", mmh.mType.ordinal(), AbstractC10760Rg.A0Z("Effect fetch failed, reason: ", mmh.getMessage() != null ? mmh.getMessage() : ""));
            }
        }
        ow7.C4T(mmh);
    }

    private final void A02(XplatEffectLoggingInfo xplatEffectLoggingInfo, int i, int i2) {
        QuickPerformanceLogger quickPerformanceLogger = this.A0B;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(i, i2);
            quickPerformanceLogger.markerAnnotate(i, i2, "effect::is::preload", xplatEffectLoggingInfo.isPrefetch);
            quickPerformanceLogger.markerAnnotate(i, i2, AbstractC165597oP.A00(688), xplatEffectLoggingInfo.productName);
            quickPerformanceLogger.markerAnnotate(i, i2, "effect::id", xplatEffectLoggingInfo.effectId);
            quickPerformanceLogger.markerAnnotate(i, i2, AbstractC165597oP.A00(509), xplatEffectLoggingInfo.effectSessionID);
        }
    }

    public void A03(OTR otr, List list, boolean z) {
        C24750yX.A0G(list, 0);
        NG2 ng2 = new NG2();
        ng2.A04 = z;
        C48168MvA c48168MvAA01 = ng2.A01();
        C48134MuM c48134MuM = this.A05;
        C24750yX.A0F(c48168MvAA01);
        MYQ myq = c48134MuM.A01;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VersionedCapability versionedCapability = (VersionedCapability) it.next();
            MFZ mLFrameworkType = versionedCapability.getMLFrameworkType();
            if (mLFrameworkType == MFZ.CAFFE2) {
                if (versionedCapability != VersionedCapability.Segmentation || ((LVw) myq).A00.A02 != C02P.A0Q) {
                    if (versionedCapability == VersionedCapability.BodyTracking) {
                        AbstractC93764aE.A0g();
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        if (((LVw) myq).A00.A02 != C02P.A0Q || !C18N.A1X(interfaceC90164IoA08, 36312655703512463L)) {
                        }
                    }
                }
                hashSetA0x.add("pytorch");
            } else if (mLFrameworkType == MFZ.PYTORCH && ((LVw) myq).A00.A02 == C02P.A0Q) {
                hashSetA0x.add("pytorch");
            }
        }
        ListenableFuture listenableFutureA00 = C48134MuM.A00(c48134MuM, c48168MvAA01, AnonymousClass001.A0v(hashSetA0x));
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AnonymousClass001.A1J(arrayListA1R, ((VersionedCapability) it2.next()).getXplatValue());
        }
        this.A07.fetchLatestModels(arrayListA1R, new XplatEffectLoggingInfo(z), z, new LVy(otr, this, listenableFutureA00));
    }

    public void A04(OW7 ow7, C48168MvA c48168MvA, List list) {
        A00(null, ow7, this.A06, this, c48168MvA, list, C24750yX.A0U(list, c48168MvA));
    }

    public void A05(String str) {
        OTU otu;
        if (!str.equals(this.A0C) || (otu = this.A00) == null) {
            return;
        }
        otu.cancel();
        this.A00 = null;
        this.A0C = null;
    }

    public boolean A06(ARRequestAsset aRRequestAsset) {
        if (aRRequestAsset == null) {
            return false;
        }
        Preconditions.checkArgument(C18O.A1W(aRRequestAsset.A02.A02, ARAssetType.EFFECT), "ARD operate publicly only at effect level", new Object[0]);
        return this.A07.isEffectCached(new XplatRemoteAsset(aRRequestAsset), false);
    }
}
