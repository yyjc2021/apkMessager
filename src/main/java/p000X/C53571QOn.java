package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.LruCache;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.google.common.base.Preconditions;
import com.google.common.base.Suppliers$NonSerializableMemoizingSupplier;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.QOn */
/* loaded from: classes10.dex */
public final class C53571QOn {
    public Handler A00;
    public C116265dO A01;
    public C53929Qj8 A02;
    public final Context A04;
    public final LruCache A05;
    public final LruCache A06;
    public final HeroPlayerSetting A07;
    public final Map A09;
    public final AtomicBoolean A0A;
    public final AtomicReference A0B;
    public final InterfaceC55520Rjl A0C;
    public final InterfaceC56068RvI A0D;
    public final C115635cD A0E;
    public volatile C115875cf A0F;
    public int A03 = 0;
    public final Object A08 = AnonymousClass001.A0S();

    public C53571QOn(Context context, Handler handler, C116265dO c116265dO, C115635cD c115635cD, C115875cf c115875cf, HeroPlayerSetting heroPlayerSetting, Map map, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        this.A0A = atomicBoolean;
        this.A0F = c115875cf;
        this.A09 = map;
        this.A00 = handler;
        this.A01 = c116265dO;
        this.A04 = context;
        this.A0B = atomicReference;
        this.A07 = heroPlayerSetting;
        R00 r00 = new R00(this);
        this.A0C = r00;
        this.A0E = c115635cD;
        if (heroPlayerSetting.gen.disable_preload_on_hardware_stress) {
            AbstractC51026Oik abstractC51026Oik = c115875cf.A04;
            this.A0D = abstractC51026Oik != null ? abstractC51026Oik.A03() : null;
        }
        this.A05 = new C51371Orr(this, (int) heroPlayerSetting.gen.preload_max_window_size);
        long j = heroPlayerSetting.gen.preload_used_by_player_cache_size;
        if (j > 0) {
            this.A06 = new LruCache((int) j);
        }
        Suppliers$NonSerializableMemoizingSupplier suppliers$NonSerializableMemoizingSupplier = new Suppliers$NonSerializableMemoizingSupplier(new RE8(context, 3));
        C7ZO c7zo = new C7ZO();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C55010RWw c55010RWw = new C55010RWw();
        C6LL c6ll = (C6LL) suppliers$NonSerializableMemoizingSupplier.get();
        C53929Qj8 c53929Qj8 = new C53929Qj8();
        c53929Qj8.A09 = AnonymousClass001.A0S();
        Looper looperMyLooper = Looper.myLooper();
        Handler handler2 = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        c53929Qj8.A00 = handler2;
        c53929Qj8.A0B = c55010RWw;
        c53929Qj8.A06 = r00;
        c53929Qj8.A04 = c6ll;
        c53929Qj8.A02 = new C6LQ(handler2.getLooper(), InterfaceC111315Jt.A00, new InterfaceC161717hZ() { // from class: X.Qyi
            @Override // p000X.InterfaceC161717hZ
            public final void BUm(C132696Lw c132696Lw, Object obj) {
            }
        });
        c53929Qj8.A0C = AnonymousClass001.A0w();
        c53929Qj8.A0D = new PriorityQueue();
        c53929Qj8.A05 = null;
        c53929Qj8.A03 = c7zo;
        c53929Qj8.A01 = new Handler(c7zo.A00(), null);
        c53929Qj8.A08 = heroPlayerSetting;
        c53929Qj8.A07 = c115635cD;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c53929Qj8;
    }

    /* JADX WARN: Removed duplicated region for block: B:234:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04d5 A[Catch: all -> 0x04e5, TryCatch #1 {, blocks: (B:275:0x0333, B:277:0x036b, B:279:0x0387, B:281:0x03de, B:283:0x03e2, B:285:0x03ea, B:289:0x03ff, B:288:0x03f7, B:290:0x0412, B:291:0x0414, B:299:0x0434, B:303:0x0446, B:305:0x044e, B:311:0x04dc, B:312:0x04e3, B:302:0x043e, B:309:0x04d4, B:310:0x04d5, B:292:0x0415, B:293:0x0423, B:295:0x0429, B:297:0x042f, B:298:0x0433), top: B:323:0x0333, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(final C132016Je c132016Je) {
        C132086Jm c132086Jm;
        C132156Jt c132156Jt;
        boolean z;
        InterfaceC55986Rtn c6k3;
        boolean z2;
        C6L5 c6l5;
        InterfaceC56068RvI interfaceC56068RvI;
        C52539Pp8 c52539Pp8 = null;
        if (c132016Je.A01()) {
            return;
        }
        C131986Jb c131986Jb = c132016Je.A0R;
        EnumC131996Jc enumC131996Jc = c131986Jb.A08;
        EnumC131996Jc enumC131996Jc2 = EnumC131996Jc.HLS;
        if (enumC131996Jc == enumC131996Jc2 || c132016Je.A0m) {
            return;
        }
        HeroPlayerSetting heroPlayerSetting = this.A07;
        String strA00 = C132016Je.A00(c132016Je, heroPlayerSetting);
        Object obj = this.A08;
        synchronized (obj) {
            LruCache lruCache = this.A06;
            if (lruCache == null || lruCache.get(strA00) == null) {
                LruCache lruCache2 = this.A05;
                if (lruCache2.get(strA00) == null) {
                    C115445br c115445br = heroPlayerSetting.gen;
                    if (c115445br.disable_preload_low_memory) {
                        double dA01 = AbstractC50863Ofy.A01(AbstractC116675e3.A0D.invoke());
                        c115445br = heroPlayerSetting.gen;
                        if (dA01 < c115445br.preload_memory_threshold) {
                            return;
                        }
                    }
                    if (c115445br.disable_preload_on_memory_red) {
                        EnumC116775eD enumC116775eD = EnumC116775eD.A0D;
                        C116785eE c116785eE = AbstractC116675e3.A0A;
                        if (enumC116775eD == c116785eE.A01 && AbstractC116675e3.A03(c116785eE) > 0) {
                            return;
                        }
                    }
                    if (heroPlayerSetting.gen.disable_preload_on_hardware_stress && (interfaceC56068RvI = this.A0D) != null && interfaceC56068RvI.BWT(this.A00, heroPlayerSetting)) {
                        return;
                    }
                    if (heroPlayerSetting.gen.disable_preload_on_startup && this.A0F.A04 != null) {
                        this.A0F.A04.A0B();
                        return;
                    }
                    C53929Qj8 c53929Qj8 = this.A02;
                    if (c53929Qj8.A06()) {
                        AtomicReference atomicReferenceA19 = AbstractC50863Ofy.A19(new R9R());
                        R9S r9s = new R9S();
                        r9s.A00 = atomicReferenceA19;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AtomicBoolean atomicBooleanA1K = AbstractC36435HSq.A1K(true);
                        C51828P5h c51828P5h = new C51828P5h();
                        if (heroPlayerSetting.gen.enable_player_warning_logging_via_hero_listener) {
                            c132086Jm = new C132086Jm();
                            c132086Jm.A01 = r9s;
                            c132086Jm.A00 = c51828P5h;
                        } else {
                            c132086Jm = null;
                        }
                        ServiceEventCallbackImpl serviceEventCallbackImpl = new ServiceEventCallbackImpl(this.A0F.A02, c132086Jm, this.A0F.A06.mEventLogSetting, c132016Je.A0R.A0K, this.A0B);
                        C6NL c6nlA06 = null;
                        try {
                            if (c132016Je.A0R.A0B != null) {
                                c6nlA06 = C6K6.A06(this.A04, c132016Je, heroPlayerSetting);
                            }
                        } catch (C155187Mq | IOException e) {
                            serviceEventCallbackImpl.ADL(new P5R(c132016Je.A0R.A0K, "MANIFEST", "MANIFEST_PARSE_ERROR", AbstractC10760Rg.A1C(AbstractC44809L6o.A00(15), e)));
                        }
                        C131986Jb c131986Jb2 = c132016Je.A0R;
                        if (c131986Jb2 == null || c131986Jb2.A08 != EnumC131996Jc.DASH_LIVE) {
                            c132156Jt = null;
                        } else {
                            c132156Jt = new C132156Jt();
                            c132156Jt.A00 = serviceEventCallbackImpl;
                        }
                        HashMap mapA0w = AnonymousClass001.A0w();
                        if (heroPlayerSetting.enableServerSideForwardTracing) {
                            z = c132016Je.A0s;
                        }
                        C132166Ju c132166Ju = new C132166Ju(c132156Jt, mapA0w, z);
                        C6K2 c6k2 = new C6K2(r9s, null, null, heroPlayerSetting, heroPlayerSetting.errorRecoveryAttemptRepeatCountFlushThreshold, heroPlayerSetting.disableTextRendererOn404LoadError, heroPlayerSetting.disableTextRendererOn404InitSegmentLoadError, heroPlayerSetting.disableTextRendererOn500LoadError, heroPlayerSetting.disableTextRendererOn500InitSegmentLoadError, heroPlayerSetting.surfaceMPDFailoverImmediately, heroPlayerSetting.disableTextTrackOnMissingTextTrack);
                        c6k2.A04 = c132016Je;
                        if (c131986Jb2.A08 == enumC131996Jc2) {
                            if (this.A0F.A09.get() == null) {
                                new C115755cT(heroPlayerSetting, null);
                            }
                            c6k3 = new R9Y();
                        } else {
                            c6k3 = new C6K3(this.A04, this.A01, c132166Ju, this.A0F, serviceEventCallbackImpl, this.A09, atomicBooleanA1K, this.A0A);
                        }
                        Handler handler = this.A00;
                        Context context = this.A04;
                        C6K6 c6k6 = new C6K6(context, handler, c132016Je, this.A0F, r9s, null, serviceEventCallbackImpl, c6k3, null, null, this.A09);
                        C6LC c6lcA00 = C6L9.A00(new InterfaceC56100Rvq() { // from class: X.QyT
                            @Override // p000X.InterfaceC56100Rvq
                            public final void accept(Object obj2) {
                                C53571QOn c53571QOn = this;
                                C132016Je c132016Je2 = c132016Je;
                                C6LC c6lc = (C6LC) obj2;
                                if (c53571QOn.A07.gen.enable_preload_video_track_only && c132016Je2.A0j && c132016Je2.A01 == 0.0d) {
                                    c6lc.A07(1, true);
                                    c6lc.A07(2, true);
                                }
                            }
                        }, c132016Je, r9s, heroPlayerSetting, c6nlA06);
                        AbstractC40221pF abstractC40221pF = C6LD.A08;
                        C6LA c6la = new C6LA(c6lcA00);
                        InterfaceC55609RlW interfaceC55609RlWA0C = c6k6.A0C(c132016Je, c6nlA06);
                        C6LI c6li = new C6LI();
                        c6li.A00 = interfaceC55609RlWA0C;
                        if (heroPlayerSetting.exceedRendererCapabilitiesIfAllFilteredOut) {
                            z2 = heroPlayerSetting.gen.exceeds_capabilities_if_all_filtered_refactor;
                        }
                        C6LJ c6lj = new C6LJ(c6la, c6li, z2, c132016Je.A0n);
                        InterfaceC56114RwE interfaceC56114RwEAb5 = c6k3.Ab5();
                        if (interfaceC56114RwEAb5 != null) {
                            ((C7B9) c6lj).A00 = new InterfaceC161797hh() { // from class: X.R08
                                @Override // p000X.InterfaceC161797hh
                                public final void Cb5() {
                                }
                            };
                            ((C7B9) c6lj).A01 = interfaceC56114RwEAb5;
                            C132136Jr c132136Jr = new C132136Jr(null, 0L, 0L, 0L, 0L);
                            if (c6k3.AYf() != null) {
                                c6l5 = c6k3.AYf();
                                if (c6l5 == null) {
                                    return;
                                }
                            } else {
                                c6l5 = new C6L5();
                            }
                            HandlerThread handlerThreadA08 = AbstractC93744aC.A08("ExoPlayer:PreloadAndPlayback", -16);
                            Looper looperA0L = AbstractC50863Ofy.A0L(handlerThreadA08);
                            if (looperA0L == null) {
                                handlerThreadA08.quit();
                                return;
                            }
                            C54256QzA c54256QzA = new C54256QzA();
                            c54256QzA.A05 = c6k6;
                            c54256QzA.A02 = r9s;
                            c54256QzA.A01 = c132016Je;
                            c54256QzA.A08 = c6nlA06;
                            c54256QzA.A07 = heroPlayerSetting;
                            c54256QzA.A00 = context;
                            if (heroPlayerSetting.gen.enable_light_renderers_in_preload) {
                                if (C54256QzA.A0C == null) {
                                    C54256QzA.A0C = new Qz7();
                                }
                                if (C54256QzA.A0B == null) {
                                    C54256QzA.A0B = new C54254Qz6();
                                }
                                c54256QzA.A0A = new InterfaceC55898Rs0[]{c54256QzA.A06, qz9, C54256QzA.A0C, C54256QzA.A0B};
                                C6KA c6kaA00 = C6K9.A00(c132016Je, heroPlayerSetting, c132016Je.A0R.A04());
                                C6KC c6kc = new C6KC();
                                c6kc.A00 = c6kaA00;
                                c54256QzA.A03 = c6kc;
                                C6N3 c6n3 = C6N3.A00;
                                C54255Qz8 c54255Qz8 = new C54255Qz8();
                                c54255Qz8.A00 = context;
                                c54255Qz8.A02 = c6kc;
                                c54255Qz8.A01 = c6n3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c54256QzA.A06 = c54255Qz8;
                                DefaultAudioSink defaultAudioSink = new DefaultAudioSink(new C132226Ka(new C6KZ[0]), C6KY.A02, InterfaceC56035Ruj.A00);
                                Qz9 qz9 = new Qz9();
                                qz9.A00 = context;
                                qz9.A03 = c6kc;
                                qz9.A02 = c6n3;
                                qz9.A01 = defaultAudioSink;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c54256QzA.A04 = qz9;
                            } else {
                                InterfaceC56110RwA[] interfaceC56110RwAArrA0E = c6k6.A0E(c132016Je, r9s, c6nlA06);
                                c54256QzA.A09 = interfaceC56110RwAArrA0E;
                                int length = interfaceC56110RwAArrA0E.length;
                                InterfaceC55898Rs0[] interfaceC55898Rs0Arr = new InterfaceC55898Rs0[length];
                                c54256QzA.A0A = interfaceC55898Rs0Arr;
                                for (int i = 0; i < length; i++) {
                                    interfaceC55898Rs0Arr[i] = interfaceC56110RwAArrA0E[i].Ae0();
                                }
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C54305Qzz c54305Qzz = new C54305Qzz(c53929Qj8, this);
                            C54290Qzk c54290Qzk = new C54290Qzk(context);
                            InterfaceC55898Rs0[] interfaceC55898Rs0Arr2 = c54256QzA.A0A;
                            C54289Qzj c54289Qzj = new C54289Qzj();
                            c54289Qzj.A01 = c54290Qzk;
                            c54289Qzj.A02 = c54305Qzz;
                            c54289Qzj.A03 = c6lj;
                            c54289Qzj.A05 = interfaceC56114RwEAb5;
                            c54289Qzj.A06 = (InterfaceC55898Rs0[]) Arrays.copyOf(interfaceC55898Rs0Arr2, interfaceC55898Rs0Arr2.length);
                            c54289Qzj.A04 = c6l5;
                            c54289Qzj.A00 = looperA0L;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            synchronized (obj) {
                                c53929Qj8.A05 = c54289Qzj;
                                C6KA c6ka = C6KA.A00;
                                Preconditions.checkNotNull(c6ka, "MediaCodecSelector.DEFAULT cannot be null");
                                C6N5 c6n5Ayg = c6k3.Ayg(new C132926Mt(null, c6k6.A00, c6ka, c132136Jr, null, c132016Je, null, c6k2, c6nlA06, new RE5(2), c6k6.A0D(c131986Jb), false));
                                if (c6n5Ayg != null) {
                                    InterfaceC56006RuA interfaceC56006RuA = c6n5Ayg.A08;
                                    C6LV c6lvAyV = interfaceC56006RuA.AyV();
                                    int i2 = this.A03;
                                    ((C55010RWw) c53929Qj8.A0B).A00 = i2;
                                    long j = c132016Je.A0F;
                                    C52462Pnm c52462Pnm = new C52462Pnm();
                                    c52462Pnm.A00 = i2;
                                    c52462Pnm.A01 = j;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C54289Qzj c54289Qzj2 = c53929Qj8.A05;
                                    Preconditions.checkNotNull(c54289Qzj2);
                                    InterfaceC55608RlV interfaceC55608RlV = c54289Qzj2.A02;
                                    C7B9 c7b9 = c54289Qzj2.A03;
                                    C5Jz c5Jz = c54289Qzj2.A05;
                                    InterfaceC55898Rs0[] interfaceC55898Rs0Arr3 = c54289Qzj2.A06;
                                    InterfaceC163387kN interfaceC163387kN = c54289Qzj2.A04;
                                    Looper looper = c54289Qzj2.A00;
                                    C51454Otb c51454Otb = new C51454Otb(interfaceC56006RuA);
                                    c51454Otb.A06 = interfaceC55608RlV;
                                    c51454Otb.A07 = c7b9;
                                    c51454Otb.A09 = c5Jz;
                                    c51454Otb.A0E = interfaceC55898Rs0Arr3;
                                    c51454Otb.A08 = interfaceC163387kN;
                                    c51454Otb.A01 = new Handler(looper, null);
                                    c51454Otb.A02 = new Handler(looper, null);
                                    c51454Otb.A00 = -9223372036854775807L;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c53929Qj8.A0C.put(c51454Otb.AyV(), new RKG(c51454Otb, c53929Qj8, c52462Pnm));
                                    if (heroPlayerSetting.gen.handle_preload_rejected_execution && (interfaceC56006RuA instanceof C51450OtX)) {
                                        Map map = c53929Qj8.A0C;
                                        if (map.containsKey(c6lvAyV)) {
                                            map.get(c6lvAyV);
                                            Map map2 = c53929Qj8.A0C;
                                            InterfaceC56006RuA interfaceC56006RuA2 = !map2.containsKey(c6lvAyV) ? null : ((RKG) map2.get(c6lvAyV)).A00;
                                            c52539Pp8 = new C52539Pp8();
                                            c52539Pp8.A02 = true;
                                            c52539Pp8.A01 = (C51454Otb) interfaceC56006RuA2;
                                            c52539Pp8.A00 = c54305Qzz;
                                            ((C51450OtX) interfaceC56006RuA).A0E = c52539Pp8;
                                        }
                                    }
                                    synchronized (c53929Qj8.A09) {
                                        PriorityQueue priorityQueue = c53929Qj8.A0D;
                                        priorityQueue.clear();
                                        priorityQueue.addAll(c53929Qj8.A0C.values());
                                        while (!priorityQueue.isEmpty() && !C53929Qj8.A02(c53929Qj8)) {
                                            priorityQueue.poll();
                                        }
                                    }
                                    Map map3 = c53929Qj8.A0C;
                                    InterfaceC56006RuA interfaceC56006RuA3 = !map3.containsKey(c6lvAyV) ? null : ((RKG) map3.get(c6lvAyV)).A00;
                                    this.A03++;
                                    if (interfaceC56006RuA3 != null) {
                                        C6N5 c6n5 = new C6N5(interfaceC56006RuA3, c6n5Ayg.A09, c6n5Ayg.A00, c6n5Ayg.A0A, c6n5Ayg.A0B, c6n5Ayg.A0C, c6n5Ayg.A0D, c6n5Ayg.A02, c6n5Ayg.A01, c6n5Ayg.A07, c6n5Ayg.A04, c6n5Ayg.A06, c6n5Ayg.A05, c6n5Ayg.A03, c6n5Ayg.A0G, c6n5Ayg.A0E, c6n5Ayg.A0F, c6n5Ayg.A0H);
                                        InterfaceC56110RwA[] interfaceC56110RwAArr = c54256QzA.A09;
                                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                                        C52709Ps1 c52709Ps1 = new C52709Ps1();
                                        c52709Ps1.A08 = strA00;
                                        c52709Ps1.A07 = c6n5;
                                        c52709Ps1.A06 = c6k3;
                                        c52709Ps1.A03 = c54256QzA;
                                        c52709Ps1.A09 = interfaceC56110RwAArr;
                                        c52709Ps1.A04 = c6lj;
                                        c52709Ps1.A02 = looperA0L;
                                        c52709Ps1.A01 = handlerThreadA08;
                                        c52709Ps1.A00 = jElapsedRealtime;
                                        c52709Ps1.A05 = c52539Pp8;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lruCache2.put(strA00, c52709Ps1);
                                    } else {
                                        looperA0L.quit();
                                        handlerThreadA08.quit();
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                ((C52709Ps1) lruCache2.get(strA00)).A00 = SystemClock.elapsedRealtime();
            }
        }
    }
}
