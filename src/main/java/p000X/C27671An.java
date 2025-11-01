package p000X;

import com.facebook.analytics.mobileconfigreliability.MobileConfigSampledAccessListenerImpl;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.MobileConfigCxxChangeListener;
import com.facebook.mobileconfig.MobileConfigCxxPerfLogger;
import com.facebook.mobileconfig.MobileConfigDependenciesInFBApps;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.mobileconfig.MobileConfigManagerParamsHolder;
import com.facebook.mobileconfig.common.FBMobileConfigGlobalContextHolder;
import com.facebook.mobileconfig.common.MobileConfigContextTracker;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.1An */
/* loaded from: classes2.dex */
public final class C27671An {
    public final C0M4 A02;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final Set A07;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A01 = new C271818c(65728);
    public final C0M4 A00 = new C271918d(68925);
    public final C0M4 A08 = new C271818c(65933);
    public final C0M4 A09 = new C271818c(67270);
    public final C0M4 A0E = new C271918d(66224);
    public final C0M4 A03 = new C271818c(16469);

    public C27671An() {
        this.A05 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 114745);
        this.A06 = new C271918d(16949);
        this.A0C = new C271818c(66298);
        this.A07 = C272118f.A02(96);
        this.A0A = new C271818c(69093);
        this.A0B = new C271818c(49160);
        this.A0D = C273518x.A00(131090);
        this.A02 = new C271918d(68927);
        this.A04 = new C271818c(131128);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0011 A[PHI: r1
      0x0011: PHI (r1v1 int) = (r1v0 int), (r1v69 int), (r1v70 int) binds: [B:95:0x0007, B:97:0x000a, B:99:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0039 A[PHI: r2
      0x0039: PHI (r2v6 int) = (r2v5 int), (r2v8 int), (r2v9 int) binds: [B:102:0x002f, B:104:0x0032, B:106:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0082 A[Catch: all -> 0x023d, TryCatch #0 {all -> 0x023d, blocks: (B:101:0x0012, B:108:0x003a, B:120:0x006e, B:121:0x0074, B:123:0x0082, B:127:0x009f, B:129:0x00b5, B:130:0x00c7, B:132:0x00e2, B:133:0x00ea, B:135:0x0130, B:136:0x0138, B:142:0x0155, B:143:0x0168, B:150:0x0178, B:152:0x01a5, B:154:0x01b1, B:156:0x01b9, B:158:0x01c1, B:160:0x01d9, B:162:0x01e5, B:124:0x0088, B:118:0x005e, B:119:0x0068, B:117:0x0056), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0088 A[Catch: all -> 0x023d, TryCatch #0 {all -> 0x023d, blocks: (B:101:0x0012, B:108:0x003a, B:120:0x006e, B:121:0x0074, B:123:0x0082, B:127:0x009f, B:129:0x00b5, B:130:0x00c7, B:132:0x00e2, B:133:0x00ea, B:135:0x0130, B:136:0x0138, B:142:0x0155, B:143:0x0168, B:150:0x0178, B:152:0x01a5, B:154:0x01b1, B:156:0x01b9, B:158:0x01c1, B:160:0x01d9, B:162:0x01e5, B:124:0x0088, B:118:0x005e, B:119:0x0068, B:117:0x0056), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x009f A[Catch: all -> 0x023d, TryCatch #0 {all -> 0x023d, blocks: (B:101:0x0012, B:108:0x003a, B:120:0x006e, B:121:0x0074, B:123:0x0082, B:127:0x009f, B:129:0x00b5, B:130:0x00c7, B:132:0x00e2, B:133:0x00ea, B:135:0x0130, B:136:0x0138, B:142:0x0155, B:143:0x0168, B:150:0x0178, B:152:0x01a5, B:154:0x01b1, B:156:0x01b9, B:158:0x01c1, B:160:0x01d9, B:162:0x01e5, B:124:0x0088, B:118:0x005e, B:119:0x0068, B:117:0x0056), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00e2 A[Catch: all -> 0x023d, TryCatch #0 {all -> 0x023d, blocks: (B:101:0x0012, B:108:0x003a, B:120:0x006e, B:121:0x0074, B:123:0x0082, B:127:0x009f, B:129:0x00b5, B:130:0x00c7, B:132:0x00e2, B:133:0x00ea, B:135:0x0130, B:136:0x0138, B:142:0x0155, B:143:0x0168, B:150:0x0178, B:152:0x01a5, B:154:0x01b1, B:156:0x01b9, B:158:0x01c1, B:160:0x01d9, B:162:0x01e5, B:124:0x0088, B:118:0x005e, B:119:0x0068, B:117:0x0056), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0130 A[Catch: all -> 0x023d, TryCatch #0 {all -> 0x023d, blocks: (B:101:0x0012, B:108:0x003a, B:120:0x006e, B:121:0x0074, B:123:0x0082, B:127:0x009f, B:129:0x00b5, B:130:0x00c7, B:132:0x00e2, B:133:0x00ea, B:135:0x0130, B:136:0x0138, B:142:0x0155, B:143:0x0168, B:150:0x0178, B:152:0x01a5, B:154:0x01b1, B:156:0x01b9, B:158:0x01c1, B:160:0x01d9, B:162:0x01e5, B:124:0x0088, B:118:0x005e, B:119:0x0068, B:117:0x0056), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0177 A[PHI: r10
      0x0177: PHI (r10v2 int) = (r10v1 int), (r10v7 int), (r10v8 int) binds: [B:144:0x016d, B:146:0x0170, B:148:0x0175] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01a5 A[Catch: all -> 0x023d, TryCatch #0 {all -> 0x023d, blocks: (B:101:0x0012, B:108:0x003a, B:120:0x006e, B:121:0x0074, B:123:0x0082, B:127:0x009f, B:129:0x00b5, B:130:0x00c7, B:132:0x00e2, B:133:0x00ea, B:135:0x0130, B:136:0x0138, B:142:0x0155, B:143:0x0168, B:150:0x0178, B:152:0x01a5, B:154:0x01b1, B:156:0x01b9, B:158:0x01c1, B:160:0x01d9, B:162:0x01e5, B:124:0x0088, B:118:0x005e, B:119:0x0068, B:117:0x0056), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0238 A[PHI: r6
      0x0238: PHI (r6v4 int) = (r6v3 int), (r6v5 int), (r6v6 int) binds: [B:164:0x022e, B:166:0x0231, B:168:0x0236] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x024f A[PHI: r2
      0x024f: PHI (r2v1 int) = (r2v0 int), (r2v2 int), (r2v3 int) binds: [B:174:0x0245, B:176:0x0248, B:178:0x024d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MobileConfigManagerHolderImpl A00(final InterfaceC75873dm interfaceC75873dm, String str, final int i) {
        int i2;
        int i3;
        int i4;
        MobileConfigManagerParamsHolder mobileConfigManagerParamsHolder;
        int i5;
        EnumC27731Au enumC27731Au;
        boolean z;
        C0M4 c0m4;
        final MobileConfigManagerHolderImpl mobileConfigManagerHolderImplCreateManager;
        int i6;
        C0M4 c0m42;
        int i7;
        int i8 = 1;
        if (i != 1) {
            i8 = 2;
            if (i != 2) {
                i8 = 4;
                i2 = i == 3 ? i8 : 3;
            }
        }
        try {
            C0M4 c0m43 = this.A04;
            C18N.A0U(c0m43).markerStart(13631489, i2);
            C18N.A0U(c0m43).markerAnnotate(13631489, i2, "MODE", C1B9.A00(i));
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U = C18N.A0U(c0m43);
            int i9 = 1;
            if (i != 1) {
                i9 = 2;
                if (i != 2) {
                    i9 = 4;
                    i4 = i == 3 ? i9 : 3;
                }
            }
            lightweightQuickPerformanceLoggerA0U.markerPoint(13631489, i4, "copiedSpecToHash");
            this.A02.get();
            if (i == 4) {
                i5 = 131592;
            } else {
                if (i != 3) {
                    mobileConfigManagerParamsHolder = (MobileConfigManagerParamsHolder) (i != 1 ? C18N.A0n(C18P.A0H(), 16393) : AbstractC272018e.A05(131590));
                    C24750yX.A0C(mobileConfigManagerParamsHolder);
                    enumC27731Au = (EnumC27731Au) AbstractC272018e.A05(16394);
                    if (enumC27731Au == EnumC27731Au.NONE) {
                        mobileConfigManagerParamsHolder.setBufferPathPostfix(enumC27731Au.value);
                        z = false;
                    } else {
                        this.A0C.get();
                        C17890lF c17890lFA00 = C17890lF.A00();
                        C24750yX.A0C(c17890lFA00);
                        z = !c17890lFA00.A05();
                    }
                    if (i != 1) {
                        C0M4 c0m44 = this.A0D;
                        mobileConfigManagerParamsHolder.setShouldLogAccessWithoutExposures(((C1Ed) c0m44.get()).Ac4(18297342365405007L));
                        if (i == 2) {
                            mobileConfigManagerParamsHolder.setAvoidRenamingCachesOnStart(((C1Ed) c0m44.get()).Ac4(18297342365339470L));
                        }
                    }
                    final LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U2 = C18N.A0U(c0m43);
                    MobileConfigCxxPerfLogger mobileConfigCxxPerfLogger = new MobileConfigCxxPerfLogger(lightweightQuickPerformanceLoggerA0U2) { // from class: X.4gt
                        public Random A00 = new Random();
                        public final LightweightQuickPerformanceLogger A01;

                        {
                            this.A01 = lightweightQuickPerformanceLoggerA0U2;
                        }

                        @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                        public int generateInstanceKey() {
                            if (this.A01 == null) {
                                return 0;
                            }
                            return this.A00.nextInt(Integer.MAX_VALUE);
                        }

                        @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                        public void markEvent(int i10, String str2, int i11, Map map) {
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
                            if (lightweightQuickPerformanceLogger != null) {
                                EventBuilder eventBuilderMarkEventBuilder = lightweightQuickPerformanceLogger.markEventBuilder(i10, str2);
                                eventBuilderMarkEventBuilder.setLevel(i11);
                                Iterator itA12 = AnonymousClass001.A12(map);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    eventBuilderMarkEventBuilder.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                                }
                                eventBuilderMarkEventBuilder.report();
                            }
                        }

                        @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                        public void markerAnnotate(int i10, int i11, Map map) {
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
                            if (lightweightQuickPerformanceLogger != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    lightweightQuickPerformanceLogger.markerAnnotate(i10, i11, (String) entry.getKey(), (String) entry.getValue());
                                }
                            }
                        }

                        @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                        public void markerEnd(int i10, int i11, short s) {
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
                            if (lightweightQuickPerformanceLogger != null) {
                                lightweightQuickPerformanceLogger.markerEnd(i10, i11, s);
                            }
                        }

                        @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                        public void markerPoint(int i10, int i11, String str2, Map map) {
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
                            if (lightweightQuickPerformanceLogger != null) {
                                Iterator itA12 = AnonymousClass001.A12(map);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    lightweightQuickPerformanceLogger.markerPoint(i10, i11, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                                }
                            }
                        }

                        @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                        public void markerStart(int i10, int i11) {
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
                            if (lightweightQuickPerformanceLogger != null) {
                                lightweightQuickPerformanceLogger.markerStart(i10, i11);
                            }
                        }
                    };
                    FBMobileConfigGlobalContextHolder fBMobileConfigGlobalContextHolder = FBMobileConfigGlobalContextHolder.getInstance((MobileConfigContextTracker) C272118f.A01(65801));
                    MobileConfigDependenciesInFBApps mobileConfigDependenciesInFBApps = MobileConfigDependenciesInFBApps.$redex_init_class;
                    TigonServiceHolder tigonServiceHolder = i != 1 ? (TigonServiceHolder) this.A0B.get() : null;
                    c0m4 = this.A0E;
                    MobileConfigDependenciesInFBApps mobileConfigDependenciesInFBApps2 = new MobileConfigDependenciesInFBApps(null, tigonServiceHolder, false, ((InterfaceC873644t) c0m4.get()).BP9());
                    File filesDir = FbInjector.A00().getFilesDir();
                    this.A08.get();
                    mobileConfigManagerHolderImplCreateManager = mobileConfigDependenciesInFBApps2.createManager(filesDir, BuildConfig.VERSION_NAME, C30851Pw.A01(this.A09.get()), str, i, "", FbInjector.A00().getAssets(), z, mobileConfigManagerParamsHolder, AbstractC156267Um.A00((C1D3) this.A03.get(), i != 1 ? (C97344h5) this.A06.get() : null, (String) this.A05.get()), mobileConfigCxxPerfLogger, fBMobileConfigGlobalContextHolder);
                    if (mobileConfigManagerHolderImplCreateManager.isValid() && i == 1) {
                        C97394hA c97394hA = new C97394hA();
                        C97394hA.A00 = ((InterfaceC873644t) c0m4.get()).BP9();
                        AbstractC97404hB.A00 = c97394hA;
                    }
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U3 = C18N.A0U(c0m43);
                    int i10 = 1;
                    if (i == 1) {
                        i10 = 2;
                        if (i != 2) {
                            i10 = 4;
                            i6 = i == 3 ? i10 : 3;
                        }
                    }
                    lightweightQuickPerformanceLoggerA0U3.markerPoint(13631489, i6, "createdManager");
                    mobileConfigManagerHolderImplCreateManager.registerConfigChangeListener((MobileConfigCxxChangeListener) this.A0A.get());
                    c0m42 = this.A00;
                    c0m42.get();
                    mobileConfigManagerHolderImplCreateManager.registerConfigChangeListener(C1JJ.A00((ExecutorService) C272118f.A01(16414)));
                    C1B9.A00(i);
                    if (mobileConfigManagerHolderImplCreateManager.isFetchNeeded()) {
                        String strSyncFetchReason = mobileConfigManagerHolderImplCreateManager.syncFetchReason();
                        if (!strSyncFetchReason.equals("FreshInstall") && !strSyncFetchReason.equals("CrashRecovery") && !strSyncFetchReason.equals("UpdateFailed")) {
                            C18N.A14(this.A01).execute(C0w1.A01(new Runnable() { // from class: X.3Zj
                                public static final String __redex_internal_original_name = "MobileConfigInitUtils$$ExternalSyntheticLambda0";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C27671An c27671An = this;
                                    InterfaceC75873dm interfaceC75873dm2 = interfaceC75873dm;
                                    MobileConfigManagerHolderImpl mobileConfigManagerHolderImpl = mobileConfigManagerHolderImplCreateManager;
                                    int i11 = i;
                                    interfaceC75873dm2.BTj(mobileConfigManagerHolderImpl);
                                    boolean zUpdateConfigs = mobileConfigManagerHolderImpl.updateConfigs(new C94744c8());
                                    C1B9.A00(i11);
                                    mobileConfigManagerHolderImpl.syncFetchReason();
                                    Iterator it = c27671An.A07.iterator();
                                    while (it.hasNext()) {
                                        ((MobileConfigSampledAccessListenerImpl) it.next()).A01(zUpdateConfigs ? C0RG.A0N : C0RG.A0Y);
                                    }
                                }
                            }, "MobileConfigInitUtils", 0));
                        }
                    }
                    if (i == 1 && mobileConfigManagerParamsHolder.getFamilyDeviceId().equals("EMPTY_FAMILY_DEVICE_ID")) {
                        mobileConfigManagerHolderImplCreateManager.mFamilyDeviceIdProvider = new C5K6() { // from class: X.3SP
                        };
                        c0m42.get();
                        mobileConfigManagerHolderImplCreateManager.mScheduledExecutor = (ScheduledExecutorService) C272118f.A01(16429);
                        c0m42.get();
                        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16429);
                        c0m42.get();
                        ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) C272118f.A01(16429);
                        C5K6 c5k6 = new C5K6() { // from class: X.3SQ
                        };
                        C3W2 c3w2 = new C3W2();
                        c3w2.A00 = 30;
                        c3w2.A02 = mobileConfigManagerHolderImplCreateManager;
                        c3w2.A01 = c5k6;
                        c3w2.A03 = scheduledExecutorService2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        scheduledExecutorService.schedule(c3w2, 100L, TimeUnit.MILLISECONDS);
                    }
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U4 = C18N.A0U(c0m43);
                    int i11 = 1;
                    if (i == 1) {
                        i11 = 2;
                        if (i != 2) {
                            i11 = 4;
                            i7 = i == 3 ? i11 : 3;
                        }
                    }
                    lightweightQuickPerformanceLoggerA0U4.markerEnd(13631489, i7, (short) 2);
                    return mobileConfigManagerHolderImplCreateManager;
                }
                i5 = 131598;
            }
            mobileConfigManagerParamsHolder = (MobileConfigManagerParamsHolder) AbstractC272018e.A05(i5);
            enumC27731Au = (EnumC27731Au) AbstractC272018e.A05(16394);
            if (enumC27731Au == EnumC27731Au.NONE) {
            }
            if (i != 1) {
            }
            final LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U22 = C18N.A0U(c0m43);
            MobileConfigCxxPerfLogger mobileConfigCxxPerfLogger2 = new MobileConfigCxxPerfLogger(lightweightQuickPerformanceLoggerA0U22) { // from class: X.4gt
                public Random A00 = new Random();
                public final LightweightQuickPerformanceLogger A01;

                {
                    this.A01 = lightweightQuickPerformanceLoggerA0U22;
                }

                @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                public int generateInstanceKey() {
                    if (this.A01 == null) {
                        return 0;
                    }
                    return this.A00.nextInt(Integer.MAX_VALUE);
                }

                @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                public void markEvent(int i102, String str2, int i112, Map map) {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
                    if (lightweightQuickPerformanceLogger != null) {
                        EventBuilder eventBuilderMarkEventBuilder = lightweightQuickPerformanceLogger.markEventBuilder(i102, str2);
                        eventBuilderMarkEventBuilder.setLevel(i112);
                        Iterator itA12 = AnonymousClass001.A12(map);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            eventBuilderMarkEventBuilder.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                        }
                        eventBuilderMarkEventBuilder.report();
                    }
                }

                @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                public void markerAnnotate(int i102, int i112, Map map) {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
                    if (lightweightQuickPerformanceLogger != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            lightweightQuickPerformanceLogger.markerAnnotate(i102, i112, (String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                }

                @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                public void markerEnd(int i102, int i112, short s) {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
                    if (lightweightQuickPerformanceLogger != null) {
                        lightweightQuickPerformanceLogger.markerEnd(i102, i112, s);
                    }
                }

                @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                public void markerPoint(int i102, int i112, String str2, Map map) {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
                    if (lightweightQuickPerformanceLogger != null) {
                        Iterator itA12 = AnonymousClass001.A12(map);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            lightweightQuickPerformanceLogger.markerPoint(i102, i112, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                        }
                    }
                }

                @Override // com.facebook.mobileconfig.MobileConfigCxxPerfLogger
                public void markerStart(int i102, int i112) {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
                    if (lightweightQuickPerformanceLogger != null) {
                        lightweightQuickPerformanceLogger.markerStart(i102, i112);
                    }
                }
            };
            FBMobileConfigGlobalContextHolder fBMobileConfigGlobalContextHolder2 = FBMobileConfigGlobalContextHolder.getInstance((MobileConfigContextTracker) C272118f.A01(65801));
            MobileConfigDependenciesInFBApps mobileConfigDependenciesInFBApps3 = MobileConfigDependenciesInFBApps.$redex_init_class;
            if (i != 1) {
            }
            c0m4 = this.A0E;
            MobileConfigDependenciesInFBApps mobileConfigDependenciesInFBApps22 = new MobileConfigDependenciesInFBApps(null, tigonServiceHolder, false, ((InterfaceC873644t) c0m4.get()).BP9());
            File filesDir2 = FbInjector.A00().getFilesDir();
            this.A08.get();
            mobileConfigManagerHolderImplCreateManager = mobileConfigDependenciesInFBApps22.createManager(filesDir2, BuildConfig.VERSION_NAME, C30851Pw.A01(this.A09.get()), str, i, "", FbInjector.A00().getAssets(), z, mobileConfigManagerParamsHolder, AbstractC156267Um.A00((C1D3) this.A03.get(), i != 1 ? (C97344h5) this.A06.get() : null, (String) this.A05.get()), mobileConfigCxxPerfLogger2, fBMobileConfigGlobalContextHolder2);
            if (mobileConfigManagerHolderImplCreateManager.isValid()) {
                C97394hA c97394hA2 = new C97394hA();
                C97394hA.A00 = ((InterfaceC873644t) c0m4.get()).BP9();
                AbstractC97404hB.A00 = c97394hA2;
            }
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U32 = C18N.A0U(c0m43);
            int i102 = 1;
            if (i == 1) {
            }
            lightweightQuickPerformanceLoggerA0U32.markerPoint(13631489, i6, "createdManager");
            mobileConfigManagerHolderImplCreateManager.registerConfigChangeListener((MobileConfigCxxChangeListener) this.A0A.get());
            c0m42 = this.A00;
            c0m42.get();
            mobileConfigManagerHolderImplCreateManager.registerConfigChangeListener(C1JJ.A00((ExecutorService) C272118f.A01(16414)));
            C1B9.A00(i);
            if (mobileConfigManagerHolderImplCreateManager.isFetchNeeded()) {
            }
            if (i == 1) {
                mobileConfigManagerHolderImplCreateManager.mFamilyDeviceIdProvider = new C5K6() { // from class: X.3SP
                };
                c0m42.get();
                mobileConfigManagerHolderImplCreateManager.mScheduledExecutor = (ScheduledExecutorService) C272118f.A01(16429);
                c0m42.get();
                ScheduledExecutorService scheduledExecutorService3 = (ScheduledExecutorService) C272118f.A01(16429);
                c0m42.get();
                ScheduledExecutorService scheduledExecutorService22 = (ScheduledExecutorService) C272118f.A01(16429);
                C5K6 c5k62 = new C5K6() { // from class: X.3SQ
                };
                C3W2 c3w22 = new C3W2();
                c3w22.A00 = 30;
                c3w22.A02 = mobileConfigManagerHolderImplCreateManager;
                c3w22.A01 = c5k62;
                c3w22.A03 = scheduledExecutorService22;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                scheduledExecutorService3.schedule(c3w22, 100L, TimeUnit.MILLISECONDS);
            }
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U42 = C18N.A0U(c0m43);
            int i112 = 1;
            if (i == 1) {
            }
            lightweightQuickPerformanceLoggerA0U42.markerEnd(13631489, i7, (short) 2);
            return mobileConfigManagerHolderImplCreateManager;
        } catch (Throwable th) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U5 = C18N.A0U(this.A04);
            int i12 = 1;
            if (i != 1) {
                i12 = 2;
                if (i != 2) {
                    i12 = 4;
                    i3 = i == 3 ? i12 : 3;
                }
            }
            lightweightQuickPerformanceLoggerA0U5.markerEnd(13631489, i3, (short) 2);
            throw th;
        }
    }
}
