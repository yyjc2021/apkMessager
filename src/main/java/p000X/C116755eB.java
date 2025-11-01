package p000X;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.Surface;
import androidx.media3.common.util.Util;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.5eB */
/* loaded from: classes4.dex */
public final class C116755eB {
    public static final C116795eF[] A0k = {C116795eF.A02, C116795eF.A05, C116795eF.A06};
    public HandlerThread A01;
    public InterfaceC165147nR A03;
    public C54260QzE A04;
    public InterfaceC56006RuA A05;
    public C6LD A06;
    public C50994OiE A07;
    public C132136Jr A08;
    public C132016Je A09;
    public ServiceEventCallbackImpl A0A;
    public C51832P5l A0B;
    public C132746Mb A0C;
    public C132786Mf A0D;
    public InterfaceC55986Rtn A0E;
    public C6K6 A0F;
    public C52709Ps1 A0G;
    public C53751QaI A0H;
    public C6L8 A0I;
    public C6NL A0J;
    public C116265dO A0M;
    public InterfaceC55707Rn8 A0N;
    public C132176Jv A0O;
    public final Context A0P;
    public final Handler A0Q;
    public final C132076Jl A0R;
    public final C118845ii A0S;
    public final C6K2 A0T;
    public final C6K8 A0U;
    public final HeroPlayerSetting A0V;
    public final C115285bb A0W;
    public final boolean A0Y;
    public final C116795eF A0Z;
    public final C132146Js A0a;
    public final C115875cf A0b;
    public final C53571QOn A0c;
    public final QP8 A0d;
    public final R4E A0e;
    public final Map A0f;
    public final AtomicBoolean A0g;
    public final AtomicBoolean A0h;
    public final AtomicBoolean A0i;
    public final List A0X = new CopyOnWriteArrayList();
    public float A00 = 1.0f;
    public C6K1 A02 = C6K1.A03;
    public String A0K = "";
    public volatile boolean A0j = false;
    public boolean A0L = false;

    public C116755eB(Context context, Handler handler, C116265dO c116265dO, InterfaceC55707Rn8 interfaceC55707Rn8, C132146Js c132146Js, C132136Jr c132136Jr, C132016Je c132016Je, C115875cf c115875cf, C132076Jl c132076Jl, C118845ii c118845ii, C132176Jv c132176Jv, ServiceEventCallbackImpl serviceEventCallbackImpl, C53571QOn c53571QOn, C115285bb c115285bb, Map map, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicBoolean atomicBoolean3) {
        QP8 qp8;
        R4E r4e;
        C131986Jb c131986Jb;
        boolean z;
        C115905cj c115905cj;
        this.A0b = c115875cf;
        this.A0S = c118845ii;
        HeroPlayerSetting heroPlayerSetting = c115875cf.A06;
        this.A0V = heroPlayerSetting;
        this.A0P = context;
        this.A0Q = handler;
        this.A0M = c116265dO;
        this.A0f = map;
        this.A0A = serviceEventCallbackImpl;
        this.A08 = c132136Jr;
        this.A0a = c132146Js;
        this.A0N = interfaceC55707Rn8;
        this.A0O = c132176Jv;
        this.A0c = c53571QOn;
        if (heroPlayerSetting.isLiveTraceEnabled && c132016Je.A0R.A0S && (c115905cj = c115875cf.A00) != null) {
            C115945co c115945co = new C115945co(c115905cj.A01);
            qp8 = new QP8();
            this.A0d = qp8;
            r4e = new R4E(c115945co, this.A0A, c118845ii.A13, qp8);
            this.A0e = r4e;
        } else {
            qp8 = null;
            this.A0d = null;
            this.A0e = null;
            r4e = null;
        }
        this.A0T = new C6K2(c118845ii, qp8, r4e, heroPlayerSetting, heroPlayerSetting.errorRecoveryAttemptRepeatCountFlushThreshold, heroPlayerSetting.disableTextRendererOn404LoadError, heroPlayerSetting.disableTextRendererOn404InitSegmentLoadError, heroPlayerSetting.disableTextRendererOn500LoadError, heroPlayerSetting.disableTextRendererOn500InitSegmentLoadError, heroPlayerSetting.surfaceMPDFailoverImmediately, heroPlayerSetting.disableTextTrackOnMissingTextTrack);
        this.A0i = atomicBoolean;
        this.A0h = atomicBoolean3;
        A03(c132016Je, this);
        this.A0J = null;
        try {
            c131986Jb = c132016Je.A0R;
            if (c131986Jb.A0B != null) {
                this.A0J = C6K6.A06(context, c132016Je, heroPlayerSetting);
            }
        } catch (C155187Mq | IOException e) {
            ServiceEventCallbackImpl serviceEventCallbackImpl2 = this.A0A;
            c131986Jb = c132016Je.A0R;
            serviceEventCallbackImpl2.ADL(new P5R(c131986Jb.A0K, "MANIFEST", "MANIFEST_PARSE_ERROR", AbstractC10760Rg.A1C(AbstractC44809L6o.A00(15), e)));
        }
        HeroPlayerSetting heroPlayerSetting2 = this.A0V;
        if (heroPlayerSetting2.exo2ReuseManifestAfterInitialParse) {
            this.A09 = c132016Je;
        }
        this.A0U = new C6K8(c132016Je, c118845ii, this.A0F, heroPlayerSetting2, this.A0J);
        this.A0W = c115285bb;
        this.A0g = atomicBoolean2;
        this.A0R = c132076Jl;
        A06(c132016Je, this, false);
        this.A0Z = new C116795eF(2000000L, 0L);
        Random random = new Random();
        HeroPlayerSetting heroPlayerSetting3 = this.A0V;
        if (!heroPlayerSetting3.enableSecondaryChannelLoggingForLite || (heroPlayerSetting3.secondaryChannelLoggingSamplingFactor > 0 && Double.compare(random.nextDouble(), 1.0d / this.A0V.secondaryChannelLoggingSamplingFactor) >= 0)) {
            z = false;
            this.A0Y = false;
        } else {
            z = true;
            this.A0Y = true;
        }
        if (c131986Jb == null || !z) {
            return;
        }
        this.A07 = new C50994OiE();
    }

    public static long A00(C116755eB c116755eB, int i) {
        InterfaceC133076Ni interfaceC133076NiBG3 = c116755eB.A0U.A00[i].BG3();
        if (!(interfaceC133076NiBG3 instanceof C54301Qzv)) {
            return -1L;
        }
        C54301Qzv c54301Qzv = (C54301Qzv) interfaceC133076NiBG3;
        if (c54301Qzv.Acf() == Long.MIN_VALUE) {
            return c116755eB.A03.Aki();
        }
        long jAcf = c54301Qzv.Acf();
        UUID uuid = AbstractC51151Ol2.A04;
        return Util.A0C(jAcf);
    }

    public static String A01(C6NL c6nl) {
        String str;
        ArrayList arrayListA03 = C6N8.A03(c6nl);
        if (arrayListA03 == null || arrayListA03.size() != 1 || (str = ((AbstractC54000QlN) arrayListA03.get(0)).A03.A0a) == null) {
            return null;
        }
        return str;
    }

    private void A02() {
        List list;
        C132016Je c132016Je = this.A09;
        if (c132016Je == null || (list = c132016Je.A0b) == null || list.isEmpty()) {
            return;
        }
        for (C116785eE c116785eE : this.A09.A0b) {
            if (c116785eE.A01 == EnumC116775eD.A0O) {
                AbstractC116675e3.A03(c116785eE);
                return;
            }
        }
    }

    public static void A03(C132016Je c132016Je, C116755eB c116755eB) {
        InterfaceC55986Rtn c6k3;
        C53571QOn c53571QOn;
        if (c116755eB.A0V.gen.enable_preload_in_hero_manager && (c53571QOn = c116755eB.A0c) != null) {
            C52709Ps1 c52709Ps1 = null;
            if (!c132016Je.A01()) {
                String strA00 = C132016Je.A00(c132016Je, c53571QOn.A07);
                synchronized (c53571QOn.A08) {
                    LruCache lruCache = c53571QOn.A06;
                    if (lruCache != null) {
                        lruCache.put(c132016Je.A0R.A0K, "");
                    }
                    LruCache lruCache2 = c53571QOn.A05;
                    if (lruCache2.get(strA00) != null) {
                        c52709Ps1 = (C52709Ps1) lruCache2.get(strA00);
                        c52709Ps1.A00 = SystemClock.elapsedRealtime();
                    }
                }
            }
            c116755eB.A0G = c52709Ps1;
            if (c52709Ps1 != null) {
                C52539Pp8 c52539Pp8 = c52709Ps1.A05;
                if (c52539Pp8 != null) {
                    c52539Pp8.A02 = false;
                }
                AbstractC116665e2.A02("Leveraging Preloaded Media Source with key: %s", c52709Ps1.A08);
                R9Z r9z = new R9Z(c116755eB.A0G);
                c116755eB.A0E = r9z;
                r9z.D0K(c116755eB.A0i.get());
            }
            Context context = c116755eB.A0P;
            Map map = c116755eB.A0f;
            ServiceEventCallbackImpl serviceEventCallbackImpl = c116755eB.A0A;
            Handler handler = c116755eB.A0Q;
            C118845ii c118845ii = c116755eB.A0S;
            InterfaceC55986Rtn interfaceC55986Rtn = c116755eB.A0E;
            c116755eB.A0F = new C6K6(context, handler, c132016Je, c116755eB.A0b, c118845ii, c116755eB.A0O, serviceEventCallbackImpl, interfaceC55986Rtn, c116755eB.A0d, c116755eB.A0e, map);
            c116755eB.A0H = interfaceC55986Rtn.B9O();
        }
        c116755eB.A0G = null;
        if (c132016Je.A0R.A08 == EnumC131996Jc.HLS) {
            c6k3 = new R9Y();
        } else {
            boolean zA01 = c132016Je.A01();
            Context context2 = c116755eB.A0P;
            if (zA01) {
                Map map2 = c116755eB.A0f;
                ServiceEventCallbackImpl serviceEventCallbackImpl2 = c116755eB.A0A;
                C116265dO c116265dO = c116755eB.A0M;
                Handler handler2 = c116755eB.A0Q;
                C54514R9b c54514R9b = new C54514R9b(c116755eB);
                AtomicBoolean atomicBoolean = c116755eB.A0i;
                AtomicBoolean atomicBoolean2 = c116755eB.A0h;
                R4E r4e = c116755eB.A0e;
                c6k3 = new C54513R9a(context2, handler2, c116265dO, c116755eB.A0N, c116755eB.A0a, c116755eB.A0b, serviceEventCallbackImpl2, r4e, c54514R9b, map2, atomicBoolean, atomicBoolean2);
            } else {
                Map map3 = c116755eB.A0f;
                ServiceEventCallbackImpl serviceEventCallbackImpl3 = c116755eB.A0A;
                c6k3 = new C6K3(context2, c116755eB.A0M, c116755eB.A0N, c116755eB.A0b, serviceEventCallbackImpl3, map3, c116755eB.A0i, c116755eB.A0h);
            }
        }
        c116755eB.A0E = c6k3;
        Context context3 = c116755eB.A0P;
        Map map4 = c116755eB.A0f;
        ServiceEventCallbackImpl serviceEventCallbackImpl4 = c116755eB.A0A;
        Handler handler3 = c116755eB.A0Q;
        C118845ii c118845ii2 = c116755eB.A0S;
        InterfaceC55986Rtn interfaceC55986Rtn2 = c116755eB.A0E;
        c116755eB.A0F = new C6K6(context3, handler3, c132016Je, c116755eB.A0b, c118845ii2, c116755eB.A0O, serviceEventCallbackImpl4, interfaceC55986Rtn2, c116755eB.A0d, c116755eB.A0e, map4);
        c116755eB.A0H = interfaceC55986Rtn2.B9O();
    }

    public static void A04(C132016Je c132016Je, C116755eB c116755eB, boolean z) {
        C6L8 c6l8;
        InterfaceC164887mv interfaceC164887mvAwc = c116755eB.A0E.Awc(c132016Je, c116755eB.A0W, c116755eB.A0i, c116755eB.A0g, c132016Je.A0y);
        if (!z && (c6l8 = c116755eB.A0I) != null) {
            c6l8.A03 = C0RG.A00;
            c6l8.A00 = interfaceC164887mvAwc;
            return;
        }
        C118845ii c118845ii = c116755eB.A0S;
        HeroPlayerSetting heroPlayerSetting = c116755eB.A0V;
        C6L8 c6l82 = new C6L8();
        c6l82.A03 = C0RG.A00;
        c6l82.A04 = true;
        c6l82.A00 = interfaceC164887mvAwc;
        c6l82.A01 = c118845ii;
        c6l82.A02 = heroPlayerSetting;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c116755eB.A0I = c6l82;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(C132016Je c132016Je, C116755eB c116755eB, boolean z) {
        C6LD c6lj;
        C52709Ps1 c52709Ps1;
        C6LD c6ld;
        C6NL c6nl = c116755eB.A0J;
        if (!z && (c6ld = c116755eB.A06) != null) {
            HeroPlayerSetting heroPlayerSetting = c116755eB.A0V;
            C118845ii c118845ii = c116755eB.A0S;
            C6K6 c6k6 = c116755eB.A0F;
            C50939OhL c50939OhL = new C50939OhL(3);
            if (c6ld instanceof C6LJ) {
                InterfaceC55609RlW interfaceC55609RlWA0C = c6k6.A0C(c132016Je, c6nl);
                C6LI c6li = new C6LI();
                c6li.A00 = interfaceC55609RlWA0C;
                ((C6LJ) c6ld).A00.A00 = c6li;
            }
            c6ld.A08(C6L9.A00(c50939OhL, c132016Je, c118845ii, heroPlayerSetting, c6nl));
            return;
        }
        HeroPlayerSetting heroPlayerSetting2 = c116755eB.A0V;
        if (!heroPlayerSetting2.gen.reuse_preload_track_selector || (c52709Ps1 = c116755eB.A0G) == null) {
            C118845ii c118845ii2 = c116755eB.A0S;
            C6K6 c6k62 = c116755eB.A0F;
            C6LC c6lcA00 = C6L9.A00(new C50939OhL(3), c132016Je, c118845ii2, heroPlayerSetting2, c6nl);
            AbstractC40221pF abstractC40221pF = C6LD.A08;
            C6LA c6la = new C6LA(c6lcA00);
            InterfaceC55609RlW interfaceC55609RlWA0C2 = c6k62.A0C(c132016Je, c6nl);
            C6LI c6li2 = new C6LI();
            c6li2.A00 = interfaceC55609RlWA0C2;
            if (heroPlayerSetting2.exceedRendererCapabilitiesIfAllFilteredOut) {
                boolean z2 = heroPlayerSetting2.gen.exceeds_capabilities_if_all_filtered_refactor;
                c6lj = new C6LJ(c6la, c6li2, z2, c132016Je.A0n);
            }
        } else {
            C7B9 c7b9 = c52709Ps1.A04;
            if (c7b9 instanceof C6LD) {
                c6lj = (C6LD) c7b9;
            }
        }
        c116755eB.A06 = c6lj;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r39v0 X.5eB) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A06(C132016Je c132016Je, final C116755eB c116755eB, boolean z) {
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        C51415Osw c51415Osw;
        String str;
        HandlerThread handlerThread;
        synchronized (c116755eB) {
            A04(c132016Je, c116755eB, true);
            A05(c132016Je, c116755eB, true);
            HeroPlayerSetting heroPlayerSetting = c116755eB.A0V;
            C115275bZ c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
            if (c115275bZ == null) {
                z2 = false;
                i = 0;
                z3 = true;
            } else if (!c115275bZ.enableExoPlayerV2) {
                z2 = heroPlayerSetting.gen.enable_exoplayer_v2_2;
                i = c115275bZ.microStallThresholdMsToUseMinBuffer;
                if (i == 0) {
                    i = heroPlayerSetting.microStallThresholdMsToUseMinBuffer;
                } else if (i <= 0) {
                    i = -1;
                }
                z3 = c115275bZ.useLazyMediaSourcePreparation;
            }
            boolean z6 = heroPlayerSetting.improveLooping;
            if (heroPlayerSetting.enableExoPlayerV2Vod) {
                z4 = c132016Je.A01() ? false : true;
            }
            if (z2 || c132016Je.A0i) {
                z5 = true;
            } else {
                z5 = false;
                if (z4) {
                }
            }
            c116755eB.A0L = z5;
            C115445br c115445br = heroPlayerSetting.gen;
            long j = (c115445br.enable_stream_error_handling_backtest || c115445br.enable_stream_error_handling_migration) ? -1L : c132016Je.A01() ? heroPlayerSetting.ignoreLiveStreamErrorsTimeoutMs : heroPlayerSetting.ignoreStreamErrorsTimeoutMs;
            boolean z7 = c115445br.enable_m3m_live_relative_time_migration ? true : heroPlayerSetting.useThreadSafeStandaloneClock;
            if (z5) {
                AbstractC116665e2.A02("Leveraging ExoPlayerImpl v2 (2.18.6)", new Object[0]);
                Context context = c116755eB.A0P;
                InterfaceC55598RlL interfaceC55598RlL = new InterfaceC55598RlL() { // from class: X.6LK
                    @Override // p000X.InterfaceC55598RlL
                    public final InterfaceC56110RwA[] ALb(Handler handler, InterfaceC164977n4 interfaceC164977n4) {
                        return this.A00.A0U.A00;
                    }
                };
                C6LL c6ll = C6LL.A00;
                C6LD c6ld = c116755eB.A06;
                C6L8 c6l8 = c116755eB.A0I;
                InterfaceC56114RwE interfaceC56114RwEAb5 = c116755eB.A0E.Ab5();
                C115445br c115445br2 = heroPlayerSetting.gen;
                Object c6lo = (c115445br2.enable_exo_playback_stats || c115445br2.enable_exo_playback_stats_on_demand || !c115445br2.use_dummy_exo_analytics_collector) ? new C6LO(InterfaceC111315Jt.A00) : new C158307bc();
                Looper looper = null;
                C56264RzG c56264RzG = new C56264RzG(interfaceC55598RlL, 2);
                C56264RzG c56264RzG2 = new C56264RzG(c6ll, 3);
                C56264RzG c56264RzG3 = new C56264RzG(c6ld, 4);
                C56264RzG c56264RzG4 = new C56264RzG(c6l8, 5);
                C56264RzG c56264RzG5 = new C56264RzG(interfaceC56114RwEAb5, 6);
                C51006OiQ c51006OiQ = new C51006OiQ(c6lo, 0);
                AbstractC116205dI.A01(context);
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    looperMyLooper = Looper.getMainLooper();
                }
                C132346Kn c132346Kn = C132346Kn.A02;
                C116795eF c116795eF = C116795eF.A03;
                C132556Li c132556Li = C132556Li.A01;
                InterfaceC132566Lj c54250Qz2 = InterfaceC132566Lj.A00;
                InterfaceC111315Jt interfaceC111315Jt = InterfaceC111315Jt.A00;
                c116755eB.A02();
                C115275bZ c115275bZ2 = heroPlayerSetting.exoPlayerUpgradeSetting;
                if (!c115275bZ2.disableExoLiveSpeedPlaybackControl) {
                    c54250Qz2 = new C54250Qz2();
                }
                int i2 = c115275bZ2.skipChangeFrameRateStrategy ? Integer.MIN_VALUE : 0;
                if (TextUtils.isEmpty(heroPlayerSetting.gen.smart_exo_thread_json_config)) {
                    C52709Ps1 c52709Ps1 = c116755eB.A0G;
                    if (c52709Ps1 != null) {
                        HandlerThread handlerThread2 = c52709Ps1.A01;
                        c116755eB.A01 = handlerThread2;
                        if (handlerThread2 != null && handlerThread2.isAlive()) {
                            int threadId = c116755eB.A01.getThreadId();
                            if (threadId != -1) {
                                AbstractC13400bm.A01(threadId, -16, -533988417);
                            }
                            looper = c116755eB.A0G.A02;
                        } else if (heroPlayerSetting.gen.start_new_thread_on_invalid_preload_thread) {
                            HandlerThread handlerThread3 = new HandlerThread("ExoPlayer:Playback", -16);
                            AbstractC11190Tg.A00(handlerThread3);
                            c116755eB.A01 = handlerThread3;
                            handlerThread3.start();
                            looper = c116755eB.A01.getLooper();
                        } else {
                            looper = c116755eB.A0G.A02;
                        }
                    }
                } else {
                    String str2 = heroPlayerSetting.gen.smart_exo_thread_json_config;
                    HandlerThread handlerThread4 = c116755eB.A01;
                    if (handlerThread4 == null || !handlerThread4.isAlive()) {
                        EnumC116775eD enumC116775eD = EnumC116775eD.A0H;
                        C132016Je c132016Je2 = c116755eB.A09;
                        int iA02 = AbstractC116675e3.A02(enumC116775eD, str2, c132016Je2 != null ? c132016Je2.A0X : "", false);
                        C52709Ps1 c52709Ps12 = c116755eB.A0G;
                        if (c52709Ps12 == null || (handlerThread = c52709Ps12.A01) == null || !handlerThread.isAlive()) {
                            if (iA02 == -2147483647) {
                                iA02 = -16;
                            }
                            HandlerThread handlerThreadA08 = AbstractC93744aC.A08("ExoPlayer:Playback", iA02);
                            c116755eB.A01 = handlerThreadA08;
                            handlerThreadA08.start();
                            looper = c116755eB.A01.getLooper();
                        } else {
                            HandlerThread handlerThread5 = c116755eB.A0G.A01;
                            c116755eB.A01 = handlerThread5;
                            int threadId2 = handlerThread5.getThreadId();
                            if (threadId2 != -1) {
                                if (iA02 == -2147483647) {
                                    iA02 = -16;
                                }
                                AbstractC13400bm.A01(threadId2, iA02, 871811591);
                            }
                            looper = c116755eB.A0G.A02;
                        }
                    } else {
                        looper = c116755eB.A01.getLooper();
                    }
                }
                String strA0W = AbstractC10760Rg.A0W("playerId=", c116755eB.A0S.A0y);
                C131986Jb c131986Jb = c132016Je.A0R;
                if (c131986Jb != null && (str = c131986Jb.A0K) != null) {
                    strA0W = AbstractC10760Rg.A0k(strA0W, "::videoId=", str);
                }
                C132586Ll c132586Ll = new C132586Ll(context, looperMyLooper, looper, c132346Kn, interfaceC111315Jt, c54250Qz2, c132556Li, c116795eF, c51006OiQ, c56264RzG5, c56264RzG4, c56264RzG2, c56264RzG, c56264RzG3, strA0W, i, i2, j, heroPlayerSetting.gen.enable_dynamic_scheduling_in_exo, z7, z3);
                c116755eB.A03 = c132586Ll;
                c51415Osw = c132586Ll;
                if (heroPlayerSetting.exoPlayerUpgradeSetting.disableVerifyApplicationThread) {
                    c132586Ll.A0M = false;
                    c132586Ll.A0j.A00 = false;
                    InterfaceC165137nQ interfaceC165137nQ = c132586Ll.A0o;
                    c51415Osw = c132586Ll;
                    if (interfaceC165137nQ instanceof C6LO) {
                        ((C6LO) interfaceC165137nQ).A00.A00 = false;
                        c51415Osw = c132586Ll;
                    }
                }
            } else {
                AbstractC116665e2.A02("Leveraging ExoPlayerImpl v1", new Object[0]);
                Context context2 = c116755eB.A0P;
                C56264RzG c56264RzG6 = new C56264RzG(context2, 7);
                AbstractC116205dI.A01(context2);
                if (Looper.myLooper() == null) {
                    Looper.getMainLooper();
                }
                C132556Li c132556Li2 = C132556Li.A01;
                InterfaceC111315Jt interfaceC111315Jt2 = InterfaceC111315Jt.A00;
                C56264RzG c56264RzG7 = new C56264RzG(new InterfaceC55598RlL() { // from class: X.QzC
                    @Override // p000X.InterfaceC55598RlL
                    public final InterfaceC56110RwA[] ALb(Handler handler, InterfaceC164977n4 interfaceC164977n4) {
                        return this.A00.A0U.A00;
                    }
                }, 1);
                C6LD c6ld2 = c116755eB.A06;
                AbstractC116205dI.A01(c6ld2);
                C56264RzG c56264RzG8 = new C56264RzG(c6ld2, 8);
                C6L8 c6l82 = c116755eB.A0I;
                AbstractC116205dI.A01(c6l82);
                C56264RzG c56264RzG9 = new C56264RzG(c6l82, 0);
                boolean z8 = heroPlayerSetting.checkReadToEndBeforeUpdatingFinalState;
                boolean z9 = heroPlayerSetting.continueLoadingOnSeekbarExo2;
                boolean z10 = heroPlayerSetting.reportUnexpectedStopLoading;
                boolean z11 = heroPlayerSetting.callbackFirstCaughtStreamError;
                boolean z12 = heroPlayerSetting.useMultiPeriodBufferCalculation;
                boolean z13 = heroPlayerSetting.preventTextRendererDelay;
                boolean z14 = heroPlayerSetting.fixPeriodTransitionWithNonZeroStartPosition;
                boolean z15 = heroPlayerSetting.exoPlayerUpgrade218verifyApplicationThread;
                c116755eB.A02();
                C51415Osw c51415Osw2 = new C51415Osw(interfaceC111315Jt2, c56264RzG6, c56264RzG9, c56264RzG7, c56264RzG8, j, z9, z11, z8, z15, z14, z6, z13, z10, z12, z7);
                c116755eB.A03 = c51415Osw2;
                c51415Osw = c51415Osw2;
            }
            if (c132016Je.A1B) {
                c51415Osw.D6X();
            }
            if (z) {
                c116755eB.A03.A6F(c116755eB.A0D);
            }
            C115445br c115445br3 = heroPlayerSetting.gen;
            if (c115445br3.enable_exo_playback_stats || c115445br3.enable_exo_playback_stats_on_demand) {
                C54260QzE c54260QzE = new C54260QzE(new InterfaceC161197gj() { // from class: X.7bd
                }, c115445br3.enable_exo_playback_stats_history);
                c116755eB.A03.A5I(c54260QzE);
                c116755eB.A04 = c54260QzE;
            }
            c116755eB.A0C = new C132746Mb();
            if (heroPlayerSetting.gen.enable_scrubbing_mode) {
                c116755eB.A03.D6G(new InterfaceC161827hk() { // from class: X.6Md
                    @Override // p000X.InterfaceC161827hk
                    public void Cda(MediaFormat mediaFormat, C132756Mc c132756Mc, long j2, long j3) {
                        C50994OiE c50994OiE;
                        C116755eB c116755eB2 = this.A00;
                        C132746Mb c132746Mb = c116755eB2.A0C;
                        synchronized (c132746Mb) {
                            long[] jArr = c132746Mb.A02;
                            int i3 = c132746Mb.A00;
                            jArr[i3] = j2;
                            c132746Mb.A01[i3] = j3;
                            c132746Mb.A03[i3] = c132756Mc;
                            c132746Mb.A00 = i3 + 1;
                            c132746Mb.A00 = i3 % 30;
                        }
                        C132016Je c132016Je3 = c116755eB2.A09;
                        if (c132016Je3 == null || c132016Je3.A0R == null) {
                            return;
                        }
                        if (c116755eB2.A0Y && (c50994OiE = c116755eB2.A07) != null) {
                            long j4 = j2 / 1000;
                            c50994OiE.A00(new C53492QJz(j4, j4, System.currentTimeMillis()));
                        }
                        if (!c116755eB2.A0V.enableExoPlayerViperLogging || c116755eB2.A09.A0R.A0K == null) {
                            return;
                        }
                        long j5 = j2 / 1000;
                        Iterator it = c116755eB2.A0X.iterator();
                        while (it.hasNext()) {
                            ((C132776Me) it.next()).A00.A13.C6v(c116755eB2.A09.A0R.A0K, j5);
                        }
                    }
                });
            } else {
                C6MZ c6mzAL6 = c116755eB.A03.AL6(c116755eB.A0U.A00[0]);
                c6mzAL6.A02(7);
                c6mzAL6.A03(new InterfaceC161827hk() { // from class: X.6Md
                    @Override // p000X.InterfaceC161827hk
                    public void Cda(MediaFormat mediaFormat, C132756Mc c132756Mc, long j2, long j3) {
                        C50994OiE c50994OiE;
                        C116755eB c116755eB2 = this.A00;
                        C132746Mb c132746Mb = c116755eB2.A0C;
                        synchronized (c132746Mb) {
                            long[] jArr = c132746Mb.A02;
                            int i3 = c132746Mb.A00;
                            jArr[i3] = j2;
                            c132746Mb.A01[i3] = j3;
                            c132746Mb.A03[i3] = c132756Mc;
                            c132746Mb.A00 = i3 + 1;
                            c132746Mb.A00 = i3 % 30;
                        }
                        C132016Je c132016Je3 = c116755eB2.A09;
                        if (c132016Je3 == null || c132016Je3.A0R == null) {
                            return;
                        }
                        if (c116755eB2.A0Y && (c50994OiE = c116755eB2.A07) != null) {
                            long j4 = j2 / 1000;
                            c50994OiE.A00(new C53492QJz(j4, j4, System.currentTimeMillis()));
                        }
                        if (!c116755eB2.A0V.enableExoPlayerViperLogging || c116755eB2.A09.A0R.A0K == null) {
                            return;
                        }
                        long j5 = j2 / 1000;
                        Iterator it = c116755eB2.A0X.iterator();
                        while (it.hasNext()) {
                            ((C132776Me) it.next()).A00.A13.C6v(c116755eB2.A09.A0R.A0K, j5);
                        }
                    }
                });
                c6mzAL6.A01();
            }
        }
    }

    public static void A07(final C116755eB c116755eB) {
        int i = c116755eB.A0V.playbackAboutToFinishCallbackTriggeringRemainingDuration;
        if (i <= 0) {
            i = 2000;
        }
        long jAki = c116755eB.A03.Aki() - i;
        if (jAki > c116755eB.A03.Aki()) {
            jAki = c116755eB.A03.Aki() / 2;
        }
        C6MZ c6mzAL6 = c116755eB.A03.AL6(new InterfaceC55597RlK() { // from class: X.6PX
            @Override // p000X.InterfaceC55597RlK
            public void BQT(int i2, Object obj) {
                Iterator it = this.A00.A0X.iterator();
                while (it.hasNext()) {
                    ((C132776Me) it.next()).A00.A13.CKU();
                }
            }
        });
        boolean z = !c6mzAL6.A07;
        if (!z) {
            AbstractC116205dI.A06(z);
            throw C0RU.createAndThrow();
        }
        c6mzAL6.A02 = jAki;
        c6mzAL6.A01();
    }

    public static void A08(C116755eB c116755eB, long j) {
        C132016Je c132016Je;
        HeroPlayerSetting heroPlayerSetting = c116755eB.A0V;
        if ((!heroPlayerSetting.isExo2UseAbsolutePosition || (heroPlayerSetting.shouldExcludeAbsolutePositionForClippingMediaSource && (c132016Je = c116755eB.A09) != null && (c132016Je.A04 != -1 || c132016Je.A03 != -1))) && heroPlayerSetting.enableBackwardJumpSeekKeyframeSync) {
            boolean zA1T = C18O.A1T((c116755eB.A03.Aho() > j ? 1 : (c116755eB.A03.Aho() == j ? 0 : -1)));
            long jAbs = Math.abs(c116755eB.A03.Aho() - j);
            boolean z = jAbs > ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS && jAbs < 12000;
            int i = heroPlayerSetting.seekParameterOptionIndex;
            if (i >= 0) {
                C116795eF[] c116795eFArr = A0k;
                if (i < 3 && zA1T && z) {
                    c116755eB.A03.D4R(c116795eFArr[i]);
                }
            }
        }
        c116755eB.A03.CuY(j);
    }

    public static void A09(String str) {
        try {
            try {
                C116805eG.A04(str, false, false);
            } catch (C52280Pjn e) {
                AbstractC116545dq.A05("MediaCodecUtil", "Codec warming failed", e);
            }
        } catch (UnsatisfiedLinkError unused) {
            AbstractC116665e2.A02("Codec warming failed with UnsatisfiedLinkError", new Object[0]);
        }
    }

    public static boolean A0A(C116755eB c116755eB, int i) {
        int iBFJ = c116755eB.A0U.A00[i].BFJ();
        return iBFJ == 1 || iBFJ == 2;
    }

    public int A0B(int i) {
        return this.A06.A07().A01.get(i) ? -1 : 0;
    }

    public long A0C() {
        C53751QaI c53751QaI = this.A0H;
        if (c53751QaI == null) {
            return this.A03.B9N();
        }
        System.out.println(AbstractC10760Rg.A0j("ExoPlayerImpl newLiveTime ", " oldLiveTime ", c53751QaI.A00(), this.A03.B9N()));
        return AbstractC93734aB.A07(this.A0H.A00());
    }

    public C53877Qho A0D() {
        String str;
        C54047Qn2 c54047Qn2;
        C54260QzE c54260QzE = this.A04;
        if (c54260QzE == null) {
            return null;
        }
        C6N9 c6n9 = (C6N9) c54260QzE.A0B;
        synchronized (c6n9) {
            str = c6n9.A03;
        }
        if (str == null || (c54047Qn2 = (C54047Qn2) c54260QzE.A0C.get(str)) == null) {
            return null;
        }
        return c54047Qn2.A07(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0E() {
        boolean z;
        InterfaceC165147nR interfaceC165147nR;
        InterfaceC56006RuA c51453Ota;
        if (this.A05 != null) {
            if (!this.A09.A0d.isEmpty()) {
                this.A03.D6E(AnonymousClass001.A0v(this.A09.A0d));
            }
            C132016Je c132016Je = this.A09;
            int i = c132016Je.A04;
            if (i == -1) {
                z = c132016Je.A03 != -1;
            }
            if (z) {
                long j = i != -1 ? i * 1000 : 0L;
                int i2 = c132016Je.A03;
                long j2 = i2 != -1 ? i2 * 1000 : -9223372036854775807L;
                interfaceC165147nR = this.A03;
                c51453Ota = new C51453Ota(this.A05, j, j2);
            } else {
                interfaceC165147nR = this.A03;
                c51453Ota = this.A05;
            }
            interfaceC165147nR.Cib(c51453Ota, true);
        }
    }

    public void A0F(float f) {
        C6K1 c6k1 = new C6K1(f, this.A02.A00);
        this.A03.D2u(c6k1);
        C53751QaI c53751QaI = this.A0H;
        if (c53751QaI != null) {
            c53751QaI.A02(c6k1);
        }
        this.A02 = c6k1;
    }

    public void A0G(float f) {
        C6MZ c6mzAL6 = this.A03.AL6(this.A0U.A00[1]);
        c6mzAL6.A02(2);
        c6mzAL6.A03(Float.valueOf(f));
        c6mzAL6.A01();
    }

    public void A0H(int i, int i2) {
        C6LC c6lc = new C6LC(this.A06.A07());
        c6lc.A07(i, AnonymousClass001.A1P(i2, -1));
        this.A06.A08(c6lc);
    }

    public void A0I(long j, boolean z) {
        InterfaceC165147nR interfaceC165147nR;
        C116795eF c116795eF;
        if (!z) {
            C132016Je c132016Je = this.A09;
            if (c132016Je != null && (c132016Je.A15 || (c132016Je.A0R.A04() && !this.A0V.skipAV1PreviousKeyFrameSeek))) {
                interfaceC165147nR = this.A03;
                c116795eF = C116795eF.A06;
            }
            this.A03.CuY(j);
        }
        interfaceC165147nR = this.A03;
        c116795eF = C116795eF.A04;
        interfaceC165147nR.D4R(c116795eF);
        this.A03.CuY(j);
    }

    public void A0J(long j, boolean z) {
        InterfaceC165147nR interfaceC165147nR;
        C116795eF c116795eF;
        C132016Je c132016Je = this.A09;
        if (c132016Je == null || (!c132016Je.A15 && ((!c132016Je.A0R.A04() || this.A0V.skipAV1PreviousKeyFrameSeek) && !(this.A0V.isFeedVideoScrubberEnabled && (AbstractC57752iI.A00(this.A09.A0R.A0C, "feed_timeline") || AbstractC57752iI.A00(this.A09.A0R.A0C, "feed_contextual_chain") || AbstractC57752iI.A00(this.A09.A0R.A0C, "feed_contextual_self_profile")))))) {
            interfaceC165147nR = this.A03;
            c116795eF = z ? this.A0Z : C116795eF.A03;
        } else {
            interfaceC165147nR = this.A03;
            c116795eF = C116795eF.A06;
        }
        interfaceC165147nR.D4R(c116795eF);
        A08(this, j);
    }

    public void A0K(Surface surface, boolean z) {
        C6MZ c6mzAL6 = this.A03.AL6(this.A0U.A00[0]);
        c6mzAL6.A02(1);
        c6mzAL6.A03(surface);
        c6mzAL6.A01();
        if (z) {
            try {
                synchronized (c6mzAL6) {
                    boolean z2 = c6mzAL6.A07;
                    if (!z2) {
                        AbstractC116205dI.A06(z2);
                    } else if (c6mzAL6.A03.getThread() == Thread.currentThread()) {
                        AbstractC116205dI.A06(false);
                    } else {
                        while (!c6mzAL6.A06) {
                            c6mzAL6.wait();
                        }
                    }
                    throw C0RU.createAndThrow();
                }
            } catch (InterruptedException unused) {
                AnonymousClass001.A16();
            }
        }
    }

    public void A0L(boolean z) {
        Handler handler;
        this.A03.D2s(z);
        InterfaceC56006RuA interfaceC56006RuA = this.A05;
        if (interfaceC56006RuA instanceof C51450OtX) {
            C51450OtX c51450OtX = (C51450OtX) interfaceC56006RuA;
            c51450OtX.A0K = z;
            C7ZD c7zd = c51450OtX.A0T;
            long j = c7zd.A0E;
            if (j <= 0 || (handler = c51450OtX.A08) == null) {
                return;
            }
            Runnable runnable = c51450OtX.A0W;
            if (!z) {
                handler.postDelayed(runnable, j);
                return;
            }
            handler.removeCallbacks(runnable);
            if (!c7zd.A0m || c51450OtX.A0H) {
                RUN run = c51450OtX.A0U;
                run.A00 = "on_play_when_ready_changed";
                c51450OtX.A08.post(run);
            }
        }
    }
}
