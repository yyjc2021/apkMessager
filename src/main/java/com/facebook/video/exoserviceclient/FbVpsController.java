package com.facebook.video.exoserviceclient;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PerformanceHintManager;
import android.os.Process;
import android.os.SystemClock;
import android.util.ArrayMap;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.exoserviceclient.FbHeroServiceEventReceiver;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import com.facebook.video.heroplayer.ipc.FirstDataSegmentCacheCheckEndEvent;
import com.facebook.video.heroplayer.ipc.FirstDataSegmentCacheCheckStartEvent;
import com.facebook.video.heroplayer.ipc.HttpTransferRequestedEvent;
import com.facebook.video.heroplayer.ipc.PrefetchTaskDataFetchCompletedEvent;
import com.facebook.video.heroplayer.ipc.PrefetchTaskDataFetchIssuedEvent;
import com.facebook.video.heroplayer.service.HeroKeepAliveService;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import p000X.A4a;
import p000X.AbstractC103494sh;
import p000X.AbstractC116665e2;
import p000X.AbstractC116675e3;
import p000X.AbstractC12100Xa;
import p000X.AbstractC132006Jd;
import p000X.AbstractC139386fo;
import p000X.AbstractC139466fw;
import p000X.AbstractC165597oP;
import p000X.AbstractC1735188k;
import p000X.AbstractC18140lj;
import p000X.AbstractC202079iM;
import p000X.AbstractC272018e;
import p000X.AbstractC28041Cc;
import p000X.AbstractC33121bL;
import p000X.AbstractC51026Oik;
import p000X.AbstractC89874Hd;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC96244f4;
import p000X.AbstractC96434fP;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C02M;
import p000X.C03R;
import p000X.C056602h;
import p000X.C05A;
import p000X.C08540Fu;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0NX;
import p000X.C0RG;
import p000X.C0T6;
import p000X.C103374sV;
import p000X.C103414sZ;
import p000X.C103434sb;
import p000X.C103484sg;
import p000X.C105744xz;
import p000X.C115155bM;
import p000X.C115545c3;
import p000X.C115605cA;
import p000X.C115625cC;
import p000X.C115635cD;
import p000X.C115755cT;
import p000X.C115805cY;
import p000X.C115825ca;
import p000X.C116265dO;
import p000X.C116275dP;
import p000X.C116325dU;
import p000X.C116395db;
import p000X.C116475dj;
import p000X.C116785eE;
import p000X.C116865eN;
import p000X.C116885eQ;
import p000X.C116915eT;
import p000X.C116925eU;
import p000X.C116945eW;
import p000X.C116955eX;
import p000X.C118845ii;
import p000X.C131986Jb;
import p000X.C139376fn;
import p000X.C139426fs;
import p000X.C139446fu;
import p000X.C141926kT;
import p000X.C157007Xl;
import p000X.C157817af;
import p000X.C186628qL;
import p000X.C187628sF;
import p000X.C189218vm;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C19510oB;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1Dq;
import p000X.C1E4;
import p000X.C208439vL;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C28231Dh;
import p000X.C2AG;
import p000X.C30041Ly;
import p000X.C40691qE;
import p000X.C44825L7h;
import p000X.C48185MvW;
import p000X.C49Y;
import p000X.C4DX;
import p000X.C4JC;
import p000X.C50888OgQ;
import p000X.C52252Te;
import p000X.C53670QWa;
import p000X.C6I3;
import p000X.C6J3;
import p000X.C6JM;
import p000X.C6JN;
import p000X.C7AZ;
import p000X.C7V6;
import p000X.C88d;
import p000X.C96224f2;
import p000X.C96514fa;
import p000X.C9HY;
import p000X.EnumC115975cr;
import p000X.EnumC116765eC;
import p000X.EnumC116775eD;
import p000X.EnumC116935eV;
import p000X.EnumC131616Hn;
import p000X.EnumC131996Jc;
import p000X.EnumC139396fp;
import p000X.EnumC139456fv;
import p000X.EnumC141916kS;
import p000X.EnumC57652i8;
import p000X.EnumC96304fB;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC152187Aa;
import p000X.InterfaceC162867jW;
import p000X.InterfaceC162877jX;
import p000X.InterfaceC51028Oim;
import p000X.InterfaceC55596RlJ;
import p000X.InterfaceC55991Rts;
import p000X.InterfaceC56069RvJ;
import p000X.InterfaceC88614Az;
import p000X.InterfaceC90234Iy;
import p000X.InterfaceExecutorServiceC76773hM;
import p000X.O94;
import p000X.OCN;
import p000X.QQM;
import p000X.QXF;
import p000X.R41;
import p000X.R9T;
import p000X.RunnableC54786RNe;

/* loaded from: classes4.dex */
public final class FbVpsController {
    public static final String A0Z = FbVpsController.class.getName();
    public Integer A00;
    public AtomicReference A01;
    public final Context A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O = C273318u.A00(65552);
    public final C103414sZ A0P;
    public final AtomicBoolean A0Q;
    public final C0K4 A0R;
    public final C0K4 A0S;
    public final C0M4 A0T;
    public final C0M4 A0U;
    public final C0M4 A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public volatile C115635cD A0Y;

    public FbVpsController() {
        InterfaceExecutorServiceC76773hM interfaceExecutorServiceC76773hM;
        Integer num;
        Runnable runnable;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A02 = contextA00;
        this.A0B = C273518x.A00(147563);
        this.A0X = C273518x.A00(147566);
        this.A0G = C273518x.A00(65728);
        this.A0J = C273518x.A00(16429);
        this.A0R = AnonymousClass016.A01(C103374sV.A00);
        this.A0S = AnonymousClass016.A01(new C186628qL(this, 13));
        this.A0W = C273318u.A00(49518);
        this.A07 = C273518x.A00(16567);
        this.A0T = new C056602h(new InterfaceC12750aj() { // from class: X.4sW
            @Override // p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                return new C116865eN(C273518x.A00(49511));
            }
        });
        this.A0U = new C056602h(new InterfaceC12750aj() { // from class: X.4sX
            @Override // p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                return new FbHeroServiceEventReceiver((C476427v) C272118f.A01(67668));
            }
        });
        this.A0C = C273518x.A00(65824);
        this.A0D = C273518x.A00(65663);
        this.A09 = C273518x.A00(16831);
        this.A06 = C273518x.A00(115534);
        this.A0V = new C056602h(new InterfaceC12750aj() { // from class: X.4sY
            @Override // p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                return new C116845eL((InterfaceC12540aG) C272118f.A01(16518), (C0Js) C272118f.A01(65750), (C116835eK) C272118f.A01(68965));
            }
        });
        this.A05 = C273518x.A00(147528);
        this.A0K = C273318u.A00(66216);
        this.A0F = C273518x.A00(131271);
        this.A0L = C273518x.A00(66680);
        this.A0P = new C103414sZ();
        this.A0N = C273518x.A00(131419);
        this.A0A = C273518x.A00(131129);
        this.A0M = C273518x.A00(148445);
        this.A0H = C273518x.A00(65879);
        this.A03 = new C056602h(new InterfaceC12750aj() { // from class: X.4sa
            @Override // p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                return new C115605cA((InterfaceC51007OiR) C272118f.A01(49510), (InterfaceC16420iF) C272118f.A01(66013));
            }
        });
        this.A04 = new C056602h(new C44825L7h(this, 16));
        this.A0I = C273518x.A00(131374);
        this.A0E = C273518x.A00(16691);
        this.A01 = new AtomicReference(null);
        this.A0Q = new AtomicBoolean(false);
        this.A08 = C273518x.A00(16795);
        if (((MobileConfigUnsafeContext) C103434sb.A01(A00(this))).Ac4(36322632911965394L)) {
            FbUserSession fbUserSession = C19p.A07;
            C19510oB.A04(new R41(C273418w.A04(this.A0O), this), false);
        }
        if (((MobileConfigUnsafeContext) C103434sb.A01(A00(this))).Ac4(36311556228189598L)) {
            final FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A05(65552));
            interfaceExecutorServiceC76773hM = (InterfaceExecutorServiceC76773hM) this.A0R.getValue();
            num = C0RG.A00;
            runnable = new Runnable() { // from class: X.3YZ
                public static final String __redex_internal_original_name = "FbVpsController$2";

                @Override // java.lang.Runnable
                public final void run() {
                    FbVpsController fbVpsController = this;
                    int iConvert = FbVpsController.A00(fbVpsController).A0E == 0 ? 90000 : (int) TimeUnit.SECONDS.convert(90000L, TimeUnit.MICROSECONDS);
                    C1MI c1mi = new C1MI();
                    c1mi.A00 = iConvert;
                    c1mi.A02 = 3;
                    try {
                        ((C1LF) fbVpsController.A0S.getValue()).A01(c1mi, 0).A03(null, 0);
                    } catch (Exception e) {
                        C18960nH.A0E(FbVpsController.A0Z, AbstractC10760Rg.A1C("boostThreadAffinity: failed with exception: ", e));
                    }
                }
            };
        } else {
            if (!((MobileConfigUnsafeContext) C103434sb.A01(A00(this))).Ac4(36311556228255135L)) {
                return;
            }
            interfaceExecutorServiceC76773hM = (InterfaceExecutorServiceC76773hM) this.A0R.getValue();
            num = C0RG.A00;
            runnable = new Runnable() { // from class: X.4sd
                public static final String __redex_internal_original_name = "FbVpsController$3";

                @Override // java.lang.Runnable
                public final void run() {
                    FbVpsController.A04(this.A00);
                }
            };
        }
        ((C52252Te) interfaceExecutorServiceC76773hM).A00(num, runnable);
    }

    public static final C103434sb A00(FbVpsController fbVpsController) {
        return (C103434sb) fbVpsController.A0X.A00.get();
    }

    public static final HeroPlayerSetting A01(FbVpsController fbVpsController) {
        return (HeroPlayerSetting) fbVpsController.A0W.A00.get();
    }

    private final void A02() {
        if (this.A0Y == null || A01(this).cache == null || !A01(this).cache.delayInitCache) {
            return;
        }
        ((InterfaceC88614Az) C273418w.A0D(this.A05)).DDo(C0RG.A0C, C0RG.A01, new RunnableC54786RNe(this), "DelayedVideoCacheInit");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.5b9] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.5b8] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.5b7] */
    public static final void A03(final FbUserSession fbUserSession, final FbVpsController fbVpsController) throws Throwable {
        C115635cD c115635cDA00;
        final ?? r2 = new C7AZ() { // from class: X.5b7
            @Override // p000X.C7AZ
            public void A8Y(ArrayMap arrayMap, String str, String str2) {
                C24750yX.A0G(str, 0);
                C139426fs.A07.A01(arrayMap, str, str2);
            }

            @Override // p000X.C7AZ
            public void DBg(C139376fn c139376fn, HeroPlayerSetting heroPlayerSetting) {
                AbstractC33121bL.A0K(c139376fn, heroPlayerSetting);
            }
        };
        final ?? r1 = new InterfaceC152187Aa() { // from class: X.5b8
            @Override // p000X.InterfaceC152187Aa
            public void Ch9(C139376fn c139376fn, Consumer consumer) {
                C24750yX.A0G(c139376fn, 0);
                ((InterfaceC152187Aa) C273418w.A0D(this.A00.A0M)).Ch9(c139376fn, consumer);
            }

            @Override // p000X.InterfaceC152187Aa
            public boolean D8H(Exception exc) {
                return ((InterfaceC152187Aa) C273418w.A0D(this.A00.A0M)).D8H(exc);
            }
        };
        final ?? r0 = new InterfaceC56069RvJ() { // from class: X.5b9
            @Override // p000X.InterfaceC56069RvJ
            public String Ahl() {
                return ((C2TX) C273418w.A0D(this.A00.A08)).A02();
            }
        };
        AbstractC51026Oik abstractC51026Oik = new AbstractC51026Oik() { // from class: X.5bF
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }

            @Override // p000X.AbstractC51026Oik
            public InterfaceC56069RvJ A04() {
                return r0;
            }

            @Override // p000X.AbstractC51026Oik
            public C7AZ A05() {
                return r2;
            }

            @Override // p000X.AbstractC51026Oik
            public InterfaceC152187Aa A06() {
                return r1;
            }
        };
        if (A00(fbVpsController).A0T) {
            QQM qqm = C53670QWa.A04;
            if (!qqm.A02()) {
                final FbUserSession fbUserSessionA03 = C1BN.A03();
                HashMap map = (HashMap) AbstractC272018e.A05(49519);
                HeroPlayerSetting heroPlayerSettingA01 = A01(fbVpsController);
                final C30041Ly c30041Ly = (C30041Ly) C273418w.A0D(fbVpsController.A07);
                final C115545c3 c115545c3 = (C115545c3) C273418w.A0D(fbVpsController.A0L);
                qqm.A01(fbVpsController.A02, new QXF((C115605cA) fbVpsController.A03.get(), (C115625cC) fbVpsController.A04.get(), abstractC51026Oik, heroPlayerSettingA01, new InterfaceC51028Oim(fbUserSessionA03, c30041Ly, c115545c3, fbVpsController) { // from class: X.5c9
                    public final FbUserSession A00;
                    public final C30041Ly A01;
                    public final C115545c3 A02;
                    public final FbVpsController A03;
                    public final Object A04;
                    public final boolean A05;

                    {
                        Object obj = new Object();
                        C24750yX.A0G(fbUserSessionA03, 2);
                        C24750yX.A0G(c30041Ly, 3);
                        C24750yX.A0G(c115545c3, 4);
                        this.A03 = fbVpsController;
                        this.A00 = fbUserSessionA03;
                        this.A01 = c30041Ly;
                        this.A02 = c115545c3;
                        this.A04 = obj;
                        this.A05 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342154711440297590L);
                    }

                    @Override // p000X.InterfaceC51028Oim
                    public void Cef(C133586Pj c133586Pj, boolean z) throws NumberFormatException {
                        C24750yX.A0G(c133586Pj, 0);
                        try {
                            Integer.parseInt(c133586Pj.A08);
                        } catch (NumberFormatException e) {
                            C18960nH.A0N("VideoWarmup", "Invalid marker key: %s", c133586Pj.A08, e);
                        }
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311556206103868L)) {
                            C115545c3 c115545c32 = this.A02;
                            String str = c133586Pj.A0D;
                            C24750yX.A0C(str);
                            String str2 = c133586Pj.A09;
                            C24750yX.A0C(str2);
                            String str3 = c133586Pj.A0A;
                            String str4 = c133586Pj.A0B;
                            C24750yX.A0C(str4);
                            boolean z2 = c133586Pj.A0E;
                            boolean z3 = c133586Pj.A0F;
                            String str5 = c133586Pj.A0C;
                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c115545c32.A0W), "video_warmup_evicted");
                            if (c62112rgA0A.isSampled()) {
                                long jA00 = AbstractC50963Ohj.A00(str);
                                c62112rgA0A.A5N(AbstractC50862Ofx.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), Boolean.valueOf(z2));
                                c62112rgA0A.A5N("playback_is_live_streaming", Boolean.valueOf(z3));
                                c62112rgA0A.A7f("player_format", str4);
                                c62112rgA0A.A7f("player_origin", str2);
                                c62112rgA0A.A7f("player_suborigin", str3);
                                c62112rgA0A.A6X(TraceFieldType.VideoId, Long.valueOf(jA00));
                                c62112rgA0A.A5N("warmup_is_used", Boolean.valueOf(z));
                                c62112rgA0A.A7f("upstream_player_source", str5);
                                c62112rgA0A.Beo();
                            }
                        }
                    }

                    @Override // p000X.InterfaceC51028Oim
                    public void Ceg(C132016Je c132016Je) {
                        int size;
                        C24750yX.A0G(c132016Je, 0);
                        ArrayMap arrayMap = new ArrayMap();
                        C115635cD c115635cD = this.A03.A0Y;
                        if (c115635cD != null) {
                            C116395db c116395db = c115635cD.A0g;
                            arrayMap.put("PLAYER_POOL_SIZE", c116395db != null ? Integer.valueOf(c116395db.A03.A06().size()) : null);
                            C116395db c116395db2 = c115635cD.A0g;
                            arrayMap.put("PLAYER_POOL_MAX_SIZE", c116395db2 != null ? Integer.valueOf(c116395db2.A03.A03()) : null);
                            C116605dw c116605dw = c115635cD.A0P;
                            synchronized (c116605dw) {
                                size = c116605dw.A01.size();
                            }
                            arrayMap.put("WARMUP_POOL_SIZE", Integer.valueOf(size));
                        }
                        c132016Je.hashCode();
                        if (this.A05) {
                            this.A01.A03(this.A04);
                        }
                    }

                    @Override // p000X.InterfaceC51028Oim
                    public void Ceh(C132016Je c132016Je) {
                        c132016Je.hashCode();
                        if (this.A05) {
                            this.A01.A02(this.A04);
                        }
                    }
                }, map, (AbstractC89874Hd) C273418w.A0D(fbVpsController.A0G), AbstractC93754aD.A0z(fbVpsController.A0J), false));
            }
            c115635cDA00 = C53670QWa.A00(qqm.A00());
        } else {
            HashMap map2 = (HashMap) AbstractC272018e.A05(49519);
            HeroPlayerSetting heroPlayerSettingA012 = A01(fbVpsController);
            Context context = fbVpsController.A02;
            final C30041Ly c30041Ly2 = (C30041Ly) fbVpsController.A07.A00.get();
            final C115545c3 c115545c32 = (C115545c3) fbVpsController.A0L.A00.get();
            c115635cDA00 = C115635cD.A03(context, (C115605cA) fbVpsController.A03.get(), (C115625cC) fbVpsController.A04.get(), abstractC51026Oik, heroPlayerSettingA012, new InterfaceC51028Oim(fbUserSession, c30041Ly2, c115545c32, fbVpsController) { // from class: X.5c9
                public final FbUserSession A00;
                public final C30041Ly A01;
                public final C115545c3 A02;
                public final FbVpsController A03;
                public final Object A04;
                public final boolean A05;

                {
                    Object obj = new Object();
                    C24750yX.A0G(fbUserSession, 2);
                    C24750yX.A0G(c30041Ly2, 3);
                    C24750yX.A0G(c115545c32, 4);
                    this.A03 = fbVpsController;
                    this.A00 = fbUserSession;
                    this.A01 = c30041Ly2;
                    this.A02 = c115545c32;
                    this.A04 = obj;
                    this.A05 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342154711440297590L);
                }

                @Override // p000X.InterfaceC51028Oim
                public void Cef(C133586Pj c133586Pj, boolean z) throws NumberFormatException {
                    C24750yX.A0G(c133586Pj, 0);
                    try {
                        Integer.parseInt(c133586Pj.A08);
                    } catch (NumberFormatException e) {
                        C18960nH.A0N("VideoWarmup", "Invalid marker key: %s", c133586Pj.A08, e);
                    }
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311556206103868L)) {
                        C115545c3 c115545c322 = this.A02;
                        String str = c133586Pj.A0D;
                        C24750yX.A0C(str);
                        String str2 = c133586Pj.A09;
                        C24750yX.A0C(str2);
                        String str3 = c133586Pj.A0A;
                        String str4 = c133586Pj.A0B;
                        C24750yX.A0C(str4);
                        boolean z2 = c133586Pj.A0E;
                        boolean z3 = c133586Pj.A0F;
                        String str5 = c133586Pj.A0C;
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c115545c322.A0W), "video_warmup_evicted");
                        if (c62112rgA0A.isSampled()) {
                            long jA00 = AbstractC50963Ohj.A00(str);
                            c62112rgA0A.A5N(AbstractC50862Ofx.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), Boolean.valueOf(z2));
                            c62112rgA0A.A5N("playback_is_live_streaming", Boolean.valueOf(z3));
                            c62112rgA0A.A7f("player_format", str4);
                            c62112rgA0A.A7f("player_origin", str2);
                            c62112rgA0A.A7f("player_suborigin", str3);
                            c62112rgA0A.A6X(TraceFieldType.VideoId, Long.valueOf(jA00));
                            c62112rgA0A.A5N("warmup_is_used", Boolean.valueOf(z));
                            c62112rgA0A.A7f("upstream_player_source", str5);
                            c62112rgA0A.Beo();
                        }
                    }
                }

                @Override // p000X.InterfaceC51028Oim
                public void Ceg(C132016Je c132016Je) {
                    int size;
                    C24750yX.A0G(c132016Je, 0);
                    ArrayMap arrayMap = new ArrayMap();
                    C115635cD c115635cD = this.A03.A0Y;
                    if (c115635cD != null) {
                        C116395db c116395db = c115635cD.A0g;
                        arrayMap.put("PLAYER_POOL_SIZE", c116395db != null ? Integer.valueOf(c116395db.A03.A06().size()) : null);
                        C116395db c116395db2 = c115635cD.A0g;
                        arrayMap.put("PLAYER_POOL_MAX_SIZE", c116395db2 != null ? Integer.valueOf(c116395db2.A03.A03()) : null);
                        C116605dw c116605dw = c115635cD.A0P;
                        synchronized (c116605dw) {
                            size = c116605dw.A01.size();
                        }
                        arrayMap.put("WARMUP_POOL_SIZE", Integer.valueOf(size));
                    }
                    c132016Je.hashCode();
                    if (this.A05) {
                        this.A01.A03(this.A04);
                    }
                }

                @Override // p000X.InterfaceC51028Oim
                public void Ceh(C132016Je c132016Je) {
                    c132016Je.hashCode();
                    if (this.A05) {
                        this.A01.A02(this.A04);
                    }
                }
            }, map2, (AbstractC89874Hd) fbVpsController.A0G.A00.get(), (ScheduledExecutorService) fbVpsController.A0J.A00.get());
        }
        fbVpsController.A0Y = c115635cDA00;
        C115635cD c115635cD = fbVpsController.A0Y;
        if (c115635cD != null) {
            ((C2AG) fbVpsController.A0H.A00.get()).CmS(c115635cD);
            fbVpsController.A02();
            A05(fbVpsController);
            AbstractC96434fP.A00.add(FbVpsController.class.getName());
            c115635cD.A0b.set(fbVpsController.A0V.get());
            final C116865eN c116865eN = (C116865eN) fbVpsController.A0T.get();
            final InterfaceC162867jW interfaceC162867jW = (InterfaceC162867jW) fbVpsController.A0U.get();
            AtomicReference atomicReference = c115635cD.A0Y;
            final C157007Xl c157007Xl = c115635cD.A08;
            atomicReference.set(new InterfaceC162867jW(c116865eN, c157007Xl, interfaceC162867jW) { // from class: X.5eP
                public final C116865eN A00;
                public final C157007Xl A01;
                public final InterfaceC162867jW A02;

                {
                    this.A00 = c116865eN;
                    this.A01 = c157007Xl;
                    this.A02 = interfaceC162867jW;
                }

                public static String A00(EnumC132206Jy enumC132206Jy) {
                    switch (enumC132206Jy.ordinal()) {
                        case 3:
                            return "manifest_misaligned";
                        case 10:
                            return "player_warning";
                        case 16:
                            return "prefetch_canceled";
                        case 18:
                        case 22:
                            return "live_video_segment_download";
                        case 19:
                            return "live_video_frame_displayed";
                        case 24:
                            return "live_video_custom_live_trace";
                        case 28:
                            return "prefetch_task_queue_start";
                        case 29:
                            return "prefetch_task_queue_exit";
                        case 30:
                            return "prefetch_task_queue_complete";
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                            return "prefetch_task_data_fetch_issued";
                        case 36:
                            return "prefetch_task_data_fetch_completed";
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                            return "vod_vps_first_data_segment_cache_check_start";
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                            return "vod_vps_first_data_segment_cache_check_end";
                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                            return "prefetch_task_cache_check";
                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                            return "prefetch_task_queue_inserted";
                        case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                            return "player_info";
                        default:
                            return null;
                    }
                }

                public static void A01(P5T p5t, Object obj, AbstractMap abstractMap) {
                    abstractMap.put(TraceFieldType.AdhocEventName, obj);
                    abstractMap.put("event_creation_time", Long.valueOf(p5t.creationTime));
                    abstractMap.put("event_id", Long.valueOf(p5t.eventId));
                }

                public static void A02(P5T p5t, Object obj, AbstractMap abstractMap) {
                    abstractMap.put("stream_id", obj);
                    abstractMap.put(TraceFieldType.VideoId, p5t.videoId);
                    abstractMap.put("trace_id", Long.valueOf(p5t.traceId));
                    abstractMap.put(TraceFieldType.StreamType, Integer.valueOf(p5t.loapStreamType));
                    abstractMap.put(Property.SYMBOL_Z_ORDER_SOURCE, p5t.source);
                    abstractMap.put("parent_source", p5t.parentSource);
                    abstractMap.put("event_severity", p5t.severity);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:119:0x0dd7 A[PHI: r2
                  0x0dd7: PHI (r2v9 X.OiK) = (r2v7 X.OiK), (r2v10 X.OiK), (r2v10 X.OiK) binds: [B:117:0x0dd3, B:115:0x0dca, B:118:0x0dd5] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:121:0x0ddb A[PHI: r2 r6
                  0x0ddb: PHI (r2v8 X.OiK) = (r2v9 X.OiK), (r2v10 X.OiK) binds: [B:120:0x0dd9, B:118:0x0dd5] A[DONT_GENERATE, DONT_INLINE]
                  0x0ddb: PHI (r6v6 ??) = (r6v7 ??), (r6v9 ??) binds: [B:120:0x0dd9, B:118:0x0dd5] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Type inference failed for: r0v466, types: [java.lang.Long] */
                /* JADX WARN: Type inference failed for: r1v154, types: [java.lang.Long] */
                /* JADX WARN: Type inference failed for: r1v304, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r1v62, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Long] */
                /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Long] */
                /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Integer] */
                /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r6v4 */
                /* JADX WARN: Type inference failed for: r6v6 */
                /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r6v8 */
                /* JADX WARN: Type inference failed for: r6v9 */
                @Override // p000X.InterfaceC162867jW
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void ASK(C50923Oh5 c50923Oh5, int i) {
                    HashMap mapA0w;
                    String str;
                    String str2;
                    EnumC51000OiK enumC51000OiKValueOf;
                    String str3;
                    C139376fn c139376fn;
                    HashMap mapValueOf;
                    String str4;
                    Map map3;
                    C157007Xl c157007Xl2;
                    SparseArray sparseArray = EnumC132206Jy.A00;
                    if (sparseArray.get(i) == null) {
                        throw AnonymousClass001.A0L("Invalid EventType value");
                    }
                    if (((EnumC132206Jy) sparseArray.get(i)).ordinal() == 1 && (c157007Xl2 = this.A01) != null) {
                        String str5 = ((C139706gK) c50923Oh5).videoId;
                        synchronized (c157007Xl2) {
                            c157007Xl2.A00.remove(str5);
                        }
                    }
                    C116865eN c116865eN2 = this.A00;
                    if (c116865eN2 != null) {
                        EnumC132206Jy enumC132206Jy = EnumC132206Jy.A0F;
                        EnumC132206Jy enumC132206Jy2 = c50923Oh5.mEventType;
                        if (enumC132206Jy.equals(enumC132206Jy2) || EnumC132206Jy.A0H.equals(enumC132206Jy2) || EnumC132206Jy.A0G.equals(enumC132206Jy2) || EnumC132206Jy.A0b.equals(enumC132206Jy2) || EnumC132206Jy.A0a.equals(enumC132206Jy2) || EnumC132206Jy.A0Z.equals(enumC132206Jy2) || EnumC132206Jy.A0V.equals(enumC132206Jy2) || EnumC132206Jy.A0X.equals(enumC132206Jy2) || EnumC132206Jy.A0W.equals(enumC132206Jy2) || EnumC132206Jy.A0Y.equals(enumC132206Jy2) || EnumC132206Jy.A0S.equals(enumC132206Jy2) || EnumC132206Jy.A0C.equals(enumC132206Jy2) || EnumC132206Jy.A0B.equals(enumC132206Jy2) || A00(enumC132206Jy2) != null) {
                            EnumC132206Jy enumC132206Jy3 = c50923Oh5.mEventType;
                            String strA00 = enumC132206Jy.equals(enumC132206Jy3) ? EnumC132956Mw.A01(EnumC132956Mw.A00(((C139656gF) c50923Oh5).streamType)) ? "vps_http_transfer" : "vod_vps_http_transfer" : EnumC132206Jy.A0H.equals(enumC132206Jy3) ? EnumC132956Mw.A01(EnumC132956Mw.A00(((C154947Li) c50923Oh5).streamType)) ? "vps_http_transfer_start" : "vod_vps_http_transfer_start" : EnumC132206Jy.A0G.equals(enumC132206Jy3) ? EnumC132956Mw.A01(EnumC132956Mw.A00(((HttpTransferRequestedEvent) c50923Oh5).streamType)) ? "vps_http_transfer_requested" : "vod_vps_http_transfer_requested" : A00(enumC132206Jy3);
                            if (strA00 != null) {
                                EnumC132206Jy enumC132206Jy4 = c50923Oh5.mEventType;
                                if (enumC132206Jy4 != EnumC132206Jy.A07 || !"STREAM_INFO".equals(((P5T) c50923Oh5).severity)) {
                                    switch (enumC132206Jy4.ordinal()) {
                                        case 3:
                                            throw AnonymousClass001.A0R("videoId");
                                        case 4:
                                            C139656gF c139656gF = (C139656gF) c50923Oh5;
                                            mapA0w = new HashMap(100);
                                            mapA0w.put("time_ms", Long.valueOf(System.currentTimeMillis()));
                                            mapA0w.put(TraceFieldType.VideoId, c139656gF.videoId);
                                            mapA0w.put("url", c139656gF.url);
                                            mapA0w.put("error", c139656gF.exceptionMessage);
                                            mapA0w.put("is_prefetch", Boolean.valueOf(c139656gF.isPrefetch));
                                            mapA0w.put("prefetch_source", c139656gF.prefetchSource);
                                            mapA0w.put("bytes_length", Integer.valueOf(c139656gF.readBytesLength));
                                            mapA0w.put("transfer_start_duration_ms", Long.valueOf(c139656gF.transferStartDurationMs));
                                            mapA0w.put("transfer_end_duration_ms", Long.valueOf(c139656gF.transferEndDurationMs));
                                            mapA0w.put("seq_num", Integer.valueOf(c139656gF.transferSeqNum));
                                            mapA0w.put("cache_type", c139656gF.cacheType.mName);
                                            mapA0w.put("first_time_play", Boolean.valueOf(c139656gF.isFirstTimePlay));
                                            mapA0w.put("is_in_warmup", Boolean.valueOf(c139656gF.isInWarmup));
                                            mapA0w.put("play_origin", c139656gF.playOrigin);
                                            mapA0w.put("play_sub_origin", c139656gF.playSubOrigin);
                                            mapA0w.put("offset", Long.valueOf(c139656gF.startingByteOffset));
                                            mapA0w.put("req_length", Long.valueOf(c139656gF.requestedLength));
                                            EnumC132956Mw enumC132956MwA00 = EnumC132956Mw.A00(c139656gF.streamType);
                                            mapA0w.put(TraceFieldType.StreamType, enumC132956MwA00.name);
                                            mapA0w.put("track_type", Integer.valueOf(c139656gF.trackType));
                                            mapA0w.put("is_live", Boolean.valueOf(EnumC132956Mw.A01(enumC132956MwA00)));
                                            mapA0w.put("segment_duration_ms", Integer.valueOf(c139656gF.segmentDurationMs));
                                            mapA0w.put("data_source_factory", c139656gF.dataSourceFactory);
                                            mapA0w.put("quality_label", c139656gF.qualityLabel);
                                            mapA0w.put("connection_quality", c139656gF.connectionQuality);
                                            mapA0w.put("network_priority", Integer.valueOf(c139656gF.networkPriority));
                                            mapA0w.put("avg_bitrate", Long.valueOf(c139656gF.avgBitrate));
                                            mapA0w.put("is_lowest_bitrate", Boolean.valueOf(c139656gF.isLowestBitrate));
                                            mapA0w.put("buffered_duration_ms", Integer.valueOf(c139656gF.bufferedDurationMs));
                                            mapA0w.put("start_video_bw", Long.valueOf(c139656gF.startVideoBandwidth));
                                            mapA0w.put("start_video_ttfb", Long.valueOf(c139656gF.startVideoTTFB));
                                            mapA0w.put("is_spherical", Boolean.valueOf(c139656gF.isSpherical));
                                            mapA0w.put(TraceFieldType.isSponsored, Boolean.valueOf(c139656gF.isSponsored));
                                            mapA0w.put("is_templated_manifest", Boolean.valueOf(c139656gF.isTemplatedManifest));
                                            mapA0w.put("is_fbms", Boolean.valueOf(c139656gF.isFBMS));
                                            mapA0w.put("is_manifest_dynamic", Boolean.valueOf(c139656gF.isManifestDynamic));
                                            mapA0w.put("is_fb_predictive_dash", Boolean.valueOf(c139656gF.isFbPredictiveDASH));
                                            mapA0w.put("video_bandwidth_estimate_str", c139656gF.videoBandwidthEstimateStr);
                                            mapA0w.put("player_id", Long.valueOf(c139656gF.playerId));
                                            mapA0w.put("request_queue_time_ms", Long.valueOf(c139656gF.requestQueueDurationMs));
                                            mapA0w.put("transfer_start", Long.valueOf(c139656gF.transferStartDurationMs));
                                            mapA0w.put("transfer_end", Long.valueOf(c139656gF.transferEndDurationMs));
                                            mapA0w.put("buffer_duration_ms", Integer.valueOf(c139656gF.bufferedDurationMs));
                                            mapA0w.put("transfer_bytes", Integer.valueOf(c139656gF.readBytesLength));
                                            mapA0w.put("seq", Integer.valueOf(c139656gF.transferSeqNum));
                                            mapA0w.put("start_bandwidth", Long.valueOf(c139656gF.startVideoBandwidth));
                                            mapA0w.put("is_cached", Boolean.valueOf(c139656gF.cacheType == EnumC139586g8.CACHED));
                                            mapA0w.put(TraceFieldType.Bitrate, Long.valueOf(c139656gF.avgBitrate));
                                            mapA0w.put("segment_start_ms", Long.valueOf(c139656gF.segmentStartMs));
                                            mapA0w.put("is_skip_ahead_chunk", Boolean.valueOf(c139656gF.isSkipAheadChunk));
                                            mapA0w.put("in_rewound_state", Boolean.valueOf(c139656gF.inRewoundState));
                                            mapA0w.put("num_segments_to_end_of_manifest", Long.valueOf(c139656gF.numSegmentsToEndOfManifest));
                                            String str6 = c139656gF.exceptionMessage;
                                            if (str6 != null) {
                                                mapA0w.put("exception", str6.replace(',', ';'));
                                            }
                                            mapA0w.put("upstream_ttfb", Long.valueOf(c139656gF.upstreamTTFB));
                                            mapA0w.put("tigon_session_id", c139656gF.tigonSessionId);
                                            mapA0w.put("tigon_transaction_id", c139656gF.tigonTransactionId);
                                            mapA0w.put("app_net_session_id", c139656gF.appNetSessionId);
                                            mapA0w.put("manifest_first_segment_start", Long.valueOf(c139656gF.manifestFirstSegmentStartTs));
                                            mapA0w.put("manifest_last_segment_end", Long.valueOf(c139656gF.manifestLastSegmentEndTs));
                                            mapA0w.put("manifest_num_segments", Long.valueOf(c139656gF.manifestNumSegments));
                                            mapA0w.put("cancelled", Boolean.toString(c139656gF.cancelled));
                                            mapA0w.put("buffer_duration_at_data_spec_creation", Integer.valueOf(c139656gF.bufferedDurationMsAtDataSpecCreation));
                                            mapA0w.put("data_spec_creation_time_ms", Long.valueOf(c139656gF.dataSpecCreationTimeMs));
                                            mapA0w.put("chunked_transfer", Boolean.valueOf(c139656gF.isChunkedTransfer));
                                            mapA0w.put("predicted_url", Boolean.valueOf(c139656gF.isPredictedURL));
                                            mapA0w.put("expected_pred_num", Integer.valueOf(c139656gF.expectedPredictedNumber));
                                            mapA0w.put("pred_num_map", Integer.valueOf(c139656gF.predictedNumberMapping));
                                            mapA0w.put("edge_hit", c139656gF.edgeHit);
                                            mapA0w.put("origin_hit", c139656gF.originHit);
                                            mapA0w.put("format_codec", c139656gF.codec);
                                            mapA0w.put("cdn_time", Long.valueOf(c139656gF.cdnResponseTime));
                                            mapA0w.put(TraceFieldType.ContentType, c139656gF.contentType);
                                            mapA0w.put("latest_segment_id", Integer.valueOf(c139656gF.latestSegmentId));
                                            mapA0w.put("confidence_based_bitrate_estimate", Long.valueOf(c139656gF.confidenceBasedBitrateEstimate));
                                            mapA0w.put("confidence_pct_for_bitrate_estimate", Integer.valueOf(c139656gF.confidencePctForBitrateEstimate));
                                            mapA0w.put("minimum_load_position_ms", Integer.valueOf(c139656gF.minimumLoadPositionMs));
                                            mapA0w.put("one_req_wave", c139656gF.oneReqWave);
                                            mapA0w.put("one_res_wave", c139656gF.oneResWave);
                                            mapA0w.put("one_observed", c139656gF.oneObserved);
                                            mapA0w.put("one_variant", c139656gF.oneVariant);
                                            mapA0w.put("player_type", c139656gF.playerType);
                                            mapA0w.put("position_in_unit", Integer.valueOf(c139656gF.positionInUnit));
                                            String str7 = c139656gF.vpSessionId;
                                            if (str7 != null) {
                                                mapA0w.put("vp_session_id", str7);
                                            }
                                            mapA0w.put(TraceFieldType.ContentLength, c139656gF.contentLength);
                                            mapA0w.put("request_type", c139656gF.requestType.name());
                                            mapA0w.put("x-fb-psid", c139656gF.playbackSessionId);
                                            mapA0w.put("x-fb-product-log", c139656gF.e2eTracingKey);
                                            long j = c139656gF.videoTimePositionUs;
                                            if (j >= 0) {
                                                ?? ValueOf = Long.valueOf(AbstractC93734aB.A07(j));
                                                str2 = "video_absolute_position_ms";
                                                map3 = ValueOf;
                                                mapA0w.put(str2, map3);
                                            }
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 11:
                                        case 12:
                                        case 13:
                                        case 14:
                                        case 15:
                                        case 17:
                                        case 20:
                                        case 21:
                                        case 23:
                                        case 25:
                                        case 26:
                                        case 27:
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                        case 34:
                                        default:
                                            mapA0w = AnonymousClass001.A0w();
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 10:
                                            P5R p5r = (P5R) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put(TraceFieldType.VideoId, p5r.videoId);
                                            mapA0w.put(TraceFieldType.ErrorDomain, p5r.errorDomain);
                                            mapA0w.put("debug_reason", p5r.errorDetails);
                                            ?? A00 = 0;
                                            try {
                                                enumC51000OiKValueOf = EnumC51000OiK.valueOf(p5r.errorCode);
                                            } catch (IllegalArgumentException | NullPointerException unused) {
                                                enumC51000OiKValueOf = null;
                                            }
                                            if (enumC51000OiKValueOf != null) {
                                                try {
                                                    A00 = enumC51000OiKValueOf.reliabilityLabel.A00();
                                                } catch (IllegalArgumentException | NullPointerException unused2) {
                                                }
                                                if (A00 == 0) {
                                                    A00 = p5r.errorCode;
                                                    HashMap map4 = A00;
                                                    if (enumC51000OiKValueOf != null) {
                                                        mapA0w.put(TraceFieldType.ErrorCode, Integer.valueOf(enumC51000OiKValueOf.errorCode));
                                                        mapA0w.put("error", enumC51000OiKValueOf.name());
                                                        map4 = A00;
                                                    }
                                                    str = "reliability_label";
                                                    mapValueOf = map4;
                                                    mapA0w.put(str, mapValueOf);
                                                    ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                                    break;
                                                }
                                            }
                                        case 16:
                                            P5Q p5q = (P5Q) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put(TraceFieldType.VideoId, p5q.videoId);
                                            mapA0w.put("is_followup_prefetch", p5q.isFollowUpPrefetch);
                                            str3 = "prefetch_cancel_reason";
                                            str4 = p5q.cancelReason;
                                            mapA0w.put(str3, str4);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 18:
                                            P5G p5g = (P5G) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            String str8 = p5g.loapStreamId;
                                            if (str8 == null) {
                                                str8 = p5g.videoId;
                                            }
                                            A02(p5g, str8, mapA0w);
                                            A01(p5g, "SEGMENT", mapA0w);
                                            HashMap mapA0w2 = AnonymousClass001.A0w();
                                            mapA0w2.put("lat", Integer.valueOf(p5g.latencyMs));
                                            String str9 = p5g.hitCache;
                                            if (str9 != null) {
                                                mapA0w2.put("hit", str9);
                                            }
                                            str = "metadata";
                                            mapValueOf = mapA0w2;
                                            mapA0w.put(str, mapValueOf);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 19:
                                            P5T p5t = (P5T) c50923Oh5;
                                            mapA0w = new HashMap(20);
                                            String str10 = p5t.loapStreamId;
                                            if (str10 == null) {
                                                str10 = p5t.videoId;
                                            }
                                            A02(p5t, str10, mapA0w);
                                            A01(p5t, "FRAME", mapA0w);
                                            HashMap mapA0w3 = AnonymousClass001.A0w();
                                            Map map5 = p5t.metadata;
                                            if (map5 != null) {
                                                mapA0w3.putAll(map5);
                                            }
                                            mapA0w3.put("flc", Integer.valueOf(p5t.isLocallyCached ? 1 : 0));
                                            str = "metadata";
                                            mapValueOf = mapA0w3;
                                            mapA0w.put(str, mapValueOf);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 22:
                                            P5F p5f = (P5F) c50923Oh5;
                                            mapA0w = new HashMap(20);
                                            String str11 = p5f.loapStreamId;
                                            if (str11 == null) {
                                                str11 = p5f.videoId;
                                            }
                                            A02(p5f, str11, mapA0w);
                                            A01(p5f, "SEGMENT", mapA0w);
                                            HashMap mapA0w4 = AnonymousClass001.A0w();
                                            Map map6 = p5f.metadata;
                                            if (map6 != null) {
                                                mapA0w4.putAll(map6);
                                            }
                                            mapA0w4.put("lat", Integer.valueOf(p5f.latencyMs));
                                            mapA0w4.put("flc", Integer.valueOf(p5f.isLocallyCached ? 1 : 0));
                                            mapA0w.put("metadata", mapA0w4);
                                            String str12 = p5f.hitCache;
                                            if (str12 != null) {
                                                mapA0w4.put("hit", str12);
                                            }
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 24:
                                            P5T p5t2 = (P5T) c50923Oh5;
                                            mapA0w = new HashMap(20);
                                            String str13 = p5t2.loapStreamId;
                                            if (str13 == null) {
                                                str13 = p5t2.videoId;
                                            }
                                            A02(p5t2, str13, mapA0w);
                                            A01(p5t2, "CUSTOM", mapA0w);
                                            Map map7 = p5t2.metadata;
                                            if (map7 != null) {
                                                str2 = "metadata";
                                                map3 = map7;
                                                mapA0w.put(str2, map3);
                                            }
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 28:
                                            P5K p5k = (P5K) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put(TraceFieldType.VideoId, p5k.mRequest.A0D.A0K);
                                            mapA0w.put("is_followup_prefetch", String.valueOf(p5k.mRequest.A0K));
                                            mapA0w.put(TraceFieldType.StreamType, String.valueOf(p5k.mRequest.A04));
                                            str = "prefetch_queue_size";
                                            mapValueOf = Integer.valueOf(p5k.mTaskQueueSize);
                                            mapA0w.put(str, mapValueOf);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 29:
                                            P5P p5p = (P5P) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put(TraceFieldType.VideoId, p5p.mRequest.A0D.A0K);
                                            mapA0w.put("is_followup_prefetch", String.valueOf(p5p.mRequest.A0K));
                                            c139376fn = p5p.mRequest;
                                            ?? ValueOf2 = String.valueOf(c139376fn.A04);
                                            str = TraceFieldType.StreamType;
                                            mapValueOf = ValueOf2;
                                            mapA0w.put(str, mapValueOf);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 30:
                                            P5S p5s = (P5S) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            C139376fn c139376fn2 = p5s.mRequest;
                                            if (c139376fn2 != null) {
                                                mapA0w.put(TraceFieldType.VideoId, c139376fn2.A0D.A0K);
                                                mapA0w.put("is_followup_prefetch", String.valueOf(p5s.mRequest.A0K));
                                                mapA0w.put(TraceFieldType.StreamType, String.valueOf(p5s.mRequest.A04));
                                                mapA0w.put("action_id", String.valueOf(p5s.mActionId));
                                                mapA0w.put("quality_label", String.valueOf(p5s.mRequest.A0H));
                                                mapA0w.put("prefetched_bytes", Integer.valueOf(p5s.mRequest.A02));
                                                AbstractC93734aB.A1U("is_followup_prefetch", mapA0w, p5s.mRequest.A0K);
                                            }
                                            String str14 = p5s.mCodec;
                                            if (str14 != null) {
                                                mapA0w.put("format_codec", str14);
                                            }
                                            String str15 = p5s.mContainerMimeType;
                                            if (str15 != null) {
                                                mapA0w.put("container_mime_type", str15);
                                            }
                                            mapA0w.put(Property.ICON_TEXT_FIT_HEIGHT, Integer.valueOf(p5s.mHeight));
                                            mapA0w.put(Property.ICON_TEXT_FIT_WIDTH, Integer.valueOf(p5s.mWidth));
                                            mapA0w.put("frame_rate", Float.valueOf(p5s.mFrameRate));
                                            mapA0w.put("average_bit_rate", Integer.valueOf(p5s.mAverageBitrate));
                                            mapA0w.put("peak_bit_rate", Integer.valueOf(p5s.mPeakBitrate));
                                            ?? r12 = p5s.mEncodingTag;
                                            if (r12 != null) {
                                                str2 = "encoding_tag";
                                                map3 = r12;
                                                mapA0w.put(str2, map3);
                                            }
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 31:
                                            C154947Li c154947Li = (C154947Li) c50923Oh5;
                                            mapA0w = new HashMap(100);
                                            mapA0w.put("time_ms", AnonymousClass002.A06());
                                            mapA0w.put(TraceFieldType.VideoId, c154947Li.videoId);
                                            mapA0w.put("url", c154947Li.url);
                                            mapA0w.put("error", c154947Li.exceptionMessage);
                                            mapA0w.put("is_prefetch", Boolean.valueOf(c154947Li.isPrefetch));
                                            mapA0w.put("prefetch_source", c154947Li.prefetchSource);
                                            mapA0w.put("transfer_start_duration_ms", Long.valueOf(c154947Li.transferStartDurationMs));
                                            mapA0w.put("seq_num", Integer.valueOf(c154947Li.transferSeqNum));
                                            mapA0w.put("cache_type", c154947Li.cacheType.mName);
                                            mapA0w.put("first_time_play", Boolean.valueOf(c154947Li.isFirstTimePlay));
                                            mapA0w.put("is_in_warmup", Boolean.valueOf(c154947Li.isInWarmup));
                                            mapA0w.put("play_origin", c154947Li.playOrigin);
                                            mapA0w.put("play_sub_origin", c154947Li.playSubOrigin);
                                            mapA0w.put("offset", Long.valueOf(c154947Li.startingByteOffset));
                                            mapA0w.put("req_length", Long.valueOf(c154947Li.requestedLength));
                                            EnumC132956Mw enumC132956MwA002 = EnumC132956Mw.A00(c154947Li.streamType);
                                            mapA0w.put(TraceFieldType.StreamType, enumC132956MwA002.name);
                                            mapA0w.put("is_live", Boolean.valueOf(EnumC132956Mw.A01(enumC132956MwA002)));
                                            mapA0w.put("segment_duration_ms", Integer.valueOf(c154947Li.segmentDurationMs));
                                            mapA0w.put("data_source_factory", c154947Li.dataSourceFactory);
                                            mapA0w.put("quality_label", c154947Li.qualityLabel);
                                            mapA0w.put("connection_quality", c154947Li.connectionQuality);
                                            mapA0w.put("network_priority", Integer.valueOf(c154947Li.networkPriority));
                                            mapA0w.put("avg_bitrate", Long.valueOf(c154947Li.avgBitrate));
                                            mapA0w.put("is_lowest_bitrate", Boolean.valueOf(c154947Li.isLowestBitrate));
                                            mapA0w.put("buffered_duration_ms", Integer.valueOf(c154947Li.bufferedDurationMs));
                                            mapA0w.put("start_video_bw", Long.valueOf(c154947Li.startVideoBandwidth));
                                            mapA0w.put("start_video_ttfb", Long.valueOf(c154947Li.startVideoTTFB));
                                            mapA0w.put("is_spherical", Boolean.valueOf(c154947Li.isSpherical));
                                            mapA0w.put(TraceFieldType.isSponsored, Boolean.valueOf(c154947Li.isSponsored));
                                            mapA0w.put("is_templated_manifest", Boolean.valueOf(c154947Li.isTemplatedManifest));
                                            mapA0w.put("is_fbms", Boolean.valueOf(c154947Li.isFBMS));
                                            mapA0w.put("is_manifest_dynamic", Boolean.valueOf(c154947Li.isManifestDynamic));
                                            mapA0w.put("is_fb_predictive_dash", Boolean.valueOf(c154947Li.isFbPredictiveDASH));
                                            mapA0w.put("video_bandwidth_estimate_str", c154947Li.videoBandwidthEstimateStr);
                                            mapA0w.put("player_id", Long.valueOf(c154947Li.playerId));
                                            mapA0w.put("request_queue_time_ms", Long.valueOf(c154947Li.requestQueueDurationMs));
                                            mapA0w.put("transfer_start", Long.valueOf(c154947Li.transferStartDurationMs));
                                            mapA0w.put("buffer_duration_ms", Integer.valueOf(c154947Li.bufferedDurationMs));
                                            mapA0w.put("seq", Integer.valueOf(c154947Li.transferSeqNum));
                                            mapA0w.put("start_bandwidth", Long.valueOf(c154947Li.startVideoBandwidth));
                                            mapA0w.put("is_cached", Boolean.valueOf(C18O.A1W(c154947Li.cacheType, EnumC139586g8.CACHED)));
                                            mapA0w.put(TraceFieldType.Bitrate, Long.valueOf(c154947Li.avgBitrate));
                                            mapA0w.put("segment_start_ms", Long.valueOf(c154947Li.segmentStartMs));
                                            mapA0w.put("is_skip_ahead_chunk", Boolean.valueOf(c154947Li.isSkipAheadChunk));
                                            mapA0w.put("in_rewound_state", Boolean.valueOf(c154947Li.inRewoundState));
                                            mapA0w.put("num_segments_to_end_of_manifest", Long.valueOf(c154947Li.numSegmentsToEndOfManifest));
                                            String str16 = c154947Li.exceptionMessage;
                                            if (str16 != null) {
                                                mapA0w.put("exception", str16.replace(',', ';'));
                                            }
                                            mapA0w.put("upstream_ttfb", Long.valueOf(c154947Li.upstreamTTFB));
                                            mapA0w.put("tigon_session_id", c154947Li.tigonSessionId);
                                            mapA0w.put("tigon_transaction_id", c154947Li.tigonTransactionId);
                                            mapA0w.put("app_net_session_id", c154947Li.appNetSessionId);
                                            mapA0w.put("manifest_first_segment_start", Long.valueOf(c154947Li.manifestFirstSegmentStartTs));
                                            mapA0w.put("manifest_last_segment_end", Long.valueOf(c154947Li.manifestLastSegmentEndTs));
                                            mapA0w.put("manifest_num_segments", Long.valueOf(c154947Li.manifestNumSegments));
                                            mapA0w.put("buffer_duration_at_data_spec_creation", Integer.valueOf(c154947Li.bufferedDurationMsAtDataSpecCreation));
                                            mapA0w.put("data_spec_creation_time_ms", Long.valueOf(c154947Li.dataSpecCreationTimeMs));
                                            mapA0w.put("chunked_transfer", Boolean.valueOf(c154947Li.isChunkedTransfer));
                                            mapA0w.put("predicted_url", Boolean.valueOf(c154947Li.isPredictedURL));
                                            mapA0w.put("expected_pred_num", Integer.valueOf(c154947Li.expectedPredictedNumber));
                                            mapA0w.put("pred_num_map", Integer.valueOf(c154947Li.predictedNumberMapping));
                                            mapA0w.put("edge_hit", c154947Li.edgeHit);
                                            mapA0w.put("origin_hit", c154947Li.originHit);
                                            mapA0w.put("format_codec", c154947Li.codec);
                                            mapA0w.put("cdn_time", Long.valueOf(c154947Li.cdnResponseTime));
                                            mapA0w.put(TraceFieldType.ContentType, c154947Li.contentType);
                                            mapA0w.put("latest_segment_id", Integer.valueOf(c154947Li.latestSegmentId));
                                            mapA0w.put("confidence_based_bitrate_estimate", Long.valueOf(c154947Li.confidenceBasedBitrateEstimate));
                                            mapA0w.put("confidence_pct_for_bitrate_estimate", Integer.valueOf(c154947Li.confidencePctForBitrateEstimate));
                                            mapA0w.put("minimum_load_position_ms", Integer.valueOf(c154947Li.minimumLoadPositionMs));
                                            mapA0w.put("one_req_wave", c154947Li.oneReqWave);
                                            mapA0w.put("one_res_wave", c154947Li.oneResWave);
                                            mapA0w.put("one_observed", c154947Li.oneObserved);
                                            mapA0w.put("one_variant", c154947Li.oneVariant);
                                            mapA0w.put("player_type", c154947Li.playerType);
                                            mapA0w.put("position_in_unit", Integer.valueOf(c154947Li.positionInUnit));
                                            String str17 = c154947Li.vpSessionId;
                                            if (str17 != null) {
                                                mapA0w.put("vp_session_id", str17);
                                            }
                                            str3 = TraceFieldType.ContentLength;
                                            str4 = c154947Li.contentLength;
                                            mapA0w.put(str3, str4);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 32:
                                            HttpTransferRequestedEvent httpTransferRequestedEvent = (HttpTransferRequestedEvent) c50923Oh5;
                                            mapA0w = new HashMap(100);
                                            mapA0w.put("time_ms", AnonymousClass002.A06());
                                            mapA0w.put(TraceFieldType.VideoId, httpTransferRequestedEvent.videoId);
                                            mapA0w.put("url", httpTransferRequestedEvent.url);
                                            mapA0w.put("error", httpTransferRequestedEvent.exceptionMessage);
                                            mapA0w.put("is_prefetch", Boolean.valueOf(httpTransferRequestedEvent.isPrefetch));
                                            mapA0w.put("prefetch_source", httpTransferRequestedEvent.prefetchSource);
                                            mapA0w.put("seq_num", Integer.valueOf(httpTransferRequestedEvent.transferSeqNum));
                                            mapA0w.put("cache_type", httpTransferRequestedEvent.cacheType.mName);
                                            mapA0w.put("first_time_play", Boolean.valueOf(httpTransferRequestedEvent.isFirstTimePlay));
                                            mapA0w.put("is_in_warmup", Boolean.valueOf(httpTransferRequestedEvent.isInWarmup));
                                            mapA0w.put("play_origin", httpTransferRequestedEvent.playOrigin);
                                            mapA0w.put("play_sub_origin", httpTransferRequestedEvent.playSubOrigin);
                                            mapA0w.put("offset", Long.valueOf(httpTransferRequestedEvent.startingByteOffset));
                                            mapA0w.put("req_length", Long.valueOf(httpTransferRequestedEvent.requestedLength));
                                            EnumC132956Mw enumC132956MwA003 = EnumC132956Mw.A00(httpTransferRequestedEvent.streamType);
                                            mapA0w.put(TraceFieldType.StreamType, enumC132956MwA003.name);
                                            mapA0w.put("is_live", Boolean.valueOf(EnumC132956Mw.A01(enumC132956MwA003)));
                                            mapA0w.put("segment_duration_ms", Integer.valueOf(httpTransferRequestedEvent.segmentDurationMs));
                                            mapA0w.put("data_source_factory", httpTransferRequestedEvent.dataSourceFactory);
                                            mapA0w.put("quality_label", httpTransferRequestedEvent.qualityLabel);
                                            mapA0w.put("network_priority", Integer.valueOf(httpTransferRequestedEvent.networkPriority));
                                            mapA0w.put("avg_bitrate", Long.valueOf(httpTransferRequestedEvent.avgBitrate));
                                            mapA0w.put("is_lowest_bitrate", Boolean.valueOf(httpTransferRequestedEvent.isLowestBitrate));
                                            mapA0w.put("buffered_duration_ms", Integer.valueOf(httpTransferRequestedEvent.bufferedDurationMs));
                                            mapA0w.put("start_video_bw", Long.valueOf(httpTransferRequestedEvent.startVideoBandwidth));
                                            mapA0w.put("start_video_ttfb", Long.valueOf(httpTransferRequestedEvent.startVideoTTFB));
                                            mapA0w.put("is_spherical", Boolean.valueOf(httpTransferRequestedEvent.isSpherical));
                                            mapA0w.put(TraceFieldType.isSponsored, Boolean.valueOf(httpTransferRequestedEvent.isSponsored));
                                            mapA0w.put("is_templated_manifest", Boolean.valueOf(httpTransferRequestedEvent.isTemplatedManifest));
                                            mapA0w.put("is_fbms", Boolean.valueOf(httpTransferRequestedEvent.isFBMS));
                                            mapA0w.put("is_manifest_dynamic", Boolean.valueOf(httpTransferRequestedEvent.isManifestDynamic));
                                            mapA0w.put("is_fb_predictive_dash", Boolean.valueOf(httpTransferRequestedEvent.isFbPredictiveDASH));
                                            mapA0w.put("video_bandwidth_estimate_str", httpTransferRequestedEvent.videoBandwidthEstimateStr);
                                            mapA0w.put("player_id", Long.valueOf(httpTransferRequestedEvent.playerId));
                                            mapA0w.put("buffer_duration_ms", Integer.valueOf(httpTransferRequestedEvent.bufferedDurationMs));
                                            mapA0w.put("seq", Integer.valueOf(httpTransferRequestedEvent.transferSeqNum));
                                            mapA0w.put("start_bandwidth", Long.valueOf(httpTransferRequestedEvent.startVideoBandwidth));
                                            mapA0w.put("is_cached", Boolean.valueOf(C18O.A1W(httpTransferRequestedEvent.cacheType, EnumC139586g8.CACHED)));
                                            mapA0w.put(TraceFieldType.Bitrate, Long.valueOf(httpTransferRequestedEvent.avgBitrate));
                                            mapA0w.put("segment_start_ms", Long.valueOf(httpTransferRequestedEvent.segmentStartMs));
                                            mapA0w.put("is_skip_ahead_chunk", Boolean.valueOf(httpTransferRequestedEvent.isSkipAheadChunk));
                                            mapA0w.put("in_rewound_state", Boolean.valueOf(httpTransferRequestedEvent.inRewoundState));
                                            mapA0w.put("num_segments_to_end_of_manifest", Long.valueOf(httpTransferRequestedEvent.numSegmentsToEndOfManifest));
                                            String str18 = httpTransferRequestedEvent.exceptionMessage;
                                            if (str18 != null) {
                                                mapA0w.put("exception", str18.replace(',', ';'));
                                            }
                                            mapA0w.put("upstream_ttfb", Long.valueOf(httpTransferRequestedEvent.upstreamTTFB));
                                            mapA0w.put("manifest_first_segment_start", Long.valueOf(httpTransferRequestedEvent.manifestFirstSegmentStartTs));
                                            mapA0w.put("manifest_last_segment_end", Long.valueOf(httpTransferRequestedEvent.manifestLastSegmentEndTs));
                                            mapA0w.put("manifest_num_segments", Long.valueOf(httpTransferRequestedEvent.manifestNumSegments));
                                            mapA0w.put("buffer_duration_at_data_spec_creation", Integer.valueOf(httpTransferRequestedEvent.bufferedDurationMsAtDataSpecCreation));
                                            mapA0w.put("data_spec_creation_time_ms", Long.valueOf(httpTransferRequestedEvent.dataSpecCreationTimeMs));
                                            mapA0w.put("chunked_transfer", Boolean.valueOf(httpTransferRequestedEvent.isChunkedTransfer));
                                            mapA0w.put("predicted_url", Boolean.valueOf(httpTransferRequestedEvent.isPredictedURL));
                                            mapA0w.put("expected_pred_num", Integer.valueOf(httpTransferRequestedEvent.expectedPredictedNumber));
                                            mapA0w.put("pred_num_map", Integer.valueOf(httpTransferRequestedEvent.predictedNumberMapping));
                                            mapA0w.put("format_codec", httpTransferRequestedEvent.codec);
                                            mapA0w.put("cdn_time", Long.valueOf(httpTransferRequestedEvent.cdnResponseTime));
                                            mapA0w.put(TraceFieldType.ContentType, httpTransferRequestedEvent.contentType);
                                            mapA0w.put("latest_segment_id", Integer.valueOf(httpTransferRequestedEvent.latestSegmentId));
                                            mapA0w.put("confidence_based_bitrate_estimate", Long.valueOf(httpTransferRequestedEvent.confidenceBasedBitrateEstimate));
                                            mapA0w.put("confidence_pct_for_bitrate_estimate", Integer.valueOf(httpTransferRequestedEvent.confidencePctForBitrateEstimate));
                                            mapA0w.put("minimum_load_position_ms", Integer.valueOf(httpTransferRequestedEvent.minimumLoadPositionMs));
                                            mapA0w.put("one_req_wave", httpTransferRequestedEvent.oneReqWave);
                                            mapA0w.put("one_res_wave", httpTransferRequestedEvent.oneResWave);
                                            mapA0w.put("one_observed", httpTransferRequestedEvent.oneObserved);
                                            mapA0w.put("one_variant", httpTransferRequestedEvent.oneVariant);
                                            mapA0w.put("player_type", httpTransferRequestedEvent.playerType);
                                            mapA0w.put("position_in_unit", Integer.valueOf(httpTransferRequestedEvent.positionInUnit));
                                            ?? r13 = httpTransferRequestedEvent.vpSessionId;
                                            if (r13 != null) {
                                                str2 = "vp_session_id";
                                                map3 = r13;
                                                mapA0w.put(str2, map3);
                                            }
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                            PrefetchTaskDataFetchIssuedEvent prefetchTaskDataFetchIssuedEvent = (PrefetchTaskDataFetchIssuedEvent) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put(TraceFieldType.VideoId, prefetchTaskDataFetchIssuedEvent.mVideoId);
                                            mapA0w.put("is_followup_prefetch", prefetchTaskDataFetchIssuedEvent.mIsFollowupPrefetch);
                                            str3 = TraceFieldType.StreamType;
                                            str4 = prefetchTaskDataFetchIssuedEvent.mStreamType;
                                            mapA0w.put(str3, str4);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case 36:
                                            PrefetchTaskDataFetchCompletedEvent prefetchTaskDataFetchCompletedEvent = (PrefetchTaskDataFetchCompletedEvent) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put(TraceFieldType.VideoId, prefetchTaskDataFetchCompletedEvent.mVideoId);
                                            mapA0w.put("is_followup_prefetch", prefetchTaskDataFetchCompletedEvent.mIsFollowupPrefetch);
                                            mapA0w.put(TraceFieldType.StreamType, prefetchTaskDataFetchCompletedEvent.mStreamType);
                                            mapA0w.put("total_bytes_prefetched", String.valueOf(prefetchTaskDataFetchCompletedEvent.mTotalBytesPrefetched));
                                            mapA0w.put("network_bytes_prefetched", String.valueOf(prefetchTaskDataFetchCompletedEvent.mNetworkBytesPrefetched));
                                            mapA0w.put("duration_prefetched_ms", String.valueOf(prefetchTaskDataFetchCompletedEvent.mDurationPrefetchedMs));
                                            str = "bytes_calculation_origin";
                                            mapValueOf = String.valueOf(prefetchTaskDataFetchCompletedEvent.mBytesCalculationOrigin);
                                            mapA0w.put(str, mapValueOf);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                            FirstDataSegmentCacheCheckStartEvent firstDataSegmentCacheCheckStartEvent = (FirstDataSegmentCacheCheckStartEvent) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put(TraceFieldType.VideoId, firstDataSegmentCacheCheckStartEvent.videoId);
                                            mapA0w.put("player_id", Long.valueOf(firstDataSegmentCacheCheckStartEvent.playerId));
                                            mapA0w.put(TraceFieldType.StreamType, EnumC132956Mw.A00(firstDataSegmentCacheCheckStartEvent.streamType).name);
                                            mapA0w.put("video_absolute_position_ms", Long.valueOf(firstDataSegmentCacheCheckStartEvent.startPos));
                                            str = "req_length";
                                            mapValueOf = Long.valueOf(firstDataSegmentCacheCheckStartEvent.requestLength);
                                            mapA0w.put(str, mapValueOf);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                            FirstDataSegmentCacheCheckEndEvent firstDataSegmentCacheCheckEndEvent = (FirstDataSegmentCacheCheckEndEvent) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put(TraceFieldType.VideoId, firstDataSegmentCacheCheckEndEvent.videoId);
                                            mapA0w.put("player_id", Long.valueOf(firstDataSegmentCacheCheckEndEvent.playerId));
                                            mapA0w.put(TraceFieldType.StreamType, EnumC132956Mw.A00(firstDataSegmentCacheCheckEndEvent.streamType).name);
                                            mapA0w.put("cache_type", firstDataSegmentCacheCheckEndEvent.cacheType.mName);
                                            mapA0w.put("video_absolute_position_ms", Long.valueOf(firstDataSegmentCacheCheckEndEvent.startPos));
                                            mapA0w.put("req_length", Long.valueOf(firstDataSegmentCacheCheckEndEvent.requestLength));
                                            str = "bytes_length";
                                            mapValueOf = Long.valueOf(firstDataSegmentCacheCheckEndEvent.readByteLength);
                                            mapA0w.put(str, mapValueOf);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                            P5O p5o = (P5O) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put(TraceFieldType.VideoId, p5o.mRequest.A0D.A0K);
                                            mapA0w.put("is_followup_prefetch", String.valueOf(p5o.mRequest.A0K));
                                            c139376fn = p5o.mRequest;
                                            ?? ValueOf22 = String.valueOf(c139376fn.A04);
                                            str = TraceFieldType.StreamType;
                                            mapValueOf = ValueOf22;
                                            mapA0w.put(str, mapValueOf);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                            P5I p5i = (P5I) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put(TraceFieldType.VideoId, p5i.mRequest.A0D.A0K);
                                            mapA0w.put("is_followup_prefetch", String.valueOf(p5i.mRequest.A0K));
                                            c139376fn = p5i.mRequest;
                                            ?? ValueOf222 = String.valueOf(c139376fn.A04);
                                            str = TraceFieldType.StreamType;
                                            mapValueOf = ValueOf222;
                                            mapA0w.put(str, mapValueOf);
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                            P5L p5l = (P5L) c50923Oh5;
                                            mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put(TraceFieldType.VideoId, p5l.videoId);
                                            mapA0w.put("event_domain", p5l.eventDomain);
                                            mapA0w.put("debug_reason", p5l.eventDetails);
                                            Map map8 = p5l.annotations;
                                            if (map8 != null && !map8.isEmpty()) {
                                                mapA0w.put("annotations", p5l.annotations);
                                            }
                                            ((C111265Jo) c116865eN2.A00.get()).A02(strA00, mapA0w);
                                            break;
                                    }
                                }
                            } else {
                                C18960nH.A0O("HeroSharedEventLogger", "Analytics logging for serviceEvent type %s is not supported", c50923Oh5.mEventType.name());
                            }
                        }
                    }
                    InterfaceC162867jW interfaceC162867jW2 = this.A02;
                    if (interfaceC162867jW2 != null) {
                        interfaceC162867jW2.ASK(c50923Oh5, i);
                    }
                }
            });
            if (A01(fbVpsController).reportExceptionAsMME) {
                C157817af.A02.A01 = new R9T((C0NX) C273418w.A0D(fbVpsController.A0K));
            }
            c115635cD.A0D = fbVpsController.A01;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) fbVpsController.A0D.A00.get();
            C4JC c4jcA06 = AbstractC28041Cc.A04.A06("video_data_saver_enabled");
            C24750yX.A0C(c4jcA06);
            boolean zAc7 = fbSharedPreferences.Ac7((C28051Cd) c4jcA06, false);
            C0T6.A01("HeroManager.onDataSaverChanged", 221106347);
            try {
                AbstractC116665e2.A02("datasaver changed to: %s", String.valueOf(zAc7));
                C115825ca c115825ca = c115635cD.A09;
                if (c115825ca != null) {
                    c115825ca.A02 = zAc7;
                }
                C0T6.A00(-1454154462);
            } catch (Throwable th) {
                C0T6.A00(1944055012);
                throw th;
            }
        }
        if (A01(fbVpsController).enablePlaybackMLPrediction) {
            C0M4 c0m4 = fbVpsController.A0I.A00;
            C48185MvW c48185MvW = (C48185MvW) c0m4.get();
            AbstractC93754aD.A0z(c48185MvW.A02).scheduleAtFixedRate(new OCN(C1BN.A03(), c48185MvW), 0L, C18N.A08(AbstractC93744aC.A0L(c48185MvW.A03), 36597274595888915L), TimeUnit.SECONDS);
            C208439vL c208439vL = A4a.A0G;
            A4a a4aA00 = c208439vL.A00();
            int i = A01(fbVpsController).playbackMLEvaluationCyclePeriod_s;
            int i2 = A01(fbVpsController).playbackMLEvaluationExpirePeriod_s;
            A01(fbVpsController);
            A01(fbVpsController);
            A01(fbVpsController);
            boolean z = A01(fbVpsController).enableVodPlaybackMLPrediction;
            synchronized (a4aA00) {
                A4a.A0E = true;
                A4a.A0C = i;
                A4a.A0D = i2;
                A4a.A0F = z;
            }
            A4a a4aA002 = c208439vL.A00();
            C48185MvW c48185MvW2 = (C48185MvW) c0m4.get();
            synchronized (a4aA002) {
                a4aA002.A04 = c48185MvW2;
            }
        }
        if (A01(fbVpsController).enableAudioDubbingSupport) {
            C116885eQ c116885eQ = C116885eQ.A02;
            C186628qL c186628qL = new C186628qL(fbVpsController, 8);
            synchronized (c116885eQ) {
                C116885eQ.A01 = c186628qL;
            }
            C186628qL c186628qL2 = new C186628qL(fbVpsController, 9);
            synchronized (c116885eQ) {
                C116885eQ.A00 = c186628qL2;
            }
        }
        int i3 = A01(fbVpsController).customizedDRCEffectType;
        if (-1 <= i3 && i3 < 7) {
            C105744xz c105744xz = C105744xz.A02;
            C50888OgQ c50888OgQ = new C50888OgQ(fbVpsController, 31);
            synchronized (c105744xz) {
                C105744xz.A01 = c50888OgQ;
            }
        }
        AbstractC116675e3.A0N = ((MobileConfigUnsafeContext) C103434sb.A00(A00(fbVpsController))).Ac4(72340366101320499L);
        AbstractC116675e3.A0E = new C186628qL(fbVpsController, 10);
        AbstractC116675e3.A0G = new C186628qL(fbVpsController, 11);
        AbstractC116675e3.A0C = C116915eT.A00;
        AbstractC116675e3.A0F = C116925eU.A00;
        AbstractC116675e3.A0D = new C186628qL(fbVpsController, 12);
        C08540Fu c08540FuA0E = C05A.A0E();
        EnumC116765eC enumC116765eC = EnumC116765eC.A03;
        C24750yX.A0G(c08540FuA0E, 2);
        AbstractC116675e3.A08 = new C116785eE(enumC116765eC, EnumC116775eD.A0J, C05A.A0D(new C03R(EnumC116935eV.A08, Integer.valueOf((int) A01(fbVpsController).gen.smart_player_memory_red_watermark_ms)), new C03R(EnumC116935eV.A09, Integer.valueOf((int) A01(fbVpsController).gen.smart_player_memory_yellow_watermark_ms)), new C03R(EnumC116935eV.A0B, Integer.valueOf((int) A01(fbVpsController).gen.smart_player_severe_thermal_watermark_ms)), new C03R(EnumC116935eV.A03, Integer.valueOf((int) A01(fbVpsController).gen.smart_player_low_battery_threshold_percent)), new C03R(EnumC116935eV.A06, Integer.valueOf((int) A01(fbVpsController).gen.smart_player_low_battery_watermark_ms))));
        C116945eW c116945eW = C116945eW.A00;
        String str = A01(fbVpsController).gen.dav1d_smart_player_config_json;
        C24750yX.A0B(str);
        AbstractC116675e3.A03 = c116945eW.A00(str);
        String str2 = A01(fbVpsController).gen.preload_smart_player_config_json;
        C24750yX.A0B(str2);
        AbstractC116675e3.A0A = c116945eW.A00(str2);
        String str3 = A01(fbVpsController).gen.dav1d_smart_player_latency_config_json;
        C24750yX.A0B(str3);
        AbstractC116675e3.A02 = c116945eW.A00(str3);
        String str4 = A01(fbVpsController).gen.dav1d_dynamic_initial_buffer_size_bytes;
        C24750yX.A0B(str4);
        AbstractC116675e3.A01 = c116945eW.A00(str4);
        String str5 = A01(fbVpsController).gen.dav1d_initial_buffer_size_after_error_bytes;
        C24750yX.A0B(str5);
        AbstractC116675e3.A07 = c116945eW.A00(str5);
        String str6 = A01(fbVpsController).gen.dynamic_player_pool_size_json_config;
        C24750yX.A0B(str6);
        AbstractC116675e3.A04 = c116945eW.A00(str6);
        String str7 = A01(fbVpsController).gen.hero_thread_priority_json_config;
        C24750yX.A0B(str7);
        AbstractC116675e3.A06 = c116945eW.A00(str7);
        String str8 = A01(fbVpsController).gen.prefetch_thread_priority_json_config;
        C24750yX.A0B(str8);
        AbstractC116675e3.A09 = c116945eW.A00(str8);
        C116955eX c116955eX = C116955eX.A06;
        C116955eX.A01 = A01(fbVpsController).gen.smart_player_action_runnable_delay_ms;
        C116955eX.A05 = A01(fbVpsController).gen.enable_product_config_pool_resize;
        C116955eX.A00 = A01(fbVpsController).gen.product_config_pool_resize_min_interval;
        c116955eX.A00();
        C187628sF c187628sF = new C187628sF(fbVpsController, 19);
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) C28231Dh.A01(fbVpsController.A02, 65619)));
        c1Dq.A05(c187628sF, "com.facebook.common.connectionstatus.FbDataConnectionManager.DATA_CONNECTION_STATE_CHANGE");
        c1Dq.A02().Cm1();
    }

    public static final void A04(FbVpsController fbVpsController) {
        long nanos;
        TimeUnit timeUnit;
        TimeUnit timeUnit2;
        ArrayList arrayList = new ArrayList();
        AnonymousClass001.A1J(arrayList, ((MobileConfigUnsafeContext) C103434sb.A01(A00(fbVpsController))).Ac4(36311556228582818L) ? (int) Looper.getMainLooper().getThread().getId() : Process.myPid());
        Integer numValueOf = fbVpsController.A00;
        if (numValueOf == null || numValueOf.intValue() == -1) {
            numValueOf = Integer.valueOf(AbstractC103494sh.A00());
        }
        fbVpsController.A00 = numValueOf;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        if (iIntValue == -1 || numValueOf2 == null) {
            return;
        }
        arrayList.add(numValueOf2);
        int[] iArrA18 = AbstractC12100Xa.A18(arrayList);
        if (Build.VERSION.SDK_INT >= 31) {
            PerformanceHintManager performanceHintManager = (PerformanceHintManager) fbVpsController.A02.getSystemService(PerformanceHintManager.class);
            if (A00(fbVpsController).A0E == 0) {
                if (A00(fbVpsController).A0W) {
                    timeUnit = TimeUnit.NANOSECONDS;
                    timeUnit2 = TimeUnit.SECONDS;
                } else {
                    timeUnit = TimeUnit.SECONDS;
                    timeUnit2 = TimeUnit.MICROSECONDS;
                }
                nanos = timeUnit.convert(90000L, timeUnit2);
            } else {
                nanos = TimeUnit.SECONDS.toNanos(A00(fbVpsController).A0E);
            }
            if (performanceHintManager != null) {
                performanceHintManager.createHintSession(iArrA18, nanos);
            }
        }
    }

    public static final void A05(FbVpsController fbVpsController) throws Throwable {
        int i;
        C115805cY c115805cYA00;
        Pair pair;
        C115635cD c115635cD = fbVpsController.A0Y;
        if (c115635cD == null) {
            return;
        }
        C0M4 c0m4 = fbVpsController.A0C.A00;
        String strA0J = ((FbNetworkManager) c0m4.get()).A0J();
        C0T6.A01("HeroManager.networkTypeChanged", -975331615);
        try {
            AbstractC116665e2.A02("network type changed to: %s", strA0J);
            boolean z = C115805cY.A01;
            synchronized (C115805cY.class) {
                try {
                    c115805cYA00 = C115805cY.A02.A00();
                } finally {
                }
            }
            synchronized (c115805cYA00) {
                try {
                    if (C115805cY.A01) {
                        Deque deque = c115805cYA00.A00;
                        if (deque.size() >= 2) {
                            deque.poll();
                        }
                        if (deque.isEmpty() || (pair = (Pair) deque.peekLast()) == null || !C24750yX.areEqual(pair.first, strA0J)) {
                            deque.offer(Pair.create(strA0J, Long.valueOf(SystemClock.elapsedRealtime())));
                        }
                    }
                } finally {
                }
            }
            C115825ca c115825ca = c115635cD.A09;
            if (c115825ca != null) {
                c115825ca.A00 = strA0J.toUpperCase(Locale.US);
            }
            if (c115635cD.A0g != null) {
                C116395db c116395db = c115635cD.A0g;
                C0T6.A01("HeroServicePlayerPool.networkTypeChanged", -1796698542);
                try {
                    for (C118845ii c118845ii : c116395db.A03.A06().values()) {
                        C0T6.A01("HeroServicePlayer.networkTypeChanged", 911516585);
                        try {
                            C118845ii.A0E(c118845ii.A0B.obtainMessage(40, strA0J), c118845ii);
                            C0T6.A00(786610004);
                        } catch (Throwable th) {
                            C0T6.A00(1050146086);
                            throw th;
                        }
                    }
                    C0T6.A00(-1842209830);
                } catch (Throwable th2) {
                    C0T6.A00(-745738441);
                    throw th2;
                }
            }
            C0T6.A00(1929902121);
            EnumC57652i8 enumC57652i8A06 = ((FbDataConnectionManager) fbVpsController.A09.A00.get()).A06();
            C24750yX.A0C(enumC57652i8A06);
            String string = enumC57652i8A06.toString();
            C0T6.A01("HeroManager.dataConnectionQualityChanged", 1781490975);
            try {
                AbstractC116665e2.A02("data connection quality changed to: %s", string);
                if (c115825ca != null) {
                    c115825ca.A01 = string;
                }
                C0T6.A00(-630421400);
                AbstractC116675e3.A0B = ((FbNetworkManager) c0m4.get()).A0J();
                String string2 = C115755cT.A02((C115755cT) c115635cD.A0a.get()).toString();
                C96514fa c96514faA00 = AbstractC96244f4.A00(fbVpsController.A02, new C96224f2(C0RG.A01, "android_device"));
                EnumC96304fB enumC96304fB = EnumC96304fB.A05;
                if (string2 == null) {
                    C24750yX.A0F(string2);
                }
                c96514faA00.A00(enumC96304fB, string2);
            } catch (Throwable th3) {
                th = th3;
                i = 633510690;
                C0T6.A00(i);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            i = 2107279289;
        }
    }

    public static final void A06(final FbVpsController fbVpsController) {
        A00(fbVpsController);
        if (C103484sg.A05) {
            return;
        }
        ((Executor) fbVpsController.A0J.A00.get()).execute(new Runnable() { // from class: X.4sj
            public static final String __redex_internal_original_name = "FbVpsController$startHeroKeepAliveServiceIfNeeded$1";

            @Override // java.lang.Runnable
            public final void run() {
                C103484sg c103484sg;
                ServiceConnection serviceConnection;
                Context context = this.A00.A02;
                if (C103484sg.A05) {
                    return;
                }
                synchronized (HeroKeepAliveService.class) {
                    if (!C103484sg.A05) {
                        C103484sg.A05 = true;
                        C103484sg c103484sg2 = C103484sg.A04;
                        if (c103484sg2 == null) {
                            Context applicationContext = context.getApplicationContext();
                            C24750yX.A0C(applicationContext);
                            c103484sg2 = new C103484sg(applicationContext);
                            C103484sg.A04 = c103484sg2;
                        }
                        if (c103484sg2.A03 == null && (c103484sg = C103484sg.A04) != null && (serviceConnection = c103484sg.A02) != null) {
                            try {
                                try {
                                    c103484sg.A03 = Boolean.valueOf(c103484sg.A00.bindService(c103484sg.A01, serviceConnection, 513));
                                    Object[] objArr = {c103484sg.A03};
                                    if (AbstractC103564sq.A00) {
                                        AbstractC103564sq.A02("HeroKeepAliveService.Client", "Finished mApplicationContext.bindService, bindResult %b", objArr);
                                    }
                                } catch (SecurityException e) {
                                    AbstractC103564sq.A03("HeroKeepAliveService.Client", "SecurityException when bindService", e);
                                }
                            } catch (RuntimeException e2) {
                                if (e2.getCause() == null || !(e2.getCause() instanceof DeadObjectException)) {
                                    throw e2;
                                }
                                AbstractC103564sq.A03("HeroKeepAliveService.Client", "DeadObjectException when binding service", new Object[0]);
                            }
                        }
                    }
                }
            }
        });
    }

    private final void A07(C139376fn c139376fn, C189218vm c189218vm, boolean z) {
        String str;
        C131986Jb c131986Jb;
        String str2;
        if (!((MobileConfigUnsafeContext) C103434sb.A01(A00(this))).Ac4(36310894795556512L)) {
            if (C139426fs.A08) {
                C139426fs.A08 = false;
                C139446fu c139446fu = C139426fs.A06;
                if (c139446fu.A05) {
                    c139446fu.A05 = false;
                    c139446fu.A04.execute(new O94(c139446fu));
                    return;
                }
                return;
            }
            return;
        }
        if (!C139426fs.A08) {
            C139426fs.A08 = true;
            C139426fs.A06.A05 = true;
        }
        AbstractC33121bL.A0K(c139376fn, A01(this));
        ArrayMap arrayMap = new ArrayMap();
        if (C24750yX.areEqual(c139376fn.A0S, AbstractC165597oP.A00(63)) && (str2 = (c131986Jb = c139376fn.A0D).A0D) != null) {
            String str3 = c131986Jb.A0C;
            C24750yX.A0B(str3);
            arrayMap.put("FB_PRODUCT", AbstractC202079iM.A00(str3, str2));
        }
        if (c189218vm != null) {
            C88d c88d = c189218vm.A07;
            arrayMap.put("PRODUCT_KEY", c88d.key);
            arrayMap.put("PRODUCT_PLAYER_INTERFACE_TYPE", c88d.playerInterfaceType);
            arrayMap.put("PRODUCT_CONSUMPTION_SURFACE", c88d.consumptionSurface);
            switch (c189218vm.A0A.intValue()) {
                case 0:
                    str = "GRAPHQL";
                    break;
                case 1:
                    str = "UI";
                    break;
                case 2:
                    str = "CSR_CACHE";
                    break;
                default:
                    str = "DEFAULT";
                    break;
            }
            arrayMap.put("PRODUCT_CALLSITE_TYPE", str);
        }
        arrayMap.put("IS_STARTUP_PREFETCH", true);
        arrayMap.put("IS_PREFETCH_ON_APPCHOREOGRAPHER", Boolean.valueOf(z));
        if (arrayMap.isEmpty()) {
            return;
        }
        C139426fs.A07.A01(arrayMap, c139376fn.A0D.A0K, String.valueOf(c139376fn.A0K));
    }

    public final C115635cD A08() {
        if (this.A0Y != null) {
            A06(this);
        } else {
            synchronized (this) {
                if (this.A0Y == null) {
                    A06(this);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                    FbUserSession fbUserSession = C19p.A07;
                    A03(C1BN.A06(interfaceC90234Iy), this);
                }
            }
        }
        return this.A0Y;
    }

    public final C6JN A09() {
        A06(this);
        A0B();
        return new C6JN(new C6JM(this), new InterfaceC162877jX() { // from class: X.6JL
            @Override // p000X.InterfaceC162877jX
            public final C115635cD AW8() {
                FbVpsController fbVpsController = this.A00;
                if (fbVpsController.A0Y == null) {
                    synchronized (fbVpsController) {
                        if (fbVpsController.A0Y == null) {
                            FbVpsController.A06(fbVpsController);
                            FbVpsController.A03(C1BN.A03(), fbVpsController);
                        }
                    }
                }
                if (fbVpsController.A0Y == null) {
                    throw AnonymousClass001.A0P("mHeroManager should already be set in initHeroManager");
                }
                C115635cD c115635cD = fbVpsController.A0Y;
                if (c115635cD != null) {
                    return c115635cD;
                }
                C24750yX.A0K(c115635cD, "null cannot be cast to non-null type com.facebook.video.heroplayer.manager.api.HeroManagerApi");
                throw C0RU.createAndThrow();
            }
        });
    }

    public final void A0A() {
        C115635cD c115635cD = this.A0Y;
        if (c115635cD != null) {
            C0T6.A01("HeroManager.clearCacheForInternalUse", 12105442);
            try {
                C116265dO c116265dO = c115635cD.A06;
                if (c116265dO != null) {
                    C02M.A05("CacheManager.clearCacheForInternalUse", 1919732485);
                    try {
                        C116275dP c116275dP = C116265dO.A0M;
                        String str = c116265dO.A03.A01;
                        c116275dP.A02(str, C0RG.A00);
                        c116275dP.A02(str, C0RG.A0C);
                        c116275dP.A02(str, C0RG.A01);
                        C116325dU c116325dUA03 = c116265dO.A03();
                        if (c116325dUA03 != null) {
                            c116325dUA03.A04();
                        }
                        C116325dU c116325dU = c116265dO.A06;
                        if (c116325dU != null) {
                            c116325dU.A04();
                        }
                        C02M.A00(-1082053284);
                    } catch (Throwable th) {
                        C02M.A00(454369148);
                        throw th;
                    }
                }
                C0T6.A00(-395201500);
            } catch (Throwable th2) {
                C0T6.A00(1770739076);
                throw th2;
            }
        }
    }

    public final void A0B() {
        if (this.A0Y == null) {
            ((Executor) this.A0J.A00.get()).execute(new Runnable() { // from class: X.5b6
                public static final String __redex_internal_original_name = "FbVpsController$initHeroManagerInstanceAsync$1";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.A08();
                }
            });
        }
    }

    @NeverInline
    public final void A0C() {
        C02M.A05("FbVpsController.warmupHeroManager", -952747909);
        try {
            synchronized (this) {
                A0B();
            }
            A08();
            C02M.A00(2136170831);
        } catch (Throwable th) {
            C02M.A00(-1882025887);
            throw th;
        }
    }

    public final synchronized void A0D() {
        C115605cA c115605cA = (C115605cA) this.A03.get();
        if (c115605cA != null) {
            c115605cA.A00.markerPoint("video_service_started_by_warmup");
        }
        C02M.A05("FbVpsController.warmupExoPlayerService", 1949933822);
        C02M.A00(-1058720920);
    }

    public final void A0E(InterfaceC55596RlJ interfaceC55596RlJ) {
        C116265dO c116265dO;
        C115635cD c115635cDA08 = A08();
        if (c115635cDA08 == null || (c116265dO = c115635cDA08.A06) == null) {
            return;
        }
        interfaceC55596RlJ.AJw();
        c116265dO.A02 = interfaceC55596RlJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0F(final C139376fn c139376fn, final C189218vm c189218vm) {
        boolean z;
        boolean z2 = true;
        if (c189218vm == null || !c189218vm.A08.A0A) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (((C40691qE) this.A0E.A00.get()).A05("disable_video_autoplay") && C18N.A1X(C1CO.A08(), 36310632786494473L)) {
                return;
            }
            C02M.A05("FbVpsController.prefetch", -1005418003);
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310576963584600L);
            Object obj = AbstractC139386fo.A00.get();
            C24750yX.A0C(obj);
            boolean z3 = obj == EnumC139396fp.A05;
            if (c139376fn.A0W) {
                z = ((MobileConfigUnsafeContext) C103434sb.A01(A00(this))).Ac4(36311556224126342L);
            }
            if ((!zAc4 || !z3) && z) {
                z2 = false;
            }
            if (A01(this).cache != null) {
                if (A01(this).cache.initCacheImmediatelyForPrefetch) {
                    C115635cD c115635cDA08 = A08();
                    if (c115635cDA08 != null) {
                        C0T6.A01("HeroManager.maybeInitCache", -1483898195);
                        try {
                            AbstractC116665e2.A02("maybeInitCache due to app idle", C18N.A1Z());
                            c115635cDA08.A06.A03();
                            C0T6.A00(1339188652);
                        } catch (Throwable th) {
                            C0T6.A00(493335099);
                            throw th;
                        }
                    }
                } else if (A01(this).cache.delayInitCache) {
                    A02();
                }
            }
            try {
                if (z2) {
                    C1E4 c1e4DDo = ((InterfaceC88614Az) this.A05.A00.get()).DDo(C0RG.A0C, C0RG.A01, new Runnable() { // from class: X.6fr
                        public static final String __redex_internal_original_name = "FbVpsController$prefetch$runnable$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.A00.A0G(c139376fn, c189218vm);
                        }
                    }, "DelayedVideoPrefetch");
                    if (c1e4DDo == null) {
                        C24750yX.A0F(c1e4DDo);
                    }
                } else {
                    A0G(c139376fn, c189218vm);
                }
                A07(c139376fn, c189218vm, z2);
                C02M.A00(-1187697024);
                String str = c139376fn.A0D.A0K;
                if (str == null || str.length() == 0) {
                    return;
                }
                AbstractC139466fw.A00(EnumC139456fv.A03, str);
            } catch (Throwable th2) {
                A07(c139376fn, c189218vm, z2);
                C02M.A00(-566486967);
                String str2 = c139376fn.A0D.A0K;
                if (str2 != null && str2.length() != 0) {
                    AbstractC139466fw.A00(EnumC139456fv.A03, str2);
                }
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0209 A[Catch: all -> 0x02ac, TRY_ENTER, TryCatch #2 {all -> 0x02ac, blocks: (B:191:0x01a5, B:193:0x01a9, B:195:0x01ad, B:197:0x01b1, B:212:0x01f8, B:214:0x01fb, B:254:0x0296, B:218:0x0209, B:220:0x020d, B:222:0x0215, B:224:0x022d, B:235:0x0261, B:225:0x023a, B:227:0x0240, B:240:0x026b, B:242:0x026f, B:243:0x0271, B:255:0x0297, B:256:0x029e, B:239:0x0269, B:230:0x024f, B:232:0x0253, B:234:0x0257), top: B:269:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x022d A[Catch: all -> 0x02ac, TryCatch #2 {all -> 0x02ac, blocks: (B:191:0x01a5, B:193:0x01a9, B:195:0x01ad, B:197:0x01b1, B:212:0x01f8, B:214:0x01fb, B:254:0x0296, B:218:0x0209, B:220:0x020d, B:222:0x0215, B:224:0x022d, B:235:0x0261, B:225:0x023a, B:227:0x0240, B:240:0x026b, B:242:0x026f, B:243:0x0271, B:255:0x0297, B:256:0x029e, B:239:0x0269, B:230:0x024f, B:232:0x0253, B:234:0x0257), top: B:269:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0261 A[Catch: all -> 0x02ac, TryCatch #2 {all -> 0x02ac, blocks: (B:191:0x01a5, B:193:0x01a9, B:195:0x01ad, B:197:0x01b1, B:212:0x01f8, B:214:0x01fb, B:254:0x0296, B:218:0x0209, B:220:0x020d, B:222:0x0215, B:224:0x022d, B:235:0x0261, B:225:0x023a, B:227:0x0240, B:240:0x026b, B:242:0x026f, B:243:0x0271, B:255:0x0297, B:256:0x029e, B:239:0x0269, B:230:0x024f, B:232:0x0253, B:234:0x0257), top: B:269:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0G(final C139376fn c139376fn, C189218vm c189218vm) {
        boolean zEqualsIgnoreCase;
        String str;
        Handler handlerA00;
        Runnable runnable;
        int i;
        C131986Jb c131986Jb;
        String str2;
        boolean z;
        boolean zEqualsIgnoreCase2;
        String str3;
        C24750yX.A0G(c139376fn, 0);
        if (A0L()) {
            C115605cA c115605cA = (C115605cA) this.A03.get();
            if (c115605cA != null) {
                c115605cA.A00.markerPoint("video_service_started_by_prefetch");
            }
            A0C();
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C131986Jb c131986Jb2 = c139376fn.A0D;
            if (c131986Jb2.A08 == EnumC131996Jc.DASH_LIVE && c131986Jb2.A05()) {
                boolean zA1X = C18N.A1X(C103434sb.A01(A00(this)), 36310894798571175L);
                C131986Jb c131986Jb3 = c139376fn.A0D;
                String str4 = c131986Jb3.A0C;
                if (zA1X) {
                    if (!"NEWSFEED".equalsIgnoreCase(str4)) {
                        PlayerOrigin playerOrigin = PlayerOrigin.A0r;
                        if (AbstractC18140lj.A0c(playerOrigin.A00, str4, true) && (str3 = playerOrigin.A01) != null) {
                            zEqualsIgnoreCase2 = str3.equalsIgnoreCase(c131986Jb3.A0D);
                            if (!zEqualsIgnoreCase2) {
                                if (!C18N.A1X(C103434sb.A01(A00(this)), 36311702220377711L)) {
                                }
                            }
                        }
                    }
                    if (((MobileConfigUnsafeContext) C103434sb.A01(A00(this))).Ac4(36310894798571175L)) {
                    }
                    if (zEqualsIgnoreCase) {
                        C6I3 c6i3 = C6I3.A0F;
                        C131986Jb c131986Jb4 = c139376fn.A0D;
                        String str5 = c6i3.value;
                        EnumC115975cr enumC115975cr = EnumC115975cr.WARM_UP;
                        int i2 = C6J3.AUDIO_VIDEO.mValue;
                        AudioFocusLossSettings audioFocusLossSettings = new AudioFocusLossSettings();
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        if (C18N.A1X(C103434sb.A01(A00(this)), 36311384394239012L)) {
                            A0H(new C141926kT(AbstractC132006Jd.A01(audioFocusLossSettings, enumC115975cr, this.A0P, c131986Jb4, null, null, (C18N.A1X(C103434sb.A01(A00(this)), 36311384394239012L) || EnumC131616Hn.A0d != C7V6.A00(PlayerOrigin.A08.A00)) ? C0RG.A00 : C0RG.A0C, null, str5, null, arrayListA0t, AnonymousClass001.A0t(), arrayListA0t2, -1, -1, 45000, 33000, -1, -1, -1, -1, -1, i2, C273418w.A0B(this.A0D).Atr(AbstractC1735188k.A01, 0), 0L, false, false, false, false, false, false, false, false, false, true, false, false, false, false), EnumC141916kS.UNSPECIFIED, true, true, false));
                            if (A00(this).A0e) {
                            }
                        }
                    }
                } else {
                    if (!"FEED".equalsIgnoreCase(str4)) {
                        zEqualsIgnoreCase2 = AbstractC165597oP.A00(139).equalsIgnoreCase(str4);
                        if (!zEqualsIgnoreCase2) {
                        }
                    }
                    if (!C18N.A1X(C103434sb.A01(A00(this)), 36311702220377711L)) {
                    }
                }
            } else {
                if (((MobileConfigUnsafeContext) C103434sb.A01(A00(this))).Ac4(36310894798571175L)) {
                    zEqualsIgnoreCase = "FB_STORIES_NOTIFICATION".equalsIgnoreCase(c139376fn.A0D.A0C);
                } else {
                    PlayerOrigin playerOrigin2 = PlayerOrigin.A0k;
                    String str6 = playerOrigin2.A00;
                    C131986Jb c131986Jb5 = c139376fn.A0D;
                    if (AbstractC18140lj.A0c(str6, c131986Jb5.A0C, true) && (str = playerOrigin2.A01) != null) {
                        zEqualsIgnoreCase = str.equalsIgnoreCase(c131986Jb5.A0D);
                    }
                }
                if (zEqualsIgnoreCase && C18N.A1X(C103434sb.A01(A00(this)), 36311702221033073L)) {
                    C6I3 c6i32 = C6I3.A0F;
                    C131986Jb c131986Jb42 = c139376fn.A0D;
                    String str52 = c6i32.value;
                    EnumC115975cr enumC115975cr2 = EnumC115975cr.WARM_UP;
                    int i22 = C6J3.AUDIO_VIDEO.mValue;
                    AudioFocusLossSettings audioFocusLossSettings2 = new AudioFocusLossSettings();
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                    A0H(new C141926kT(AbstractC132006Jd.A01(audioFocusLossSettings2, enumC115975cr2, this.A0P, c131986Jb42, null, null, (C18N.A1X(C103434sb.A01(A00(this)), 36311384394239012L) || EnumC131616Hn.A0d != C7V6.A00(PlayerOrigin.A08.A00)) ? C0RG.A00 : C0RG.A0C, null, str52, null, arrayListA0t3, AnonymousClass001.A0t(), arrayListA0t22, -1, -1, 45000, 33000, -1, -1, -1, -1, -1, i22, C273418w.A0B(this.A0D).Atr(AbstractC1735188k.A01, 0), 0L, false, false, false, false, false, false, false, false, false, true, false, false, false, false), EnumC141916kS.UNSPECIFIED, true, true, false));
                    if (A00(this).A0e) {
                        return;
                    }
                }
            }
            final C115635cD c115635cD = this.A0Y;
            if (c115635cD != null) {
                final C9HY c9hy = c189218vm != null ? c189218vm.A08 : null;
                C0T6.A01("HeroManager.prefetch", 1522822546);
                try {
                    C157007Xl c157007Xl = c115635cD.A08;
                    if (c157007Xl != null && (c131986Jb = c139376fn.A0D) != null && (str2 = c131986Jb.A0K) != null) {
                        synchronized (c157007Xl) {
                            try {
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                Map map = c157007Xl.A00;
                                z = true;
                                if (!map.containsKey(str2) || jElapsedRealtime - AbstractC93734aB.A08(map.get(str2)) > 500) {
                                    AnonymousClass001.A1B(str2, jElapsedRealtime, map);
                                } else {
                                    z = false;
                                }
                                if (map.size() > 200) {
                                    Iterator itA12 = AnonymousClass001.A12(map);
                                    while (itA12.hasNext()) {
                                        if (jElapsedRealtime - AbstractC93734aB.A08(C18P.A0g(itA12)) > 500) {
                                            itA12.remove();
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (!z) {
                            C18960nH.A0F("HeroManager", "mediaPreload.Skipping prefetch due to prefetch filter");
                            i = -1932044413;
                        }
                    } else if (c139376fn.A0U || c115635cD.A0M.gen.always_prefetch_on_background_thread) {
                        HeroPlayerSetting heroPlayerSetting = c115635cD.A0M;
                        if (heroPlayerSetting.enableCustomizedPrefetchThreadPriority) {
                            int iA01 = AbstractC116675e3.A01(EnumC116765eC.A03, AbstractC116675e3.A09, false);
                            if (!heroPlayerSetting.gen.use_smart_player_for_prefetch_thread_priority || iA01 == -1) {
                                iA01 = heroPlayerSetting.customizedPrefetchThreadPriority;
                            }
                            if (c115635cD.A00 == null) {
                                synchronized (c115635cD.A0Q) {
                                    try {
                                        if (c115635cD.A00 == null) {
                                            if (c115635cD.A03 == null) {
                                                HandlerThread handlerThreadA08 = AbstractC93744aC.A08("HeroManagerCustomizedPriorityHandlerThread", iA01);
                                                c115635cD.A03 = handlerThreadA08;
                                                handlerThreadA08.start();
                                            }
                                            c115635cD.A00 = new Handler(c115635cD.A03.getLooper());
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                            handlerA00 = c115635cD.A00;
                            runnable = new Runnable() { // from class: X.RTt
                                public static final String __redex_internal_original_name = "HeroManager$$ExternalSyntheticLambda4";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C115635cD.A06(c139376fn, c115635cD, c9hy);
                                }
                            };
                        } else {
                            if (heroPlayerSetting.alwaysPrefetchInBgDefaultPriorityThread || c139376fn.A0M) {
                                handlerA00 = C115635cD.A00(c115635cD);
                                runnable = new Runnable() { // from class: X.RTu
                                    public static final String __redex_internal_original_name = "HeroManager$$ExternalSyntheticLambda5";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C115635cD.A06(c139376fn, c115635cD, c9hy);
                                    }
                                };
                            }
                            if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
                                C115635cD.A01(c115635cD).post(new Runnable() { // from class: X.RTs
                                    public static final String __redex_internal_original_name = "HeroManager$$ExternalSyntheticLambda12";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C115635cD.A06(c139376fn, c115635cD, c9hy);
                                    }
                                });
                            } else {
                                C115635cD.A06(c139376fn, c115635cD, c9hy);
                            }
                            i = 1901652725;
                        }
                        handlerA00.post(runnable);
                        i = 1901652725;
                    } else {
                        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
                        }
                        i = 1901652725;
                    }
                    C0T6.A00(i);
                } catch (Throwable th3) {
                    C0T6.A00(-295768293);
                    throw th3;
                }
            }
        }
    }

    public final void A0H(C141926kT c141926kT) {
        C24750yX.A0G(c141926kT, 0);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) this.A0O.A00.get());
        if (((C40691qE) this.A0E.A00.get()).A05("disable_video_autoplay") && C18N.A1X(C1CO.A08(), 36310632786494473L)) {
            return;
        }
        C02M.A05("FbVpsController.warmUpVideoPlayer", -844653704);
        ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339885072321965L);
        try {
            C115635cD c115635cDA08 = A08();
            if (c115635cDA08 != null) {
                c115635cDA08.A0J(c141926kT);
            }
            C02M.A00(811265848);
        } catch (Throwable th) {
            C02M.A00(1363535098);
            throw th;
        }
    }

    public final void A0I(String str) {
        int i;
        C115635cD c115635cD = this.A0Y;
        if (c115635cD != null) {
            C0T6.A01("HeroManager.revertPrefetchForModule", -1814557978);
            try {
                AbstractC116665e2.A02("revertPrefetchForModule: %s", str);
                C116475dj c116475dj = c115635cD.A0C;
                C02M.A05("UnifiedPrefetchManager.revertPrefetchForModule", -202575658);
                try {
                    Map map = c116475dj.A0G;
                    if (map.containsKey(str)) {
                        List list = (List) map.get(str);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                c116475dj.A03.A04((InterfaceC55991Rts) it.next(), c116475dj.A0C.prefetchTaskQueueRetryNumber, false);
                            }
                        }
                        List list2 = (List) map.get(str);
                        if (list2 != null) {
                            list2.clear();
                        }
                        i = -479018782;
                    } else {
                        i = -1372058825;
                    }
                    C02M.A00(i);
                    C0T6.A00(-905588960);
                } catch (Throwable th) {
                    C02M.A00(391059252);
                    throw th;
                }
            } catch (Throwable th2) {
                C0T6.A00(2139496788);
                throw th2;
            }
        }
    }

    public final void A0J(List list) {
        C115635cD c115635cD = this.A0Y;
        if (c115635cD != null) {
            C0T6.A01("HeroManager.evictCacheByVideoIds", 1072373121);
            try {
                C116265dO c116265dO = c115635cD.A06;
                if (c116265dO != null) {
                    c116265dO.A07(list);
                }
                C0T6.A00(-760168940);
            } catch (Throwable th) {
                C0T6.A00(-627965408);
                throw th;
            }
        }
    }

    public final boolean A0K() {
        C116265dO c116265dO;
        C115635cD c115635cD = this.A0Y;
        if (c115635cD == null || (c116265dO = c115635cD.A06) == null) {
            return false;
        }
        return Boolean.valueOf(c116265dO.A02 != null).booleanValue();
    }

    public final boolean A0L() {
        return !((MobileConfigUnsafeContext) ((C115155bM) this.A0B.A00.get()).A00).Ac5(36323938583335840L, false);
    }
}
