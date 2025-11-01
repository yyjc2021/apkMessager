package com.facebook.mobileconfig;

import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.mobileconfig.factory.MobileConfigUpdateConfigsCallback;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC68683Cp;
import p000X.AbstractC874345c;
import p000X.C0RG;
import p000X.C20050pB;
import p000X.C5K6;
import p000X.C94744c8;
import p000X.InterfaceC09560Li;
import p000X.MF6;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class MobileConfigManagerHolderImpl extends AbstractC874345c {
    public boolean mHasSessionId;
    public final HybridData mHybridData;
    public String mDataDirPath = "";
    public volatile MobileConfigUpdateOverridesTableCallback mOverridesTableCallback = null;
    public ScheduledExecutorService mScheduledExecutor = null;
    public C5K6 mFamilyDeviceIdProvider = null;
    public final CountDownLatch SET_NETWORK_SERVICE_SIGNAL = new CountDownLatch(1);

    static {
        C20050pB.loadLibrary("mobileconfig-jni");
    }

    public MobileConfigManagerHolderImpl(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private native String copyManagerDirToNextTempDirNative();

    private native boolean finalizeCreationNative();

    private native String getAllPackageParamsMapHashInfoNative();

    private native String getBufferPathPostFixNative();

    private native String getNextBufferPathPostfixNative();

    private native String getPackageParamsMapAndHashParsingOrderNative();

    private native String getParamsMapParsingErrorsNative();

    private native String getSchemaHashNative();

    private native String getSchemaStringNative();

    private native boolean isValidNative();

    private native void logExposureNative(String str, long j, String str2, String str3);

    private native String saveCurrentParamsMapToDiskNative();

    private native boolean updateConfigsInternal(int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, MobileConfigUpdateConfigsCallback mobileConfigUpdateConfigsCallback, int[] iArr);

    private native boolean usePartialAndFullSyncFetch();

    public native void clearChangeListeners();

    public native void clearCurrentUserData();

    @Override // p000X.InterfaceC90144Im
    public native void clearOverrides();

    public native boolean containsParamsHashForPackage(String str, String str2, int i);

    public native boolean deleteManagerDirs();

    @Override // p000X.InterfaceC90144Im
    public native void deleteOldUserData(int i);

    public native void deleteTableFromStorage(String str);

    public native void fetchNames(boolean z, MobileConfigUpdateConfigsCallback mobileConfigUpdateConfigsCallback);

    @Override // p000X.InterfaceC90144Im
    public native String getConsistencyLoggingFlagsJSON();

    @Override // p000X.InterfaceC90144Im
    public String getDataDirPath() {
        return this.mDataDirPath;
    }

    public native String getDirectoryPathForSession();

    public native String getFamilyDeviceId();

    @Override // p000X.InterfaceC90144Im
    public native String getFrameworkStatus();

    @Override // p000X.InterfaceC90144Im
    public native long getLastNormalUpdateTimestamp();

    @Override // p000X.InterfaceC90144Im
    public AbstractC68683Cp getLatestHandle() {
        MobileConfigMmapHandleHolder latestHandleHolder = getLatestHandleHolder();
        if (latestHandleHolder == null) {
            return null;
        }
        return latestHandleHolder;
    }

    public native MobileConfigMmapHandleHolder getLatestHandleHolder();

    public native long getLatestTotalParamsCount();

    @Override // p000X.InterfaceC90144Im
    public InterfaceC09560Li getOrCreateOverridesTable() {
        MobileConfigOverridesTableHolder orCreateOverridesTableHolder = getOrCreateOverridesTableHolder();
        if (this.mOverridesTableCallback != null) {
            orCreateOverridesTableHolder.setOverridesFileUpdatedCallback(this.mOverridesTableCallback);
        }
        return orCreateOverridesTableHolder;
    }

    public native MobileConfigOverridesTableHolder getOrCreateOverridesTableHolder();

    public native String getParamsHashForPackage(String str);

    public native String getQueryHashString();

    public String getSchemaHash() {
        return getSchemaHashNative();
    }

    public native boolean isConsistencyLoggingNeeded(int i);

    @Override // p000X.InterfaceC90144Im
    public boolean isConsistencyLoggingNeeded(MF6 mf6) {
        return isConsistencyLoggingNeeded(mf6.mValue);
    }

    @Override // p000X.InterfaceC90144Im
    public native boolean isFetchNeeded();

    public native boolean isNetworkServiceSet();

    @Override // p000X.InterfaceC90144Im
    public boolean isValid() {
        return isValidNative();
    }

    @Override // p000X.InterfaceC90144Im
    public native void logAccessWithoutExposure(String str, String str2);

    public native void logConfigs(String str, int i, Map map);

    @Override // p000X.InterfaceC90144Im
    public void logConfigs(String str, MF6 mf6, Map map) {
        logConfigs(str, mf6.mValue, map);
    }

    public native void logError(String str, String str2, String str3);

    @Override // p000X.InterfaceC90144Im
    public void logExposure(String str, long j, String str2, String str3) {
        logExposureNative(str, j, str2, str3);
    }

    @Override // p000X.InterfaceC90144Im
    public native void logStorageConsistency();

    public native boolean registerConfigChangeListener(MobileConfigCxxChangeListener mobileConfigCxxChangeListener);

    public native boolean setEpHandler(MobileConfigEmergencyPushChangeListener mobileConfigEmergencyPushChangeListener);

    public native void setFamilyDeviceId(String str);

    public native boolean setSandboxURL(String str);

    public native boolean shouldRefetchFdidAndUpdateConfigs();

    @Override // p000X.InterfaceC90144Im
    public native String syncFetchReason();

    @Override // p000X.InterfaceC90144Im
    public boolean tryUpdateConfigsSynchronously(int i) {
        C94744c8 c94744c8 = new C94744c8();
        c94744c8.A00 = i;
        c94744c8.A02 = usePartialAndFullSyncFetch() ? C0RG.A0Y : C0RG.A0C;
        c94744c8.A06 = true;
        c94744c8.A04 = true;
        return updateConfigs(c94744c8);
    }

    @Override // p000X.InterfaceC90144Im
    public boolean updateConfigs(final C94744c8 c94744c8) {
        return updateConfigsInternal(2 - c94744c8.A02.intValue() != 0 ? 3 : 1, c94744c8.A00, 0, c94744c8.A03, c94744c8.A05, c94744c8.A06, c94744c8.A04, new MobileConfigUpdateConfigsCallback() { // from class: X.4c9
            @Override // com.facebook.mobileconfig.factory.MobileConfigUpdateConfigsCallback
            public void onNetworkComplete(boolean z) {
                ScheduledExecutorService scheduledExecutorService;
                C5K6 c5k6;
                MobileConfigUpdateConfigsCallback mobileConfigUpdateConfigsCallback = c94744c8.A01;
                if (mobileConfigUpdateConfigsCallback != null) {
                    mobileConfigUpdateConfigsCallback.onNetworkComplete(z);
                }
                MobileConfigManagerHolderImpl mobileConfigManagerHolderImpl = this.A00;
                if (!mobileConfigManagerHolderImpl.shouldRefetchFdidAndUpdateConfigs() || (scheduledExecutorService = mobileConfigManagerHolderImpl.mScheduledExecutor) == null || (c5k6 = mobileConfigManagerHolderImpl.mFamilyDeviceIdProvider) == null) {
                    return;
                }
                scheduledExecutorService.schedule(new Runnable(c5k6, mobileConfigManagerHolderImpl, scheduledExecutorService) { // from class: X.3Zi
                    public static final String __redex_internal_original_name = "ScheduleFdidConfigUpdateRunnable";
                    public int A00 = 30;
                    public C5K6 A01;
                    public MobileConfigManagerHolderImpl A02;
                    public ScheduledExecutorService A03;

                    {
                        this.A02 = mobileConfigManagerHolderImpl;
                        this.A03 = scheduledExecutorService;
                        this.A01 = c5k6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r3v0, types: [X.3Zi, java.lang.Object, java.lang.Runnable] */
                    @Override // java.lang.Runnable
                    public void run() {
                        C272118f.A01(68926);
                        String strA00 = AbstractC97224gs.A00();
                        if (!strA00.equals("EMPTY_FAMILY_DEVICE_ID")) {
                            MobileConfigManagerHolderImpl mobileConfigManagerHolderImpl2 = this.A02;
                            mobileConfigManagerHolderImpl2.setFamilyDeviceId(strA00);
                            mobileConfigManagerHolderImpl2.updateConfigs(new C94744c8());
                            return;
                        }
                        int i = this.A00;
                        if (i <= 0) {
                            C18960nH.A02(RunnableC73603Zi.class, "Used up all retries. Fail to update configs with non-empty fdid.");
                            return;
                        }
                        ScheduledExecutorService scheduledExecutorService2 = this.A03;
                        int i2 = i - 1;
                        MobileConfigManagerHolderImpl mobileConfigManagerHolderImpl3 = this.A02;
                        C5K6 c5k62 = this.A01;
                        ?? runnableC73603Zi = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0022: INVOKE 
                              (r4v0 'scheduledExecutorService' java.util.concurrent.ScheduledExecutorService)
                              (wrap:java.lang.Runnable:0x001b: CONSTRUCTOR 
                              (r0v3 'c5k6' X.5K6)
                              (r1v0 'mobileConfigManagerHolderImpl' com.facebook.mobileconfig.MobileConfigManagerHolderImpl)
                              (r4v0 'scheduledExecutorService' java.util.concurrent.ScheduledExecutorService)
                             A[MD:(X.5K6, com.facebook.mobileconfig.MobileConfigManagerHolderImpl, java.util.concurrent.ScheduledExecutorService):void (m), WRAPPED] call: X.3Zi.<init>(X.5K6, com.facebook.mobileconfig.MobileConfigManagerHolderImpl, java.util.concurrent.ScheduledExecutorService):void type: CONSTRUCTOR)
                              (0 long)
                              (wrap:java.util.concurrent.TimeUnit:0x0020: SGET  A[WRAPPED] java.util.concurrent.TimeUnit.MILLISECONDS java.util.concurrent.TimeUnit)
                             INTERFACE call: java.util.concurrent.ScheduledExecutorService.schedule(java.lang.Runnable, long, java.util.concurrent.TimeUnit):java.util.concurrent.ScheduledFuture A[MD:(java.lang.Runnable, long, java.util.concurrent.TimeUnit):java.util.concurrent.ScheduledFuture<?> (c)] in method: X.4c9.onNetworkComplete(boolean):void, file: classes4.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:338)
                            	... 5 more
                            Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002e: CONSTRUCTOR (r3v0 'runnableC73603Zi' ?? I:java.lang.Object) =  A[DECLARE_VAR, MD:():void (c)] call: X.3Zi.<init>():void type: CONSTRUCTOR in method: X.3Zi.run():void, file: classes2.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	... 5 more
                            Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: X.3Zi
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:813)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 23 more
                            */
                        /*
                            this = this;
                            X.4c8 r0 = r2
                            com.facebook.mobileconfig.factory.MobileConfigUpdateConfigsCallback r0 = r0.A01
                            if (r0 == 0) goto L9
                            r0.onNetworkComplete(r6)
                        L9:
                            com.facebook.mobileconfig.MobileConfigManagerHolderImpl r1 = r5.A00
                            boolean r0 = r1.shouldRefetchFdidAndUpdateConfigs()
                            if (r0 == 0) goto L25
                            java.util.concurrent.ScheduledExecutorService r4 = r1.mScheduledExecutor
                            if (r4 == 0) goto L25
                            X.5K6 r0 = r1.mFamilyDeviceIdProvider
                            if (r0 == 0) goto L25
                            X.3Zi r3 = new X.3Zi
                            r3.<init>(r0, r1, r4)
                            r1 = 0
                            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
                            r4.schedule(r3, r1, r0)
                        L25:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000X.C94754c9.onNetworkComplete(boolean):void");
                    }
                }, null);
            }

            public native MobileConfigManagerHolderImpl updateConfigsWithParamsListAndMayCreateManager(int i);

            @Override // p000X.InterfaceC90144Im
            public native boolean updateEmergencyPushConfigs();

            @Override // p000X.InterfaceC90144Im
            public native boolean updateEmergencyPushConfigsSynchronously(int i);
        }
