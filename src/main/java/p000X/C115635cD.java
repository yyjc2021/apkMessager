package p000X;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PerformanceHintManager;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Pair;
import android.view.Surface;
import com.facebook.fixie.fixes.MediaCodecFixes.hooks.MediaCodecHooks$NativeImpl;
import com.facebook.forker.Process;
import com.facebook.http.historical.NetworkInfoMap;
import com.facebook.tigon.video.MainTigonDataSourceFactory;
import com.facebook.video.exoserviceclient.serviceinjector.FbHeroServiceInjector;
import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;
import com.facebook.video.heroplayer.service.live.HeroDashLiveManagerImpl;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.5cD */
/* loaded from: classes4.dex */
public final class C115635cD implements C4EC {
    public static C115635cD A0i;
    public Handler A00;
    public HandlerThread A01;
    public HandlerThread A02;
    public HandlerThread A03;
    public C6MJ A04;
    public C115835cb A05;
    public C116265dO A06;
    public C116215dJ A07;
    public C157007Xl A08;
    public C115825ca A09;
    public C53571QOn A0A;
    public HeroDashLiveManagerImpl A0B;
    public C116475dj A0C;
    public AtomicReference A0D;
    public boolean A0E;
    public Handler A0F;
    public Handler A0G;
    public final Context A0H;
    public final InterfaceC119595kQ A0I;
    public final AbstractC51026Oik A0J;
    public final C115655cG A0K;
    public final ServiceEventCallbackImpl A0L;
    public final HeroPlayerSetting A0M;
    public final InterfaceC165427nw A0N;
    public final QXO A0O;
    public final C116605dw A0P;
    public final Object A0Q = new Object();
    public final Map A0R;
    public final Executor A0S;
    public final ScheduledExecutorService A0T;
    public final AtomicBoolean A0U;
    public final AtomicBoolean A0V;
    public final AtomicBoolean A0W;
    public final AtomicReference A0X;
    public final AtomicReference A0Y;
    public final AtomicReference A0Z;
    public final AtomicReference A0a;
    public final AtomicReference A0b;
    public final AtomicReference A0c;
    public final AtomicBoolean A0d;
    public final AtomicBoolean A0e;
    public volatile C115875cf A0f;
    public volatile C116395db A0g;
    public volatile InterfaceC51028Oim A0h;

    /* JADX WARN: Removed duplicated region for block: B:395:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x08cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C115635cD(Context context, C115605cA c115605cA, C115625cC c115625cC, AbstractC51026Oik abstractC51026Oik, HeroPlayerSetting heroPlayerSetting, InterfaceC51028Oim interfaceC51028Oim, Map map, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        boolean z;
        int i;
        Executor executor2;
        AbstractC51026Oik abstractC51026Oik2;
        C115805cY c115805cYA00;
        AtomicReference atomicReference = new AtomicReference(null);
        this.A0Y = atomicReference;
        this.A0X = new AtomicReference(new C115645cE());
        this.A0a = new AtomicReference(null);
        this.A0b = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        this.A0c = atomicReference2;
        ServiceEventCallbackImpl serviceEventCallbackImpl = new ServiceEventCallbackImpl(null, null, atomicReference);
        this.A0L = serviceEventCallbackImpl;
        this.A0K = new C115655cG(serviceEventCallbackImpl);
        this.A0I = new C115665cH();
        this.A0N = new C115675cI();
        this.A0V = new AtomicBoolean(false);
        this.A0U = new AtomicBoolean(false);
        this.A0d = new AtomicBoolean(false);
        this.A0W = new AtomicBoolean(true);
        this.A0e = new AtomicBoolean(false);
        this.A0Z = new AtomicReference(new C115685cJ());
        this.A0h = InterfaceC51028Oim.A01;
        this.A0D = new AtomicReference();
        C0T6.A01("HeroManager.constructor", -1807135515);
        try {
            if (abstractC51026Oik == null) {
                this.A0J = new C115715cM(null);
            } else {
                this.A0J = new C115715cM(abstractC51026Oik);
            }
            atomicReference2.set(c115605cA);
            A0C("video_hero_manager_init_start");
            this.A0R = map;
            this.A0M = heroPlayerSetting;
            this.A0H = context;
            this.A0T = scheduledExecutorService;
            this.A0S = executor;
            AbstractC51026Oik abstractC51026Oik3 = this.A0J;
            C0T6.A01("HeroManager.init", 1942238092);
            try {
                HeroPlayerSetting heroPlayerSetting2 = this.A0M;
                if (heroPlayerSetting2.enableCreateByteBufferFromABufferNullCheckHooks || heroPlayerSetting2.enableFillBufferHooks || heroPlayerSetting2.enableFreeNodeHooks || heroPlayerSetting2.enableOnMessageReceivedHooks || heroPlayerSetting2.enableSendCommandHooks || heroPlayerSetting2.enableOnOMXEmptyBufferDoneHooks || heroPlayerSetting2.enableFillFreeBufferCheckNodeHooks) {
                    if (heroPlayerSetting2.gen.should_install_media_codec_hooks_in_background) {
                        A01(this).post(new Runnable() { // from class: X.RNw
                            public static final String __redex_internal_original_name = "HeroManager$$ExternalSyntheticLambda13";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C115635cD.A08(this.A00);
                            }
                        });
                    } else {
                        A08(this);
                    }
                }
                if (heroPlayerSetting2.reportExceptionsAsSoftErrors && heroPlayerSetting2.serviceInjectorClassName != null) {
                    try {
                        try {
                            A0C("video_hero_manager_svc_inj_init_start");
                            ((FbHeroServiceInjector) Class.forName(heroPlayerSetting2.serviceInjectorClassName).newInstance()).init(heroPlayerSetting2.reportExceptionsAsSoftErrors);
                            A0C("video_hero_manager_svc_inj_init_end");
                        } catch (Throwable th) {
                            A0C("video_hero_manager_svc_inj_init_end");
                            throw th;
                        }
                    } catch (Exception e) {
                        throw AnonymousClass001.A0U(e);
                    }
                }
                AbstractC103564sq.A00 = heroPlayerSetting2.enableDebugLogs;
                AtomicReference atomicReference3 = this.A0a;
                InterfaceC165427nw interfaceC165427nw = this.A0N;
                atomicReference3.set(new C115755cT(heroPlayerSetting2, interfaceC165427nw));
                if (heroPlayerSetting2.enableGlobalStallMonitor) {
                    synchronized (C115785cW.A02) {
                        try {
                            C115785cW.A01 = true;
                        } finally {
                        }
                    }
                }
                if (heroPlayerSetting2.enableGlobalNetworkMonitor) {
                    boolean z2 = C115805cY.A01;
                    synchronized (C115805cY.class) {
                        try {
                            c115805cYA00 = C115805cY.A02.A00();
                        } finally {
                        }
                    }
                    synchronized (c115805cYA00) {
                        try {
                            C115805cY.A01 = true;
                        } finally {
                        }
                    }
                }
                Context context2 = this.A0H;
                this.A09 = new C115825ca(context2, heroPlayerSetting2.enableCacheNetworkTypeIfNotSet, heroPlayerSetting2.gen.include_ethernet_network_type);
                this.A05 = new C115835cb();
                A0C("video_hero_manager_tx_accumulator_init_start");
                synchronized (C115075bE.class) {
                    try {
                        synchronized (C115075bE.A04) {
                            C115075bE.A03 = new C115075bE(InterfaceC111315Jt.A00);
                        }
                    } finally {
                    }
                }
                A0C("video_hero_manager_tx_accumulator_init_end");
                A01(this).post(new Runnable() { // from class: X.5cc
                    public static final String __redex_internal_original_name = "HeroManager$$ExternalSyntheticLambda14";

                    /* JADX WARN: Removed duplicated region for block: B:16:0x0045 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:8:0x0024, B:10:0x0033, B:12:0x003b, B:13:0x003e, B:19:0x004d, B:21:0x0058, B:22:0x0060, B:23:0x0063, B:25:0x0072, B:27:0x0078, B:29:0x0080, B:30:0x0083, B:32:0x0089, B:34:0x0093, B:35:0x0096, B:36:0x009d, B:38:0x00a5, B:40:0x00ad, B:41:0x00b0, B:43:0x00c6, B:42:0x00bc, B:24:0x006a, B:16:0x0045, B:50:0x00e6), top: B:64:0x0024, outer: #0, inners: #2 }] */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x0058 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:8:0x0024, B:10:0x0033, B:12:0x003b, B:13:0x003e, B:19:0x004d, B:21:0x0058, B:22:0x0060, B:23:0x0063, B:25:0x0072, B:27:0x0078, B:29:0x0080, B:30:0x0083, B:32:0x0089, B:34:0x0093, B:35:0x0096, B:36:0x009d, B:38:0x00a5, B:40:0x00ad, B:41:0x00b0, B:43:0x00c6, B:42:0x00bc, B:24:0x006a, B:16:0x0045, B:50:0x00e6), top: B:64:0x0024, outer: #0, inners: #2 }] */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x00a5 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:8:0x0024, B:10:0x0033, B:12:0x003b, B:13:0x003e, B:19:0x004d, B:21:0x0058, B:22:0x0060, B:23:0x0063, B:25:0x0072, B:27:0x0078, B:29:0x0080, B:30:0x0083, B:32:0x0089, B:34:0x0093, B:35:0x0096, B:36:0x009d, B:38:0x00a5, B:40:0x00ad, B:41:0x00b0, B:43:0x00c6, B:42:0x00bc, B:24:0x006a, B:16:0x0045, B:50:0x00e6), top: B:64:0x0024, outer: #0, inners: #2 }] */
                    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:8:0x0024, B:10:0x0033, B:12:0x003b, B:13:0x003e, B:19:0x004d, B:21:0x0058, B:22:0x0060, B:23:0x0063, B:25:0x0072, B:27:0x0078, B:29:0x0080, B:30:0x0083, B:32:0x0089, B:34:0x0093, B:35:0x0096, B:36:0x009d, B:38:0x00a5, B:40:0x00ad, B:41:0x00b0, B:43:0x00c6, B:42:0x00bc, B:24:0x006a, B:16:0x0045, B:50:0x00e6), top: B:64:0x0024, outer: #0, inners: #2 }] */
                    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6 A[Catch: all -> 0x0115, TRY_LEAVE, TryCatch #1 {all -> 0x0115, blocks: (B:8:0x0024, B:10:0x0033, B:12:0x003b, B:13:0x003e, B:19:0x004d, B:21:0x0058, B:22:0x0060, B:23:0x0063, B:25:0x0072, B:27:0x0078, B:29:0x0080, B:30:0x0083, B:32:0x0089, B:34:0x0093, B:35:0x0096, B:36:0x009d, B:38:0x00a5, B:40:0x00ad, B:41:0x00b0, B:43:0x00c6, B:42:0x00bc, B:24:0x006a, B:16:0x0045, B:50:0x00e6), top: B:64:0x0024, outer: #0, inners: #2 }] */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        AtomicBoolean atomicBoolean;
                        String str;
                        AbstractC152207Ac abstractC152207AcA00;
                        final C115635cD c115635cD = this.A00;
                        C0T6.A01("HeroManager.init.runBg", 1741947531);
                        try {
                            HeroPlayerSetting heroPlayerSetting3 = c115635cD.A0M;
                            if (!heroPlayerSetting3.enableLocalSocketProxy && !heroPlayerSetting3.enableIgHttpDataSource) {
                                InterfaceC165427nw interfaceC165427nw2 = c115635cD.A0N;
                                Context context3 = c115635cD.A0H;
                                Map map2 = c115635cD.A0R;
                                C115675cI c115675cI = (C115675cI) interfaceC165427nw2;
                                C24750yX.A0G(context3, 0);
                                C24750yX.A0G(map2, 1);
                                try {
                                    AbstractC115865ce.A01("configureLigerInVPS");
                                    if (map2.containsKey("dash.use_liger_for_live")) {
                                        String str2 = (String) map2.get("dash.use_liger_for_live");
                                        if (str2 == null) {
                                            C24750yX.A0F(str2);
                                        }
                                        if (Integer.parseInt(str2) != 0) {
                                        }
                                        atomicBoolean = AbstractC115895ci.enabledTigonDataSource;
                                        atomicBoolean.set(z);
                                        if (atomicBoolean.get()) {
                                        }
                                        c115675cI.A00 = true;
                                        AbstractC115865ce.A00();
                                    } else {
                                        boolean z3 = AbstractC115965cq.A00(map2);
                                        atomicBoolean = AbstractC115895ci.enabledTigonDataSource;
                                        atomicBoolean.set(z3);
                                        if (atomicBoolean.get()) {
                                            AbstractC103564sq.A01(0, "TigonDataSourceFactoryProvider", "tigon data source not enabled");
                                        } else {
                                            try {
                                                Class.forName("com.facebook.tigon.video.MainTigonDataSourceFactory");
                                            } catch (ClassNotFoundException unused) {
                                                AbstractC103564sq.A01(0, "TigonDataSourceFactoryProvider", "Tigon class doesn't exist in class path");
                                            }
                                            if (map2.containsKey("dash.use_liger_for_live")) {
                                                String str3 = (String) map2.get("dash.use_liger_for_live");
                                                if (str3 == null) {
                                                    C24750yX.A0F(str3);
                                                }
                                                if (Integer.parseInt(str3) != 0) {
                                                    str = "TigonVideoServiceHelperImpl";
                                                    Object[] objArr = new Object[0];
                                                    if (AbstractC103564sq.A00) {
                                                        AbstractC103564sq.A02("TigonVideoServiceHelperImpl", "VideoProcessStack: Liger live", objArr);
                                                    }
                                                    abstractC152207AcA00 = MainTigonDataSourceFactory.A00(context3);
                                                    C24750yX.A0G(abstractC152207AcA00, 0);
                                                }
                                                AbstractC152207Ac.A00 = abstractC152207AcA00;
                                                if (AbstractC115965cq.A00(map2)) {
                                                }
                                                AbstractC115865ce.A00();
                                            } else {
                                                str = "TigonVideoServiceHelperImpl";
                                                AbstractC103564sq.A01(0, "TigonVideoServiceHelperImpl", "VideoProcessStack: native live");
                                                abstractC152207AcA00 = AbstractC152207Ac.A02;
                                                AbstractC152207Ac.A00 = abstractC152207AcA00;
                                                if (AbstractC115965cq.A00(map2)) {
                                                    AbstractC103564sq.A01(0, str, "VideoProcessStack: native Vod");
                                                    AbstractC152207Ac.A01 = AbstractC152207Ac.A02;
                                                } else {
                                                    Object[] objArr2 = new Object[0];
                                                    if (AbstractC103564sq.A00) {
                                                        AbstractC103564sq.A02(str, "VideoProcessStack: Liger Vod", objArr2);
                                                    }
                                                    MainTigonDataSourceFactory mainTigonDataSourceFactoryA00 = MainTigonDataSourceFactory.A00(context3);
                                                    C24750yX.A0G(mainTigonDataSourceFactoryA00, 0);
                                                    AbstractC152207Ac.A01 = mainTigonDataSourceFactoryA00;
                                                    c115675cI.A01 = true;
                                                }
                                                AbstractC115865ce.A00();
                                            }
                                        }
                                        c115675cI.A00 = true;
                                        AbstractC115865ce.A00();
                                    }
                                } finally {
                                    AbstractC115865ce.A00();
                                }
                            }
                            if (heroPlayerSetting3.enableCachedBandwidthEstimate) {
                                String string = heroPlayerSetting3.cache.cacheDirectory;
                                if (string == null) {
                                    string = c115635cD.A0H.getFilesDir().toString();
                                }
                                AbstractC115865ce.A01("initNetworkInfoMap");
                                NetworkInfoMap networkInfoMap = NetworkInfoMap.A08;
                                boolean z4 = heroPlayerSetting3.useSingleCachedBandwidthEstimate;
                                boolean z5 = heroPlayerSetting3.enableDebugLogs;
                                networkInfoMap.A05 = z4;
                                networkInfoMap.A03 = z5;
                                networkInfoMap.A04(string, "vps_network_info_store");
                                C115825ca c115825ca = c115635cD.A09;
                                networkInfoMap.A03(c115825ca.A01());
                                C115075bE.A00().A00 = c115825ca;
                                C115075bE.A00().A05(heroPlayerSetting3.abrSetting);
                            }
                            if (heroPlayerSetting3.gen.handle_audio_becoming_noisy_by_hero) {
                                C6MJ c6mj = new C6MJ(c115635cD.A0H, C115635cD.A01(c115635cD), new InterfaceC161727ha() { // from class: X.Qz1
                                    @Override // p000X.InterfaceC161727ha
                                    public final void Bpy() {
                                        C116395db c116395db = c115635cD.A0g;
                                        C0T6.A01("HeroServicePlayerPool.pauseAllPlayers", 976252583);
                                        try {
                                            Iterator itA0u = C18O.A0u(c116395db.A03.A06());
                                            while (itA0u.hasNext()) {
                                                ((C118845ii) itA0u.next()).A0j(false);
                                            }
                                            C0T6.A00(1349690933);
                                        } catch (Throwable th2) {
                                            C0T6.A00(1985011205);
                                            throw th2;
                                        }
                                    }
                                });
                                c115635cD.A04 = c6mj;
                                c6mj.A00(true);
                            }
                            C0T6.A00(-1675285238);
                        } catch (Throwable th2) {
                            C0T6.A00(-1611396873);
                            throw th2;
                        }
                    }
                });
                A0C("video_hero_manager_ds_init_start");
                if (heroPlayerSetting2.enableLocalSocketProxy) {
                    AbstractC116665e2.A02("LocalSocketProxy is enabled, address: %s", heroPlayerSetting2.localSocketProxyAddress);
                    C51728OzQ c51728OzQ = new C51728OzQ(heroPlayerSetting2, heroPlayerSetting2.localSocketProxyAddress, this.A0X);
                    synchronized (AbstractC152207Ac.class) {
                        try {
                            AbstractC152207Ac.A00 = c51728OzQ;
                            AbstractC152207Ac.A01 = c51728OzQ;
                        } finally {
                        }
                    }
                }
                A0C("video_hero_manager_ds_init_end");
                AtomicReference atomicReference4 = this.A0b;
                C115855cd c115855cd = new C115855cd(atomicReference4);
                C115825ca c115825ca = this.A09;
                C115835cb c115835cb = this.A05;
                InterfaceC119595kQ interfaceC119595kQ = this.A0I;
                AtomicReference atomicReference5 = this.A0Z;
                this.A0f = new C115875cf(c115835cb, interfaceC119595kQ, c115825ca, abstractC51026Oik3, c115855cd, heroPlayerSetting2, interfaceC165427nw, atomicReference3, atomicReference5, new AtomicReference(c115625cC));
                A0C("video_hero_manager_live_mgr_init_start");
                AtomicReference atomicReference6 = this.A0Y;
                this.A0B = new HeroDashLiveManagerImpl(context2, heroPlayerSetting2, interfaceC119595kQ, atomicReference6, this.A09, interfaceC165427nw);
                C115875cf c115875cf = this.A0f;
                AbstractC116205dI.A01(c115875cf);
                c115875cf.A00 = this.A0B.A00;
                A0C("video_hero_manager_live_mgr_init_end");
                A0C("video_hero_manager_pool_init_start");
                A0C("video_hero_manager_pool_init_end");
                if (this.A06 == null) {
                    A0C("video_cache_manager_init_start");
                    C115245bV c115245bV = heroPlayerSetting2.cache;
                    String str = c115245bV.cacheDirectory;
                    C116215dJ c116215dJ = new C116215dJ(str == null ? context2.getFilesDir().toString() : str, c115245bV.cacheSizeInBytes, c115245bV.useFbLruCacheEvictor, c115245bV.usePerVideoLruProtectPrefetchCacheEvictor, c115245bV.usePerVideoLruCache, c115245bV.delayInitCache);
                    this.A07 = c116215dJ;
                    Map map2 = this.A0R;
                    this.A06 = new C116265dO(context2, A01(this), c116215dJ, abstractC51026Oik3.A02(), (C115605cA) this.A0c.get(), new C116225dK(this), (C115755cT) atomicReference3.get(), abstractC51026Oik3.A07(), heroPlayerSetting2, map2);
                    A0C("video_cache_manager_init_end");
                    A0C("video_prefetch_manager_init_start");
                    if (!heroPlayerSetting2.gen.enable_preload_in_hero_manager || this.A0f == null) {
                        this.A0A = null;
                    } else {
                        this.A0A = new C53571QOn(context2, A01(this), this.A06, this, this.A0f, heroPlayerSetting2, map2, this.A0W, atomicReference6);
                    }
                    AbstractC116205dI.A01(this.A0f);
                    this.A0g = new C116395db(this.A0f, this.A0A, heroPlayerSetting2);
                    C116425de c116425deA09 = abstractC51026Oik3.A09();
                    C116265dO c116265dO = this.A06;
                    C115825ca c115825ca2 = this.A09;
                    C115855cd c115855cd2 = new C115855cd(atomicReference4);
                    C115755cT c115755cT = (C115755cT) atomicReference3.get();
                    C157017Xm c157017Xm = (heroPlayerSetting2.enablePrefetchCancelCallback || heroPlayerSetting2.isIgVideoQplPipelineEnabled || heroPlayerSetting2.isVideoPrefetchQplPipelineEnabled) ? new C157017Xm(this) : null;
                    InterfaceC162127iE interfaceC162127iEA00 = (!heroPlayerSetting2.bandwidthEstimationSetting.enableBandwidthMeterDynamicInjection || this.A0f == null || this.A0f.A04 == null) ? null : this.A0f.A04.A00();
                    InterfaceC162137iF c115935cn = (!heroPlayerSetting2.enableTasosSignalsInterfaceDynamicInjection || (abstractC51026Oik2 = this.A0J) == null) ? new C115935cn() : abstractC51026Oik2.A01().create(heroPlayerSetting2);
                    ScheduledExecutorService scheduledExecutorService2 = this.A0T;
                    C24750yX.A0G(c116265dO, 0);
                    C24750yX.A0G(map2, 2);
                    C24750yX.A0G(interfaceC119595kQ, 4);
                    C24750yX.A0G(interfaceC165427nw, 5);
                    C24750yX.A0G(atomicReference5, 8);
                    this.A0C = new C116475dj(context2, interfaceC162127iEA00, interfaceC119595kQ, c115935cn, c116265dO, c115825ca2, c157017Xm, c116425deA09.A00, c116425deA09.A01, c116425deA09.A02, c115855cd2, c115755cT, heroPlayerSetting2, interfaceC165427nw, map2, scheduledExecutorService2, atomicReference5);
                    A0C("video_prefetch_manager_init_end");
                    String str2 = heroPlayerSetting2.userId;
                    C116535dp c116535dp = C116525do.A08;
                    if (c116535dp.A01 == null) {
                        if (str2 != null) {
                            c116535dp.A04 = str2;
                        }
                        String strA00 = C116535dp.A00(c116535dp.A04);
                        c116535dp.A01 = strA00;
                        if (strA00 == null) {
                            strA00 = C116535dp.A00(c116535dp.A04);
                            c116535dp.A01 = strA00;
                        }
                        AbstractC116545dq.A01(String.format("Initializing Live Trace with Player Id: %s", strA00));
                        String str3 = c116535dp.A01;
                        c116535dp.A03 = AbstractC10760Rg.A0Z("PLY:AND:DL:", str3);
                        c116535dp.A00 = AbstractC10760Rg.A0Z("PLY:AND:DIS:", str3);
                        c116535dp.A02 = AbstractC10760Rg.A0Z("PLY:AND:", str3);
                    }
                    C0T6.A01("HeroManager.warmupCodec", 1030180395);
                    try {
                        if (heroPlayerSetting2.enableWarmCodec || heroPlayerSetting2.gen.enable_warmup_codec_msgr) {
                            HandlerThread handlerThread = new HandlerThread("HeroWarmupThread");
                            AbstractC11190Tg.A00(handlerThread);
                            handlerThread.start();
                            final Looper looper = handlerThread.getLooper();
                            new Handler(looper).post(new Runnable() { // from class: X.5du
                                public static final String __redex_internal_original_name = "HeroManager$8";

                                @Override // java.lang.Runnable
                                public void run() {
                                    C0T6.A01("HeroManager.warmupCodec.run", -11070161);
                                    try {
                                        Object[] objArr = new Object[0];
                                        if (AbstractC103564sq.A00) {
                                            AbstractC103564sq.A02("HeroManager", "media codec warmup", objArr);
                                        }
                                        HeroPlayerSetting heroPlayerSetting3 = this.A0M;
                                        if (heroPlayerSetting3.enableWarmCodec || heroPlayerSetting3.gen.enable_warmup_codec_msgr) {
                                            boolean z3 = heroPlayerSetting3.warmupVp9Codec;
                                            boolean z4 = heroPlayerSetting3.warmupAv1Codec;
                                            C116755eB.A09("video/avc");
                                            C116755eB.A09("audio/mp4a-latm");
                                            if (z3) {
                                                C116755eB.A09("video/x-vnd.on2.vp9");
                                            }
                                            if (z4) {
                                                C116755eB.A09("video/av01");
                                            }
                                        }
                                        looper.quit();
                                        C0T6.A00(1750822703);
                                    } catch (Throwable th2) {
                                        C0T6.A00(1309822399);
                                        throw th2;
                                    }
                                }
                            });
                        }
                        C0T6.A00(829414068);
                        if (heroPlayerSetting2.isEarlyPreallocateCodec) {
                            C0T6.A01("HeroManager.preallocateCodecsIfNotYet", 936867474);
                            try {
                                if (heroPlayerSetting2.enableAlwaysCallPreallocateCodec || (!this.A0V.get() && !this.A0U.get())) {
                                    RunnableC54805RNx runnableC54805RNx = new RunnableC54805RNx(this);
                                    if (!heroPlayerSetting2.earlyPreallocateCodecOnIdle || (executor2 = this.A0S) == null) {
                                        executor2 = scheduledExecutorService2;
                                        if (scheduledExecutorService2 != null) {
                                            executor2.execute(runnableC54805RNx);
                                        }
                                    } else {
                                        executor2.execute(runnableC54805RNx);
                                    }
                                }
                                C0T6.A00(875145174);
                            } catch (Throwable th2) {
                                th = th2;
                                i = -45003197;
                                C0T6.A00(i);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = 1865729680;
                    }
                }
                C0T6.A00(470581741);
                this.A0h = interfaceC51028Oim;
                A0C("video_hero_manager_warmup_pool_init_start");
                C116605dw c116605dw = new C116605dw(new C116595dv(this), heroPlayerSetting, this.A0h);
                this.A0P = c116605dw;
                A0C("video_hero_manager_warmup_pool_init_end");
                C115275bZ c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
                if (c115275bZ != null) {
                    AbstractC116625dy.A01(EnumC116615dx.A1K, heroPlayerSetting.gen.enable_extractor_vp9_init_data_parsing);
                    AbstractC116625dy.A01(EnumC116615dx.A0Q, heroPlayerSetting.gen.enable_buffer_decode_only_flag_deprecation);
                    AbstractC116625dy.A01(EnumC116615dx.A0k, heroPlayerSetting.gen.enable_m3m_format_upgrade);
                    AbstractC116625dy.A01(EnumC116615dx.A1i, c115275bZ.enablePlaybackSpeedLoggingFix);
                    AbstractC116625dy.A01(EnumC116615dx.A1w, c115275bZ.enableVideoProcessorManager);
                    AbstractC116625dy.A01(EnumC116615dx.A0K, heroPlayerSetting.gen.disable_codec_init_data_for_vp9);
                    AbstractC116625dy.A01(EnumC116615dx.A1v, c115275bZ.enableFrameManagerReleaseOnSurfaceDestroy);
                    AbstractC116625dy.A01(EnumC116615dx.A1u, c115275bZ.enableFrameManagerReleaseOnRendererDisable);
                    EnumC116635dz enumC116635dz = EnumC116635dz.A06;
                    Integer numValueOf = Integer.valueOf(c115275bZ.frameManagerFrameReleaseUpperThreshold);
                    Map map3 = AbstractC116625dy.A00;
                    map3.put(enumC116635dz, numValueOf);
                    map3.put(EnumC116635dz.A05, Integer.valueOf(c115275bZ.frameManagerFrameReleaseLowerThreshold));
                    AbstractC116625dy.A01(EnumC116615dx.A05, c115275bZ.enableAvoidNullDrmInitData);
                    AbstractC116625dy.A01(EnumC116615dx.A0h, c115275bZ.enableDrmSessionStore);
                    map3.put(EnumC116635dz.A02, Integer.valueOf(c115275bZ.exoplayerPollingIntervalMs));
                    AbstractC116625dy.A01(EnumC116615dx.A1b, c115275bZ.enableMediaCodecRendererUpgrade);
                    EnumC116615dx enumC116615dx = EnumC116615dx.A1f;
                    HeroPlayerSetting heroPlayerSetting3 = this.A0M;
                    AbstractC116625dy.A01(enumC116615dx, heroPlayerSetting3.gen.upgrade_media_codec_video_renderer);
                    AbstractC116625dy.A01(EnumC116615dx.A1c, heroPlayerSetting3.gen.upgrade_media_codec_for_messenger);
                    AbstractC116625dy.A01(EnumC116615dx.A1g, heroPlayerSetting3.gen.upgrade_media_codec_video_for_ig);
                    AbstractC116625dy.A01(EnumC116615dx.A1s, c115275bZ.skipChangeFrameRateStrategy);
                    AbstractC116625dy.A01(EnumC116615dx.A0i, c115275bZ.enableFastVideoEffectsEnabling);
                    AbstractC116625dy.A01(EnumC116615dx.A0s, heroPlayerSetting.gen.enable_mediasource_factory);
                    AbstractC116625dy.A01(EnumC116615dx.A15, heroPlayerSetting.gen.enable_playback_looper_provider);
                    map3.put(EnumC116635dz.A07, Integer.valueOf(c115275bZ.videoWidthToEnableSREffects));
                    AbstractC116625dy.A01(EnumC116615dx.A0D, c115275bZ.disableExoImplBufferingCheck);
                    AbstractC116625dy.A01(EnumC116615dx.A1O, c115275bZ.enableExoCustomErrorHandling);
                    AbstractC116625dy.A01.put(EnumC116645e0.A02, Long.valueOf(c115275bZ.initialRendererOffsetPositionUs));
                    AbstractC116625dy.A01(EnumC116615dx.A0d, c115275bZ.enableCustomBufferDurationUs);
                    AbstractC116625dy.A01(EnumC116615dx.A0V, c115275bZ.enableChunkSourceExceptionLogging);
                    AbstractC116625dy.A01(EnumC116615dx.A1J, c115275bZ.enableVerifyApplicationThreadStackTraceLogging);
                    AbstractC116625dy.A01(EnumC116615dx.A1B, c115275bZ.enableSeekTimelineResync);
                    AbstractC116625dy.A01(EnumC116615dx.A1A, c115275bZ.enableSeekFailSafeCurrentPositionUs);
                    map3.put(EnumC116635dz.A04, Integer.valueOf(c115275bZ.threadSleepTimeMsForDecoderInitFailure));
                    AbstractC116625dy.A01(EnumC116615dx.A0C, c115275bZ.disableEventQueueing);
                    AbstractC116625dy.A01(EnumC116615dx.A0W, c115275bZ.enableCodecReInitUponSetSurfaceFailure);
                    AbstractC116625dy.A01(EnumC116615dx.A0N, c115275bZ.enableAudioFocusManagerModularization);
                    AbstractC116625dy.A01(EnumC116615dx.A1G, c115275bZ.enableStreamVolumeManagerNoopModularization);
                    EnumC116615dx enumC116615dx2 = EnumC116615dx.A1L;
                    if (!c115275bZ.enableWakeLockManagerNoopModularization) {
                        boolean z3 = heroPlayerSetting.gen.enable_wake_lock_manager_noop_modularization;
                        AbstractC116625dy.A01(enumC116615dx2, z3);
                        AbstractC116625dy.A01(EnumC116615dx.A1N, c115275bZ.enableWifiLockManagerNoopModularization);
                        AbstractC116625dy.A01(EnumC116615dx.A0I, c115275bZ.disablePlayerId);
                        EnumC116615dx enumC116615dx3 = EnumC116615dx.A0A;
                        if (!c115275bZ.disableAudioSessionId) {
                            boolean z4 = heroPlayerSetting.gen.disable_audio_session_id;
                            AbstractC116625dy.A01(enumC116615dx3, z4);
                            AbstractC116625dy.A01(EnumC116615dx.A0P, c115275bZ.enableSetAv1InputMaxSize);
                            AbstractC116625dy.A01(EnumC116615dx.A08, c115275bZ.ignoreAudioDecoderMaxInputSize);
                            AbstractC116625dy.A01(EnumC116615dx.A0M, c115275bZ.enableAudioEncoderPaddingCheck);
                            AbstractC116625dy.A01(EnumC116615dx.A09, c115275bZ.disableAudioEncoderOutputDelayPadding);
                            AbstractC116625dy.A01(EnumC116615dx.A0r, c115275bZ.enableMediaCodecSupportVerifyFormats);
                            AbstractC116625dy.A01(EnumC116615dx.A06, heroPlayerSetting.gen.calculate_input_pts_from_stream_offset);
                            AbstractC116625dy.A01(EnumC116615dx.A1m, c115275bZ.reduceRetryBeforePlay);
                            AbstractC116625dy.A01(EnumC116615dx.A04, c115275bZ.allowKeepLoadingOnSeek);
                            AbstractC116625dy.A01(EnumC116615dx.A1V, c115275bZ.mediaCodecAlwaysReleaseOnDisable);
                            AbstractC116625dy.A01(EnumC116615dx.A1l, c115275bZ.quickPlayerPrepare);
                            AbstractC116625dy.A01(EnumC116615dx.A1S, c115275bZ.maskTimelineOldContentPositionFix);
                            AbstractC116625dy.A01(EnumC116615dx.A1r, c115275bZ.skipBufferDurationMasking);
                            AbstractC116625dy.A01(EnumC116615dx.A03, c115275bZ.alignTrackSelectionPlaybackSpeedUpdate);
                            map3.put(EnumC116635dz.A03, Integer.valueOf(c115275bZ.maximumBufferAheadPeriods));
                            EnumC116615dx enumC116615dx4 = EnumC116615dx.A1k;
                            if (!c115275bZ.progressiveBufferDurationPrepareFix) {
                                boolean z5 = heroPlayerSetting.gen.progressive_buffer_duration_prepare_fix;
                                AbstractC116625dy.A01(enumC116615dx4, z5);
                                AbstractC116625dy.A01(EnumC116615dx.A07, c115275bZ.delayStartedPlayingCallback);
                                AbstractC116625dy.A01(EnumC116615dx.A0H, c115275bZ.disableNonMediaClockPlaybackSpeedUpdates);
                                AbstractC116625dy.A01(EnumC116615dx.A1Q, c115275bZ.handleMinLoadPositionEmptyMediaChunk);
                                AbstractC116625dy.A01(EnumC116615dx.A02, c115275bZ.handleOutdatedMediaPeriodIdFix);
                                EnumC116615dx enumC116615dx5 = EnumC116615dx.A1n;
                                if (!c115275bZ.retryAudioTrackWithMinBufferRequired) {
                                    boolean z6 = heroPlayerSetting.gen.retry_audio_track_with_min_buffer_required;
                                    AbstractC116625dy.A01(enumC116615dx5, z6);
                                    AbstractC116625dy.A01(EnumC116615dx.A0B, heroPlayerSetting.gen.disable_buffering_masking_on_seek);
                                    AbstractC116625dy.A01(EnumC116615dx.A1j, heroPlayerSetting.gen.prevent_internal_pause_callback);
                                    AbstractC116625dy.A01(EnumC116615dx.A1o, heroPlayerSetting.gen.set_current_stream_final_after_render);
                                    AbstractC116625dy.A01(EnumC116615dx.A0G, heroPlayerSetting.gen.disable_media_period_is_loading_check);
                                    AbstractC116625dy.A01(EnumC116615dx.A1h, heroPlayerSetting.gen.merge_codec_init_logging);
                                    AbstractC116625dy.A01(EnumC116615dx.A0O, heroPlayerSetting.gen.enable_audio_renderer_seamless_override);
                                    AbstractC116625dy.A01(EnumC116615dx.A1t, heroPlayerSetting.gen.use_hero_drm_provider);
                                    AbstractC116625dy.A01(EnumC116615dx.A0c, heroPlayerSetting.gen.enable_custom_buffer_duration_for_start);
                                    AbstractC116625dy.A01(EnumC116615dx.A0b, heroPlayerSetting.gen.enable_custom_buffer_duration_on_loading);
                                    AbstractC116625dy.A01(EnumC116615dx.A1I, heroPlayerSetting.gen.enable_vanilla_buffer_duration_for_looping);
                                    AbstractC116625dy.A01(EnumC116615dx.A0S, heroPlayerSetting.gen.enable_chunk_native_get_buffered_duration);
                                    AbstractC116625dy.A01(EnumC116615dx.A0q, heroPlayerSetting.gen.enable_m3m_extractors_180_upgrade);
                                    AbstractC116625dy.A01(EnumC116615dx.A0p, heroPlayerSetting.gen.enable_media3_extractors_180_fmp4_upgrade);
                                    AbstractC116625dy.A01(EnumC116615dx.A1e, heroPlayerSetting.gen.media_codec_video_renderer_skip_notify_on_unknown_size);
                                    AbstractC116625dy.A01(EnumC116615dx.A0E, heroPlayerSetting.gen.disable_media_codec_clear_rendered_frame_on_stream_change);
                                    AbstractC116625dy.A01(EnumC116615dx.A1q, heroPlayerSetting.gen.set_joining_deadline_ms_on_stream_change);
                                    AbstractC116625dy.A01(EnumC116615dx.A1Y, heroPlayerSetting.gen.media_codec_mask_hardware_accelerated_decoder);
                                    AbstractC116625dy.A01(EnumC116615dx.A1X, heroPlayerSetting.gen.media_codec_mask_hardware_accelerated_audio_decoder);
                                    AbstractC116625dy.A01(EnumC116615dx.A1d, heroPlayerSetting.gen.media_codec_video_renderer_disable_operating_rate);
                                    AbstractC116625dy.A01(EnumC116615dx.A1W, heroPlayerSetting.gen.media_codec_audio_renderer_disable_operating_rate);
                                    AbstractC116625dy.A01(EnumC116615dx.A1z, heroPlayerSetting.gen.video_start_frame_release_helper);
                                    AbstractC116625dy.A01(EnumC116615dx.A12, heroPlayerSetting.gen.enable_microstall_fix_for_null_surface);
                                    AbstractC116625dy.A01(EnumC116615dx.A11, heroPlayerSetting.gen.enable_microstall_fix_for_codec_initialization);
                                    AbstractC116625dy.A01(EnumC116615dx.A16, heroPlayerSetting.gen.enable_playback_stuck_play_when_ready_check);
                                    AbstractC116625dy.A01(EnumC116615dx.A1a, heroPlayerSetting.gen.media_codec_mask_primary_decoder);
                                    AbstractC116625dy.A01(EnumC116615dx.A1Z, heroPlayerSetting.gen.media_codec_mask_primary_audio_decoder);
                                    AbstractC116625dy.A01(EnumC116615dx.A14, heroPlayerSetting.gen.enable_most_recent_buffer_position_for_start);
                                    AbstractC116625dy.A01(EnumC116615dx.A0g, heroPlayerSetting.gen.enable_deferred_continue_loading);
                                    AbstractC116625dy.A01(EnumC116615dx.A0l, heroPlayerSetting.gen.enable_get_buffer_position_for_loading);
                                    AbstractC116625dy.A01(EnumC116615dx.A1M, heroPlayerSetting.gen.enable_m3m_webvtt_keyframe_migration);
                                    AbstractC116625dy.A01(EnumC116615dx.A1H, heroPlayerSetting.gen.enable_m3m_use_hero_wrapping_extractor);
                                    AbstractC116625dy.A01(EnumC116615dx.A10, heroPlayerSetting.gen.enable_m3m_sync_metadata_time_with_audio);
                                    EnumC116615dx enumC116615dx6 = EnumC116615dx.A0m;
                                    C115445br c115445br = heroPlayerSetting.gen;
                                    AbstractC116625dy.A01(enumC116615dx6, c115445br.ignore_single_text_loader_for_buffered_duration || c115445br.ignore_single_text_loader_for_buffered_duration_2);
                                    AbstractC116625dy.A01(EnumC116615dx.A1C, heroPlayerSetting.gen.enable_should_continue_loading_migration);
                                    AbstractC116625dy.A01(EnumC116615dx.A0R, heroPlayerSetting.gen.enable_m3m_backtest_buffer_duration);
                                    AbstractC116625dy.A01(EnumC116615dx.A1P, heroPlayerSetting.gen.force_initialize_video_codec_on_set_surface);
                                    AbstractC116625dy.A01(EnumC116615dx.A1R, heroPlayerSetting.gen.initialize_video_codec_on_exo_aggressive_fix_enabled);
                                    AbstractC116625dy.A01(EnumC116615dx.A0J, heroPlayerSetting.gen.disable_reset_joining_deadline_on_ready);
                                    AbstractC116625dy.A01(EnumC116615dx.A1F, heroPlayerSetting.gen.enable_m3m_sliding_percentile_backtest);
                                    AbstractC116625dy.A01(EnumC116615dx.A0Y, heroPlayerSetting.gen.enable_m3m_container_media_chunk_migration);
                                    AbstractC116625dy.A01(EnumC116615dx.A1T, heroPlayerSetting.gen.enable_media3_media_codec_audio_renderer_upgrade);
                                    AbstractC116625dy.A01(EnumC116615dx.A1U, heroPlayerSetting.gen.enable_media3_media_codec_video_renderer_upgrade);
                                    AbstractC116625dy.A01(EnumC116615dx.A0F, heroPlayerSetting.gen.disable_media_codec_reset_joining_deadline_on_microstall_fix);
                                    AbstractC116625dy.A01(EnumC116615dx.A0T, heroPlayerSetting.gen.enable_m3m_ccs_network_error_backtest);
                                    AbstractC116625dy.A01(EnumC116615dx.A0z, heroPlayerSetting.gen.enable_media_codec_video_configuration_customization_in_hero);
                                    AbstractC116625dy.A01(EnumC116615dx.A0t, heroPlayerSetting.gen.enable_media_codec_audio_codec_settings_in_hero);
                                    AbstractC116625dy.A01(EnumC116615dx.A0w, heroPlayerSetting.gen.enable_media_codec_placeholder_surface_in_hero);
                                    AbstractC116625dy.A01(EnumC116615dx.A0u, heroPlayerSetting.gen.enable_media_codec_audio_silence_detection_in_hero);
                                    AbstractC116625dy.A01(EnumC116615dx.A1p, heroPlayerSetting.gen.set_joining_deadline_in_should_init_codec);
                                    AbstractC116625dy.A01(EnumC116615dx.A0f, heroPlayerSetting.gen.enable_debugging_info_in_prepare_error);
                                    AbstractC116625dy.A01(EnumC116615dx.A0X, heroPlayerSetting.gen.enable_m3m_composite_loader_upgrade);
                                    AbstractC116625dy.A01(EnumC116615dx.A0x, heroPlayerSetting.gen.enable_media_codec_prevent_init_before_set_surface);
                                    AbstractC116625dy.A01(EnumC116615dx.A0y, heroPlayerSetting.gen.enable_media_codec_skip_if_sample_too_large);
                                    AbstractC116625dy.A01(EnumC116615dx.A0v, heroPlayerSetting.gen.enable_media_codec_only_set_ready_with_surface);
                                    AbstractC116625dy.A01(EnumC116615dx.A19, heroPlayerSetting.gen.enable_representation_id_check);
                                    AbstractC116625dy.A01(EnumC116615dx.A1E, heroPlayerSetting.gen.enable_skip_primary_track_notification_on_empty);
                                    AbstractC116625dy.A01(EnumC116615dx.A0o, heroPlayerSetting.gen.enable_log_last_blocked_track_npe_fix);
                                    AbstractC116625dy.A01(EnumC116615dx.A18, heroPlayerSetting.gen.enable_renderer_retries_for_codecs);
                                }
                            }
                        }
                    }
                }
                C116655e1 c116655e1 = C116655e1.A04;
                C115445br c115445br2 = heroPlayerSetting.gen;
                long j = c115445br2.video_decoder_error_count_threshold;
                c116655e1.A00 = j;
                long j2 = c115445br2.video_decoder_err_count_prog_fallback_threshold;
                c116655e1.A01 = j2;
                if (j <= 0) {
                    z = j2 > 0;
                }
                c116655e1.A02 = z;
                if (c115445br2.disable_hero_exo_verbose_logging) {
                    AbstractC116665e2.A00 = false;
                }
                if (heroPlayerSetting.enableWarmupScheduler) {
                    A0C("video_hero_manager_warmup_schd_init_start");
                    final QXO qxoA00 = QXO.A00(A01(this), heroPlayerSetting, c116605dw, executor);
                    this.A0O = qxoA00;
                    qxoA00.A08.set(this);
                    HeroPlayerSetting heroPlayerSetting4 = qxoA00.A03;
                    if (!heroPlayerSetting4.enableStopWarmupSchedulerEmpty && !qxoA00.A09) {
                        Runnable runnable = new Runnable() { // from class: X.RO8
                            public static final String __redex_internal_original_name = "PlayerWarmupScheduler$$ExternalSyntheticLambda5";

                            @Override // java.lang.Runnable
                            public final void run() {
                                Looper.myQueue().addIdleHandler(new C54141Qq4(qxoA00, 1));
                            }
                        };
                        if (heroPlayerSetting4.gen.use_idle_executor_in_warmup_scheduler) {
                            qxoA00.A07.execute(runnable);
                        } else {
                            qxoA00.A01.post(runnable);
                        }
                        qxoA00.A09 = true;
                    }
                    A0C("video_hero_manager_warmup_schd_init_end");
                } else {
                    this.A0O = null;
                }
                if (heroPlayerSetting.usePrefetchFilter) {
                    this.A08 = new C157007Xl();
                }
                A0C("video_hero_manager_init_end");
                C0T6.A00(-1046255888);
            } catch (Throwable th4) {
                C0T6.A00(-1108833496);
                throw th4;
            }
        } catch (Throwable th5) {
            C0T6.A00(-1570098017);
            throw th5;
        }
    }

    public static Handler A00(C115635cD c115635cD) {
        if (c115635cD.A0F == null) {
            synchronized (c115635cD.A0Q) {
                if (c115635cD.A0F == null) {
                    if (c115635cD.A01 == null) {
                        HandlerThread handlerThreadA08 = AbstractC93744aC.A08("HeroManagerDefaultPriorityHandlerThread", 0);
                        c115635cD.A01 = handlerThreadA08;
                        handlerThreadA08.start();
                    }
                    c115635cD.A0F = new Handler(c115635cD.A01.getLooper());
                }
            }
        }
        return c115635cD.A0F;
    }

    public static Handler A01(C115635cD c115635cD) {
        HandlerThread handlerThread;
        HandlerThread handlerThread2;
        if (c115635cD.A0G == null) {
            synchronized (c115635cD.A0Q) {
                if (c115635cD.A0G == null) {
                    if (c115635cD.A02 == null) {
                        HandlerThread handlerThread3 = new HandlerThread("HeroManagerBackgroundHandlerThread", 10);
                        AbstractC11190Tg.A00(handlerThread3);
                        c115635cD.A02 = handlerThread3;
                        handlerThread3.start();
                    }
                    HeroPlayerSetting heroPlayerSetting = c115635cD.A0M;
                    if (heroPlayerSetting != null && (handlerThread2 = c115635cD.A02) != null && heroPlayerSetting.gen.enable_thread_affinity_for_hero_threads) {
                        int threadId = handlerThread2.getThreadId();
                        if (Build.VERSION.SDK_INT >= 31) {
                            PerformanceHintManager performanceHintManager = (PerformanceHintManager) c115635cD.A0H.getSystemService(PerformanceHintManager.class);
                            long nanos = TimeUnit.MINUTES.toNanos(120L);
                            if (performanceHintManager != null) {
                                performanceHintManager.createHintSession(new int[]{threadId}, nanos);
                            }
                        }
                    }
                    c115635cD.A0G = new Handler(c115635cD.A02.getLooper());
                }
            }
        }
        HeroPlayerSetting heroPlayerSetting2 = c115635cD.A0M;
        int iA01 = (heroPlayerSetting2 == null || TextUtils.isEmpty(heroPlayerSetting2.gen.hero_thread_priority_json_config)) ? Process.WAIT_RESULT_STOPPED : AbstractC116675e3.A01(EnumC116765eC.A03, AbstractC116675e3.A06, false);
        if (iA01 <= 19 && iA01 >= -20 && (handlerThread = c115635cD.A02) != null) {
            int threadId2 = handlerThread.getThreadId();
            if (iA01 != android.os.Process.getThreadPriority(threadId2)) {
                AbstractC13400bm.A01(threadId2, iA01, 1744370527);
            }
        }
        return c115635cD.A0G;
    }

    public static synchronized C115635cD A02() {
        return A0i;
    }

    public static C115635cD A03(Context context, C115605cA c115605cA, C115625cC c115625cC, AbstractC51026Oik abstractC51026Oik, HeroPlayerSetting heroPlayerSetting, InterfaceC51028Oim interfaceC51028Oim, Map map, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        C115635cD c115635cD;
        C115635cD c115635cD2 = A0i;
        if (c115635cD2 != null) {
            return c115635cD2;
        }
        synchronized (C115635cD.class) {
            c115635cD = A0i;
            if (c115635cD == null) {
                c115635cD = new C115635cD(context, c115605cA, c115625cC, abstractC51026Oik, heroPlayerSetting, interfaceC51028Oim, map, executor, scheduledExecutorService);
                A0i = c115635cD;
            }
        }
        return c115635cD;
    }

    public static C118845ii A04(C115635cD c115635cD, String str, Object[] objArr, long j) {
        AbstractC116665e2.A02(str, objArr);
        return c115635cD.A0g.A00(j);
    }

    private void A05() {
        C0T6.A01("HeroManager.releaseResourcesAsync", 2015607211);
        try {
            final QXO qxo = this.A0O;
            A01(this).post(new Runnable() { // from class: X.RRm
                public static final String __redex_internal_original_name = "HeroManager$$ExternalSyntheticLambda3";

                /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    boolean z;
                    C115635cD c115635cD = this.A00;
                    QXO qxo2 = qxo;
                    C0T6.A01("HeroManager.releaseResourcesAsync.run", 1638220943);
                    try {
                        C115635cD.A07(c115635cD);
                        c115635cD.A0G();
                        if (qxo2 != null) {
                            qxo2.A08.set(null);
                        }
                        HeroPlayerSetting heroPlayerSetting = c115635cD.A0M;
                        if (heroPlayerSetting != null) {
                            z = heroPlayerSetting.enableMediaCodecReuseOptimizeLock;
                        }
                        C118085gw.A06.A03(z);
                        C0T6.A00(-1094566334);
                    } catch (Throwable th) {
                        C0T6.A00(733279935);
                        throw th;
                    }
                }
            });
            C0T6.A00(67356833);
        } catch (Throwable th) {
            C0T6.A00(-142505738);
            throw th;
        }
    }

    public static void A06(C139376fn c139376fn, C115635cD c115635cD, C9HY c9hy) {
        C0T6.A01("HeroManager.prefetchInternal", -187313367);
        try {
            AbstractC116665e2.A02("Prefetch %s\n\tBytes: %d", c139376fn.A0D, Integer.valueOf(c139376fn.A02));
            C131986Jb c131986Jb = c139376fn.A0D;
            C18960nH.A0O("HeroManager", "mediaPreload.prefetchInternal : source: %s, type: %s", c131986Jb, c131986Jb.A08);
            int iOrdinal = c131986Jb.A08.ordinal();
            if (iOrdinal == 0) {
                c115635cD.A0C.A0I(c115635cD.A0L, c139376fn, c9hy);
            } else if (iOrdinal == 2) {
                C116475dj c116475dj = c115635cD.A0C;
                c116475dj.A0G(null, c116475dj.A0F(c139376fn.A0C), c115635cD.A0L, null, c139376fn, null, c9hy, null, null, c131986Jb.A0K, null, null, 0L, false, false, false, false, false);
            } else {
                if (iOrdinal != 1) {
                    throw AnonymousClass001.A0L("Illegal video type");
                }
                HeroPlayerSetting heroPlayerSetting = c115635cD.A0M;
                C131986Jb c131986Jb2 = c139376fn.A0D;
                long jMax = heroPlayerSetting.liveDashEdgeLatencyMs;
                if (c131986Jb2 != null) {
                    long j = c131986Jb2.A03;
                    if (j > 0) {
                        jMax = Math.max(j, jMax);
                    }
                }
                int i = (int) jMax;
                AbstractC116665e2.A02("dashLiveEdgeLatencyMs %d", Integer.valueOf(i));
                HeroDashLiveManagerImpl heroDashLiveManagerImpl = c115635cD.A0B;
                if (heroDashLiveManagerImpl != null) {
                    heroDashLiveManagerImpl.A00(A01(c115635cD), c139376fn, c115635cD.A0C, i);
                }
            }
            C0T6.A00(1289321889);
        } catch (Throwable th) {
            C0T6.A00(1572091553);
            throw th;
        }
    }

    public static void A07(C115635cD c115635cD) {
        C0T6.A01("HeroManager.clearAllPlayers", 1087452605);
        try {
            C116395db c116395db = c115635cD.A0g;
            if (c116395db != null) {
                C0T6.A01("HeroServicePlayerPool.clearAll", 1809270943);
                try {
                    c116395db.A03.A07();
                    c116395db.A02("evictAll", -1L);
                    C0T6.A00(-284720513);
                } catch (Throwable th) {
                    C0T6.A00(693617595);
                    throw th;
                }
            }
            C0T6.A00(-1452963423);
        } catch (Throwable th2) {
            C0T6.A00(1754932933);
            throw th2;
        }
    }

    public static void A08(C115635cD c115635cD) {
        C0T6.A01("HeroManager.installMediaCodecHooks", 1273936333);
        try {
            HeroPlayerSetting heroPlayerSetting = c115635cD.A0M;
            boolean z = heroPlayerSetting.enableCreateByteBufferFromABufferNullCheckHooks;
            boolean z2 = heroPlayerSetting.enableFillBufferHooks;
            boolean z3 = heroPlayerSetting.enableFreeNodeHooks;
            boolean z4 = heroPlayerSetting.enableOnMessageReceivedHooks;
            boolean z5 = heroPlayerSetting.enableSendCommandHooks;
            boolean z6 = heroPlayerSetting.enableOnOMXEmptyBufferDoneHooks;
            boolean z7 = heroPlayerSetting.enableFillFreeBufferCheckNodeHooks;
            synchronized (C115745cR.class) {
                if (!C115745cR.A00) {
                    MediaCodecHooks$NativeImpl.install(z, z2, z3, z4, z5, z6, z7);
                    C115745cR.A00 = true;
                }
            }
            C0T6.A00(-1911434796);
        } catch (Throwable th) {
            C0T6.A00(1237163829);
            throw th;
        }
    }

    public static void A09(C115635cD c115635cD, InterfaceC56023RuT interfaceC56023RuT) {
        C0T6.A01("HeroManager.maybePauseAllPlayers", 1226873040);
        try {
            if (c115635cD.A0M.gen.enable_pause_all_players) {
                interfaceC56023RuT.BNP();
            }
            C0T6.A00(-2101455821);
        } catch (Throwable th) {
            C0T6.A00(2069408772);
            throw th;
        }
    }

    public static void A0A(C115635cD c115635cD, String str) {
        AbstractC116665e2.A02("boostOngoingPrefetchPriorityForVideo %s", str);
        C116475dj c116475dj = c115635cD.A0C;
        C24750yX.A0G(str, 0);
        C02M.A05("UnifiedPrefetchManager.boostOngoingPrefetchPriorityForVideo", 710412145);
        try {
            if (c116475dj.A0C.gen.use_cache_manager_to_boost_prefetch_priority) {
                C116265dO c116265dO = c116475dj.A06;
                C02M.A05("CacheManager.boostOngoingPrefetchPriority", 1483380663);
                try {
                    Map map = c116265dO.A09;
                    if (map != null) {
                        synchronized (map) {
                            Iterator itA12 = AnonymousClass001.A12(map);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                entryA13.getKey();
                                InterfaceC56106Rw6 interfaceC56106Rw6 = (InterfaceC56106Rw6) entryA13.getValue();
                                if (interfaceC56106Rw6 instanceof C139606gA) {
                                    C139606gA c139606gA = (C139606gA) interfaceC56106Rw6;
                                    if (C24750yX.areEqual(c139606gA.A0N.A08, str)) {
                                        c139606gA.D69();
                                    }
                                }
                            }
                        }
                    }
                    C02M.A00(-1818087865);
                } catch (Throwable th) {
                    C02M.A00(1799006087);
                    throw th;
                }
            } else {
                C116495dl c116495dl = c116475dj.A03;
                C50961Ohh c50961Ohh = new C50961Ohh(str);
                synchronized (c116495dl.A05) {
                    try {
                        Iterator it = c116495dl.A04.iterator();
                        while (it.hasNext()) {
                            InterfaceC55991Rts interfaceC55991Rts = ((C52856Pub) it.next()).A01;
                            if (c50961Ohh.equals(interfaceC55991Rts)) {
                                interfaceC55991Rts.AC9();
                            }
                        }
                    } finally {
                    }
                }
            }
            C02M.A00(-48435424);
        } catch (Throwable th2) {
            C02M.A00(1635404285);
            throw th2;
        }
    }

    public static void A0B(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                A0B(file2);
            }
        }
        file.delete();
    }

    private void A0C(String str) {
        C115605cA c115605cA = (C115605cA) this.A0c.get();
        if (c115605cA != null) {
            c115605cA.A00.markerPoint(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x00e2 A[Catch: all -> 0x01f1, TryCatch #1 {all -> 0x01f1, blocks: (B:133:0x0095, B:135:0x00a3, B:138:0x00ab, B:140:0x00af, B:142:0x00b7, B:143:0x00c0, B:145:0x00c4, B:147:0x00ce, B:157:0x010a, B:156:0x00ef, B:162:0x0114, B:163:0x011e, B:165:0x0124, B:166:0x012c, B:167:0x013a, B:169:0x0140, B:171:0x0152, B:174:0x0159, B:172:0x0155, B:175:0x016e, B:149:0x00d8, B:151:0x00e2, B:153:0x00e6, B:155:0x00ec, B:176:0x01cd), top: B:194:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0114 A[Catch: all -> 0x01f1, TRY_ENTER, TryCatch #1 {all -> 0x01f1, blocks: (B:133:0x0095, B:135:0x00a3, B:138:0x00ab, B:140:0x00af, B:142:0x00b7, B:143:0x00c0, B:145:0x00c4, B:147:0x00ce, B:157:0x010a, B:156:0x00ef, B:162:0x0114, B:163:0x011e, B:165:0x0124, B:166:0x012c, B:167:0x013a, B:169:0x0140, B:171:0x0152, B:174:0x0159, B:172:0x0155, B:175:0x016e, B:149:0x00d8, B:151:0x00e2, B:153:0x00e6, B:155:0x00ec, B:176:0x01cd), top: B:194:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0140 A[Catch: all -> 0x01f1, TryCatch #1 {all -> 0x01f1, blocks: (B:133:0x0095, B:135:0x00a3, B:138:0x00ab, B:140:0x00af, B:142:0x00b7, B:143:0x00c0, B:145:0x00c4, B:147:0x00ce, B:157:0x010a, B:156:0x00ef, B:162:0x0114, B:163:0x011e, B:165:0x0124, B:166:0x012c, B:167:0x013a, B:169:0x0140, B:171:0x0152, B:174:0x0159, B:172:0x0155, B:175:0x016e, B:149:0x00d8, B:151:0x00e2, B:153:0x00e6, B:155:0x00ec, B:176:0x01cd), top: B:194:0x0095 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A0D(EnumC132056Jj enumC132056Jj, C132016Je c132016Je, InterfaceC165067nH interfaceC165067nH, long j) {
        String str;
        int i;
        C118845ii c118845ii;
        int i2;
        C131986Jb c131986Jb;
        C118845ii c118845iiA00;
        C116395db c116395db = this.A0g;
        Context context = this.A0H;
        Handler handlerA01 = A01(this);
        AtomicReference atomicReference = this.A0Y;
        C116265dO c116265dO = this.A06;
        Map map = this.A0R;
        AtomicBoolean atomicBoolean = this.A0d;
        synchronized (c116395db) {
            C0T6.A01("HeroServicePlayerPool.verifyOrCreatePlayer", 90837339);
            if (c132016Je == null) {
                str = null;
            } else {
                try {
                    str = c132016Je.A0R.A0K;
                } catch (Throwable th) {
                    C0T6.A00(1757393264);
                    throw th;
                }
            }
            AbstractC116665e2.A02("id [%d]: verifyOrCreatePlayer, videoId: %s", Long.valueOf(j), str);
            C118845ii c118845iiA002 = c116395db.A00(j);
            if (j <= 0 || c118845iiA002 == null || (c118845iiA00 = c116395db.A00(j)) == null || c118845iiA00.A1N == null) {
                if (j > 0) {
                    c116395db.A01(j, true);
                }
                C0T6.A01("HeroServicePlayerPool.createHeroPlayer", -411857700);
                try {
                    HeroPlayerSetting heroPlayerSetting = c116395db.A05;
                    String str2 = heroPlayerSetting.gen.exo_player_reuse_request_sources;
                    if ("ENABLE_ALL".equals(str2)) {
                        Queue queue = c116395db.A06;
                        c118845ii = (C118845ii) queue.poll();
                        if (c118845ii == null) {
                            long jAddAndGet = c116395db.A08.addAndGet(1L);
                            Long lValueOf = Long.valueOf(jAddAndGet);
                            AbstractC116665e2.A02("id [%d]: Create player", lValueOf);
                            if (heroPlayerSetting.gen.enable_reserved_priority_warmup) {
                                Iterator itA12 = AnonymousClass001.A12(c116395db.A03.A06());
                                while (itA12.hasNext()) {
                                    AnonymousClass001.A13(itA12).getValue();
                                }
                            }
                            C7TT c7tt = c116395db.A03;
                            for (Map.Entry entry : c7tt.A06().entrySet()) {
                                C118845ii c118845ii2 = (C118845ii) entry.getValue();
                                if (heroPlayerSetting.gen.refresh_players_play_when_ready ? c118845ii2.A0g : c118845ii2.A1W) {
                                    c7tt.A05((Long) entry.getKey());
                                    c116395db.A02("get", AbstractC93734aB.A08(entry.getKey()));
                                }
                            }
                            AbstractC116665e2.A02("id [%d]: refreshed LRUCached for playing players", lValueOf);
                            AbstractC116665e2.A02("id [%d]: creating handlerThread", lValueOf);
                            HandlerThread handlerThread = new HandlerThread("HeroServicePlayer");
                            AbstractC11190Tg.A00(handlerThread);
                            handlerThread.start();
                            AbstractC116665e2.A02("id [%d]: created handlerThread", lValueOf);
                            C115875cf c115875cf = c116395db.A02;
                            c115875cf.A02.Bbj();
                            c118845ii = new C118845ii(context, handlerA01, handlerThread, c116265dO, c132016Je, interfaceC165067nH, c115875cf, c116395db, c116395db.A04, map, atomicBoolean, atomicReference, jAddAndGet);
                            AbstractC116665e2.A02("id [%d]: created HeroServicePlayer", lValueOf);
                            i2 = -149671970;
                        } else if (c118845ii.A1R && c118845ii.A1I.A0s) {
                            queue.offer(c118845ii);
                            long jAddAndGet2 = c116395db.A08.addAndGet(1L);
                            Long lValueOf2 = Long.valueOf(jAddAndGet2);
                            AbstractC116665e2.A02("id [%d]: Create player", lValueOf2);
                            if (heroPlayerSetting.gen.enable_reserved_priority_warmup) {
                            }
                            C7TT c7tt2 = c116395db.A03;
                            while (r14.hasNext()) {
                            }
                            AbstractC116665e2.A02("id [%d]: refreshed LRUCached for playing players", lValueOf2);
                            AbstractC116665e2.A02("id [%d]: creating handlerThread", lValueOf2);
                            HandlerThread handlerThread2 = new HandlerThread("HeroServicePlayer");
                            AbstractC11190Tg.A00(handlerThread2);
                            handlerThread2.start();
                            AbstractC116665e2.A02("id [%d]: created handlerThread", lValueOf2);
                            C115875cf c115875cf2 = c116395db.A02;
                            c115875cf2.A02.Bbj();
                            c118845ii = new C118845ii(context, handlerA01, handlerThread2, c116265dO, c132016Je, interfaceC165067nH, c115875cf2, c116395db, c116395db.A04, map, atomicBoolean, atomicReference, jAddAndGet2);
                            AbstractC116665e2.A02("id [%d]: created HeroServicePlayer", lValueOf2);
                            i2 = -149671970;
                        } else {
                            c118845ii.A0i(interfaceC165067nH);
                            i2 = -1077630597;
                        }
                    } else {
                        if (!TextUtils.isEmpty(str2) && c132016Je != null && (c131986Jb = c132016Je.A0R) != null) {
                            String str3 = c131986Jb.A0C;
                            if (!TextUtils.isEmpty(str3)) {
                                String[] strArrSplit = str2.split(";");
                                for (String str4 : strArrSplit) {
                                    if (str4 != null && !str4.trim().isEmpty() && str3.contains(str4.trim())) {
                                        Queue queue2 = c116395db.A06;
                                        c118845ii = (C118845ii) queue2.poll();
                                        if (c118845ii == null) {
                                        }
                                    }
                                }
                            }
                        }
                        long jAddAndGet22 = c116395db.A08.addAndGet(1L);
                        Long lValueOf22 = Long.valueOf(jAddAndGet22);
                        AbstractC116665e2.A02("id [%d]: Create player", lValueOf22);
                        if (heroPlayerSetting.gen.enable_reserved_priority_warmup) {
                        }
                        C7TT c7tt22 = c116395db.A03;
                        while (r14.hasNext()) {
                        }
                        AbstractC116665e2.A02("id [%d]: refreshed LRUCached for playing players", lValueOf22);
                        AbstractC116665e2.A02("id [%d]: creating handlerThread", lValueOf22);
                        HandlerThread handlerThread22 = new HandlerThread("HeroServicePlayer");
                        AbstractC11190Tg.A00(handlerThread22);
                        handlerThread22.start();
                        AbstractC116665e2.A02("id [%d]: created handlerThread", lValueOf22);
                        C115875cf c115875cf22 = c116395db.A02;
                        c115875cf22.A02.Bbj();
                        c118845ii = new C118845ii(context, handlerA01, handlerThread22, c116265dO, c132016Je, interfaceC165067nH, c115875cf22, c116395db, c116395db.A04, map, atomicBoolean, atomicReference, jAddAndGet22);
                        AbstractC116665e2.A02("id [%d]: created HeroServicePlayer", lValueOf22);
                        i2 = -149671970;
                    }
                    C0T6.A00(i2);
                    long j2 = c118845ii.A0y;
                    c116395db.A03.A0A(enumC132056Jj, c118845ii, Long.valueOf(j2));
                    c116395db.A02("put", j2);
                    C0T6.A00(382637200);
                    return j2;
                } catch (Throwable th2) {
                    th = th2;
                    i = 1997090783;
                }
            } else {
                C0T6.A01("HeroServicePlayer.leaveWarmUpIfNeed", 1482711325);
                try {
                    C118845ii.A0N(c118845iiA002, "leaveWarmUpIfNeed", new Object[0]);
                    if (c118845iiA002.A18.get()) {
                        C118845ii.A0E(c118845iiA002.A0B.obtainMessage(19, interfaceC165067nH), c118845iiA002);
                    }
                    C0T6.A00(-1749685434);
                    C0T6.A00(1205045330);
                    return j;
                } catch (Throwable th3) {
                    th = th3;
                    i = -1475206564;
                }
            }
            C0T6.A00(i);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0E() {
        Surface surfaceA00;
        C0T6.A01("HeroManager.clearAllForegroundPlayers", -991050434);
        try {
            C116395db c116395db = this.A0g;
            if (c116395db != null) {
                C0T6.A01("HeroServicePlayerPool.clearAllForeGroundPlayers", 1958700940);
                try {
                    C7TT c7tt = c116395db.A03;
                    Map mapA06 = c7tt.A06();
                    ArrayList arrayList = new ArrayList(mapA06.size());
                    for (Map.Entry entry : mapA06.entrySet()) {
                        if (entry != null && entry.getValue() != null) {
                            C118845ii c118845ii = (C118845ii) entry.getValue();
                            C132016Je c132016Je = c118845ii.A1J;
                            if (c132016Je == null || c132016Je.A1C) {
                                String str = c116395db.A05.gen.hero_pool_bg_clean_up_json_config;
                                if (!TextUtils.isEmpty(str)) {
                                    EnumC116775eD enumC116775eD = EnumC116775eD.A06;
                                    C24750yX.A0G(str, 0);
                                    boolean z = AbstractC116675e3.A02(enumC116775eD, str, "none", true) > 0;
                                    if (c132016Je == null && !c132016Je.A0r && z) {
                                        arrayList.add((Long) entry.getKey());
                                        c118845ii.A1S = true;
                                    }
                                }
                                if (c132016Je == null) {
                                }
                            }
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        if (l != null) {
                            c7tt.A0C(l, "clearFGPlayers");
                            c116395db.A02("remove", l.longValue());
                        }
                    }
                    C0T6.A00(1961722112);
                } catch (Throwable th) {
                    C0T6.A00(1871156979);
                    throw th;
                }
            }
            C116605dw c116605dw = this.A0P;
            synchronized (c116605dw) {
                try {
                    LruCache lruCache = c116605dw.A01;
                    for (Map.Entry entry2 : lruCache.snapshot().entrySet()) {
                        C133586Pj c133586Pj = (C133586Pj) entry2.getValue();
                        if (!c133586Pj.A02) {
                            lruCache.remove((String) entry2.getKey());
                            if (c116605dw.A05.gen.release_surface_for_warmup_pool_cleanup && (surfaceA00 = c133586Pj.A00()) != null && surfaceA00.isValid()) {
                                c133586Pj.A01();
                            }
                        }
                    }
                    c116605dw.A02.evictAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C0T6.A00(-1223151773);
        } catch (Throwable th3) {
            C0T6.A00(-1853449629);
            throw th3;
        }
    }

    public void A0F() {
        C53571QOn c53571QOn;
        C0T6.A01("HeroManager.clearPreloadCacheOnMemoryRed", -1769197261);
        try {
            C115445br c115445br = this.A0M.gen;
            if (c115445br.enable_preload_in_hero_manager && (c53571QOn = this.A0A) != null && c115445br.disable_preload_and_clear_cache_on_memory_red) {
                synchronized (c53571QOn.A08) {
                    c53571QOn.A05.evictAll();
                }
            }
            C0T6.A00(-1321546619);
        } catch (Throwable th) {
            C0T6.A00(762907288);
            throw th;
        }
    }

    public void A0G() {
        C0T6.A01("HeroManager.clearWarmUpPool", 165559662);
        try {
            C116605dw c116605dw = this.A0P;
            if (c116605dw != null) {
                synchronized (c116605dw) {
                    c116605dw.A01.evictAll();
                    c116605dw.A02.evictAll();
                    LruCache lruCache = c116605dw.A03;
                    if (lruCache != null && c116605dw.A05.clearReusePool) {
                        lruCache.evictAll();
                    }
                }
            }
            C0T6.A00(1383217944);
        } catch (Throwable th) {
            C0T6.A00(-1775698291);
            throw th;
        }
    }

    public void A0H(long j, boolean z) {
        C0T6.A01("HeroManager.release", 1460141511);
        try {
            AbstractC116665e2.A02("id [%d]: release", Long.valueOf(j));
            this.A0g.A01(j, z);
            C0T6.A00(2033063480);
        } catch (Throwable th) {
            C0T6.A00(1451805370);
            throw th;
        }
    }

    public void A0I(C132016Je c132016Je) {
        int i;
        C53571QOn c53571QOn;
        C0T6.A01("HeroManager.preload", -950751844);
        try {
            if (!this.A0M.gen.enable_preload_in_hero_manager || (c53571QOn = this.A0A) == null) {
                i = 1532233022;
            } else {
                c53571QOn.A00(c132016Je);
                i = 880446712;
            }
            C0T6.A00(i);
        } catch (Throwable th) {
            C0T6.A00(722983906);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00b7 A[Catch: all -> 0x00eb, TryCatch #0 {all -> 0x00eb, blocks: (B:58:0x0008, B:61:0x0019, B:63:0x0023, B:64:0x0037, B:66:0x003b, B:67:0x004a, B:69:0x0050, B:71:0x0056, B:73:0x0060, B:74:0x006d, B:76:0x0073, B:77:0x0078, B:79:0x007c, B:81:0x0082, B:83:0x0088, B:85:0x008c, B:87:0x0092, B:89:0x009d, B:90:0x00a0, B:91:0x00a9, B:92:0x00ad, B:93:0x00b7, B:95:0x00bb, B:97:0x00bf, B:99:0x00ca, B:100:0x00cd, B:101:0x00d4), top: B:109:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0J(final C141926kT c141926kT) {
        C116605dw c116605dw;
        int i;
        Handler handlerA01;
        Runnable runnableC54943RTw;
        C0T6.A01("HeroManager.warmUpPlayer", -1407599987);
        try {
            C132016Je c132016Je = c141926kT.A00;
            C131986Jb c131986Jb = c132016Je.A0R;
            Pair pairA03 = c131986Jb.A03();
            HeroPlayerSetting heroPlayerSetting = this.A0M;
            if (!heroPlayerSetting.preventWarmupInvalidSource || ((Boolean) pairA03.first).booleanValue()) {
                String str = c131986Jb.A0K;
                if (str == null) {
                    AbstractC103564sq.A03("HeroManager", "Skip warmup request because of nul video id. Video type: %s, url %s", c131986Jb.A08, c131986Jb.A06);
                    i = 576600518;
                } else if (heroPlayerSetting.gen.enable_early_warmup_return && !str.isEmpty() && this.A0g.A03(str, c132016Je.A0X)) {
                    AbstractC103564sq.A03("HeroManager", "Skip warmup request active player found in pool for video: %s", str);
                    i = 517942110;
                } else {
                    if (heroPlayerSetting.gen.enable_warmup_time_tracker) {
                        AbstractC139466fw.A00(EnumC139456fv.A06, str);
                    }
                    if (this.A02 != null) {
                        C115445br c115445br = heroPlayerSetting.gen;
                        if (c115445br.enable_warmup_thread_priority_pump) {
                            C116605dw c116605dw2 = this.A0P;
                            if (c141926kT.A03 && c115445br.force_top_priority_thread_pump && A00(this) != null) {
                                Object[] objArr = {str};
                                if (AbstractC103564sq.A00) {
                                    AbstractC103564sq.A02("HeroManager", "execute warmup request vid=%s with top priority and thread pump", objArr);
                                }
                                handlerA01 = A00(this);
                                runnableC54943RTw = new RunnableC54942RTv(this, c116605dw2, c141926kT);
                            } else {
                                handlerA01 = A01(this);
                                runnableC54943RTw = new RunnableC54943RTw(this, c116605dw2, c141926kT);
                            }
                            handlerA01.post(runnableC54943RTw);
                        } else if (!c141926kT.A03 || (c116605dw = this.A0P) == null) {
                            A01(this).post(new Runnable() { // from class: X.6kU
                                public static final String __redex_internal_original_name = "HeroManager$5";

                                @Override // java.lang.Runnable
                                public void run() {
                                    C115635cD c115635cD;
                                    C115635cD c115635cD2 = this.A00;
                                    final C141926kT c141926kT2 = c141926kT;
                                    C0T6.A01("HeroManager.doWarmupPlayer", -1200853747);
                                    try {
                                        C116605dw c116605dw3 = c115635cD2.A0P;
                                        final QXO qxo = c115635cD2.A0O;
                                        if (qxo != null) {
                                            C132016Je c132016Je2 = c141926kT2.A00;
                                            AbstractC103564sq.A02("HeroManager", "schedule warmup request vid=%s", c132016Je2.A0R.A0K);
                                            if (qxo.A03.enableWarmupSchedulerRightAway) {
                                                AtomicReference atomicReference = qxo.A08;
                                                if (atomicReference != null && (c115635cD = (C115635cD) atomicReference.get()) != null) {
                                                    AbstractC103564sq.A02(AbstractC50862Ofx.A00(168), "warm up right now %s", c132016Je2.A0R);
                                                    qxo.A04.A03(c115635cD, c141926kT2);
                                                }
                                            } else {
                                                qxo.A00.post(new Runnable() { // from class: X.RRr
                                                    public static final String __redex_internal_original_name = "PlayerWarmupScheduler$$ExternalSyntheticLambda1";

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        C115635cD c115635cD3;
                                                        final QXO qxo2 = qxo;
                                                        C141926kT c141926kT3 = c141926kT2;
                                                        HeroPlayerSetting heroPlayerSetting2 = qxo2.A03;
                                                        if (heroPlayerSetting2.enableWarmupSkipScheduler) {
                                                            AtomicReference atomicReference2 = qxo2.A08;
                                                            if (atomicReference2 == null || (c115635cD3 = (C115635cD) atomicReference2.get()) == null) {
                                                                return;
                                                            }
                                                            AbstractC103564sq.A02("PlayerWarmupScheduler", "warm up in BG thread %s", c141926kT3.A00.A0R);
                                                            qxo2.A04.A03(c115635cD3, c141926kT3);
                                                            return;
                                                        }
                                                        EnumC141916kS enumC141916kS = c141926kT3.A01;
                                                        if (!heroPlayerSetting2.shouldUseWarmupSlot || enumC141916kS == EnumC141916kS.UNSPECIFIED) {
                                                            qxo2.A06.offer(c141926kT3);
                                                        } else {
                                                            qxo2.A05.put(enumC141916kS, c141926kT3);
                                                        }
                                                        if (heroPlayerSetting2.enableStopWarmupSchedulerEmpty) {
                                                            synchronized (qxo2) {
                                                                AbstractC103564sq.A02("PlayerWarmupScheduler", "startWarmupScheduler()", C18N.A1Z());
                                                                if (!qxo2.A09) {
                                                                    Runnable runnable = new Runnable() { // from class: X.RO6
                                                                        public static final String __redex_internal_original_name = "PlayerWarmupScheduler$$ExternalSyntheticLambda0";

                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            Looper.myQueue().addIdleHandler(qxo2.A02);
                                                                        }
                                                                    };
                                                                    if (qxo2.A03.gen.use_idle_executor_in_warmup_scheduler) {
                                                                        qxo2.A07.execute(runnable);
                                                                    } else {
                                                                        qxo2.A01.post(runnable);
                                                                    }
                                                                    qxo2.A09 = true;
                                                                }
                                                            }
                                                        }
                                                    }
                                                });
                                            }
                                        } else if (c116605dw3 != null) {
                                            Object[] objArr2 = {c141926kT2.A00.A0R.A0K};
                                            if (AbstractC103564sq.A00) {
                                                AbstractC103564sq.A02("HeroManager", "execute warmup request vid=%s", objArr2);
                                            }
                                            c116605dw3.A03(c115635cD2, c141926kT2);
                                        }
                                        C0T6.A00(-1078918587);
                                    } catch (Throwable th) {
                                        C0T6.A00(-1362144747);
                                        throw th;
                                    }
                                }
                            });
                        } else {
                            Object[] objArr2 = {str};
                            if (AbstractC103564sq.A00) {
                                AbstractC103564sq.A02("HeroManager", "execute warmup request vid=%s with top priority", objArr2);
                            }
                            c116605dw.A03(this, c141926kT);
                            i = 316154004;
                        }
                        i = -1651649861;
                    }
                }
            } else {
                AbstractC103564sq.A03("HeroManager", AbstractC10760Rg.A0Z("Attempting to warmup with invalid source: ", (String) pairA03.second), new Object[0]);
                i = -37315839;
            }
            C0T6.A00(i);
        } catch (Throwable th) {
            C0T6.A00(292119522);
            throw th;
        }
    }

    public void A0K(String str, String str2, boolean z) {
        C0T6.A01("HeroManager.cancelPrefetchForVideo", -767377742);
        try {
            AbstractC116665e2.A02("cancelPrefetchForVideo %s, %b", str, Boolean.valueOf(z));
            C157007Xl c157007Xl = this.A08;
            if (c157007Xl != null) {
                synchronized (c157007Xl) {
                    try {
                        c157007Xl.A00.remove(str);
                    } finally {
                    }
                }
            }
            C116475dj c116475dj = this.A0C;
            C24750yX.A0G(str, 0);
            C02M.A05("UnifiedPrefetchManager.cancelPrefetchForVideo", 983133699);
            try {
                C50961Ohh c50961Ohh = new C50961Ohh(str);
                C116495dl c116495dl = c116475dj.A03;
                int size = c116495dl.A03(c50961Ohh, str2).size();
                C157017Xm c157017Xm = c116475dj.A08;
                if (c157017Xm != null) {
                    c157017Xm.A00.A0L.ADL(new P5Q(str, "false", str2, size > 0));
                }
                if (z) {
                    synchronized (c116495dl.A05) {
                        try {
                            Iterator it = c116495dl.A04.iterator();
                            while (it.hasNext()) {
                                InterfaceC55991Rts interfaceC55991Rts = ((C52856Pub) it.next()).A01;
                                if (c50961Ohh.equals(interfaceC55991Rts)) {
                                    interfaceC55991Rts.ADu(AbstractC50917Ogz.A00(C0RG.A0j));
                                }
                            }
                        } finally {
                        }
                    }
                }
                if (c116475dj.A0C.enableCancelFollowupPrefetch) {
                    synchronized (c116495dl.A05) {
                        try {
                            Iterator it2 = c116495dl.A04.iterator();
                            while (it2.hasNext()) {
                                InterfaceC55991Rts interfaceC55991Rts2 = ((C52856Pub) it2.next()).A01;
                                if (c50961Ohh.equals(interfaceC55991Rts2)) {
                                    interfaceC55991Rts2.Cyh();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                C02M.A00(747477138);
                C0T6.A00(340333007);
            } catch (Throwable th2) {
                C02M.A00(-1626908972);
                throw th2;
            }
        } catch (Throwable th3) {
            C0T6.A00(1449753237);
            throw th3;
        }
    }

    public void A0L(boolean z) {
        C0T6.A01("HeroManager.onAppStateChanged", 1627776841);
        if (z) {
            try {
                AbstractC116665e2.A02("onAppStateChanged backgrounded", new Object[0]);
                C118085gw c118085gw = C118085gw.A06;
                HeroPlayerSetting heroPlayerSetting = this.A0M;
                c118085gw.A03(heroPlayerSetting != null ? heroPlayerSetting.enableMediaCodecReuseOptimizeLock : false);
                A01(this).post(new Runnable() { // from class: X.5gy
                    public static final String __redex_internal_original_name = "HeroManager$10";

                    @Override // java.lang.Runnable
                    public void run() {
                        C0T6.A01("HeroManager.onAppStateChanged.run", -1700419013);
                        try {
                            C115635cD c115635cD = this.A00;
                            c115635cD.A0G();
                            if (!c115635cD.A0E) {
                                C115245bV c115245bV = c115635cD.A0M.cache;
                                if (c115245bV.allowOldCacheCleanup) {
                                    String str = c115245bV.cacheDirectory;
                                    String str2 = c115245bV.oldCacheDirectory;
                                    if (!str.equalsIgnoreCase(str2)) {
                                        c115635cD.A0E = true;
                                        File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(str2, "/ExoPlayerCacheDir/videocache"));
                                        if (fileA0G.exists()) {
                                            C115635cD.A0B(fileA0G);
                                        }
                                    }
                                }
                            }
                            C0T6.A00(-164380074);
                        } catch (Throwable th) {
                            C0T6.A00(1906551976);
                            throw th;
                        }
                    }
                });
            } catch (Throwable th) {
                C0T6.A00(1855226106);
                throw th;
            }
        }
        C116265dO c116265dO = this.A06;
        if (c116265dO != null) {
            c116265dO.A0A = z;
        }
        C0T6.A00(815345109);
    }

    public boolean A0M(long j, long j2) {
        C0T6.A01("HeroManager.setRelativePosition", -948906892);
        try {
            Long lValueOf = Long.valueOf(j);
            Long lValueOf2 = Long.valueOf(j2);
            C118845ii c118845iiA04 = A04(this, "id [%d]: setRelativePosition %d", new Object[]{lValueOf, lValueOf2}, j);
            if (c118845iiA04 == null) {
                C0T6.A00(-1549498123);
                return false;
            }
            C0T6.A01("HeroServicePlayer.setRelativePosition", 322806718);
            try {
                C118845ii.A0N(c118845iiA04, "Set relative position to %d", lValueOf2);
                C118845ii.A0D(c118845iiA04.A0B, c118845iiA04, lValueOf2, 16);
                C0T6.A00(-2023010875);
                C0T6.A00(281093550);
                return true;
            } catch (Throwable th) {
                C0T6.A00(1787118170);
                throw th;
            }
        } catch (Throwable th2) {
            C0T6.A00(-245561290);
            throw th2;
        }
    }

    public boolean A0N(ResultReceiver resultReceiver, long j) {
        C0T6.A01("HeroManager.releaseSurface", 1206472866);
        try {
            AbstractC116665e2.A02("id [%d]: releaseSurface", Long.valueOf(j));
            C118845ii c118845iiA00 = this.A0g.A00(j);
            if (c118845iiA00 == null) {
                C0T6.A00(1024709139);
                return false;
            }
            C0T6.A01("HeroServicePlayer.releaseSurface", 1996426264);
            try {
                C118845ii.A0N(c118845iiA00, "Release surface", new Object[0]);
                C118845ii.A0E(c118845iiA00.A0B.obtainMessage(7, resultReceiver), c118845iiA00);
                C0T6.A00(951367560);
                C0T6.A00(352263682);
                return true;
            } catch (Throwable th) {
                C0T6.A00(-1863959717);
                throw th;
            }
        } catch (Throwable th2) {
            C0T6.A00(496921521);
            throw th2;
        }
    }

    public boolean A0O(Surface surface, int i, int i2, long j) {
        C0T6.A01("HeroManager.setSurface", -1418134821);
        try {
            AbstractC116665e2.A02("id [%d]: setSurface: %s", Long.valueOf(j), surface);
            C118845ii c118845iiA00 = this.A0g.A00(j);
            if (c118845iiA00 == null) {
                C0T6.A00(334020706);
                return false;
            }
            c118845iiA00.A0g(surface, i, i2);
            C0T6.A00(-1154252382);
            return true;
        } catch (Throwable th) {
            C0T6.A00(-1848532367);
            throw th;
        }
    }

    public boolean A0P(String str) {
        C116375dZ c116375dZ;
        C116265dO c116265dO = this.A06;
        if (c116265dO == null || (c116375dZ = c116265dO.A04) == null) {
            return false;
        }
        ConcurrentHashMap concurrentHashMap = c116375dZ.A00;
        Set set = (Set) concurrentHashMap.get(str);
        if (set == null) {
            return false;
        }
        try {
            return set.isEmpty() ^ true;
        } catch (NullPointerException unused) {
            AbstractC93734aB.A1Y("Invalid video cache for video id = %s", "PerVideoCacheLookup", new Object[]{str});
            C07260Aa.A02(concurrentHashMap).remove(str);
            return false;
        }
    }

    public boolean A0Q(String str, long j, long j2, long j3, boolean z, boolean z2) {
        C0T6.A01("HeroManager.seekTo", 1916504792);
        try {
            Long lValueOf = Long.valueOf(j);
            Long lValueOf2 = Long.valueOf(j2);
            C118845ii c118845iiA04 = A04(this, "id [%d]: seekTo %d", new Object[]{lValueOf, lValueOf2}, j);
            if (c118845iiA04 == null) {
                C0T6.A00(-608888886);
                return false;
            }
            C0T6.A01("HeroServicePlayer.seekTo", 848531936);
            try {
                C118845ii.A0N(c118845iiA04, "Seek to %d", lValueOf2);
                C118845ii.A0D(c118845iiA04.A0B, c118845iiA04, new Object[]{lValueOf2, Long.valueOf(j3), Long.valueOf(AbstractC93754aD.A07(z ? 1 : 0)), Long.valueOf(z2 ? 1L : 0L), str}, 4);
                C0T6.A00(302776568);
                C0T6.A00(1199531948);
                return true;
            } catch (Throwable th) {
                C0T6.A00(1504772615);
                throw th;
            }
        } catch (Throwable th2) {
            C0T6.A00(329970186);
            throw th2;
        }
    }

    public boolean A0R(String str, long j, boolean z) {
        C132016Je c132016Je;
        C131986Jb c131986Jb;
        String str2;
        C0T6.A01("HeroManager.pause", -1066918808);
        try {
            Long lValueOf = Long.valueOf(j);
            Boolean boolValueOf = Boolean.valueOf(z);
            AbstractC116665e2.A02("id [%d]: pause, finishPlayback: %b", lValueOf, boolValueOf);
            C118845ii c118845iiA00 = this.A0g.A00(j);
            if (c118845iiA00 == null) {
                C0T6.A00(1755168518);
                return false;
            }
            C0T6.A01("HeroServicePlayer.pause", 1068655190);
            try {
                C118845ii.A0N(c118845iiA00, "Pause: finishPlayback=%b", boolValueOf);
                C118845ii.A0E(c118845iiA00.A0B.obtainMessage(3, new Object[]{boolValueOf, str}), c118845iiA00);
                C0T6.A00(-1133648711);
                if (this.A0M.enableCancelOngoingPrefetchPause && (c132016Je = c118845iiA00.A1J) != null && (c131986Jb = c132016Je.A0R) != null && (str2 = c131986Jb.A0K) != null) {
                    A0K(str2, AbstractC50917Ogz.A00(C0RG.A15), true);
                }
                C0T6.A00(-1842266647);
                return true;
            } catch (Throwable th) {
                C0T6.A00(-1213004229);
                throw th;
            }
        } catch (Throwable th2) {
            C0T6.A00(620810505);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0046 A[Catch: all -> 0x005e, TryCatch #1 {all -> 0x005e, blocks: (B:34:0x000a, B:36:0x0018, B:38:0x001f, B:40:0x0033, B:42:0x003b, B:43:0x0041, B:44:0x0042, B:45:0x0046, B:47:0x004a, B:49:0x0050, B:39:0x0027), top: B:59:0x000a, inners: #0 }] */
    @Override // p000X.C4EC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DG0(C4K0 c4k0) {
        int i;
        C0T6.A01("HeroManager.trim", 513252421);
        if (c4k0 != null) {
            try {
                HeroPlayerSetting heroPlayerSetting = this.A0M;
                if (heroPlayerSetting.allowedMemoryTrimTypes.contains(c4k0.name())) {
                    final int i2 = (int) heroPlayerSetting.gen.memory_trim_action_mode;
                    if (i2 > 0) {
                        C0T6.A01("HeroManager.releaseResourcesSelectivelyAsync", -2085118341);
                        try {
                            A01(this).post(new Runnable() { // from class: X.RRl
                                public static final String __redex_internal_original_name = "HeroManager$$ExternalSyntheticLambda11";

                                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:3:0x000c, B:4:0x001a, B:6:0x0020, B:8:0x002b, B:10:0x002f, B:11:0x0033, B:14:0x0039, B:16:0x0042, B:15:0x003e, B:17:0x0046, B:19:0x004f, B:18:0x004b, B:20:0x0053, B:22:0x005c, B:21:0x0058, B:23:0x005f, B:24:0x0063, B:26:0x006c, B:25:0x0068, B:27:0x0070, B:28:0x0074, B:29:0x0077, B:30:0x007a, B:32:0x007e, B:35:0x0084), top: B:41:0x000c }] */
                                /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void run() {
                                    Object next;
                                    HeroPlayerSetting heroPlayerSetting2;
                                    int i3;
                                    int i4;
                                    int i5;
                                    int i6;
                                    C115635cD c115635cD = this.A01;
                                    int i7 = i2;
                                    C0T6.A01("HeroManager.releaseResourcesSelectivelyAsync.run", -989003109);
                                    try {
                                        C55046RYj c55046RYj = new C55046RYj(c115635cD, 7);
                                        Iterator<E> it = Pfo.A00.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                next = null;
                                                break;
                                            } else {
                                                next = it.next();
                                                if (((Pfo) next).value == i7) {
                                                    break;
                                                }
                                            }
                                        }
                                        Pfo pfo = (Pfo) next;
                                        if (pfo != null) {
                                            switch (pfo.ordinal()) {
                                                case 1:
                                                    C115635cD.A07(c115635cD);
                                                    c115635cD.A0G();
                                                    heroPlayerSetting2 = c115635cD.A0M;
                                                    if (heroPlayerSetting2 != null) {
                                                        boolean z = heroPlayerSetting2.enableMediaCodecReuseOptimizeLock;
                                                        C118085gw.A06.A03(z);
                                                        break;
                                                    }
                                                case 2:
                                                    C115635cD.A07(c115635cD);
                                                    break;
                                                case 3:
                                                    c115635cD.A0G();
                                                    break;
                                                case 4:
                                                    heroPlayerSetting2 = c115635cD.A0M;
                                                    if (heroPlayerSetting2 != null) {
                                                    }
                                                    break;
                                                case 5:
                                                    i3 = 2;
                                                    c55046RYj.invoke(i3);
                                                    break;
                                                case 6:
                                                    i3 = 1;
                                                    c55046RYj.invoke(i3);
                                                    break;
                                                case 7:
                                                    i4 = 2;
                                                    c55046RYj.invoke(i4);
                                                    c115635cD.A0G();
                                                    break;
                                                case 8:
                                                    i4 = 1;
                                                    c55046RYj.invoke(i4);
                                                    c115635cD.A0G();
                                                    break;
                                                case 9:
                                                    c115635cD.A0G();
                                                    heroPlayerSetting2 = c115635cD.A0M;
                                                    if (heroPlayerSetting2 != null) {
                                                    }
                                                    break;
                                                case 10:
                                                    i5 = 2;
                                                    c55046RYj.invoke(i5);
                                                    c115635cD.A0G();
                                                    heroPlayerSetting2 = c115635cD.A0M;
                                                    if (heroPlayerSetting2 != null) {
                                                    }
                                                    break;
                                                case 11:
                                                    i5 = 1;
                                                    c55046RYj.invoke(i5);
                                                    c115635cD.A0G();
                                                    heroPlayerSetting2 = c115635cD.A0M;
                                                    if (heroPlayerSetting2 != null) {
                                                    }
                                                    break;
                                                case 12:
                                                    i6 = 2;
                                                    c55046RYj.invoke(i6);
                                                    heroPlayerSetting2 = c115635cD.A0M;
                                                    if (heroPlayerSetting2 != null) {
                                                    }
                                                    break;
                                                case 13:
                                                    i6 = 1;
                                                    c55046RYj.invoke(i6);
                                                    heroPlayerSetting2 = c115635cD.A0M;
                                                    if (heroPlayerSetting2 != null) {
                                                    }
                                                    break;
                                            }
                                        }
                                        C0T6.A00(-2112207996);
                                    } catch (Throwable th) {
                                        C0T6.A00(246810177);
                                        throw th;
                                    }
                                }
                            });
                            C0T6.A00(-34604212);
                        } catch (Throwable th) {
                            C0T6.A00(863225136);
                            throw th;
                        }
                    } else {
                        A05();
                    }
                    i = 780095628;
                } else {
                    if (c4k0 == C4K0.A06 && this.A0M.releaseHeroManagerWhenLowMemInBg) {
                        A05();
                    }
                    i = 1495910994;
                }
            } catch (Throwable th2) {
                C0T6.A00(-712790160);
                throw th2;
            }
        }
        C0T6.A00(i);
    }

    public void finalize() {
        int iA03 = C0DX.A03(-1472116939);
        AbstractC116665e2.A02("HeroService destroy", C18N.A1Z());
        A05();
        C0DX.A09(-1890231419, iA03);
    }
}
