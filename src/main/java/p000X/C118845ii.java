package p000X;

import android.content.Context;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.Process;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.util.Util;
import com.facebook.breakpad.BreakpadManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.location.platform.api.Location;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.5ii */
/* loaded from: classes4.dex */
public final class C118845ii implements InterfaceC56023RuT, Handler.Callback {
    public static int A1Z;
    public float A01;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public Context A0A;
    public Handler A0B;
    public Handler A0C;
    public Surface A0D;
    public Surface A0E;
    public Surface A0F;
    public C133016Nc A0H;
    public C116265dO A0I;
    public InterfaceC55707Rn8 A0J;
    public C132146Js A0K;
    public C132776Me A0L;
    public Supplier A0N;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0V;
    public Map A0W;
    public Map A0X;
    public AtomicReference A0Y;
    public boolean A0Z;
    public boolean A0b;
    public boolean A0c;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public int A0j;
    public int A0k;
    public long A0l;
    public long A0m;
    public long A0n;
    public long A0o;
    public long A0p;
    public long A0q;
    public C155707Or A0r;
    public C116395db A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public boolean A0w;
    public boolean A0x;
    public final long A0y;
    public final HandlerThread A0z;
    public final C132106Jo A10;
    public final C115875cf A11;
    public final C132076Jl A12;
    public final C132086Jm A13;
    public final C53571QOn A14;
    public final HeroPlayerSetting A15;
    public final AtomicBoolean A16;
    public final AtomicBoolean A17;
    public final AtomicBoolean A18;
    public final AtomicBoolean A19;
    public final AtomicReference A1A;
    public volatile int A1C;
    public volatile int A1D;
    public volatile int A1F;
    public volatile int A1G;
    public volatile C132016Je A1J;
    public volatile C132866Mn A1L;
    public volatile C132796Mg A1M;
    public volatile C116755eB A1N;
    public volatile String A1O;
    public volatile String A1P;
    public volatile boolean A1Q;
    public volatile boolean A1R;
    public volatile boolean A1S;
    public volatile boolean A1T;
    public volatile boolean A1U;
    public volatile boolean A1V;
    public volatile boolean A1W;
    public volatile boolean A1X;
    public volatile boolean A1Y;
    public Integer A0O = null;
    public C132176Jv A0M = null;
    public Integer A0P = C0RG.A0N;
    public volatile float A1B = -1.0f;
    public float A00 = 1.0f;
    public int A02 = 1;
    public boolean A0d = false;
    public boolean A0a = false;
    public volatile int A1E = 1;
    public int A0i = 10;
    public volatile C6JP A1I = new C6JP();
    public String A0Q = "";
    public String A0U = "";
    public C6P2 A0G = null;
    public volatile C6JQ A1H = C6JQ.A0D;
    public volatile C132066Jk A1K = new C132066Jk();

    public C118845ii(Context context, Handler handler, HandlerThread handlerThread, C116265dO c116265dO, final C132016Je c132016Je, InterfaceC165067nH interfaceC165067nH, C115875cf c115875cf, C116395db c116395db, C53571QOn c53571QOn, Map map, AtomicBoolean atomicBoolean, AtomicReference atomicReference, long j) {
        boolean z = false;
        AtomicBoolean atomicBoolean2 = new AtomicBoolean();
        this.A18 = atomicBoolean2;
        this.A16 = new AtomicBoolean(true);
        this.A17 = new AtomicBoolean(false);
        this.A0p = -1L;
        this.A0m = -1L;
        this.A0b = false;
        this.A0u = false;
        this.A0k = 0;
        this.A0j = 0;
        this.A0o = -1L;
        this.A0q = -9223372036854775807L;
        this.A0l = -9223372036854775807L;
        this.A0V = null;
        this.A1X = false;
        this.A1Y = false;
        this.A1S = false;
        this.A0S = null;
        this.A0R = null;
        this.A1Q = false;
        this.A0W = new HashMap();
        this.A0J = null;
        this.A12 = new C132076Jl(this);
        C0T6.A01("HeroServicePlayer.constructor", 1870009651);
        try {
            this.A0N = new C50943OhP(1);
            this.A0y = j;
            C132086Jm c132086Jm = new C132086Jm();
            if (interfaceC165067nH == null) {
                throw AnonymousClass001.A0L("HeroServicePlayerListener cannot be null");
            }
            c132086Jm.A01 = this;
            c132086Jm.A00 = interfaceC165067nH;
            this.A13 = c132086Jm;
            if (interfaceC165067nH instanceof C132096Jn) {
                atomicBoolean2.set(true);
            }
            this.A14 = c53571QOn;
            this.A11 = c115875cf;
            HeroPlayerSetting heroPlayerSetting = c115875cf.A06;
            this.A15 = heroPlayerSetting;
            this.A1A = c115875cf.A09;
            this.A0n = -1L;
            this.A0t = false;
            this.A0A = context;
            this.A0C = handler;
            this.A0Y = atomicReference;
            this.A0s = c116395db;
            this.A0I = c116265dO;
            this.A0X = map;
            this.A0z = handlerThread;
            this.A0B = new Handler(handlerThread.getLooper(), this);
            this.A10 = new C132106Jo();
            this.A19 = atomicBoolean;
            this.A1F = 0;
            this.A1C = 0;
            this.A1D = 0;
            this.A1G = 0;
            this.A09 = 0L;
            C115445br c115445br = heroPlayerSetting.gen;
            if (c115445br != null) {
                this.A05 = c115445br.video_dropped_frame_bucket_duration_in_ms;
                if (c115445br.enable_stacktrace_logging) {
                    z = true;
                }
            }
            this.A0Z = z;
            this.A0B.post(new Runnable() { // from class: X.6Jp
                public static final String __redex_internal_original_name = "HeroServicePlayer$2";

                /* JADX WARN: Type inference failed for: r0v35, types: [X.QFz] */
                @Override // java.lang.Runnable
                public void run() {
                    C118845ii c118845ii = this;
                    C132016Je c132016Je2 = c132016Je;
                    C0T6.A01("HeroServicePlayer.createOrInitExoPlayer", 859766599);
                    try {
                        boolean z2 = false;
                        C118845ii.A0N(c118845ii, "Create new ExoPlayer", new Object[0]);
                        HeroPlayerSetting heroPlayerSetting2 = c118845ii.A15;
                        C115285bb c115285bb = heroPlayerSetting2.unstallBufferSetting;
                        C132126Jq c132126Jq = new C132126Jq();
                        C132136Jr c132136Jr = new C132136Jr(c132126Jq, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L);
                        c118845ii.A0K = new C132146Js();
                        C132086Jm c132086Jm2 = heroPlayerSetting2.gen.enable_player_warning_logging_via_hero_listener ? c118845ii.A13 : null;
                        C131986Jb c131986Jb = c132016Je2.A0R;
                        String str = c131986Jb.A0K;
                        AtomicReference atomicReference2 = c118845ii.A0Y;
                        C115875cf c115875cf2 = c118845ii.A11;
                        ServiceEventCallbackImpl serviceEventCallbackImpl = new ServiceEventCallbackImpl(c115875cf2.A02, c132086Jm2, c115875cf2.A06.mEventLogSetting, str, atomicReference2);
                        if (heroPlayerSetting2.gen.add_av1_issue_callback) {
                            final C132086Jm c132086Jm3 = c118845ii.A13;
                            c132086Jm3.getClass();
                            serviceEventCallbackImpl.A00 = new Object() { // from class: X.QFz
                            };
                        }
                        C132156Jt c132156Jt = new C132156Jt();
                        c132156Jt.A00 = serviceEventCallbackImpl;
                        HashMap map2 = new HashMap();
                        String str2 = c132016Je2.A0Z;
                        if (str2 != null && !str2.isEmpty()) {
                            map2.put("session_id", AbstractC10760Rg.A0k(str2, "_", Long.toString(C118845ii.A01(c118845ii))));
                        }
                        if (str != null) {
                            map2.put("asset_id", str);
                        }
                        C132156Jt c132156Jt2 = c131986Jb.A08 == EnumC131996Jc.DASH_LIVE ? c132156Jt : null;
                        if (heroPlayerSetting2.enableServerSideForwardTracing && c132016Je2.A0s) {
                            z2 = true;
                        }
                        C132166Ju c132166Ju = new C132166Ju(c132156Jt2, map2, z2);
                        c118845ii.A0J = c132166Ju;
                        C132176Jv c132176Jv = new C132176Jv(c118845ii.A0B, serviceEventCallbackImpl, c132166Ju, c132016Je2, c115875cf2, heroPlayerSetting2);
                        c118845ii.A0M = c132176Jv;
                        Context context2 = c118845ii.A0A;
                        Handler handler2 = c118845ii.A0C;
                        C116265dO c116265dO2 = c118845ii.A0I;
                        Map map3 = c118845ii.A0X;
                        AtomicBoolean atomicBoolean3 = c118845ii.A18;
                        AtomicBoolean atomicBoolean4 = c118845ii.A16;
                        AtomicBoolean atomicBoolean5 = c118845ii.A17;
                        c118845ii.A1N = new C116755eB(context2, handler2, c116265dO2, c118845ii.A0J, c118845ii.A0K, c132136Jr, c132016Je2, c115875cf2, c118845ii.A12, c118845ii, c132176Jv, serviceEventCallbackImpl, c118845ii.A14, c115285bb, map3, atomicBoolean3, atomicBoolean4, atomicBoolean5);
                        c118845ii.A0L = new C132776Me(c118845ii);
                        C116755eB c116755eB = c118845ii.A1N;
                        C132776Me c132776Me = c118845ii.A0L;
                        List list = c116755eB.A0X;
                        if (list.isEmpty()) {
                            C132786Mf c132786Mf = new C132786Mf(c116755eB);
                            c116755eB.A0D = c132786Mf;
                            c116755eB.A03.A6F(c132786Mf);
                        }
                        list.add(c132776Me);
                        c118845ii.A1M = new C132796Mg(c118845ii.A0J, c132126Jq, c132136Jr, c118845ii.A10, c132016Je2, c115875cf2, c118845ii.A13, c118845ii.A0M, c118845ii.A1N, heroPlayerSetting2);
                        c118845ii.A1M.A0D = c118845ii.A1N.A0E.Ab5();
                        C132176Jv c132176Jv2 = c118845ii.A0M;
                        if (c132176Jv2 != null) {
                            c132176Jv2.A05 = c118845ii.A1N.A0E.Ab5();
                        }
                        c118845ii.A1L = new C132866Mn(c132016Je2, c118845ii.A1N, heroPlayerSetting2);
                        C0T6.A00(-225139504);
                    } catch (Throwable th) {
                        C0T6.A00(1155774810);
                        throw th;
                    }
                }
            });
            C0T6.A00(-1713530695);
        } catch (Throwable th) {
            C0T6.A00(-1566134269);
            throw th;
        }
    }

    private long A00() {
        A0N(this, "Retrieve service player current position", C18N.A1Z());
        if (this.A1N == null) {
            return 0L;
        }
        boolean zA1W = C18O.A1W(this.A0P, C0RG.A0C);
        C116755eB c116755eB = this.A1N;
        return zA1W ? c116755eB.A0C() : c116755eB.A03.Aho();
    }

    public static long A01(C118845ii c118845ii) {
        Number number = (Number) c118845ii.A0N.get();
        return number != null ? number.longValue() : SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x02cc A[PHI: r11
      0x02cc: PHI (r11v7 boolean) = (r11v6 boolean), (r11v9 boolean) binds: [B:346:0x02c4, B:348:0x02ca] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C6JP A02(long j, boolean z, boolean z2) {
        long j2;
        long j3;
        boolean z3;
        long jA00;
        long jA002;
        boolean z4;
        boolean z5;
        int i;
        int i2;
        String string;
        C132756Mc c132756Mc;
        C132756Mc c132756McBCn;
        AbstractC51152Ol3 abstractC51152Ol3;
        InterfaceC165207nX interfaceC165207nX;
        C132756Mc c132756Mc2;
        C116395db c116395db;
        C6NL c6nl;
        C6NL c6nl2;
        InterfaceC163387kN interfaceC163387kNAYe;
        if (z) {
            j2 = this.A0n;
            if (j2 > 0) {
                z3 = this.A0t;
                this.A0n = -1L;
                this.A0t = false;
                j3 = j;
            } else {
                j2 = -1;
                j3 = -1;
                z3 = false;
            }
        }
        if (this.A0o <= 0) {
            this.A0o = this.A1N.A03.Aki();
        }
        HeroPlayerSetting heroPlayerSetting = this.A15;
        if (heroPlayerSetting.gen.enable_m3m_get_all_buffered_position_migration) {
            jA00 = C116755eB.A00(this.A1N, 0);
            jA002 = C116755eB.A00(this.A1N, 1);
        } else {
            jA00 = -1;
            jA002 = -1;
        }
        C6P2 c6p2 = this.A0G;
        int i3 = c6p2 != null ? c6p2.A04 + c6p2.A0E : 0;
        int iMax = Math.max(i3 - this.A1C, 0);
        C6P2 c6p22 = this.A0G;
        int i4 = c6p22 != null ? c6p22.A09 : 0;
        int iMax2 = Math.max(i4 - this.A1F, 0);
        if (z2) {
            this.A1C = i3;
            this.A1F = i4;
        }
        int i5 = this.A1D;
        int i6 = this.A1G;
        if (z2) {
            this.A1D = 0;
            this.A1G = 0;
            this.A09 = 0L;
            this.A0W.clear();
        }
        C132016Je c132016Je = this.A1J;
        if (this.A1N != null) {
            z4 = this.A1N.A0G != null;
        }
        Boolean boolValueOf = Boolean.valueOf(z4);
        if (heroPlayerSetting.gen.use_is_playing_from_exo && c132016Je != null && !c132016Je.A01()) {
            z5 = this.A1N.A0j;
        } else if (this.A1N.A03.B5x()) {
            z5 = true;
            if (!this.A1W) {
                z5 = false;
            }
        }
        boolean z6 = this.A0w;
        boolean z7 = this.A0n > 0;
        long j4 = this.A0o;
        long j5 = this.A0l;
        long jAho = this.A1N.A03.Aho();
        long jA0C = this.A1N.A0C();
        long jAce = this.A1N.A03.Ace();
        long jBKN = this.A1N.A03.BKN();
        C6L8 c6l8 = this.A1N.A0I;
        long jBKO = (c6l8 == null || (interfaceC163387kNAYe = c6l8.A00.AYe()) == null) ? 0 : interfaceC163387kNAYe.BKO();
        String strA02 = AbstractC132046Ji.A02(this.A0P);
        int i7 = this.A04;
        int i8 = this.A03;
        long j6 = this.A06;
        C6P2 c6p23 = this.A0G;
        if (c6p23 != null) {
            i = c6p23.A00;
            i2 = c6p23.A01;
        } else {
            i = 0;
            i2 = 0;
        }
        float f = this.A1M.A01;
        C132176Jv c132176Jv = this.A1M.A0U;
        int i9 = c132176Jv.A0E.streamLatencyToggleStateOverride;
        if (i9 != 2 && i9 != 1) {
            i9 = c132176Jv.A02;
        }
        C132176Jv c132176Jv2 = this.A1M.A0U;
        String str = C132176Jv.A01(c132176Jv2.A06, c132176Jv2).clientLatencySetting;
        int iAhj = this.A1N.A03.Ahj();
        C116755eB c116755eB = this.A1N;
        boolean z8 = (c116755eB == null || (c6nl2 = c116755eB.A0J) == null) ? false : c6nl2.A0S;
        boolean z9 = this.A1Y;
        C132176Jv c132176Jv3 = this.A1M.A0U;
        EnumC115515by enumC115515by = c132176Jv3.A06;
        String str2 = (enumC115515by == EnumC115515by.A05 || (enumC115515by == EnumC115515by.A02 && C24750yX.areEqual(c132176Jv3.A08, "force disable ull"))) ? "is_eligible_for_boost" : null;
        int audioSessionId = this.A1N.A03.getAudioSessionId();
        Surface surface = this.A0F;
        Boolean boolValueOf2 = surface != null ? Boolean.valueOf(surface.isValid()) : null;
        Map map = this.A0W;
        if (map.isEmpty()) {
            string = "";
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                AbstractC93754aD.A1O(sbA0k);
                sbA0k.append(entryA13.getKey());
                sbA0k.append(":");
                sbA0k.append(entryA13.getValue());
            }
            string = sbA0k.toString();
        }
        C6L8 c6l82 = this.A1N.A0I;
        C6JP c6jp = new C6JP(boolValueOf, boolValueOf2, null, null, null, strA02, str, str2, string, f, i7, i8, iMax, i5, i6, iMax2, i, i2, i9, iAhj, audioSessionId, j, j4, j5, jAho, jA0C, jAce, jBKN, jBKO, j2, j3, -1L, j6, jA00, jA002, -1L, -1L, -1L, z5, z6, z7, z3, z8, z9, c6l82 != null ? c6l82.A04 : true);
        C116755eB c116755eB2 = this.A1N;
        if (c116755eB2 != null && (c6nl = c116755eB2.A0J) != null && !TextUtils.isEmpty(c6nl.A0O)) {
            c6jp.A0c = c6nl.A0O;
        }
        if (heroPlayerSetting.gen.enable_hero_pool_log && (c116395db = this.A0s) != null) {
            StringBuilder sb = new StringBuilder();
            Queue queue = c116395db.A07;
            synchronized (queue) {
                Iterator it = queue.iterator();
                while (it.hasNext()) {
                    AnonymousClass001.A1I(sb, AnonymousClass001.A0h(it));
                }
            }
            c6jp.A0d = sb.toString();
        }
        InterfaceC56110RwA interfaceC56110RwA = this.A1N.A0U.A00[0];
        c6jp.A0l = ((interfaceC56110RwA instanceof C6NR) && (interfaceC165207nX = (abstractC51152Ol3 = (AbstractC51152Ol3) interfaceC56110RwA).A07) != null && (c132756Mc2 = abstractC51152Ol3.A04) != null && interfaceC165207nX.Bai(c132756Mc2.A0Q)) || !(c132016Je == null || c132016Je.A0d.isEmpty());
        long j7 = this.A0l;
        if (j7 > 0) {
            long j8 = this.A0q;
            if (j8 > 0) {
                c6jp.A0S = Math.min(j7, j8);
            }
        }
        C116755eB c116755eB3 = this.A1N;
        C6NT c6ntAi6 = c116755eB3.A03.Ai6();
        ArrayList arrayList = new ArrayList();
        String str3 = "";
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < c6ntAi6.A01; i10++) {
            InterfaceC132646Lr[] interfaceC132646LrArr = c6ntAi6.A02;
            InterfaceC132646Lr interfaceC132646Lr = interfaceC132646LrArr[i10];
            if (interfaceC132646Lr != null && interfaceC132646Lr.BKd() != null && 1 == interfaceC132646Lr.BKd().A02 && (c132756McBCn = interfaceC132646LrArr[i10].BCn()) != null) {
                int i11 = c132756McBCn.A0J;
                z10 = true;
                if (i11 != 16) {
                    z10 = false;
                    z11 = i11 == 512;
                    C6PB c6pbA00 = C6PB.A00(c132756McBCn);
                    str3 = c6pbA00 != null ? c6pbA00.A0A : c132756McBCn.A0a;
                }
            }
        }
        C6M2 c6m2Ai5 = c116755eB3.A03.Ai5();
        HashMap map2 = new HashMap();
        for (int i12 = 0; i12 < c6m2Ai5.A01; i12++) {
            ImmutableList immutableList = c6m2Ai5.A02;
            if (immutableList.get(i12) != 0 && 1 == ((C6M3) immutableList.get(i12)).A02 && (c132756Mc = ((C6M3) immutableList.get(i12)).A04[0]) != null) {
                C6PB c6pbA002 = C6PB.A00(c132756Mc);
                String str4 = c6pbA002 != null ? c6pbA002.A0A : c132756Mc.A0a;
                arrayList.add(str4);
                Integer numValueOf = Integer.valueOf(c132756Mc.A0J);
                if (!map2.containsKey(numValueOf)) {
                    map2.put(numValueOf, new HashSet());
                }
                Set set = (Set) map2.get(numValueOf);
                if (set != null) {
                    set.add(str4);
                }
            }
        }
        C9HT c9ht = new C9HT(str3, arrayList, z10, z11);
        c9ht.A00 = map2;
        c6jp.A0V = c9ht;
        C116755eB c116755eB4 = this.A1N;
        c6jp.A0U = c116755eB4.A04 != null ? c116755eB4.A0D() : null;
        if (heroPlayerSetting.broadcastBufferLoading) {
            c6jp.A0i = this.A1N.A03.BYo();
        }
        c6jp.A0f = this.A1N.A0W.isBufferConstrainedByMem;
        c6jp.A01 = this.A1N.A03.getAudioSessionId();
        return c6jp;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C115285bb A03(C132016Je c132016Je, HeroPlayerSetting heroPlayerSetting) {
        C115755cT c115755cT;
        Integer num;
        int iIntValue;
        int iA01;
        int i;
        if (heroPlayerSetting.useNetworkAwareSettingsForUnstallBuffer && (c115755cT = (C115755cT) this.A1A.get()) != null) {
            if (c132016Je != null && c132016Je.A01()) {
                iA01 = C115755cT.A01(c115755cT, 4);
                i = 5;
            } else if (this.A1J == null) {
                num = C0RG.A0C;
                iIntValue = num.intValue();
                if (iIntValue == 0) {
                    iA01 = C115755cT.A01(c115755cT, iIntValue != 1 ? 2 : 16);
                    i = 3;
                } else {
                    iA01 = C115755cT.A01(c115755cT, 6);
                    i = 7;
                }
            } else {
                if (this.A1J.A0R != null && "fb_stories".equalsIgnoreCase(this.A1J.A0R.A0C) && !this.A15.disableStoriesCustomizedUnstallBuffer) {
                    num = C0RG.A00;
                } else if (this.A1J.A0k) {
                    num = C0RG.A01;
                }
                iIntValue = num.intValue();
                if (iIntValue == 0) {
                }
            }
            C115285bb c115285bb = new C115285bb(iA01, C115755cT.A01(c115755cT, i));
            if (c115285bb.minBufferMs > 0 && c115285bb.minRebufferMs > 0) {
                return c115285bb;
            }
        }
        if (c132016Je != null && c132016Je.A01()) {
            C115285bb c115285bb2 = heroPlayerSetting.unstallBufferSettingLive;
            if (c115285bb2.minBufferMs > 0 && c115285bb2.minRebufferMs > 0) {
                return c115285bb2;
            }
        }
        return heroPlayerSetting.unstallBufferSetting;
    }

    private String A04() {
        return (this.A1J == null || this.A1J.A0R.A06 == null) ? "" : this.A1J.A0R.A06.toString();
    }

    public static String A05(C118845ii c118845ii) {
        C131986Jb c131986Jb;
        C132016Je c132016Je = c118845ii.A1J;
        if (c132016Je == null || (c131986Jb = c132016Je.A0R) == null) {
            return null;
        }
        return c131986Jb.A0K;
    }

    private void A06() {
        this.A1J = null;
        this.A0b = false;
        this.A0P = C0RG.A0N;
        this.A0v = false;
        this.A0d = false;
        this.A1W = false;
        this.A0w = false;
        this.A0h = false;
        this.A01 = 0.0f;
        this.A00 = 1.0f;
        this.A02 = 1;
        this.A0g = false;
        this.A1E = 1;
        this.A0i = 10;
        this.A0n = -1L;
        this.A0t = false;
        this.A1U = false;
        this.A1T = false;
        this.A04 = 0;
        this.A03 = 0;
        this.A06 = 0L;
        this.A1I = new C6JP();
        this.A1H = C6JQ.A0D;
        C116755eB c116755eB = this.A1N;
        c116755eB.A0X.clear();
        C132786Mf c132786Mf = c116755eB.A0D;
        if (c132786Mf != null) {
            c116755eB.A03.Cor(c132786Mf);
        }
        this.A0f = false;
        this.A1Q = false;
        this.A0c = false;
        this.A0x = false;
        this.A16.set(true);
        this.A0u = false;
        this.A0o = -1L;
        this.A0G = null;
        this.A0U = "";
        this.A0V = null;
        this.A0S = null;
        this.A0R = null;
        C116755eB c116755eB2 = this.A1N;
        c116755eB2.A05 = null;
        c116755eB2.A0B = null;
        HeroPlayerSetting heroPlayerSetting = this.A15;
        if (heroPlayerSetting != null && heroPlayerSetting.improveLooping) {
            this.A1N.A03.D45(0);
        }
        this.A1B = -1.0f;
    }

    private void A07() {
        Surface surface;
        this.A0F = null;
        this.A0D = null;
        if (this.A15.gen.release_surface_before_reset && (surface = this.A0E) != null && surface.isValid()) {
            this.A0E.release();
        }
        this.A0E = null;
        this.A0p = -1L;
        this.A0m = -1L;
    }

    private void A08() {
        C0T6.A01("HeroServicePlayer.setWifiLockIfNeeded", -1349166737);
        try {
            if (this.A15.enableWifiLockManager) {
                if (this.A11.A03.A02()) {
                    boolean z = this.A0H == null;
                    A0Y(true);
                    if (z) {
                        A09(this.A1E);
                    }
                } else if (this.A0H != null) {
                    A0Y(false);
                }
            }
            C0T6.A00(616249910);
        } catch (Throwable th) {
            C0T6.A00(-1464069437);
            throw th;
        }
    }

    private void A09(int i) {
        boolean zB5x;
        if (this.A0r == null && this.A0H == null) {
            return;
        }
        if (i == 1) {
            zB5x = false;
        } else if (i == 2 || i == 3) {
            zB5x = this.A1N.A03.B5x();
        } else {
            if (i != 4) {
                throw AnonymousClass001.A0L("Invalid playbackState");
            }
            zB5x = false;
        }
        A0X(zB5x);
    }

    /* JADX WARN: Removed duplicated region for block: B:467:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x01dd A[Catch: all -> 0x07af, TryCatch #7 {all -> 0x07af, blocks: (B:438:0x0008, B:440:0x0073, B:441:0x007b, B:444:0x0081, B:445:0x0088, B:447:0x008c, B:448:0x0094, B:452:0x00a2, B:454:0x00a8, B:456:0x00b2, B:458:0x00b8, B:459:0x00ca, B:461:0x00d0, B:463:0x00e8, B:465:0x00ee, B:466:0x00f4, B:468:0x00fc, B:470:0x0106, B:472:0x010c, B:474:0x0114, B:475:0x011f, B:476:0x0127, B:477:0x012b, B:479:0x0131, B:485:0x0140, B:487:0x0144, B:489:0x0148, B:491:0x0165, B:492:0x0167, B:494:0x0188, B:496:0x018e, B:497:0x0191, B:498:0x0195, B:499:0x0197, B:814:0x0732, B:816:0x0738, B:817:0x073a, B:819:0x0740, B:820:0x0759, B:822:0x075d, B:824:0x0761, B:825:0x0768, B:826:0x076b, B:828:0x0771, B:830:0x0781, B:829:0x0775, B:804:0x070b, B:805:0x0711, B:576:0x02de, B:578:0x02e9, B:580:0x02f1, B:581:0x02f5, B:583:0x02fd, B:585:0x0305, B:587:0x0309, B:589:0x0313, B:591:0x0319, B:592:0x0322, B:594:0x0329, B:595:0x032c, B:597:0x0330, B:599:0x0334, B:602:0x033e, B:604:0x034d, B:606:0x0351, B:653:0x0491, B:655:0x049b, B:657:0x049f, B:659:0x04a5, B:803:0x0707, B:664:0x04ca, B:701:0x058c, B:704:0x059a, B:706:0x059e, B:807:0x0718, B:810:0x071e, B:708:0x05a2, B:710:0x05a8, B:712:0x05b2, B:713:0x05b8, B:806:0x0712, B:811:0x072b, B:813:0x072f, B:501:0x019e, B:505:0x01a6, B:507:0x01aa, B:509:0x01b6, B:510:0x01bc, B:512:0x01c0, B:514:0x01c4, B:517:0x01cf, B:519:0x01dd, B:520:0x01df, B:522:0x01fc, B:524:0x0200, B:526:0x0208, B:528:0x0212, B:530:0x021e, B:538:0x022c, B:540:0x0236, B:542:0x0246, B:544:0x024a, B:546:0x024e, B:549:0x0256, B:552:0x025e, B:554:0x0264, B:547:0x0251, B:533:0x0223, B:558:0x0277, B:560:0x028d, B:561:0x028f, B:563:0x02c3, B:566:0x02c9), top: B:849:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:521:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x025e A[Catch: all -> 0x07af, TryCatch #7 {all -> 0x07af, blocks: (B:438:0x0008, B:440:0x0073, B:441:0x007b, B:444:0x0081, B:445:0x0088, B:447:0x008c, B:448:0x0094, B:452:0x00a2, B:454:0x00a8, B:456:0x00b2, B:458:0x00b8, B:459:0x00ca, B:461:0x00d0, B:463:0x00e8, B:465:0x00ee, B:466:0x00f4, B:468:0x00fc, B:470:0x0106, B:472:0x010c, B:474:0x0114, B:475:0x011f, B:476:0x0127, B:477:0x012b, B:479:0x0131, B:485:0x0140, B:487:0x0144, B:489:0x0148, B:491:0x0165, B:492:0x0167, B:494:0x0188, B:496:0x018e, B:497:0x0191, B:498:0x0195, B:499:0x0197, B:814:0x0732, B:816:0x0738, B:817:0x073a, B:819:0x0740, B:820:0x0759, B:822:0x075d, B:824:0x0761, B:825:0x0768, B:826:0x076b, B:828:0x0771, B:830:0x0781, B:829:0x0775, B:804:0x070b, B:805:0x0711, B:576:0x02de, B:578:0x02e9, B:580:0x02f1, B:581:0x02f5, B:583:0x02fd, B:585:0x0305, B:587:0x0309, B:589:0x0313, B:591:0x0319, B:592:0x0322, B:594:0x0329, B:595:0x032c, B:597:0x0330, B:599:0x0334, B:602:0x033e, B:604:0x034d, B:606:0x0351, B:653:0x0491, B:655:0x049b, B:657:0x049f, B:659:0x04a5, B:803:0x0707, B:664:0x04ca, B:701:0x058c, B:704:0x059a, B:706:0x059e, B:807:0x0718, B:810:0x071e, B:708:0x05a2, B:710:0x05a8, B:712:0x05b2, B:713:0x05b8, B:806:0x0712, B:811:0x072b, B:813:0x072f, B:501:0x019e, B:505:0x01a6, B:507:0x01aa, B:509:0x01b6, B:510:0x01bc, B:512:0x01c0, B:514:0x01c4, B:517:0x01cf, B:519:0x01dd, B:520:0x01df, B:522:0x01fc, B:524:0x0200, B:526:0x0208, B:528:0x0212, B:530:0x021e, B:538:0x022c, B:540:0x0236, B:542:0x0246, B:544:0x024a, B:546:0x024e, B:549:0x0256, B:552:0x025e, B:554:0x0264, B:547:0x0251, B:533:0x0223, B:558:0x0277, B:560:0x028d, B:561:0x028f, B:563:0x02c3, B:566:0x02c9), top: B:849:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x06d8 A[Catch: all -> 0x0703, TryCatch #3 {all -> 0x0703, blocks: (B:715:0x05c9, B:717:0x05d1, B:719:0x05e0, B:721:0x05e6, B:723:0x05f0, B:725:0x05f4, B:726:0x0605, B:728:0x060b, B:730:0x060f, B:732:0x0613, B:734:0x061f, B:747:0x064d, B:750:0x0654, B:752:0x065c, B:766:0x069c, B:767:0x069d, B:782:0x06c8, B:784:0x06d8, B:800:0x0702, B:776:0x06a8, B:778:0x06ac, B:780:0x06b4, B:785:0x06de, B:786:0x06e0, B:796:0x06fe), top: B:842:0x05c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:811:0x072b A[Catch: all -> 0x07af, TryCatch #7 {all -> 0x07af, blocks: (B:438:0x0008, B:440:0x0073, B:441:0x007b, B:444:0x0081, B:445:0x0088, B:447:0x008c, B:448:0x0094, B:452:0x00a2, B:454:0x00a8, B:456:0x00b2, B:458:0x00b8, B:459:0x00ca, B:461:0x00d0, B:463:0x00e8, B:465:0x00ee, B:466:0x00f4, B:468:0x00fc, B:470:0x0106, B:472:0x010c, B:474:0x0114, B:475:0x011f, B:476:0x0127, B:477:0x012b, B:479:0x0131, B:485:0x0140, B:487:0x0144, B:489:0x0148, B:491:0x0165, B:492:0x0167, B:494:0x0188, B:496:0x018e, B:497:0x0191, B:498:0x0195, B:499:0x0197, B:814:0x0732, B:816:0x0738, B:817:0x073a, B:819:0x0740, B:820:0x0759, B:822:0x075d, B:824:0x0761, B:825:0x0768, B:826:0x076b, B:828:0x0771, B:830:0x0781, B:829:0x0775, B:804:0x070b, B:805:0x0711, B:576:0x02de, B:578:0x02e9, B:580:0x02f1, B:581:0x02f5, B:583:0x02fd, B:585:0x0305, B:587:0x0309, B:589:0x0313, B:591:0x0319, B:592:0x0322, B:594:0x0329, B:595:0x032c, B:597:0x0330, B:599:0x0334, B:602:0x033e, B:604:0x034d, B:606:0x0351, B:653:0x0491, B:655:0x049b, B:657:0x049f, B:659:0x04a5, B:803:0x0707, B:664:0x04ca, B:701:0x058c, B:704:0x059a, B:706:0x059e, B:807:0x0718, B:810:0x071e, B:708:0x05a2, B:710:0x05a8, B:712:0x05b2, B:713:0x05b8, B:806:0x0712, B:811:0x072b, B:813:0x072f, B:501:0x019e, B:505:0x01a6, B:507:0x01aa, B:509:0x01b6, B:510:0x01bc, B:512:0x01c0, B:514:0x01c4, B:517:0x01cf, B:519:0x01dd, B:520:0x01df, B:522:0x01fc, B:524:0x0200, B:526:0x0208, B:528:0x0212, B:530:0x021e, B:538:0x022c, B:540:0x0236, B:542:0x0246, B:544:0x024a, B:546:0x024e, B:549:0x0256, B:552:0x025e, B:554:0x0264, B:547:0x0251, B:533:0x0223, B:558:0x0277, B:560:0x028d, B:561:0x028f, B:563:0x02c3, B:566:0x02c9), top: B:849:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:828:0x0771 A[Catch: all -> 0x07af, TryCatch #7 {all -> 0x07af, blocks: (B:438:0x0008, B:440:0x0073, B:441:0x007b, B:444:0x0081, B:445:0x0088, B:447:0x008c, B:448:0x0094, B:452:0x00a2, B:454:0x00a8, B:456:0x00b2, B:458:0x00b8, B:459:0x00ca, B:461:0x00d0, B:463:0x00e8, B:465:0x00ee, B:466:0x00f4, B:468:0x00fc, B:470:0x0106, B:472:0x010c, B:474:0x0114, B:475:0x011f, B:476:0x0127, B:477:0x012b, B:479:0x0131, B:485:0x0140, B:487:0x0144, B:489:0x0148, B:491:0x0165, B:492:0x0167, B:494:0x0188, B:496:0x018e, B:497:0x0191, B:498:0x0195, B:499:0x0197, B:814:0x0732, B:816:0x0738, B:817:0x073a, B:819:0x0740, B:820:0x0759, B:822:0x075d, B:824:0x0761, B:825:0x0768, B:826:0x076b, B:828:0x0771, B:830:0x0781, B:829:0x0775, B:804:0x070b, B:805:0x0711, B:576:0x02de, B:578:0x02e9, B:580:0x02f1, B:581:0x02f5, B:583:0x02fd, B:585:0x0305, B:587:0x0309, B:589:0x0313, B:591:0x0319, B:592:0x0322, B:594:0x0329, B:595:0x032c, B:597:0x0330, B:599:0x0334, B:602:0x033e, B:604:0x034d, B:606:0x0351, B:653:0x0491, B:655:0x049b, B:657:0x049f, B:659:0x04a5, B:803:0x0707, B:664:0x04ca, B:701:0x058c, B:704:0x059a, B:706:0x059e, B:807:0x0718, B:810:0x071e, B:708:0x05a2, B:710:0x05a8, B:712:0x05b2, B:713:0x05b8, B:806:0x0712, B:811:0x072b, B:813:0x072f, B:501:0x019e, B:505:0x01a6, B:507:0x01aa, B:509:0x01b6, B:510:0x01bc, B:512:0x01c0, B:514:0x01c4, B:517:0x01cf, B:519:0x01dd, B:520:0x01df, B:522:0x01fc, B:524:0x0200, B:526:0x0208, B:528:0x0212, B:530:0x021e, B:538:0x022c, B:540:0x0236, B:542:0x0246, B:544:0x024a, B:546:0x024e, B:549:0x0256, B:552:0x025e, B:554:0x0264, B:547:0x0251, B:533:0x0223, B:558:0x0277, B:560:0x028d, B:561:0x028f, B:563:0x02c3, B:566:0x02c9), top: B:849:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:829:0x0775 A[Catch: all -> 0x07af, TryCatch #7 {all -> 0x07af, blocks: (B:438:0x0008, B:440:0x0073, B:441:0x007b, B:444:0x0081, B:445:0x0088, B:447:0x008c, B:448:0x0094, B:452:0x00a2, B:454:0x00a8, B:456:0x00b2, B:458:0x00b8, B:459:0x00ca, B:461:0x00d0, B:463:0x00e8, B:465:0x00ee, B:466:0x00f4, B:468:0x00fc, B:470:0x0106, B:472:0x010c, B:474:0x0114, B:475:0x011f, B:476:0x0127, B:477:0x012b, B:479:0x0131, B:485:0x0140, B:487:0x0144, B:489:0x0148, B:491:0x0165, B:492:0x0167, B:494:0x0188, B:496:0x018e, B:497:0x0191, B:498:0x0195, B:499:0x0197, B:814:0x0732, B:816:0x0738, B:817:0x073a, B:819:0x0740, B:820:0x0759, B:822:0x075d, B:824:0x0761, B:825:0x0768, B:826:0x076b, B:828:0x0771, B:830:0x0781, B:829:0x0775, B:804:0x070b, B:805:0x0711, B:576:0x02de, B:578:0x02e9, B:580:0x02f1, B:581:0x02f5, B:583:0x02fd, B:585:0x0305, B:587:0x0309, B:589:0x0313, B:591:0x0319, B:592:0x0322, B:594:0x0329, B:595:0x032c, B:597:0x0330, B:599:0x0334, B:602:0x033e, B:604:0x034d, B:606:0x0351, B:653:0x0491, B:655:0x049b, B:657:0x049f, B:659:0x04a5, B:803:0x0707, B:664:0x04ca, B:701:0x058c, B:704:0x059a, B:706:0x059e, B:807:0x0718, B:810:0x071e, B:708:0x05a2, B:710:0x05a8, B:712:0x05b2, B:713:0x05b8, B:806:0x0712, B:811:0x072b, B:813:0x072f, B:501:0x019e, B:505:0x01a6, B:507:0x01aa, B:509:0x01b6, B:510:0x01bc, B:512:0x01c0, B:514:0x01c4, B:517:0x01cf, B:519:0x01dd, B:520:0x01df, B:522:0x01fc, B:524:0x0200, B:526:0x0208, B:528:0x0212, B:530:0x021e, B:538:0x022c, B:540:0x0236, B:542:0x0246, B:544:0x024a, B:546:0x024e, B:549:0x0256, B:552:0x025e, B:554:0x0264, B:547:0x0251, B:533:0x0223, B:558:0x0277, B:560:0x028d, B:561:0x028f, B:563:0x02c3, B:566:0x02c9), top: B:849:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0A(int i, long j, boolean z, boolean z2) throws Throwable {
        C6JP c6jpA02;
        int i2;
        int i3;
        C132896Mq c132896Mq;
        InterfaceC164887mv interfaceC164887mv;
        long jLongValue;
        Long l;
        int i4;
        Long l2;
        C132896Mq c132896Mq2;
        int i5;
        Surface surface;
        boolean z3;
        String str;
        boolean z4;
        Object obj;
        String str2;
        String strA01;
        C0T6.A01("HeroServicePlayer.onPlayerStateChangedInternal", -416682244);
        try {
            Boolean boolValueOf = Boolean.valueOf(z);
            Integer numValueOf = Integer.valueOf(i);
            A0N(this, "onPlayerStateChanged start: play=%b, state=%d, startedPlaying=%b, isPrepared=%b", boolValueOf, numValueOf, Boolean.valueOf(this.A1W), Boolean.valueOf(this.A0v));
            HashMap map = new HashMap();
            map.put("play_when_ready", boolValueOf);
            map.put("playback_state", numValueOf);
            map.put("is_prepared", Boolean.valueOf(this.A0v));
            map.put("state_change_time", Long.valueOf(j));
            map.put("started_playing", Boolean.valueOf(this.A1W));
            InterfaceC55707Rn8 interfaceC55707Rn8 = this.A0J;
            if (interfaceC55707Rn8 != null) {
                interfaceC55707Rn8.BfW("player_state_change", "HeroServicePlayer", map);
            }
            if (this.A1X && i == 1) {
                this.A1X = false;
                this.A13.CX6();
            }
            if (this.A1J == null) {
                A0M(this, "onPlayerStateChanged, play request not set yet, skip the state change");
                i2 = -1611409039;
            } else {
                String strA05 = A05(this);
                if (TextUtils.isEmpty(strA05)) {
                    strA05 = "";
                }
                HeroPlayerSetting heroPlayerSetting = this.A15;
                if (heroPlayerSetting.enableSecondaryChannelLoggingForLite) {
                    if (!TextUtils.isEmpty(A05(this))) {
                        C116755eB c116755eB = this.A1N;
                        if (c116755eB.A0Y) {
                            C50994OiE c50994OiE = c116755eB.A07;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            c50994OiE.A00.drainTo(arrayListA0t);
                            C53976QkD c53976QkD = C50994OiE.A01;
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            for (int i6 = 0; i6 < arrayListA0t.size() && (strA01 = C53976QkD.A01(c53976QkD, arrayListA0t, i6, (int) Math.min(arrayListA0t.size() - i6, 2000.0d))) != null; i6 += 2000) {
                                if (sbA0k.length() != 0) {
                                    sbA0k.append("|");
                                }
                                sbA0k.append(strA01);
                            }
                            String string = sbA0k.toString();
                            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string)) {
                                if (!TextUtils.isEmpty(c116755eB.A0K)) {
                                    c116755eB.A0K = AbstractC10760Rg.A0Z(c116755eB.A0K, "|");
                                }
                                c116755eB.A0K = AbstractC10760Rg.A0Z(c116755eB.A0K, string);
                            }
                            str2 = c116755eB.A0K;
                            c116755eB.A0K = "";
                        } else {
                            str2 = "";
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            this.A13.C2o(strA05, str2);
                        }
                    }
                }
                if (i == 3) {
                    boolean z5 = z;
                    this.A0w = z5;
                    if (z) {
                        if (!this.A0g && z) {
                            this.A08 = j;
                        }
                        c6jpA02 = null;
                        if (i == 1) {
                            if (i == 2) {
                                if ((this.A1W || heroPlayerSetting.includeAllBufferingEvents) && !this.A1M.A0K) {
                                    this.A0n = j;
                                    InterfaceC165147nR interfaceC165147nR = this.A1N.A03;
                                    this.A0t = interfaceC165147nR instanceof C51415Osw ? ((C51415Osw) interfaceC165147nR).A0H.A09 : false;
                                    c6jpA02 = A02(j, false, false);
                                    C0T6.A01("HeroServicePlayer.notifyBufferingStarted", -285339072);
                                    try {
                                        this.A13.BsD(this.A1H, c6jpA02, AbstractC93744aC.A1X(this.A0F, this.A0D));
                                        C132796Mg c132796Mg = this.A1M;
                                        if (C132796Mg.A05(c132796Mg) && !C132796Mg.A04(c132796Mg)) {
                                            SystemClock.elapsedRealtime();
                                            C132796Mg.A02(c132796Mg);
                                            C6JQ c6jq = c132796Mg.A0E;
                                            if (c6jq != null && c6jq.A00 > 0) {
                                                AbstractC103564sq.A02("LiveLatencyManager", "Starting broadcaster stall with last staled manifest live edge of %s in Ms", Long.valueOf(c6jq.A02));
                                            }
                                        }
                                        C132866Mn c132866Mn = this.A1L;
                                        if (c132866Mn.A05 && (c132896Mq = c132866Mn.A01) != null) {
                                            if (c132866Mn.A06) {
                                                C115785cW c115785cW = c132866Mn.A03;
                                                C132016Je c132016Je = c132866Mn.A00;
                                                boolean zA1N = AnonymousClass001.A1N(c132016Je.A01() ? 1 : 0);
                                                synchronized (c115785cW) {
                                                    jLongValue = -1;
                                                    try {
                                                        if (zA1N) {
                                                            Deque deque = C115785cW.A03;
                                                            if (!deque.isEmpty() && (l2 = (Long) deque.peekLast()) != null) {
                                                                jLongValue = l2.longValue();
                                                            }
                                                        } else {
                                                            Deque deque2 = C115785cW.A05;
                                                            if (!deque2.isEmpty() && (l = (Long) deque2.peekLast()) != null) {
                                                                jLongValue = l.longValue();
                                                            }
                                                        }
                                                    } finally {
                                                    }
                                                }
                                                if (jLongValue > 0) {
                                                    boolean zA1N2 = AnonymousClass001.A1N(c132016Je.A01() ? 1 : 0);
                                                    synchronized (c115785cW) {
                                                        try {
                                                            i4 = 0;
                                                            if (C115785cW.A01 && !C115785cW.A04.isEmpty()) {
                                                                Deque deque3 = zA1N2 ? C115785cW.A03 : C115785cW.A05;
                                                                long jA07 = AnonymousClass001.A07(C115785cW.A00.invoke()) - 60000;
                                                                Iterator it = deque3.iterator();
                                                                C24750yX.A0C(it);
                                                                while (it.hasNext() && AbstractC93734aB.A08(it.next()) >= jA07) {
                                                                    i4++;
                                                                }
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    if (i4 >= c132896Mq.A03) {
                                                        C116755eB c116755eB2 = c132866Mn.A02;
                                                        long j2 = c132896Mq.A02;
                                                        long j3 = c132896Mq.A01;
                                                        interfaceC164887mv = c116755eB2.A0I.A00;
                                                        if (interfaceC164887mv instanceof C6L7) {
                                                            C6L7 c6l7 = (C6L7) interfaceC164887mv;
                                                            c6l7.A0Y = j2;
                                                            c6l7.A0Z = j3;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i7 = c132896Mq.A04;
                                                if (i7 > 0) {
                                                    Deque deque4 = c132866Mn.A04;
                                                    if (deque4.size() >= i7 && SystemClock.elapsedRealtime() - AbstractC93734aB.A08(deque4.peekLast()) < c132896Mq.A00) {
                                                        C116755eB c116755eB22 = c132866Mn.A02;
                                                        long j22 = c132896Mq.A02;
                                                        long j32 = c132896Mq.A01;
                                                        interfaceC164887mv = c116755eB22.A0I.A00;
                                                        if (interfaceC164887mv instanceof C6L7) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        synchronized (C115785cW.A02) {
                                            try {
                                                if (C115785cW.A01) {
                                                    Deque deque5 = C115785cW.A04;
                                                    if (deque5.size() >= 20) {
                                                        deque5.poll();
                                                    }
                                                    deque5.offer(C115785cW.A00.invoke());
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                        C0T6.A00(1800799683);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i3 = 1847566954;
                                        C0T6.A00(i3);
                                        throw th;
                                    }
                                }
                                if (this.A0x && !z) {
                                    A0M(this, "Sending delayed play now due to seek");
                                    this.A1N.A0L(true);
                                    this.A0x = false;
                                }
                            } else if (i == 3) {
                                A0N(this, "Player is ready", new Object[0]);
                                if (heroPlayerSetting.clearBufferingWhenInWarmup && this.A18.get()) {
                                    this.A0n = -1L;
                                }
                                boolean zA0A = C116755eB.A0A(this.A1N, 0);
                                if (!zA0A && C116755eB.A0A(this.A1N, 1) && this.A1J != null && this.A1J.A0E == C6J3.AUDIO_VIDEO.mValue && heroPlayerSetting.gen.retry_if_video_codec_unset) {
                                    A0G(EnumC51000OiK.A1d, EnumC51121OkR.A09, "Video Decoder Unset", "");
                                }
                                C132796Mg c132796Mg2 = this.A1M;
                                boolean z6 = false;
                                if (c132796Mg2.A0K) {
                                    c132796Mg2.A0K = false;
                                    z6 = true;
                                }
                                if (!this.A0v && (this.A0D != null || !this.A18.get() || !zA0A)) {
                                    this.A0v = true;
                                    c6jpA02 = A02(j, false, false);
                                    this.A13.CM2(c6jpA02, this.A0Q);
                                }
                                if (z && !this.A1W) {
                                    this.A1W = true;
                                    c6jpA02 = A02(j, true, false);
                                    C0T6.A01("HeroServicePlayer.handleStartedPlaying", 950415866);
                                    try {
                                        C116755eB c116755eB3 = this.A1N;
                                        Integer num = C0RG.A00;
                                        InterfaceC165147nR interfaceC165147nR2 = c116755eB3.A03;
                                        InterfaceC56110RwA interfaceC56110RwA = c116755eB3.A0U.A00[interfaceC165147nR2 instanceof C51415Osw ? ((C51415Osw) interfaceC165147nR2).A0H.A09 : false ? (char) 1 : (char) 0];
                                        if (interfaceC56110RwA instanceof C6KX) {
                                            InterfaceC56110RwA interfaceC56110RwA2 = ((C6KX) interfaceC56110RwA).A00;
                                            if (interfaceC56110RwA2 instanceof AbstractC50896Oga) {
                                                num = ((AbstractC50896Oga) interfaceC56110RwA2).A07;
                                            }
                                        } else if (interfaceC56110RwA instanceof AbstractC50896Oga) {
                                            num = ((AbstractC50896Oga) interfaceC56110RwA).A07;
                                        }
                                        Integer num2 = c116755eB3.A0I.A03;
                                        if (num2 != num) {
                                            num = num2;
                                        }
                                        String strA00 = AbstractC51081Oji.A00(num);
                                        if (strA00.equals(AbstractC51081Oji.A00(C0RG.A0u))) {
                                            long jBKN = this.A1N.A03.BKN();
                                            StringBuilder sb = new StringBuilder(strA00);
                                            sb.append(":");
                                            sb.append(A03(this.A1J, heroPlayerSetting).minBufferMs);
                                            sb.append(">=");
                                            sb.append(jBKN);
                                            strA00 = sb.toString();
                                        }
                                        InterfaceC165147nR interfaceC165147nR3 = this.A1N.A03;
                                        if ((interfaceC165147nR3 instanceof C51415Osw) && (z3 = ((C51415Osw) interfaceC165147nR3).A0H.A09)) {
                                            strA00 = AbstractC10760Rg.A0k(strA00, ":", "audio_stall");
                                            A0N(this, "handleStartedPlaying isAudioStall: %s %s", Boolean.valueOf(z3), String.valueOf(A05(this)));
                                        }
                                        String str3 = this.A0V;
                                        if (str3 != null) {
                                            strA00 = strA00.length() > 0 ? AbstractC10760Rg.A0k(strA00, "; ", str3) : str3;
                                            A0N(this, "handleStartedPlaying: %s %s", str3, String.valueOf(A05(this)));
                                        }
                                        this.A1Q = false;
                                        this.A13.CWE(c6jpA02, this.A0R, this.A0S, strA00, this.A0T, this.A0U, this.A0V, this.A1J != null ? this.A1J.A0Z : "", c6jpA02.A0P - this.A08, this.A0f, this.A0c);
                                        C116755eB c116755eB4 = this.A1N;
                                        C6L8 c6l8 = c116755eB4.A0I;
                                        if (c6l8 != null) {
                                            InterfaceC164887mv interfaceC164887mv2 = c6l8.A00;
                                            if (interfaceC164887mv2 instanceof C6L7) {
                                                ((C6L7) interfaceC164887mv2).A00 = c116755eB4.A09.A00;
                                            }
                                        }
                                        c116755eB4.A03.Czb(c116755eB4.A0V.gen.handle_audio_becoming_noisy);
                                        this.A0d = false;
                                        this.A0U = "";
                                        this.A0V = null;
                                        A1Z = 0;
                                        C0T6.A00(635887757);
                                        Surface surface2 = this.A0D;
                                        if (surface2 == null || (surface = this.A0F) != surface2 || !surface.isValid()) {
                                            long jA01 = A01(this);
                                            this.A0p = jA01;
                                            AbstractC116665e2.A01(this, "Black Screen detected, Started playing without surface, starting time = %s, buffering time =  %s, player state =  %s", Long.valueOf(jA01), Long.valueOf(this.A0n), c6jpA02);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i3 = -246803440;
                                        C0T6.A00(i3);
                                        throw th;
                                    }
                                } else if (c6jpA02 == null && !z6) {
                                    c6jpA02 = A02(j, true, false);
                                    C0T6.A01("HeroServicePlayer.notifyBufferingStopped", -1468087607);
                                    try {
                                        this.A13.BsE(c6jpA02, this.A0F != this.A0D);
                                        C132796Mg c132796Mg3 = this.A1M;
                                        if (C132796Mg.A05(c132796Mg3) && !C132796Mg.A04(c132796Mg3)) {
                                            long j4 = c6jpA02.A0O;
                                            long j5 = c6jpA02.A0N;
                                            HeroPlayerSetting heroPlayerSetting2 = c132796Mg3.A0W;
                                            if (j4 >= j5 + heroPlayerSetting2.reportStallThresholdMsLatencyManager) {
                                                c132796Mg3.A04++;
                                                if (c132796Mg3.A07 == -9223372036854775807L) {
                                                    c132796Mg3.A07 = SystemClock.elapsedRealtime();
                                                }
                                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                if (AbstractC103564sq.A05(c132796Mg3.A0Y, heroPlayerSetting2.staleManifestThreshold, j5, j4)) {
                                                    Deque deque6 = c132796Mg3.A0X;
                                                    if (deque6.size() >= 2) {
                                                        deque6.poll();
                                                    }
                                                    deque6.offer(Long.valueOf(SystemClock.elapsedRealtime()));
                                                } else {
                                                    c132796Mg3.A0R.A04.add(Long.valueOf(jElapsedRealtime));
                                                    C132176Jv c132176Jv = c132796Mg3.A0U;
                                                    c132176Jv.A03++;
                                                    c132176Jv.A06();
                                                }
                                                C132796Mg.A02(c132796Mg3);
                                            }
                                        }
                                        C132866Mn c132866Mn2 = this.A1L;
                                        if (c132866Mn2.A05 && (c132896Mq2 = c132866Mn2.A01) != null && !c132866Mn2.A06 && (i5 = c132896Mq2.A04) > 0) {
                                            Deque deque7 = c132866Mn2.A04;
                                            if (deque7.size() >= i5) {
                                                deque7.poll();
                                            }
                                            deque7.offer(Long.valueOf(SystemClock.elapsedRealtime()));
                                        }
                                        synchronized (C115785cW.A02) {
                                        }
                                        C0T6.A00(293725224);
                                    } catch (Throwable th4) {
                                        th = th4;
                                        i3 = -853082040;
                                        C0T6.A00(i3);
                                        throw th;
                                    }
                                }
                            } else {
                                if (i != 4) {
                                    throw AnonymousClass001.A0L("Invalid playbackState");
                                }
                                boolean z7 = this.A1W;
                                if (!this.A0h) {
                                    this.A1W = false;
                                }
                                c6jpA02 = A02(j, true, false);
                                if (z7) {
                                    this.A13.Bwm(c6jpA02, this.A0R, this.A0S, this.A1J.A0Z, false);
                                }
                                if (this.A0h && !heroPlayerSetting.improveLooping) {
                                    this.A1N.A0J(0L, false);
                                }
                                this.A0V = null;
                            }
                        } else if (!heroPlayerSetting.setPlayWhenReadyOnError) {
                            this.A1W = false;
                        }
                        this.A0i = heroPlayerSetting.checkPlayerStateMinIntervalMs;
                        if (c6jpA02 != null) {
                            A0C(j, false);
                        } else {
                            this.A1I = c6jpA02;
                            this.A0B.sendEmptyMessageDelayed(10, this.A0i);
                        }
                        this.A1E = i;
                        this.A0g = z;
                        A09(i);
                        AbstractC116665e2.A01(this, "onPlayerStateChanged end: play=%b, state=%d, startedPlaying=%b, isPrepared=%b", boolValueOf, numValueOf, Boolean.valueOf(this.A1W), Boolean.valueOf(this.A0v));
                        i2 = -246431850;
                    } else {
                        if (this.A1W) {
                            this.A1W = false;
                            c6jpA02 = A02(j, true, false);
                            A0T(true);
                            this.A13.CJU(c6jpA02, this.A0R, this.A0S, this.A0U, !TextUtils.isEmpty(this.A0V) ? this.A0V : "", this.A1J.A0Z, this.A0m, z2);
                            C132796Mg c132796Mg4 = this.A1M;
                            if (C132796Mg.A05(c132796Mg4) && !C132796Mg.A04(c132796Mg4)) {
                                C132796Mg.A02(c132796Mg4);
                            }
                            this.A0m = 0L;
                        } else {
                            if (this.A0g && i != 4 && !this.A0d) {
                                c6jpA02 = A02(j, true, false);
                                InterfaceC165147nR interfaceC165147nR4 = this.A1N.A03;
                                boolean z8 = interfaceC165147nR4 instanceof C51415Osw ? ((C51415Osw) interfaceC165147nR4).A0H.A09 : false;
                                if (this.A0u) {
                                    C132086Jm c132086Jm = this.A13;
                                    c132086Jm.CWE(c6jpA02, this.A0R, this.A0S, AbstractC51081Oji.A00(C0RG.A0j), null, this.A0U, !TextUtils.isEmpty(this.A0V) ? this.A0V : "", this.A1J.A0Z, -1L, false, false);
                                    c132086Jm.Bwm(c6jpA02, this.A0R, this.A0S, this.A1J.A0Z, true);
                                    this.A0V = null;
                                    if (i == 1) {
                                    }
                                    this.A0i = heroPlayerSetting.checkPlayerStateMinIntervalMs;
                                    if (c6jpA02 != null) {
                                    }
                                    this.A1E = i;
                                    this.A0g = z;
                                    A09(i);
                                    AbstractC116665e2.A01(this, "onPlayerStateChanged end: play=%b, state=%d, startedPlaying=%b, isPrepared=%b", boolValueOf, numValueOf, Boolean.valueOf(this.A1W), Boolean.valueOf(this.A0v));
                                    i2 = -246431850;
                                } else if (heroPlayerSetting.enableRetryErrorLoggingInCancel) {
                                    if (TextUtils.isEmpty(this.A0U)) {
                                        C116755eB c116755eB5 = this.A1N;
                                        if (c116755eB5 != null) {
                                            InterfaceC56110RwA[] interfaceC56110RwAArr = c116755eB5.A0U.A00;
                                            int length = interfaceC56110RwAArr.length;
                                            int i8 = 0;
                                            while (true) {
                                                if (i8 >= length) {
                                                    z4 = false;
                                                    break;
                                                }
                                                InterfaceC56110RwA interfaceC56110RwA3 = interfaceC56110RwAArr[i8];
                                                if (interfaceC56110RwA3.BG3() instanceof C54301Qzv) {
                                                    C54301Qzv c54301Qzv = (C54301Qzv) interfaceC56110RwA3.BG3();
                                                    if (c54301Qzv.BYo() && c54301Qzv.A0O) {
                                                        z4 = true;
                                                        break;
                                                    }
                                                }
                                                i8++;
                                            }
                                            for (InterfaceC56110RwA interfaceC56110RwA4 : interfaceC56110RwAArr) {
                                                if (interfaceC56110RwA4.BG3() instanceof C54301Qzv) {
                                                    C54301Qzv c54301Qzv2 = (C54301Qzv) interfaceC56110RwA4.BG3();
                                                    Pair pairCreate = Pair.create(c54301Qzv2.A06, c54301Qzv2.A05);
                                                    if (pairCreate != null && ((obj = pairCreate.first) != null || (obj = pairCreate.second) != null)) {
                                                        IOException iOException = (IOException) obj;
                                                        String message = iOException != null ? iOException.getMessage() : "";
                                                        if (!z4) {
                                                            if (TextUtils.isEmpty(message)) {
                                                                str = "cancel while retry";
                                                            } else {
                                                                str = "cancel while retry with pending error";
                                                                this.A0U = message;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (!z4) {
                                            }
                                        }
                                    } else {
                                        str = "cancel with error thrown";
                                    }
                                    this.A13.BtN(c6jpA02, this.A0U, TextUtils.isEmpty(this.A0V) ? this.A0V : "", str, this.A1J.A0Z, c6jpA02.A0P - this.A08, z8);
                                } else {
                                    str = "";
                                    this.A13.BtN(c6jpA02, this.A0U, TextUtils.isEmpty(this.A0V) ? this.A0V : "", str, this.A1J.A0Z, c6jpA02.A0P - this.A08, z8);
                                }
                            }
                            if (!this.A0g) {
                                this.A08 = j;
                            }
                            c6jpA02 = null;
                            if (i == 1) {
                            }
                            this.A0i = heroPlayerSetting.checkPlayerStateMinIntervalMs;
                            if (c6jpA02 != null) {
                            }
                            this.A1E = i;
                            this.A0g = z;
                            A09(i);
                            AbstractC116665e2.A01(this, "onPlayerStateChanged end: play=%b, state=%d, startedPlaying=%b, isPrepared=%b", boolValueOf, numValueOf, Boolean.valueOf(this.A1W), Boolean.valueOf(this.A0v));
                            i2 = -246431850;
                        }
                        this.A0U = "";
                        this.A0V = null;
                        if (i == 1) {
                        }
                        this.A0i = heroPlayerSetting.checkPlayerStateMinIntervalMs;
                        if (c6jpA02 != null) {
                        }
                        this.A1E = i;
                        this.A0g = z;
                        A09(i);
                        AbstractC116665e2.A01(this, "onPlayerStateChanged end: play=%b, state=%d, startedPlaying=%b, isPrepared=%b", boolValueOf, numValueOf, Boolean.valueOf(this.A1W), Boolean.valueOf(this.A0v));
                        i2 = -246431850;
                    }
                }
            }
            C0T6.A00(i2);
        } catch (Throwable th5) {
            C0T6.A00(-1783251606);
            throw th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0B(long j) {
        boolean z;
        C0T6.A01("HeroServicePlayer.playInternal", -1716347882);
        try {
            this.A13.CJb(A05(this) == null ? StrictModeDI.empty : A05(this), "play_internal");
            C116755eB c116755eB = this.A1N;
            A0N(this, "playInternal: %d", Long.valueOf(j));
            if (this.A0a) {
                C0T6.A01("HeroServicePlayer.enableAudioTrack", 853678653);
                try {
                    if (this.A1N.A0B(1) == -1) {
                        A0M(this, "enable AudioTrack");
                        this.A1N.A0H(1, 0);
                    }
                    C0T6.A00(1189138151);
                    this.A0a = false;
                } catch (Throwable th) {
                    C0T6.A00(-769696733);
                    throw th;
                }
            }
            if (!this.A1T) {
                z = c116755eB.A0L;
            }
            A0P(this, false, z);
            if (j >= 0 && c116755eB.A03.Aho() != j) {
                this.A0x = AnonymousClass001.A1P(this.A1N.A03.B67(), 3);
                c116755eB.A0I(j, false);
                if (this.A0x) {
                    A0M(this, "Delay sending play due to seek");
                }
            }
            if (!this.A0x) {
                c116755eB.A0L(true);
            }
            C0T6.A00(667950157);
        } catch (Throwable th2) {
            C0T6.A00(-496871340);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:266:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x04f7 A[Catch: all -> 0x050c, TryCatch #0 {all -> 0x050c, blocks: (B:425:0x04d7, B:427:0x04e4, B:430:0x04ea, B:432:0x04ef, B:433:0x04f7, B:436:0x04fd, B:438:0x0502), top: B:487:0x04d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:445:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:489:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0C(long j, boolean z) {
        int i;
        C132796Mg c132796Mg;
        C132016Je c132016Je;
        int i2;
        long j2;
        int i3;
        long j3;
        int i4;
        InterfaceC55707Rn8 interfaceC55707Rn8;
        C6JP c6jpA02 = A02(j, false, z);
        C6JP c6jp = this.A1I;
        HeroPlayerSetting heroPlayerSetting = this.A15;
        long j4 = heroPlayerSetting.needUpdatePlayerStateThresholdMs;
        long j5 = heroPlayerSetting.needUpdateStateByPositionOffsetThresholdMs;
        long j6 = c6jpA02.A0P - c6jp.A0P;
        boolean z2 = c6jpA02.A0k;
        if (z2 == c6jp.A0k && c6jpA02.A0m == c6jp.A0m && c6jpA02.A0h == c6jp.A0h && j6 < j4 && c6jpA02.A0i == c6jp.A0i && Math.abs((c6jpA02.A0B - c6jp.A0B) - j6) <= j5 && Math.abs((c6jpA02.A0L - c6jp.A0L) - j6) <= j5) {
            int i5 = this.A0i + heroPlayerSetting.checkPlayerStateIntervalIncreaseMs;
            this.A0i = i5;
            i = heroPlayerSetting.checkPlayerStateMaxIntervalMs;
            if (i5 > i) {
            }
            c132796Mg = this.A1M;
            c132796Mg.A0F = c6jpA02;
            if (C132796Mg.A05(c132796Mg)) {
                C132176Jv c132176Jv = c132796Mg.A0U;
                C115525c0 c115525c0A01 = C132176Jv.A01(c132176Jv.A06, c132176Jv);
                int iBKN = (int) (c115525c0A01.useEndOfTransferBufferSize ? c132796Mg.A05 : c132796Mg.A0V.A03.BKN());
                long j7 = iBKN;
                HeroPlayerSetting heroPlayerSetting2 = c132796Mg.A0W;
                if (heroPlayerSetting2.enableLatencyPlaybackSpeed) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (c132796Mg.A0B == -9223372036854775807L || jElapsedRealtime - r2 > c132796Mg.A00) {
                        double d = c132796Mg.A00 * c132796Mg.A0N;
                        c132796Mg.A00 = d;
                        double d2 = c132796Mg.A02;
                        if (d > d2) {
                            c132796Mg.A00 = d2;
                        }
                        c132796Mg.A0B = jElapsedRealtime;
                        c132176Jv.A06();
                        C115525c0 c115525c0A012 = C132176Jv.A01(c132176Jv.A06, c132176Jv);
                        UBU ubu = c132796Mg.A0G;
                        if (ubu != null) {
                            int i6 = (int) j7;
                            Float fValueOf = Float.valueOf(ubu.B1p(c115525c0A012, c132796Mg.A01, i6));
                            if (fValueOf != null) {
                                float fFloatValue = fValueOf.floatValue();
                                C115525c0 c115525c0A013 = C132176Jv.A01(c132176Jv.A06, c132176Jv);
                                boolean zA06 = C132796Mg.A06(c132796Mg, (float) c115525c0A013.speedupBandwidthMultiplier);
                                boolean zA04 = C132796Mg.A04(c132796Mg);
                                HashMap mapA0w = AnonymousClass001.A0w();
                                AbstractC93734aB.A1U("has_enough_bandwidth", mapA0w, zA06);
                                AbstractC93734aB.A1U("has_bad_vsr_score", mapA0w, zA04);
                                float f = 1.0f;
                                float f2 = (!zA06 || zA04) ? 1.0f : ((float) c115525c0A013.streamLatencyMaxSpeedDelta) + 1.0f;
                                float f3 = 1.0f - ((float) c115525c0A013.streamLatencyMinSpeedDelta);
                                mapA0w.put("max_speed", Float.valueOf(f2));
                                mapA0w.put("min_speed", Float.valueOf(f3));
                                mapA0w.put(Location.SPEED, fValueOf);
                                float fA01 = C09670Ly.A01(Math.min(Math.max(fFloatValue, f3), f2) * 1000.0f) / 1000.0f;
                                float f4 = (float) c115525c0A013.thresholdToAdjustPlaybackSpeed;
                                float f5 = (float) c115525c0A013.thresholdToSetRegularSpeed;
                                float f6 = (float) c115525c0A013.thresholdBetweenSpeeds;
                                boolean zA1S = AbstractC93754aD.A1S((Math.abs(c132796Mg.A01 - fA01) > f4 ? 1 : (Math.abs(c132796Mg.A01 - fA01) == f4 ? 0 : -1)));
                                AbstractC93734aB.A1U("below_threshold_adjust", mapA0w, zA1S);
                                if (zA1S) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("ACFB below threshold, lastSet:");
                                    sbA0k.append(c132796Mg.A01);
                                    sbA0k.append(", sanitized:");
                                    sbA0k.append(fA01);
                                    sbA0k.append(" latencyLevel:");
                                    AbstractC116545dq.A01(AnonymousClass001.A0b(c132176Jv.A06, sbA0k));
                                    interfaceC55707Rn8 = c132796Mg.A0O;
                                    interfaceC55707Rn8.BfW("maybe_change_speed", "LiveLatencyManager", mapA0w);
                                } else {
                                    boolean z3 = Math.abs(fA01 - 1.0f) <= f5;
                                    boolean z4 = Math.abs(fA01 - c132796Mg.A01) >= f6;
                                    AbstractC93734aB.A1U("below_threshold_regular", mapA0w, z3);
                                    AbstractC93734aB.A1U("above_threshold_between_speeds", mapA0w, z4);
                                    if (z3 || z4) {
                                        c132796Mg.A0O.BfW("maybe_change_speed", "LiveLatencyManager", mapA0w);
                                    } else {
                                        f = fA01;
                                    }
                                    mapA0w.put("set_speed", Float.valueOf(f));
                                    interfaceC55707Rn8 = c132796Mg.A0O;
                                    interfaceC55707Rn8.BfW("maybe_change_speed", "LiveLatencyManager", mapA0w);
                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                    sbA0k2.append("ACFB speed debug extra, lastSet:");
                                    sbA0k2.append(c132796Mg.A01);
                                    AbstractC93744aC.A1N(mapA0w, ", extra:", " latencyLevel:", sbA0k2);
                                    AbstractC116545dq.A01(AnonymousClass001.A0b(c132176Jv.A06, sbA0k2));
                                    float fMin = Math.min(1.0f, f);
                                    C116755eB c116755eB = c132796Mg.A0V;
                                    C6K1 c6k1 = new C6K1(f, fMin);
                                    c116755eB.A03.D2u(c6k1);
                                    C53751QaI c53751QaI = c116755eB.A0H;
                                    if (c53751QaI != null) {
                                        c53751QaI.A02(c6k1);
                                    }
                                    c116755eB.A02 = c6k1;
                                    c132796Mg.A01 = f;
                                }
                                if (C132796Mg.A05(c132796Mg) && c115525c0A012.desiredBuffer + c115525c0A012.desiredBufferAcceptableErrorMs > i6) {
                                    long j8 = c132796Mg.A06;
                                    if (j8 != -9223372036854775807L && !c132796Mg.A0H) {
                                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                        long j9 = jElapsedRealtime2 - j8;
                                        HashMap mapA0w2 = AnonymousClass001.A0w();
                                        AbstractC93734aB.A1T("time_to_target_buffer_ms", mapA0w2, j9);
                                        AbstractC93734aB.A1T("at_target_buffer_time", mapA0w2, jElapsedRealtime2);
                                        mapA0w2.put("buffer_start_time", Long.valueOf(c132796Mg.A06));
                                        mapA0w2.put("target_buffer_ms", Integer.valueOf(c115525c0A012.desiredBuffer));
                                        mapA0w2.put("client_latency_level", c132176Jv.A06.name());
                                        interfaceC55707Rn8.BfW("time_to_target_buffer", "LiveLatencyManager", mapA0w2);
                                        c132796Mg.A0H = true;
                                    }
                                }
                            }
                        }
                    }
                }
                if (!C132796Mg.A04(c132796Mg)) {
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                    if (c115525c0A01.enableImmediateLiveBufferTrim && !c132796Mg.A0I) {
                        int i7 = c115525c0A01.initialBufferTrimPeriodMs;
                        if (c132796Mg.A03 > heroPlayerSetting2.staleManifestThreshold || jElapsedRealtime3 - c132796Mg.A0C >= i7) {
                            c132796Mg.A0I = true;
                        } else {
                            C132796Mg.A01(c6jpA02, EnumC132816Mi.A02, c132796Mg, c115525c0A01.initialBufferTrimThresholdMs, c115525c0A01.initialBufferTrimTargetMs);
                        }
                    }
                    QKY qky = c132796Mg.A0S;
                    long j10 = -9223372036854775807L;
                    if (qky != null) {
                        long j11 = c132796Mg.A06;
                        if (j11 == -9223372036854775807L) {
                            c132796Mg.A06 = jElapsedRealtime3;
                        } else if (jElapsedRealtime3 >= j11 + 2500) {
                            long j12 = c132796Mg.A08;
                            if (j12 == -9223372036854775807L || jElapsedRealtime3 >= j12 + 450) {
                                c132796Mg.A08 = jElapsedRealtime3;
                                Queue queue = qky.A05;
                                if (queue.size() >= 400) {
                                    qky.A03 -= AnonymousClass001.A01(queue.poll());
                                }
                                Integer numValueOf = Integer.valueOf(iBKN);
                                queue.offer(numValueOf);
                                qky.A03 += j7;
                                AbstractC103564sq.A02("BufferMeter", "Accepting buffer, Buffer queue size %s, buffer duration of %s Ms ", Integer.valueOf(queue.size()), numValueOf);
                                if (queue.size() >= 400) {
                                    int size = (int) (qky.A03 / queue.size());
                                    Iterator it = queue.iterator();
                                    long j13 = 0;
                                    int iMin = Integer.MAX_VALUE;
                                    int iMax = Integer.MIN_VALUE;
                                    while (it.hasNext()) {
                                        int iA08 = C18P.A08(it);
                                        int i8 = iA08 - size;
                                        j13 += i8 * i8;
                                        iMin = Math.min(iMin, iA08);
                                        iMax = Math.max(iMax, iA08);
                                    }
                                    qky.A02 = iMin;
                                    qky.A01 = iMax;
                                    qky.A00 = (int) ((Math.sqrt(j13 / (queue.size() - 1)) / size) * 100.0d);
                                    AbstractC103564sq.A02("BufferMeter", "Buffer queue size %s, CV %s, minBuffer Size %s, maxBuffer Size %s, fluctuation limit %s", Integer.valueOf(queue.size()), Integer.valueOf(qky.A00), Integer.valueOf(qky.A02), Integer.valueOf(qky.A01), Integer.valueOf(qky.A04));
                                }
                            }
                        }
                    }
                    C132136Jr c132136Jr = c132796Mg.A0Q;
                    c132136Jr.A05.set(c115525c0A01.requestChunkingDurationMs);
                    if (heroPlayerSetting2.enableDynamicDiscontinuityDistance) {
                        long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                        long j14 = c132796Mg.A09;
                        if (j14 == -9223372036854775807L || jElapsedRealtime4 - j14 > heroPlayerSetting2.minTimeBetweenDynamicCursorChangesMs) {
                            String str = c132796Mg.A0T.A03.A01;
                            if (str == null) {
                                str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                            }
                            if (!AbstractC18130li.A0V("EXCELLENT", str, false) || 3 < c132796Mg.A03) {
                                c132136Jr.A02.set(-9223372036854775807L);
                            } else {
                                long j15 = c132796Mg.A07;
                                if (j15 == -9223372036854775807L || (i4 = heroPlayerSetting2.minimumTimeBetweenStallsS) <= 0) {
                                    c132796Mg.A09 = jElapsedRealtime4;
                                    if (!C132796Mg.A06(c132796Mg, heroPlayerSetting2.largeJumpBandwidthMultiplier)) {
                                        j3 = C132796Mg.A06(c132796Mg, heroPlayerSetting2.smallJumpBandwidthMultiplier) ? ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS : 2000L;
                                        c132136Jr.A02.set(-9223372036854775807L);
                                    }
                                    c132136Jr.A02.set(j3);
                                } else {
                                    long jA07 = AbstractC93734aB.A07(jElapsedRealtime4 - j15);
                                    if (jA07 <= heroPlayerSetting2.minTimeBetweenStallToIgnoreDiscontJumpS || jA07 / c132796Mg.A04 >= i4) {
                                    }
                                }
                            }
                        }
                        long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                        long j16 = c132796Mg.A0A;
                        if (j16 == -9223372036854775807L || jElapsedRealtime5 - j16 > heroPlayerSetting2.minTimeBetweenDynamicCursorChangesMs) {
                            String str2 = c132796Mg.A0T.A03.A01;
                            if (str2 == null) {
                                str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                            }
                            if (!AbstractC18130li.A0V("EXCELLENT", str2, false) || 3 < c132796Mg.A03) {
                                c132136Jr.A03.set(-9223372036854775807L);
                                c132136Jr.A04.set(j10);
                            } else {
                                long j17 = c132796Mg.A07;
                                if (j17 == -9223372036854775807L || (i3 = heroPlayerSetting2.minimumTimeBetweenStallsS) <= 0) {
                                    c132796Mg.A0A = jElapsedRealtime5;
                                    if (C132796Mg.A06(c132796Mg, heroPlayerSetting2.largeJumpBandwidthMultiplier)) {
                                        j10 = heroPlayerSetting2.largeBandwidthToleranceMs;
                                        j2 = 1000;
                                    } else {
                                        if (C132796Mg.A06(c132796Mg, heroPlayerSetting2.smallJumpBandwidthMultiplier)) {
                                            j10 = heroPlayerSetting2.smallBandwidthToleranceMs;
                                            j2 = 2000;
                                        }
                                        c132136Jr.A03.set(-9223372036854775807L);
                                        c132136Jr.A04.set(j10);
                                    }
                                    c132136Jr.A03.set(j2);
                                    c132136Jr.A04.set(j10);
                                } else {
                                    long jA072 = AbstractC93734aB.A07(jElapsedRealtime5 - j17);
                                    if (jA072 <= heroPlayerSetting2.minTimeBetweenStallToIgnoreDiscontJumpS || jA072 / c132796Mg.A04 >= i3) {
                                    }
                                }
                            }
                        }
                        if (heroPlayerSetting2.enableLiveJumpByTrimBuffer) {
                            EnumC132816Mi enumC132816Mi = EnumC132816Mi.A05;
                            C132806Mh c132806Mh = c132796Mg.A0R;
                            if (c132806Mh.A01 == null) {
                                c132806Mh.A01 = enumC132816Mi;
                            }
                            C132796Mg.A01(c6jpA02, enumC132816Mi, c132796Mg, C132796Mg.A00(enumC132816Mi, c132796Mg, C0RG.A00), C132796Mg.A00(enumC132816Mi, c132796Mg, C0RG.A01));
                        }
                        if ((qky == null || (qky.A05.size() == 400 && qky.A00 <= qky.A04)) && heroPlayerSetting2.enableLiveBWEstimation) {
                            C132796Mg.A06(c132796Mg, 0.8f);
                        }
                    }
                }
            }
            if (this.A1J != null && this.A1J.A01()) {
                C0T6.A01("HeroServicePlayer.reportLiveBroadcastInterruptIfNeeded", 280498363);
                try {
                    boolean zA1U = C18O.A1U(this.A1H.A00, heroPlayerSetting.staleManifestThresholdToShowInterruptUI);
                    if (this.A0e && zA1U && this.A1E == 2) {
                        this.A13.CBn(true);
                        this.A0e = true;
                    } else if (this.A0e && (!zA1U || this.A1E == 3)) {
                        this.A13.CBn(false);
                        this.A0e = false;
                    }
                    C0T6.A00(943919737);
                } catch (Throwable th) {
                    C0T6.A00(849342133);
                    throw th;
                }
            }
            c132016Je = this.A1J;
            if (c132016Je != null) {
                if (heroPlayerSetting.enableOverrideEndPosition && (i2 = c132016Je.A08) > 0 && z2) {
                    if ((c132016Je.A01() ? this.A1N == null ? 0L : this.A1N.A03.Aho() : A00()) >= i2) {
                        A0j(true);
                        this.A13.Bwm(c6jpA02, this.A0R, this.A0S, c132016Je.A0Z, true);
                    }
                }
                if (heroPlayerSetting.respectMinTrackDurationOnComplete && z2 && c6jpA02.A0S > 0) {
                    if ((c132016Je.A01() ? this.A1N == null ? 0L : this.A1N.A03.Aho() : A00()) > c6jpA02.A0S) {
                        if (heroPlayerSetting.gen.support_looping_on_min_track_duration_complete && this.A0h && !heroPlayerSetting.improveLooping) {
                            this.A1N.A0J(0L, false);
                        } else {
                            A0j(true);
                        }
                        this.A13.Bwm(c6jpA02, this.A0R, this.A0S, c132016Je.A0Z, true);
                    }
                }
            }
            Handler handler = this.A0B;
            handler.removeMessages(10);
            if (this.A1W) {
                return;
            }
            handler.sendEmptyMessageDelayed(10, this.A0i);
            return;
        }
        this.A13.CL4(c6jpA02);
        this.A1I = c6jpA02;
        i = heroPlayerSetting.checkPlayerStateMinIntervalMs;
        this.A0i = i;
        c132796Mg = this.A1M;
        c132796Mg.A0F = c6jpA02;
        if (C132796Mg.A05(c132796Mg)) {
        }
        if (this.A1J != null) {
            C0T6.A01("HeroServicePlayer.reportLiveBroadcastInterruptIfNeeded", 280498363);
            boolean zA1U2 = C18O.A1U(this.A1H.A00, heroPlayerSetting.staleManifestThresholdToShowInterruptUI);
            if (this.A0e) {
                if (this.A0e) {
                    this.A13.CBn(false);
                    this.A0e = false;
                }
                C0T6.A00(943919737);
            }
        }
        c132016Je = this.A1J;
        if (c132016Je != null) {
        }
        Handler handler2 = this.A0B;
        handler2.removeMessages(10);
        if (this.A1W) {
        }
    }

    public static void A0D(Handler handler, C118845ii c118845ii, Object obj, int i) {
        A0E(handler.obtainMessage(i, obj), c118845ii);
    }

    public static void A0E(Message message, C118845ii c118845ii) {
        if (c118845ii.A1V) {
            return;
        }
        if (c118845ii.A0Z) {
            A0N(c118845ii, "what=%s trace=%s", Integer.valueOf(message.what), Log.getStackTraceString(new Exception()));
        }
        c118845ii.A0B.sendMessage(message);
    }

    public static void A0F(Surface surface, C118845ii c118845ii, int i, int i2, boolean z) {
        C0T6.A01("HeroServicePlayer.sendSurfaceToExoPlayer", 1448906940);
        try {
            if (i == -1 || i2 == -1) {
                c118845ii.A1N.A0K(surface, z);
            } else {
                C116755eB c116755eB = c118845ii.A1N;
                C6MU c6mu = new C6MU(i, i2);
                c116755eB.A0K(surface, z);
                C6MZ.A00(c116755eB.A03.AL6(c116755eB.A0U.A00[0]), c6mu, 14);
            }
            c118845ii.A0D = surface;
            C0T6.A00(-1196019784);
        } catch (Throwable th) {
            C0T6.A00(-791942822);
            throw th;
        }
    }

    private void A0G(EnumC51000OiK enumC51000OiK, EnumC51121OkR enumC51121OkR, String str, String str2) {
        int i;
        C0T6.A01("HeroServicePlayer.onPlayerErrorInternal", -847435964);
        try {
            A0N(this, "onPlayerError: %s, %s, %s", enumC51121OkR, enumC51000OiK, String.valueOf(A05(this)));
            if (A0b(enumC51000OiK, enumC51121OkR, str, str2)) {
                this.A13.Cej(enumC51121OkR.name(), enumC51000OiK.name(), AbstractC10760Rg.A0k(str, ", ", this.A0V));
                i = 803713203;
            } else {
                this.A13.C3R(enumC51121OkR.name(), enumC51000OiK.name(), str, str2, this.A1J != null ? this.A1J.A0Z : "");
                i = -740301787;
            }
            C0T6.A00(i);
        } catch (Throwable th) {
            C0T6.A00(-2136433813);
            throw th;
        }
    }

    private void A0H(C6JQ c6jq) {
        Integer num;
        C0T6.A01("HeroServicePlayer.maybeRefreshLiveStateInternal", -1875001347);
        try {
            if (!c6jq.equals(this.A1H)) {
                this.A1H = c6jq;
                this.A13.CBr(c6jq);
                C132796Mg c132796Mg = this.A1M;
                c132796Mg.A0E = c6jq;
                if (C132796Mg.A05(c132796Mg) && !C132796Mg.A04(c132796Mg)) {
                    int i = c6jq.A00;
                    if (i >= c132796Mg.A0W.staleManifestThreshold) {
                        c132796Mg.A0R.A00 = SystemClock.elapsedRealtime();
                    }
                    TreeMap treeMap = c132796Mg.A0Y;
                    if (treeMap.isEmpty() || (num = (Integer) treeMap.lastEntry().getValue()) == null || i != num.intValue()) {
                        long j = c6jq.A09;
                        if (treeMap.size() > 100) {
                            treeMap.pollFirstEntry();
                        }
                        AnonymousClass001.A1E(Long.valueOf(j), treeMap, i);
                        if (i > c132796Mg.A03) {
                            c132796Mg.A03 = i;
                        }
                    }
                }
            }
            C0T6.A00(514655865);
        } catch (Throwable th) {
            C0T6.A00(300077543);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:283:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x02a6 A[Catch: all -> 0x03e7, TryCatch #2 {all -> 0x03e7, blocks: (B:279:0x0139, B:284:0x0166, B:286:0x0170, B:287:0x0173, B:289:0x0179, B:291:0x0185, B:292:0x01a5, B:294:0x01ab, B:300:0x01b9, B:302:0x01bf, B:304:0x01c3, B:306:0x01cd, B:309:0x01d3, B:311:0x01df, B:313:0x01ed, B:317:0x0200, B:325:0x0216, B:328:0x021f, B:330:0x0225, B:333:0x0230, B:337:0x0237, B:339:0x0240, B:341:0x0246, B:343:0x024c, B:344:0x0251, B:346:0x025d, B:348:0x0263, B:350:0x0285, B:353:0x028c, B:355:0x029a, B:356:0x02a2, B:357:0x02a3, B:362:0x02c2, B:364:0x02c8, B:320:0x0207, B:316:0x01f7, B:358:0x02a6, B:360:0x02aa, B:361:0x02be, B:365:0x02cb, B:369:0x02f0, B:371:0x030c, B:372:0x0318, B:375:0x037c, B:377:0x03a5, B:381:0x03b3, B:383:0x03b7, B:379:0x03ae, B:378:0x03a9, B:368:0x02ee, B:296:0x01af, B:298:0x01b3), top: B:402:0x0139, outer: #5, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0I(C132016Je c132016Je, boolean z) {
        C132016Je c132016Je2;
        int i;
        HandlerThread handlerThreadAu9;
        C0T6.A01("HeroServicePlayer.prepareInternal", -1995157544);
        try {
            A0N(this, "prepareInternal", new Object[0]);
            if (c132016Je != null) {
                C131986Jb c131986Jb = c132016Je.A0R;
                if (c131986Jb != null) {
                    if (this.A1J == null || !c131986Jb.equals(this.A1J.A0R)) {
                        this.A1J = c132016Je;
                        if (this.A1N.A03.B67() != 1) {
                            A0M(this, "Stopping non idle exoplayer");
                            C116755eB c116755eB = this.A1N;
                            InterfaceC165147nR interfaceC165147nR = c116755eB.A03;
                            if (interfaceC165147nR instanceof C51415Osw) {
                                ((C51415Osw) interfaceC165147nR).A0M(true);
                            } else {
                                interfaceC165147nR.stop();
                                c116755eB.A03.Cp3();
                            }
                        }
                        if (this.A19.get()) {
                            synchronized (this) {
                                try {
                                    C0T6.A01("HeroServicePlayer.downgradePlaybackPriority", -291954401);
                                    try {
                                        A0M(this, "downgradePlaybackPriority");
                                        if (this.A0O == null && this.A1N != null) {
                                            C116755eB c116755eB2 = this.A1N;
                                            if ((c116755eB2.A0V.gen.consider_external_playback_thread && (handlerThreadAu9 = c116755eB2.A01) != null) || (handlerThreadAu9 = c116755eB2.A03.Au9()) != null) {
                                                int threadId = handlerThreadAu9.getThreadId();
                                                if (Integer.valueOf(threadId) != null) {
                                                    try {
                                                        this.A0O = Integer.valueOf(Process.getThreadPriority(threadId));
                                                        AbstractC13400bm.A01(threadId, 19, -911976583);
                                                    } catch (IllegalArgumentException | Exception unused) {
                                                    }
                                                }
                                            }
                                        }
                                        C0T6.A00(-655639654);
                                    } catch (Throwable th) {
                                        C0T6.A00(-1043576838);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        if (this.A1J.A0F > 0 && !this.A15.reorderSeekPrepare) {
                            this.A1N.A0J(this.A1J.A0F, false);
                        }
                        C132016Je c132016Je3 = this.A1J;
                        HeroPlayerSetting heroPlayerSetting = this.A15;
                        C115285bb c115285bbA03 = A03(c132016Je3, heroPlayerSetting);
                        C116755eB c116755eB3 = this.A1N;
                        if (c116755eB3 != null) {
                            int i2 = c115285bbA03.minBufferMs;
                            int i3 = c115285bbA03.minRebufferMs;
                            C6L8 c6l8 = c116755eB3.A0I;
                            if (c6l8 != null) {
                                InterfaceC164887mv interfaceC164887mv = c6l8.A00;
                                if (interfaceC164887mv instanceof C6L7) {
                                    C6L7 c6l7 = (C6L7) interfaceC164887mv;
                                    c6l7.A06 = i2 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                    c6l7.A05 = i3 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                }
                            }
                        }
                        C132106Jo c132106Jo = this.A10;
                        C0T6.A01("HeroServicePlayer.buildMediaSource", 1809086636);
                        try {
                            this.A13.CJb(c132016Je.A0R.A0K, "exoplayer_build_media_source_start");
                            A0N(this, "buildMediaSource", new Object[0]);
                            this.A1U = true;
                            this.A1T = true;
                            C116755eB c116755eB4 = this.A1N;
                            long j = this.A0y;
                            C132916Ms c132916Ms = new C132916Ms(c132016Je, this);
                            if (!c132016Je.A0p) {
                                boolean z2 = z;
                                C6NL c6nl = c116755eB4.A0J;
                                if (!c132016Je.equals(c116755eB4.A09)) {
                                    c116755eB4.A0J = null;
                                    try {
                                        if (c132016Je.A0R.A0B != null) {
                                            c116755eB4.A0J = C6K6.A06(c116755eB4.A0P, c132016Je, c116755eB4.A0V);
                                        }
                                    } catch (C155187Mq | IOException e) {
                                        c116755eB4.A0A.ADL(new P5R(c132016Je.A0R.A0K, "MANIFEST", "MANIFEST_PARSE_ERROR", AbstractC10760Rg.A0Z(AbstractC44809L6o.A00(15), e.getMessage())));
                                    }
                                }
                                HeroPlayerSetting heroPlayerSetting2 = c116755eB4.A0V;
                                if (((heroPlayerSetting2.playerRespawnExo2 || heroPlayerSetting2.isExo2Vp9Enabled) && (c132016Je2 = c116755eB4.A09) != null && !c132016Je2.equals(c132016Je)) || (heroPlayerSetting2.gen.enable_prioritize_codec_fallback_recovery && c132016Je.A14)) {
                                    C132016Je c132016Je4 = c116755eB4.A09;
                                    C6NL c6nl2 = c116755eB4.A0J;
                                    if (!heroPlayerSetting2.gen.enable_exo_player_reuse || c116755eB4.A03 == null || c132016Je4 == null) {
                                        InterfaceC165147nR interfaceC165147nR2 = c116755eB4.A03;
                                        if (interfaceC165147nR2 != null) {
                                            interfaceC165147nR2.release();
                                            C116755eB.A03(c132016Je, c116755eB4);
                                            c116755eB4.A0U.A00 = c116755eB4.A0F.A0E(c132016Je, c116755eB4.A0S, c116755eB4.A0J);
                                        }
                                        C116755eB.A06(c132016Je, c116755eB4, true);
                                    } else {
                                        C6K8 c6k8 = c116755eB4.A0U;
                                        boolean zA01 = c132016Je.A01();
                                        if (c132016Je4.A16 == c132016Je.A16) {
                                            C131986Jb c131986Jb2 = c132016Je4.A0R;
                                            boolean zA04 = c131986Jb2.A04();
                                            C131986Jb c131986Jb3 = c132016Je.A0R;
                                            if (zA04 == c131986Jb3.A04()) {
                                                HeroPlayerSetting heroPlayerSetting3 = c6k8.A01;
                                                boolean z3 = (!c131986Jb2.A06() ? false : "libvpx".equals(heroPlayerSetting3.vp9PlaybackDecoderName)) == (!c131986Jb3.A06() ? false : "libvpx".equals(heroPlayerSetting3.vp9PlaybackDecoderName));
                                                boolean z4 = c132016Je4.A0j == c132016Je.A0j;
                                                if (c6k8.A01.enableSpatialOpusRendererExo2) {
                                                    z4 &= C6K6.A0B(c132016Je4, c6nl) == C6K6.A0B(c132016Je, c6nl2);
                                                }
                                                if (!zA01 && z3 && z4) {
                                                    InterfaceC165147nR interfaceC165147nR3 = c116755eB4.A03;
                                                    if (interfaceC165147nR3.B67() == 3 && interfaceC165147nR3.B5x() && interfaceC165147nR3.B68() == 0) {
                                                        c116755eB4.A03.D2s(false);
                                                    }
                                                    C116755eB.A04(c132016Je, c116755eB4, false);
                                                    C116755eB.A05(c132016Je, c116755eB4, false);
                                                    for (InterfaceC56110RwA interfaceC56110RwA : c6k8.A00) {
                                                        if (interfaceC56110RwA instanceof C6KX) {
                                                            C6KX c6kx = (C6KX) interfaceC56110RwA;
                                                            C6KC c6kc = c6kx.A03;
                                                            boolean zA042 = c132016Je.A0R.A04();
                                                            HeroPlayerSetting heroPlayerSetting4 = c6kx.A05;
                                                            c6kc.A00 = C6K9.A00(c132016Je, heroPlayerSetting4, zA042);
                                                            c6kx.A04.A00 = -9223372036854775807L;
                                                            C6K7 c6k7 = c6kx.A01;
                                                            boolean z5 = false;
                                                            if (!c132016Je.A18 && heroPlayerSetting4.gen.enable_ai_frc) {
                                                                z5 = true;
                                                            }
                                                            c6k7.A01 = z5;
                                                            c6k7.A00 = r14.A02 * 1000;
                                                            if (c6kx.A06) {
                                                                throw new NullPointerException("intValue");
                                                            }
                                                        }
                                                    }
                                                    if (heroPlayerSetting2.gen.swap_media_source_on_preload_request_mismatch) {
                                                        C116755eB.A03(c132016Je, c116755eB4);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C50969Ohp c50969Ohp = new C50969Ohp(j, 1);
                                InterfaceC55986Rtn interfaceC55986Rtn = c116755eB4.A0E;
                                C6KA c6ka = C6KA.A00;
                                C6K6 c6k6 = c116755eB4.A0F;
                                C6N3 c6n3 = c6k6.A00;
                                C6NL c6nl3 = c116755eB4.A0J;
                                C6K2 c6k2 = c116755eB4.A0T;
                                C132136Jr c132136Jr = c116755eB4.A08;
                                C131986Jb c131986Jb4 = c132016Je.A0R;
                                boolean zA0D = c6k6.A0D(c131986Jb4);
                                C118845ii c118845ii = c116755eB4.A0S;
                                C6N5 c6n5Ayg = interfaceC55986Rtn.Ayg(new C132926Mt(c118845ii.A1M == null ? null : c118845ii.A1M, c6n3, c6ka, c132136Jr, c132106Jo, c132016Je, c132916Ms, c6k2, c6nl3, c50969Ohp, zA0D, z2));
                                if (c6n5Ayg == null) {
                                    c132916Ms.A00(new IllegalStateException("Media source is null"));
                                } else {
                                    c6k2.A04 = c132016Je;
                                    InterfaceC56006RuA interfaceC56006RuA = c6n5Ayg.A08;
                                    interfaceC56006RuA.A5s(c116755eB4.A0Q, c6k2);
                                    c116755eB4.A05 = interfaceC56006RuA;
                                    c116755eB4.A0B = c6n5Ayg.A09;
                                    c116755eB4.A09 = c132016Je;
                                    long[] jArrA04 = C6N8.A04(c116755eB4.A0J);
                                    final Integer num = c6n5Ayg.A0A;
                                    final int i4 = c6n5Ayg.A02;
                                    final int i5 = c6n5Ayg.A01;
                                    final long j2 = c6n5Ayg.A07;
                                    final long j3 = c6n5Ayg.A04;
                                    final long j4 = c6n5Ayg.A06;
                                    final long j5 = c6n5Ayg.A05;
                                    final long j6 = c6n5Ayg.A03;
                                    final boolean z6 = c6n5Ayg.A0G;
                                    final boolean z7 = c6n5Ayg.A0E;
                                    final String str = c6n5Ayg.A0B;
                                    final String str2 = c6n5Ayg.A0C;
                                    final boolean z8 = c6n5Ayg.A0F;
                                    final long j7 = jArrA04[0];
                                    final long j8 = jArrA04[1];
                                    final boolean z9 = c6n5Ayg.A0H;
                                    final String str3 = c6n5Ayg.A0D;
                                    final C118845ii c118845ii2 = c132916Ms.A01;
                                    A0N(c118845ii2, "prepareMediaSource onCompleted", new Object[0]);
                                    c118845ii2.A13.CJb(A05(c118845ii2) == null ? StrictModeDI.empty : A05(c118845ii2), "exoplayer_build_media_source_end");
                                    final C132016Je c132016Je5 = c132916Ms.A00;
                                    Runnable runnable = new Runnable() { // from class: X.6NA
                                        public static final String __redex_internal_original_name = "HeroServicePlayer$3";

                                        /* JADX WARN: Removed duplicated region for block: B:21:0x00d3  */
                                        /* JADX WARN: Removed duplicated region for block: B:26:0x00e1  */
                                        @Override // java.lang.Runnable
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public void run() {
                                            C0T6.A01("HeroServicePlayer.buildRenderersCompleted", -38993917);
                                            try {
                                                C118845ii c118845ii3 = c118845ii2;
                                                C118845ii.A0N(c118845ii3, "buildRenderersCompleted starts", new Object[0]);
                                                C132016Je c132016Je6 = c132016Je5;
                                                C131986Jb c131986Jb5 = c132016Je6.A0R;
                                                if (c131986Jb5 == null) {
                                                    AbstractC116205dI.A01(c131986Jb5);
                                                    throw C0RU.createAndThrow();
                                                }
                                                if (c118845ii3.A1J == null || !c131986Jb5.equals(c118845ii3.A1J.A0R)) {
                                                    C118845ii.A0M(c118845ii3, "skipped buildRenderersCompleted because of non-matching request");
                                                } else {
                                                    c118845ii3.A0b = true;
                                                    c118845ii3.A0P = num;
                                                    c118845ii3.A04 = i4;
                                                    c118845ii3.A03 = i5;
                                                    c118845ii3.A0Q = str;
                                                    C6JQ c6jq = c118845ii3.A1H;
                                                    C6JQ c6jq2 = new C6JQ(str3, c6jq.A00, j3, j4, j5, j2, c6jq.A02, C118845ii.A01(c118845ii3), j6, j7, j8, z8, z9);
                                                    c118845ii3.A0f = z6;
                                                    c118845ii3.A0c = z7;
                                                    c118845ii3.A0T = str2;
                                                    C118845ii.A0E(c118845ii3.A0B.obtainMessage(24, c6jq2), c118845ii3);
                                                    Surface surface = c118845ii3.A0E;
                                                    if (surface != null) {
                                                        C118845ii.A0F(surface, c118845ii3, -1, -1, c118845ii3.A15.useBlockingSetSurfaceExo2);
                                                    }
                                                    C118845ii.A0K(c118845ii3, c118845ii3.A01);
                                                    C118845ii.A0J(c118845ii3, c118845ii3.A00);
                                                    C118845ii.A0L(c118845ii3, c118845ii3.A02);
                                                    int i6 = c132016Je6.A0F;
                                                    if (i6 > 0 && c118845ii3.A15.reorderSeekPrepare) {
                                                        c118845ii3.A1N.A0J(i6, false);
                                                    }
                                                    HeroPlayerSetting heroPlayerSetting5 = c118845ii3.A15;
                                                    if (heroPlayerSetting5.gen.enable_exo_prepare_v2_migration) {
                                                        boolean z10 = c118845ii3.A1N.A0L;
                                                        if (heroPlayerSetting5.gen.enable_exo_prepare_v2_before_play_migration) {
                                                            boolean z11 = c118845ii3.A1N.A0L;
                                                            if (c132016Je6.A13 || (c132016Je6.A01() && c118845ii3.A1N.A03.B5x())) {
                                                                C118845ii.A0P(c118845ii3, false, z10);
                                                            } else if (z11) {
                                                                C118845ii.A0P(c118845ii3, true, true);
                                                            }
                                                        }
                                                    }
                                                }
                                                C0T6.A00(-1517240288);
                                            } catch (Throwable th3) {
                                                C0T6.A00(1875190681);
                                                throw th3;
                                            }
                                        }
                                    };
                                    Looper looperMyLooper = Looper.myLooper();
                                    Handler handler = c118845ii2.A0B;
                                    if (looperMyLooper != handler.getLooper()) {
                                        handler.post(runnable);
                                    } else {
                                        runnable.run();
                                    }
                                    if (c131986Jb4 != null && c116755eB4.A0Y) {
                                        c116755eB4.A07 = new C50994OiE();
                                    }
                                }
                                C0T6.A00(-1518775451);
                                this.A0n = -1L;
                                this.A0t = false;
                                this.A0i = heroPlayerSetting.checkPlayerStateMinIntervalMs;
                                i = -2024586941;
                            }
                        } catch (Throwable th3) {
                            C0T6.A00(1425941483);
                            throw th3;
                        }
                    } else {
                        if (this.A1J != null && this.A1J.A0P != c132016Je.A0P) {
                            this.A1J.A0P = c132016Je.A0P;
                        }
                        if (this.A1J != null && (this.A1J.A0Z.isEmpty() || this.A15.enablePlayerReuseLoggingFix)) {
                            this.A1J.A0Z = c132016Je.A0Z;
                        }
                        A0N(this, "skip prepareInternal due to same request", new Object[0]);
                        i = 383274761;
                    }
                    C0T6.A00(i);
                    return;
                }
                AbstractC116205dI.A01(c131986Jb);
            } else {
                AbstractC116205dI.A01(c132016Je);
            }
        } catch (Throwable th4) {
            C0T6.A00(-2134732931);
            throw th4;
        }
    }

    public static void A0J(C118845ii c118845ii, float f) {
        C0T6.A01("HeroServicePlayer.setPlaybackSpeedInternal", 968606239);
        try {
            A0N(c118845ii, "setPlaybackSpeedInternal to: %d (x100)", Integer.valueOf((int) (100.0f * f)));
            c118845ii.A00 = f;
            c118845ii.A1N.A0F(f);
            C0T6.A00(-774059619);
        } catch (Throwable th) {
            C0T6.A00(766046499);
            throw th;
        }
    }

    public static void A0K(C118845ii c118845ii, float f) {
        C0T6.A01("HeroServicePlayer.setVolumeInternal", -1417323500);
        try {
            A0N(c118845ii, "setVolumeInternal to: %d (x100)", Integer.valueOf((int) (100.0f * f)));
            c118845ii.A01 = f;
            if (f > 0.0f && !c118845ii.A0a) {
                c118845ii.A0Z(true);
            }
            synchronized (C132906Mr.A00) {
            }
            c118845ii.A1N.A0G(f);
            C0T6.A00(1142933146);
        } catch (Throwable th) {
            C0T6.A00(1554479491);
            throw th;
        }
    }

    public static void A0L(C118845ii c118845ii, int i) {
        C0T6.A01("HeroServicePlayer.setAudioUsageInternal", -732407225);
        try {
            A0N(c118845ii, "setAudioUsageInternal: %d", Integer.valueOf(i));
            c118845ii.A02 = i;
            C116755eB c116755eB = c118845ii.A1N;
            C132346Kn c132346Kn = new C132346Kn(i);
            C6MZ c6mzAL6 = c116755eB.A03.AL6(c116755eB.A0U.A00[1]);
            c6mzAL6.A02(3);
            c6mzAL6.A03(c132346Kn);
            c6mzAL6.A01();
            C0T6.A00(176174514);
        } catch (Throwable th) {
            C0T6.A00(1217144881);
            throw th;
        }
    }

    public static void A0M(C118845ii c118845ii, String str) {
        A0N(c118845ii, str, new Object[0]);
    }

    public static void A0N(C118845ii c118845ii, String str, Object... objArr) {
        if (AbstractC116665e2.A00) {
            AbstractC103564sq.A02("HeroServicePlayer", AbstractC10760Rg.A0u("playerId[", "]: ", str, c118845ii.A0y), objArr);
        }
    }

    public static void A0O(C118845ii c118845ii, String str, Object[] objArr, int i, int i2) {
        AbstractC116665e2.A01(c118845ii, str, objArr);
        c118845ii.A1N.A0H(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0080 A[Catch: all -> 0x0144, TryCatch #0 {all -> 0x0144, blocks: (B:99:0x0008, B:102:0x0011, B:104:0x0015, B:106:0x0019, B:108:0x0026, B:110:0x0030, B:111:0x003d, B:113:0x0044, B:134:0x0080, B:136:0x008c, B:117:0x004e, B:119:0x0053, B:121:0x005c, B:123:0x0064, B:135:0x0083, B:137:0x0091, B:140:0x0097, B:142:0x009b, B:165:0x00ef, B:167:0x00f5, B:168:0x00f8, B:170:0x00fc, B:172:0x0102, B:173:0x0105, B:175:0x010b, B:176:0x0115, B:179:0x0124, B:181:0x012d, B:183:0x0137, B:184:0x013b, B:164:0x00e5, B:147:0x00a8, B:149:0x00ac, B:152:0x00b6, B:153:0x00c0, B:155:0x00c6, B:156:0x00c9, B:158:0x00cd, B:160:0x00d3, B:161:0x00d6, B:163:0x00dc), top: B:190:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0P(C118845ii c118845ii, boolean z, boolean z2) {
        HeroPlayerSetting heroPlayerSetting;
        Set set;
        InterfaceC56006RuA c51453Ota;
        C0T6.A01("HeroServicePlayer.prepareExoPlayerIfNotYet", 1369495674);
        try {
            boolean z3 = c118845ii.A0b;
            if (z2) {
                if (z3 && c118845ii.A1U && c118845ii.A1T) {
                    A0N(c118845ii, "Call ExoPlayer.addMediaSource() from prepareExoPlayerIfNotYet", new Object[0]);
                    C116755eB c116755eB = c118845ii.A1N;
                    if (c116755eB.A05 != null) {
                        if (!c116755eB.A09.A0d.isEmpty()) {
                            c116755eB.A03.D6E(AnonymousClass001.A0v(c116755eB.A09.A0d));
                        }
                        C132016Je c132016Je = c116755eB.A09;
                        int i = c132016Je.A04;
                        if (i != -1 || c132016Je.A03 != -1) {
                            long j = i != -1 ? i * 1000 : 0L;
                            int i2 = c132016Je.A03;
                            long j2 = i2 != -1 ? i2 * 1000 : -9223372036854775807L;
                            if (c116755eB.A0V.gen.enable_clipping_media_source_arg_validation) {
                                if (j2 == -9223372036854775807L) {
                                    j2 = Long.MIN_VALUE;
                                }
                                if (j > 0 && j2 != Long.MIN_VALUE && j > j2) {
                                    c51453Ota = c116755eB.A05;
                                }
                                c116755eB.A03.A6g(c51453Ota);
                            }
                            c51453Ota = new C51453Ota(c116755eB.A05, j, j2);
                            c116755eB.A03.A6g(c51453Ota);
                        }
                    }
                    c118845ii.A1T = false;
                }
                if (!z && z3 && c118845ii.A1U) {
                    heroPlayerSetting = c118845ii.A15;
                    if (!heroPlayerSetting.gen.prepare_exo_after_updating_audio_track) {
                        A0M(c118845ii, "Call ExoPlayer.prepareV2() from prepareExoPlayerIfNotYet");
                        c118845ii.A1N.A03.CiR();
                    }
                    if (c118845ii.A01 <= 0.0f) {
                        c118845ii.A0Z(false);
                    }
                    if (c118845ii.A1J != null && c118845ii.A1J.A0f) {
                        c118845ii.A0U(false);
                    }
                    if (heroPlayerSetting.gen.prepare_exo_after_updating_audio_track) {
                        A0M(c118845ii, "Call ExoPlayer.prepareV2() from prepareExoPlayerIfNotYet");
                        c118845ii.A1N.A03.CiR();
                    }
                    c118845ii.A08();
                    C132016Je c132016Je2 = c118845ii.A1J;
                    set = heroPlayerSetting.wakelockOriginLists;
                    if (!set.isEmpty() && c132016Je2 != null && (set.contains("all_origin") || set.contains(c132016Je2.A0R.A0D))) {
                        c118845ii.A0l(true);
                    }
                    c118845ii.A1U = false;
                }
            } else if (z3 && c118845ii.A1U) {
                heroPlayerSetting = c118845ii.A15;
                if (!heroPlayerSetting.gen.prepare_exo_after_updating_audio_track) {
                    A0N(c118845ii, "Call ExoPlayer.prepare()", new Object[0]);
                    c118845ii.A1N.A0E();
                }
                if (c118845ii.A01 <= 0.0f) {
                    c118845ii.A0Z(false);
                }
                if (c118845ii.A1J != null && c118845ii.A1J.A0f) {
                    c118845ii.A0U(false);
                }
                if (heroPlayerSetting.gen.prepare_exo_after_updating_audio_track) {
                    A0M(c118845ii, "Call ExoPlayer.prepare()");
                    c118845ii.A1N.A0E();
                }
                c118845ii.A08();
                C132016Je c132016Je22 = c118845ii.A1J;
                set = heroPlayerSetting.wakelockOriginLists;
                if (!set.isEmpty()) {
                    c118845ii.A0l(true);
                }
                c118845ii.A1U = false;
            }
            C0T6.A00(745247122);
        } catch (Throwable th) {
            C0T6.A00(-1424334251);
            throw th;
        }
    }

    private void A0Q(String str) {
        String str2 = this.A0V;
        if (str2 != null) {
            str = AbstractC10760Rg.A0k(str2, "; ", str);
        }
        this.A0V = str;
    }

    private void A0R(Throwable th, String str) {
        C0T6.A01("HeroServicePlayer.handleExternalErrorInternal", -1993655643);
        try {
            A0M(this, "handleExternalErrorInternal");
            A0d();
            EnumC51121OkR enumC51121OkR = EnumC51121OkR.A0U;
            String strA0k = AbstractC10760Rg.A0k(th.getMessage(), " Session: ", str);
            int i = EnumC51000OiK.A14.errorCode;
            Bundle bundle = Bundle.EMPTY;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C52294Pk8 c52294Pk8 = new C52294Pk8(strA0k, th);
            c52294Pk8.errorCode = i;
            c52294Pk8.extras = bundle;
            c52294Pk8.timestampMs = jElapsedRealtime;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Cqd(c52294Pk8, enumC51121OkR);
            C0T6.A00(580428092);
        } catch (Throwable th2) {
            C0T6.A00(1697135405);
            throw th2;
        }
    }

    private void A0S(List list) {
        C0T6.A01("HeroServicePlayer.onTimestampGapsChanged", 257100657);
        try {
            A0M(this, "onTimestampGapsChanged");
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                long jA08 = AbstractC93734aB.A08(pair.first);
                long jA082 = AbstractC93734aB.A08(pair.second);
                C200059d8 c200059d8 = new C200059d8();
                c200059d8.A01 = jA08;
                c200059d8.A00 = jA082;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c200059d8);
            }
            this.A13.CaF(arrayListA0t);
            C0T6.A00(1251942091);
        } catch (Throwable th) {
            C0T6.A00(2138925333);
            throw th;
        }
    }

    private void A0T(boolean z) {
        if (this.A0p == -1 || !z) {
            return;
        }
        long jA01 = A01(this) - this.A0p;
        this.A0m = jA01;
        AbstractC116665e2.A01(this, "blackscreen detected for %d ms", Long.valueOf(jA01));
        this.A0p = -1L;
    }

    private void A0U(boolean z) {
        C0T6.A01("HeroServicePlayer.enableVideoTrackInternal", 216173561);
        try {
            A0M(this, "enableVideoTrackInternal");
            if (this.A1N.A0B(0) == -1 && z) {
                AbstractC116665e2.A01(this, "Enable video track", new Object[0]);
                this.A1N.A0H(0, 0);
            } else if (this.A1N.A0B(0) != -1 && !z) {
                A0O(this, "Disable video track", new Object[0], 0, -1);
            }
            C0T6.A00(1171696916);
        } catch (Throwable th) {
            C0T6.A00(1767703773);
            throw th;
        }
    }

    private void A0V(boolean z) {
        C0T6.A01("HeroServicePlayer.resetInternal", 410676733);
        try {
            A0M(this, "resetInternal");
            if (this.A1V) {
                this.A13.Cej("EXOPLAYER2_UNEXPECTED", "RESET_INTERNAL_REQUESTED_AFTER_RELEASED", "resetInternal requested after released");
            }
            A0a(false, null);
            HeroPlayerSetting heroPlayerSetting = this.A15;
            if (!heroPlayerSetting.enablePauseNow) {
                A0A(this.A1E, A01(this), false, false);
            }
            Surface surface = this.A0E;
            if (heroPlayerSetting.releaseSurfaceInServicePlayerReset) {
                A07();
                A0F(null, this, -1, -1, true);
            }
            this.A0E = surface;
            C116755eB c116755eB = this.A1N;
            InterfaceC165147nR interfaceC165147nR = c116755eB.A03;
            if (interfaceC165147nR instanceof C51415Osw) {
                ((C51415Osw) interfaceC165147nR).A0M(true);
            } else {
                interfaceC165147nR.stop();
                c116755eB.A03.Cp3();
            }
            C116755eB c116755eB2 = this.A1N;
            C53751QaI c53751QaI = c116755eB2.A0H;
            if (c53751QaI != null) {
                c53751QaI.A01(0L);
            } else {
                c116755eB2.A03.D3w(0L);
            }
            A06();
            C116755eB c116755eB3 = this.A1N;
            C132776Me c132776Me = this.A0L;
            List list = c116755eB3.A0X;
            if (list.isEmpty()) {
                C132786Mf c132786Mf = new C132786Mf(c116755eB3);
                c116755eB3.A0D = c132786Mf;
                c116755eB3.A03.A6F(c132786Mf);
            }
            list.add(c132776Me);
            if (z) {
                this.A0B.removeMessages(9);
            }
            this.A1R = false;
            C0T6.A00(-1100924314);
        } catch (Throwable th) {
            this.A1R = false;
            C0T6.A00(-311230590);
            throw th;
        }
    }

    private void A0W(boolean z) {
        C0T6.A01("HeroServicePlayer.retryInternal", -2093080365);
        try {
            A0M(this, "retryInternal");
            if (z && this.A1N.A03.B67() != 1) {
                A0M(this, "Stopping non idle exoplayer");
                this.A1N.A03.stop();
            }
            this.A1N.A03.Csj();
            C0T6.A00(-373308336);
        } catch (Throwable th) {
            C0T6.A00(983992334);
            throw th;
        }
    }

    private void A0X(boolean z) {
        C0T6.A01("HeroServicePlayer.setLocksStayAwake", -147894225);
        try {
            try {
                C155707Or c155707Or = this.A0r;
                if (c155707Or != null) {
                    c155707Or.A00.D4u(z);
                }
                C133016Nc c133016Nc = this.A0H;
                if (c133016Nc != null) {
                    c133016Nc.A00.D4u(z);
                    A0N(this, "Setting StayAwake on WifiLockManager to: %b", Boolean.valueOf(z));
                }
            } catch (UnsupportedOperationException e) {
                A0N(this, "Setting StayAwake on WifiLockManager failed: %s", e.getMessage());
            }
            C0T6.A00(-1375222942);
        } catch (Throwable th) {
            C0T6.A00(-743211806);
            throw th;
        }
    }

    private void A0Y(boolean z) {
        C0T6.A01("HeroServicePlayer.setWifiLock", 1485194878);
        try {
            C133016Nc c133016Nc = this.A0H;
            if (c133016Nc == null) {
                c133016Nc = new C133016Nc(this.A0A);
                this.A0H = c133016Nc;
            }
            try {
                c133016Nc.A00.setEnabled(z);
                A0N(this, "Setting the WifiLockManager state to %s", z ? "enabled" : "disabled");
            } catch (UnsupportedOperationException e) {
                A0N(this, "Could not set the WifiLockManager state to %s due to %s", z ? "enabled" : "disabled", e.getMessage());
            }
            C0T6.A00(246366315);
        } catch (Throwable th) {
            C0T6.A00(1744454691);
            throw th;
        }
    }

    private void A0Z(boolean z) {
        C0T6.A01("HeroServicePlayer.updateAudioTrack", 15909046);
        try {
            if (this.A1J != null && this.A1J.A0j) {
                EnumC131996Jc enumC131996Jc = this.A1J.A0R.A08;
                if (this.A1N.A0B(1) == -1 && z) {
                    A0O(this, "Enable audio track", new Object[0], 1, 0);
                } else if (this.A1N.A0B(1) != -1 && !z && (enumC131996Jc == EnumC131996Jc.DASH_VOD || (enumC131996Jc == EnumC131996Jc.PROGRESSIVE && this.A15.enableLazyAudioLoadForProgressive))) {
                    A0O(this, "Disable audio track", new Object[0], 1, -1);
                }
                long jA01 = A01(this);
                if (jA01 - this.A07 < 100) {
                    this.A13.Cej("AUDIO", "AUDIO_TRACK_UPDATED_TOO_FREQUENTLY", String.format("audio track is updated again in 100ms in origin: %s, subOrigin: %s. ", this.A1J != null ? this.A1J.A0R.A0C : "", this.A1J != null ? this.A1J.A0R.A0D : ""));
                }
                this.A07 = jA01;
            }
            C0T6.A00(1277009292);
        } catch (Throwable th) {
            C0T6.A00(1452389002);
            throw th;
        }
    }

    private void A0a(boolean z, String str) {
        C0T6.A01("HeroServicePlayer.pauseInternal", 1964231022);
        try {
            A0N(this, "pauseInternal %b", Boolean.valueOf(z));
            this.A0x = false;
            this.A0u = z;
            this.A1N.A0L(false);
            HeroPlayerSetting heroPlayerSetting = this.A15;
            if (heroPlayerSetting.enableVodPausedLoading && this.A0P != C0RG.A0C && !TextUtils.isEmpty(str)) {
                Set set = heroPlayerSetting.pausedLoadingTriggerTypes;
                if (!TextUtils.isEmpty(str) && set.contains(str)) {
                    C116755eB c116755eB = this.A1N;
                    long j = heroPlayerSetting.maxBufferToDownloadInPausedLoadingMs;
                    InterfaceC164887mv interfaceC164887mv = c116755eB.A0I.A00;
                    if (interfaceC164887mv instanceof C6L7) {
                        C6L7 c6l7 = (C6L7) interfaceC164887mv;
                        c6l7.A08 = j;
                        if (j == -1) {
                            c6l7.A08 = -1L;
                            c6l7.A04 = -9223372036854775807L;
                        }
                    }
                }
            }
            if (heroPlayerSetting.enablePauseNow) {
                A0A(this.A1E, A01(this), false, false);
            }
            C0T6.A00(-1213666819);
        } catch (Throwable th) {
            C0T6.A00(-638232314);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:448:0x02f6, code lost:
    
        if (r33 == p000X.EnumC51121OkR.A01) goto L449;
     */
    /* JADX WARN: Removed duplicated region for block: B:386:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x03a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0b(EnumC51000OiK enumC51000OiK, EnumC51121OkR enumC51121OkR, String str, String str2) throws InterruptedException {
        int i;
        long j;
        int i2;
        boolean z;
        C132016Je c132016Je;
        C116295dR c116295dR;
        HeroPlayerSetting heroPlayerSetting = this.A15;
        if (heroPlayerSetting.gen.evict_cache_when_no_space_left && enumC51000OiK == EnumC51000OiK.A0N && str.toLowerCase(Locale.ROOT).contains("no space left")) {
            C116265dO c116265dO = this.A0I;
            C02M.A05("CacheManager.evictCacheWhenNoSpaceLeft", -752072726);
            try {
                InterfaceC165517o7 interfaceC165517o7 = c116265dO.A08;
                if ((interfaceC165517o7 instanceof C116295dR) && (c116295dR = (C116295dR) interfaceC165517o7) != null) {
                    File fileA00 = AbstractC116315dT.A00(C0RG.A00, c116295dR.A00);
                    C116305dS c116305dS = C116295dR.A04;
                    String canonicalPath = fileA00.getCanonicalPath();
                    C24750yX.A0C(canonicalPath);
                    AbstractC103564sq.A02("FbCacheEvictor", "PlaybackErrorEvictCache: After eviction attempt - freed: %d, new free space: %d", Long.valueOf(c116305dS.A00(0L, canonicalPath)), Long.valueOf(fileA00.getUsableSpace()));
                }
                C02M.A00(-505826997);
            } catch (Throwable th) {
                C02M.A00(-619874771);
                throw th;
            }
        } else {
            if (!heroPlayerSetting.gen.enable_dav1d_initial_buffer_size_adjustment || enumC51000OiK != EnumC51000OiK.A0Y || enumC51121OkR != EnumC51121OkR.A0D || !str.contains("Buffer too small") || !str.contains("video/av01") || C6K6.A0H != 921600) {
                C116655e1 c116655e1 = C116655e1.A04;
                if (c116655e1.A02 && enumC51000OiK == EnumC51000OiK.A0Y && enumC51121OkR == EnumC51121OkR.A0D && str != null && str.contains("Invalid to call at Released state")) {
                    Integer numA00 = c116655e1.A00(this.A1P);
                    Integer num = C0RG.A01;
                    if (num == numA00 && (c132016Je = this.A1J) != null && this.A0P == num) {
                        long jA00 = this.A1I != null ? this.A1I.A00() : 0L;
                        A0V(true);
                        A0I(c132016Je, true);
                        Surface surface = this.A0E;
                        if (surface != null) {
                            A0F(surface, this, -1, -1, heroPlayerSetting.useBlockingSetSurfaceExo2);
                        }
                        A0B(jA00);
                        A0K(this, this.A01);
                        return true;
                    }
                }
                EnumC51000OiK enumC51000OiK2 = EnumC51000OiK.A03;
                if (enumC51000OiK == enumC51000OiK2) {
                    int i3 = this.A0k;
                    if (i3 < heroPlayerSetting.gen.audio_track_retry_by_player_eviction_retry_count) {
                        A0Q("evictPlayer");
                        this.A0k = i3 + 1;
                        C116395db c116395db = this.A0s;
                        long j2 = this.A0y;
                        synchronized (c116395db) {
                            C0T6.A01("HeroServicePlayerPool.evictAdjacentPlayerForAudioTrack", -2086241600);
                            try {
                                C7TT c7tt = c116395db.A03;
                                Iterator itA12 = AnonymousClass001.A12(c7tt.A06());
                                while (true) {
                                    if (!itA12.hasNext()) {
                                        i2 = -875222782;
                                        break;
                                    }
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    if (entryA13 != null && entryA13.getValue() != null) {
                                        C118845ii c118845ii = (C118845ii) entryA13.getValue();
                                        Long l = (Long) entryA13.getKey();
                                        long jLongValue = l.longValue();
                                        if (jLongValue != j2 && C116755eB.A0A(c118845ii.A1N, 1) && !c118845ii.A1W) {
                                            Long lValueOf = Long.valueOf(j2);
                                            AbstractC116665e2.A02("id [%d]: Evict player, id=%d", lValueOf, l);
                                            C6JR c6jr = C6K2.A0J;
                                            c6jr.A02();
                                            c118845ii.A0d();
                                            try {
                                                synchronized (c6jr) {
                                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                    long j3 = 1000 + jElapsedRealtime;
                                                    if (j3 < jElapsedRealtime) {
                                                        c6jr.A00();
                                                    } else {
                                                        while (!c6jr.A00 && jElapsedRealtime < j3) {
                                                            c6jr.wait(j3 - jElapsedRealtime);
                                                            jElapsedRealtime = SystemClock.elapsedRealtime();
                                                        }
                                                    }
                                                }
                                                z = false;
                                            } catch (InterruptedException unused) {
                                                z = true;
                                            }
                                            c7tt.A0C(l, "evictPlayerForAudioTrack");
                                            AbstractC116665e2.A02("id [%d]: Evicted player, id=%d, isAudioTrackReleased=%b", lValueOf, l, Boolean.valueOf(z));
                                            c116395db.A02(AbstractC10760Rg.A1D("evictPlayerForAudioTrack with isAudioTrackReleased=", z), jLongValue);
                                            c116395db.A02("remove", jLongValue);
                                            j = z ? jLongValue : -1L;
                                            i2 = -1389717932;
                                        }
                                    }
                                }
                                C0T6.A00(i2);
                            } catch (Throwable th2) {
                                C0T6.A00(-83658620);
                                throw th2;
                            }
                        }
                        if (j <= -1) {
                            if (enumC51000OiK == enumC51000OiK2 && heroPlayerSetting.enableEvictPlayerOnAudioTrackInitFailed && this.A0k < heroPlayerSetting.maxRetryCountByEvictPlayerOnAudioTrackInitFailed && heroPlayerSetting.gen.audio_track_retry_by_player_eviction_retry_count <= 0) {
                                A0Q("evictPlayer");
                                this.A13.C3Y(enumC51121OkR.value, "AUDIO_TRACK_INIT_FAILED", str, str2, A04(), AbstractC10760Rg.A0V("evictPlayer:", this.A0k), this.A1J != null ? this.A1J.A0Z : "");
                                this.A0k++;
                                AtomicInteger atomicInteger = C6K2.A0K;
                                int i4 = atomicInteger.get();
                                C116395db c116395db2 = this.A0s;
                                long j4 = this.A0y;
                                synchronized (c116395db2) {
                                    C0T6.A01("HeroServicePlayerPool.evictPlayerForAudioTrack", -483568943);
                                    try {
                                        C7TT c7tt2 = c116395db2.A03;
                                        Iterator itA122 = AnonymousClass001.A12(c7tt2.A06());
                                        while (itA122.hasNext()) {
                                            Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                                            if (entryA132 != null && entryA132.getValue() != null) {
                                                C118845ii c118845ii2 = (C118845ii) entryA132.getValue();
                                                Long l2 = (Long) entryA132.getKey();
                                                long jLongValue2 = l2.longValue();
                                                if (jLongValue2 == j4) {
                                                    break;
                                                }
                                                if (C116755eB.A0A(c118845ii2.A1N, 1) && !c118845ii2.A1W) {
                                                    AbstractC116665e2.A02("id [%d]: Evict player, id=%d", Long.valueOf(j4), l2);
                                                    c7tt2.A0C(l2, "evictPlayerForAudioTrack");
                                                    c116395db2.A02("remove", jLongValue2);
                                                    C0T6.A00(804499650);
                                                    if (jLongValue2 != 0) {
                                                        int i5 = 0;
                                                        do {
                                                            try {
                                                                Thread.sleep(50L);
                                                            } catch (InterruptedException unused2) {
                                                            }
                                                            int i6 = atomicInteger.get();
                                                            if (i6 >= i4) {
                                                                if (i6 > i4) {
                                                                    break;
                                                                }
                                                                i5++;
                                                            }
                                                        } while (i5 < 20);
                                                    }
                                                }
                                            }
                                        }
                                        C0T6.A00(1083828163);
                                    } catch (Throwable th3) {
                                        C0T6.A00(-1771371888);
                                        throw th3;
                                    }
                                }
                            }
                            EnumC51000OiK enumC51000OiK3 = EnumC51000OiK.A0Y;
                            if (enumC51000OiK == enumC51000OiK3 && enumC51121OkR == EnumC51121OkR.A0D) {
                                if (this.A1J != null && ((this.A1J.A0R.A08 == EnumC131996Jc.DASH_VOD || this.A1J.A0R.A08 == EnumC131996Jc.PROGRESSIVE) && heroPlayerSetting.enableEvictCacheOnExoplayerErrors && this.A0j < heroPlayerSetting.maxRetryCountByEvictCacheOnExoplayerErrors)) {
                                    if (heroPlayerSetting.enableSleepOnEvictCacheOnExoplayerErrors) {
                                        try {
                                            Thread.sleep(50L);
                                        } catch (InterruptedException unused3) {
                                        }
                                    }
                                    A0Q("evictCache");
                                    this.A13.C3Y(enumC51121OkR.value, enumC51000OiK.name(), str, str2, A04(), AbstractC10760Rg.A0V("evictCache:", this.A0j), this.A1J.A0Z);
                                    this.A0j++;
                                    this.A0I.A07(AbstractC93744aC.A0y(A05(this)));
                                    A0W(true);
                                    A0K(this, this.A01);
                                    return true;
                                }
                                if (enumC51000OiK == enumC51000OiK2) {
                                    if (heroPlayerSetting.enableCheckAudioError) {
                                        if (heroPlayerSetting.disableAudioRendererOnAudioTrackInitFailed) {
                                            i = A1Z + 1;
                                            A1Z = i;
                                            if (i >= heroPlayerSetting.audioTrackInitFailedFallbackApplyThreshold) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (enumC51000OiK != EnumC51000OiK.A02) {
                                    if (enumC51000OiK == enumC51000OiK2) {
                                        if (heroPlayerSetting.disableAudioRendererOnAudioTrackInitFailed && this.A1J != null && (this.A1J.A0R.A08 == EnumC131996Jc.DASH_VOD || this.A1J.A0R.A08 == EnumC131996Jc.PROGRESSIVE)) {
                                            i = A1Z + 1;
                                            A1Z = i;
                                            if (i >= heroPlayerSetting.audioTrackInitFailedFallbackApplyThreshold) {
                                                A0Q("disableAudioTrack");
                                                C132086Jm c132086Jm = this.A13;
                                                c132086Jm.C3Y(enumC51121OkR.value, enumC51000OiK.name(), str, str2, A04(), "disableAudioTrack", this.A1J.A0Z);
                                                C0T6.A01("HeroServicePlayer.disableAudioTrack", -342379411);
                                                try {
                                                    if (this.A1N.A0B(1) != -1) {
                                                        A0M(this, "disable AudioTrack");
                                                        this.A1N.A0H(1, -1);
                                                    }
                                                    C0T6.A00(-731295885);
                                                    this.A0a = true;
                                                    A0W(true);
                                                    c132086Jm.Cej(enumC51121OkR.name(), "AUDIO_TRACK_INIT_FAILED_VIDEO_ONLY_FALLBACK", str);
                                                    return true;
                                                } catch (Throwable th4) {
                                                    C0T6.A00(1945723570);
                                                    throw th4;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (heroPlayerSetting.enableCheckAudioError && enumC51000OiK == enumC51000OiK3 && enumC51121OkR == EnumC51121OkR.A0D && str != null && str.contains("Audio")) {
                                }
                            }
                            if (heroPlayerSetting.setPlayWhenReadyOnError && this.A1N.A03.B5x()) {
                                this.A1N.A0L(false);
                            }
                            return EnumC51000OiK.A12 == enumC51000OiK && EnumC51121OkR.A0V == enumC51121OkR;
                        }
                    }
                }
                A0K(this, this.A01);
                return true;
            }
            double d = heroPlayerSetting.gen.dav1d_initial_buffer_size_adjustment_factor;
            C6K6.A0H = d > 0.0d ? (int) (921600.0d * d) : 1843200;
        }
        A0W(true);
        A0K(this, this.A01);
        return true;
    }

    public void A0c() {
        C0T6.A01("HeroServicePlayer.reset", 763975899);
        try {
            A0M(this, "Reset");
            this.A1R = true;
            A0E(this.A0B.obtainMessage(11), this);
            C0T6.A00(1230846607);
        } catch (Throwable th) {
            C0T6.A00(-1169855042);
            throw th;
        }
    }

    public synchronized void A0d() {
        C0T6.A01("HeroServicePlayer.stop", 28509999);
        try {
            A0M(this, "Stop player");
            A0E(this.A0B.obtainMessage(41), this);
            C0T6.A00(-1339223234);
        } catch (Throwable th) {
            C0T6.A00(-120096934);
            throw th;
        }
    }

    public void A0e(float f) {
        C0T6.A01("HeroServicePlayer.setVolume", -1727744464);
        try {
            A0N(this, "Set volume", new Object[0]);
            A0E(this.A0B.obtainMessage(5, Float.valueOf(f)), this);
            C0T6.A00(-2048080354);
        } catch (Throwable th) {
            C0T6.A00(-1530280001);
            throw th;
        }
    }

    public void A0f(long j, boolean z) {
        C0T6.A01("HeroServicePlayer.play", 524253113);
        try {
            A0N(this, "Play", new Object[0]);
            this.A17.compareAndSet(false, z);
            this.A1Q = true;
            this.A16.getAndSet(false);
            A0E(this.A0B.obtainMessage(2, new Object[]{Long.valueOf(j)}), this);
            C0T6.A00(-899879907);
        } catch (Throwable th) {
            C0T6.A00(-1457117407);
            throw th;
        }
    }

    public void A0g(Surface surface, int i, int i2) {
        C0T6.A01("HeroServicePlayer.setSurface", 1625506265);
        try {
            A0N(this, "Set surface", new Object[0]);
            A0E(this.A0B.obtainMessage(6, new Object[]{surface, Integer.valueOf(i), Integer.valueOf(i2)}), this);
            C0T6.A00(-1181716772);
        } catch (Throwable th) {
            C0T6.A00(375302255);
            throw th;
        }
    }

    public void A0h(C132016Je c132016Je) {
        AbstractC51026Oik abstractC51026Oik;
        C0T6.A01("HeroServicePlayer.prepare", 1844737335);
        try {
            C131986Jb c131986Jb = c132016Je.A0R;
            A0N(this, "Prepare: %s", c131986Jb);
            this.A13.CJb(c131986Jb.A0K, "prepare_player_start");
            if (this.A15.reportLastVideoInCrash && (abstractC51026Oik = this.A11.A04) != null) {
                abstractC51026Oik.A0A();
                if (BreakpadManager.isActive()) {
                    BreakpadManager.setCustomData("last_video", "%s", Arrays.copyOf(new Object[]{c131986Jb}, 1));
                }
            }
            this.A16.set(true);
            A0E(this.A0B.obtainMessage(1, new Object[]{c132016Je}), this);
            C0T6.A00(1687146339);
        } catch (Throwable th) {
            C0T6.A00(1145817226);
            throw th;
        }
    }

    public void A0i(InterfaceC165067nH interfaceC165067nH) {
        HeroPlayerSetting heroPlayerSetting = this.A15;
        if (heroPlayerSetting != null && heroPlayerSetting.gen.max_hero_service_player_reuse_pool_size > 0 && (interfaceC165067nH instanceof C132096Jn)) {
            this.A18.set(true);
        }
        C132086Jm c132086Jm = this.A13;
        c132086Jm.CTe(c132086Jm.A01.getId());
        c132086Jm.A00 = interfaceC165067nH;
    }

    public void A0j(boolean z) {
        C0T6.A01("HeroServicePlayer.pause", -1811636806);
        try {
            Boolean boolValueOf = Boolean.valueOf(z);
            A0N(this, "Pause: finishPlayback=%b", boolValueOf);
            this.A1Q = false;
            A0E(this.A0B.obtainMessage(3, new Object[]{boolValueOf, null}), this);
            C0T6.A00(1410080817);
        } catch (Throwable th) {
            C0T6.A00(265885268);
            throw th;
        }
    }

    public void A0k(boolean z) {
        C0T6.A01("HeroServicePlayer.setLooping", -938042456);
        try {
            A0N(this, "Set Looping", new Object[0]);
            A0E(this.A0B.obtainMessage(18, Boolean.valueOf(z)), this);
            C0T6.A00(320000241);
        } catch (Throwable th) {
            C0T6.A00(408016740);
            throw th;
        }
    }

    public void A0l(boolean z) {
        C0T6.A01("HeroServicePlayer.setWakeLock", 1716036239);
        try {
            C155707Or c155707Or = this.A0r;
            if (c155707Or == null) {
                Context context = this.A0A;
                c155707Or = new C155707Or();
                C21098A8f c21098A8f = new C21098A8f();
                c21098A8f.A01 = (PowerManager) context.getApplicationContext().getSystemService("power");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c155707Or.A00 = c21098A8f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0r = c155707Or;
            }
            c155707Or.A00.setEnabled(z);
            C0T6.A00(660949211);
        } catch (Throwable th) {
            C0T6.A00(1732930125);
            throw th;
        }
    }

    public synchronized void A0m(boolean z) {
        int i;
        C0T6.A01("HeroServicePlayer.release", 1263238959);
        try {
            A0N(this, "Release player", new Object[0]);
            if (this.A1V) {
                A0M(this, "Player already released");
                i = -1359796718;
            } else {
                A0E(this.A0B.obtainMessage(8), this);
                this.A13.COn(z, this.A1S);
                this.A1S = false;
                i = -403132157;
            }
            C0T6.A00(i);
        } catch (Throwable th) {
            C0T6.A00(1067333049);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:390:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0295  */
    @Override // p000X.InterfaceC56023RuT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53860QhX AIR(C52294Pk8 c52294Pk8, EnumC51121OkR enumC51121OkR) {
        Object[] objArr;
        Object cause;
        Object[] objArr2;
        String str;
        Throwable cause2;
        List list;
        EnumC51000OiK enumC51000OiK = EnumC51000OiK.A0N;
        String message = c52294Pk8.getMessage();
        if (c52294Pk8.getCause() != null && AbstractC93744aC.A0w(c52294Pk8) != null) {
            message = AbstractC93744aC.A0w(c52294Pk8);
        }
        String str2 = "";
        String strA0i = "";
        if (c52294Pk8.getCause() instanceof IOException) {
            Throwable cause3 = c52294Pk8.getCause();
            if (cause3 instanceof C152217Ae) {
                enumC51121OkR = EnumC51121OkR.A01;
                enumC51000OiK = EnumC51000OiK.A02;
            }
            if (cause3 instanceof C127345zI) {
                cause2 = cause3;
            } else {
                if (cause3.getCause() instanceof C127345zI) {
                    cause2 = cause3.getCause();
                }
                if (cause3 instanceof C51433OtG) {
                    enumC51000OiK = EnumC51000OiK.A0h;
                }
            }
            C127345zI c127345zI = (C127345zI) cause2;
            if (c127345zI != null) {
                int i = c127345zI.responseCode;
                if (i == 200) {
                    this.A0d = true;
                    List list2 = (List) c127345zI.headerFields.get("x-fb-video-replica");
                    message = (list2 == null || list2.isEmpty()) ? "invalid-replica-number" : (String) C18N.A0p(list2);
                    enumC51000OiK = c127345zI.responseCode == 417 ? EnumC51000OiK.A1D : EnumC51000OiK.A0Q;
                    Map map = c127345zI.headerFields;
                    str2 = (map != null || (list = (List) map.get("Proxy-Status")) == null || list.isEmpty()) ? null : (String) C18N.A0p(list);
                } else {
                    if (i == 302) {
                        enumC51000OiK = EnumC51000OiK.A19;
                    } else if (i == 410) {
                        enumC51000OiK = EnumC51000OiK.A1C;
                    } else if (i != 417) {
                        if (i == 429) {
                            enumC51000OiK = EnumC51000OiK.A1E;
                        } else if (i == 500) {
                            enumC51000OiK = EnumC51000OiK.A1F;
                        } else if (i == 403) {
                            enumC51000OiK = EnumC51000OiK.A1A;
                        } else if (i != 404) {
                            switch (i) {
                                case 502:
                                    enumC51000OiK = EnumC51000OiK.A1G;
                                    break;
                                case 503:
                                    enumC51000OiK = EnumC51000OiK.A1H;
                                    break;
                                case 504:
                                    enumC51000OiK = EnumC51000OiK.A1I;
                                    break;
                            }
                        } else {
                            enumC51000OiK = EnumC51000OiK.A1B;
                        }
                    }
                    Map map2 = c127345zI.headerFields;
                    if (map2 != null) {
                    }
                }
            } else if (cause3 instanceof C51433OtG) {
            }
        } else if ((c52294Pk8.getMessage() != null && c52294Pk8.getMessage().contains("Decoder init failed")) || (c52294Pk8.getCause() != null && AbstractC93744aC.A0w(c52294Pk8) != null && !AbstractC93744aC.A0w(c52294Pk8).isEmpty() && AbstractC93744aC.A0w(c52294Pk8).contains("Decoder init failed"))) {
            enumC51000OiK = EnumC51000OiK.A0F;
        } else if (c52294Pk8.getCause() instanceof C52310PkP) {
            enumC51000OiK = EnumC51000OiK.A03;
        } else {
            boolean z = c52294Pk8.getCause() instanceof IllegalStateException;
            Throwable cause4 = c52294Pk8.getCause();
            enumC51000OiK = z ? (cause4.getMessage() == null || !AbstractC93744aC.A0w(c52294Pk8).contains("Media source is null")) ? EnumC51000OiK.A0Y : EnumC51000OiK.A0y : cause4 instanceof C155257My ? EnumC51000OiK.A1a : EnumC51000OiK.A12;
        }
        if (message == null || !message.contains("TigonError")) {
            EnumC51000OiK enumC51000OiK2 = EnumC51000OiK.A0F;
            if (enumC51000OiK == enumC51000OiK2) {
                enumC51121OkR = EnumC51121OkR.A09;
            } else if (enumC51000OiK == EnumC51000OiK.A0Q) {
                enumC51121OkR = EnumC51121OkR.A0H;
            } else {
                Throwable cause5 = c52294Pk8;
                int i2 = 0;
                while (cause5.getCause() != null) {
                    if ((cause5.getCause() instanceof C52314PkU) || (cause5.getCause() instanceof C52315PkV) || (cause5.getCause() instanceof C52311PkQ)) {
                        enumC51121OkR = EnumC51121OkR.A09;
                        enumC51000OiK = enumC51000OiK2;
                    } else {
                        cause5 = cause5.getCause();
                        i2++;
                        if (i2 >= 5 || cause5 == null) {
                        }
                    }
                }
            }
        } else {
            enumC51121OkR = EnumC51121OkR.A0Q;
            if (message.contains("TigonLigerErrorDomain")) {
                enumC51000OiK = EnumC51000OiK.A1X;
            } else if (message.contains("TigonIdleTimeoutDomain")) {
                enumC51000OiK = EnumC51000OiK.A1W;
            } else if (message.contains("TigonConnectionTimeoutDomain")) {
                enumC51000OiK = EnumC51000OiK.A1V;
            }
        }
        if (enumC51121OkR == EnumC51121OkR.A09) {
            Throwable cause6 = c52294Pk8;
            String message2 = c52294Pk8.getMessage();
            if (TextUtils.isEmpty(message2)) {
                message = "Decoder init failed";
            } else {
                String str3 = message2.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)[0];
                if (!TextUtils.isEmpty(str3)) {
                    message2 = str3;
                }
                if (c52294Pk8.getCause() == null || AbstractC93744aC.A0w(c52294Pk8) == null) {
                    objArr = new Object[2];
                    objArr[0] = message2;
                    cause = c52294Pk8.getCause();
                } else {
                    objArr = new Object[2];
                    objArr[0] = message2;
                    cause = AbstractC93744aC.A0w(c52294Pk8);
                }
                objArr[1] = cause;
                message = String.format("%s. Cause: %s", objArr);
                if (this.A15.enableAdditionalDecoderInitFailureMessage) {
                    String stackTraceString = (c52294Pk8.getCause() == null || c52294Pk8.getCause().getStackTrace() == null) ? Log.getStackTraceString(c52294Pk8) : Log.getStackTraceString(c52294Pk8.getCause());
                    if (!TextUtils.isEmpty(stackTraceString)) {
                        message = AbstractC10760Rg.A0Z(AbstractC10760Rg.A0Z(message, ". Stack Track: "), stackTraceString);
                    }
                }
                do {
                    if ((cause6.getCause() instanceof C52314PkU) && ((C52314PkU) cause6.getCause()).diagnosticInfo != null) {
                        objArr2 = new Object[2];
                        objArr2[0] = message;
                        str = ((C52314PkU) cause6.getCause()).diagnosticInfo;
                    } else if ((cause6.getCause() instanceof C52315PkV) && ((C52315PkV) cause6.getCause()).diagnosticInfo != null) {
                        objArr2 = new Object[2];
                        objArr2[0] = message;
                        str = ((C52315PkV) cause6.getCause()).diagnosticInfo;
                    } else if (!(cause6.getCause() instanceof C52311PkQ) || ((C52311PkQ) cause6.getCause()).diagnosticInfo == null) {
                        cause6 = cause6.getCause();
                    } else {
                        objArr2 = new Object[2];
                        objArr2[0] = message;
                        str = ((C52311PkQ) cause6.getCause()).diagnosticInfo;
                    }
                    objArr2[1] = str;
                    message = String.format(null, "%s. DiagnosticInfo: %s", objArr2);
                } while (cause6 != null);
            }
        }
        if (TextUtils.isEmpty(message)) {
            message = c52294Pk8.getCause() != null ? String.format("%s. Cause: %s", AnonymousClass001.A0X(c52294Pk8), AnonymousClass001.A0X(c52294Pk8.getCause())) : AnonymousClass001.A0X(c52294Pk8);
        }
        if (enumC51000OiK == EnumC51000OiK.A0Y) {
            Throwable cause7 = c52294Pk8.getCause();
            int i3 = 1;
            while (cause7 != null && cause7.getCause() != null) {
                String strA0X = AnonymousClass001.A0X(cause7.getCause());
                if (!message.contains(strA0X)) {
                    Integer numValueOf = Integer.valueOf(i3);
                    message = StringFormatUtil.formatStrLocaleSafe("%s [Cause%d: %s; Message%d: %s]", message, numValueOf, strA0X, numValueOf, AbstractC93744aC.A0w(cause7));
                }
                cause7 = cause7.getCause();
                i3++;
                if (i3 < 5) {
                }
            }
        }
        boolean z2 = c52294Pk8 instanceof Ot0;
        if (z2) {
            Ot0 ot0 = (Ot0) c52294Pk8;
            if (ot0.type == 1) {
                StringBuilder sbA0n = AnonymousClass001.A0n(message);
                sbA0n.append(". Renderer index=");
                int i4 = ot0.rendererIndex;
                sbA0n.append(i4);
                sbA0n.append(C18M.A00(262));
                C116755eB c116755eB = this.A1N;
                if (c116755eB != null) {
                    int iBKj = c116755eB.A0U.A00[i4].BKj();
                    strA0i = iBKj != -2 ? iBKj != 5 ? iBKj != 0 ? iBKj != 1 ? iBKj != 2 ? iBKj != 3 ? iBKj >= 10000 ? AbstractC10760Rg.A0i("custom (", ")", iBKj) : "?" : "text" : "video" : "audio" : "default" : "metadata" : "none";
                }
                sbA0n.append(strA0i);
                sbA0n.append(", format=");
                sbA0n.append(ot0.rendererFormat);
                sbA0n.append(", rendererSupport=");
                message = AnonymousClass001.A0e(Util.A0J(ot0.rendererFormatSupport), sbA0n);
            }
        }
        HeroPlayerSetting heroPlayerSetting = this.A15;
        C115275bZ c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
        if (c115275bZ != null && c115275bZ.ignoreReleaseTimeoutException && z2) {
            Ot0 ot02 = (Ot0) c52294Pk8;
            if (2 == ot02.type && 1003 == ot02.errorCode) {
                Throwable cause8 = ot02.getCause();
                if ((cause8 instanceof C160177f3) && 1 == ((C160177f3) cause8).timeoutOperation) {
                    enumC51000OiK = EnumC51000OiK.A12;
                    enumC51121OkR = EnumC51121OkR.A0V;
                }
            }
        }
        if (heroPlayerSetting.enableUnexpectedExoExceptionLogging && enumC51000OiK == EnumC51000OiK.A12 && enumC51121OkR == EnumC51121OkR.A0F) {
            message = AbstractC10760Rg.A0x("message: ", message, " stacktrace: ", Log.getStackTraceString(c52294Pk8));
        }
        return new C53860QhX(enumC51000OiK, enumC51121OkR, message, str2);
    }

    @Override // p000X.InterfaceC56023RuT
    public void AQg() {
        C0T6.A01("HeroServicePlayer.enableTextTrack", -352583563);
        try {
            A0M(this, AbstractC10760Rg.A1D("Enabling Text Track: ", false));
            A0D(this.A0B, this, false, 34);
            C0T6.A00(-1059059587);
        } catch (Throwable th) {
            C0T6.A00(469586392);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56023RuT
    public C116065d4 AiJ() {
        return this.A1N.A0E.AiO();
    }

    @Override // p000X.InterfaceC56023RuT
    public C132086Jm BDJ() {
        return this.A13;
    }

    @Override // p000X.InterfaceC56023RuT
    public boolean BNA() {
        return this.A1Y;
    }

    @Override // p000X.InterfaceC56023RuT
    public C132016Je BNP() {
        return this.A1J;
    }

    @Override // p000X.InterfaceC56023RuT
    public void C1n(C132756Mc c132756Mc) {
        C0T6.A01("HeroServicePlayer.onDownstreamFormatChange", -1550206140);
        try {
            A0N(this, "onDownstreamFormatChange format=%s", c132756Mc);
            A0E(this.A0B.obtainMessage(39, c132756Mc), this);
            C0T6.A00(-1255242104);
        } catch (Throwable th) {
            C0T6.A00(710893768);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56023RuT
    public void C2A(Surface surface) {
        this.A0F = surface;
        A0T(surface.isValid());
    }

    @Override // p000X.InterfaceC56023RuT
    public void C2H(int i, long j) {
        if (i >= 4) {
            this.A1D++;
            if (i >= 12) {
                this.A1G++;
            }
        }
    }

    @Override // p000X.InterfaceC56023RuT
    public void C2I(int i, long j) {
        if (this.A05 > 0) {
            A0D(this.A0B, this, new Object[]{Integer.valueOf(i), Long.valueOf(j)}, 57);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0044 A[Catch: all -> 0x0074, TryCatch #0 {, blocks: (B:89:0x001a, B:92:0x0020, B:94:0x0024, B:96:0x002a, B:98:0x0032, B:100:0x0044, B:102:0x004a, B:104:0x0050, B:106:0x0058, B:108:0x0062, B:109:0x0066), top: B:153:0x001a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0112 A[Catch: all -> 0x0147, TRY_LEAVE, TryCatch #1 {all -> 0x0147, blocks: (B:85:0x0008, B:87:0x0013, B:88:0x0019, B:113:0x0077, B:112:0x0076, B:114:0x0078, B:117:0x008e, B:119:0x009d, B:121:0x00a9, B:124:0x00b3, B:125:0x00b9, B:127:0x00bf, B:129:0x00c5, B:131:0x00cb, B:142:0x010c, B:144:0x0112, B:133:0x00d1, B:135:0x00d5, B:137:0x00db, B:139:0x00e7, B:141:0x00eb, B:146:0x011b, B:147:0x013d, B:89:0x001a, B:92:0x0020, B:94:0x0024, B:96:0x002a, B:98:0x0032, B:100:0x0044, B:102:0x004a, B:104:0x0050, B:106:0x0058, B:108:0x0062, B:109:0x0066), top: B:155:0x0008, inners: #0 }] */
    @Override // p000X.InterfaceC56023RuT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cqd(C52294Pk8 c52294Pk8, EnumC51121OkR enumC51121OkR) {
        InterfaceC162887jY interfaceC162887jY;
        C131986Jb c131986Jb;
        InterfaceC162887jY interfaceC162887jY2;
        String message;
        C0T6.A01("HeroServicePlayer.reportError", 1560307979);
        try {
            C53860QhX c53860QhXAIR = AIR(c52294Pk8, enumC51121OkR);
            C116655e1 c116655e1 = C116655e1.A04;
            if (c116655e1.A02) {
                Throwable cause = c52294Pk8.getCause();
                String str = this.A1P;
                synchronized (c116655e1) {
                    if (c116655e1.A02 && str != null && (cause instanceof IllegalStateException)) {
                        IllegalStateException illegalStateException = (IllegalStateException) cause;
                        if (!(illegalStateException instanceof MediaCodec.CodecException)) {
                            StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
                            if (stackTrace.length > 0 && stackTrace[0].getClassName().equals(AbstractC50862Ofx.A00(187))) {
                                if (illegalStateException.getMessage() != null && (message = illegalStateException.getMessage()) != null && message.contains("Invalid to call at Released state")) {
                                    LruCache lruCache = c116655e1.A03;
                                    Integer numA10 = (Integer) lruCache.get(str);
                                    if (numA10 == null) {
                                        numA10 = AbstractC93734aB.A10();
                                    }
                                    lruCache.put(str, Integer.valueOf(numA10.intValue() + 1));
                                }
                            }
                        }
                    }
                }
            }
            String str2 = c53860QhXAIR.A02;
            this.A0U = str2;
            Handler handler = this.A0B;
            EnumC51121OkR enumC51121OkR2 = c53860QhXAIR.A01;
            String str3 = enumC51121OkR2.value;
            String strName = c53860QhXAIR.A00.name();
            String str4 = c53860QhXAIR.A03;
            if (str4 == null) {
                str4 = "";
            }
            A0D(handler, this, new Object[]{str3, strName, str2, str4}, 12);
            HeroPlayerSetting heroPlayerSetting = this.A15;
            if (heroPlayerSetting.reportExceptionsAsSoftErrors) {
                Set set = heroPlayerSetting.softErrorErrorDomainBlacklist;
                String strName2 = enumC51121OkR2.name();
                if (!set.contains(strName2) && !heroPlayerSetting.softErrorErrorCodeBlacklist.contains(strName)) {
                    if (str2 != null) {
                        Iterator it = heroPlayerSetting.softErrorErrorMessageBlacklist.iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            if (strA0h != null && !TextUtils.isEmpty(strA0h) && str2.contains(strA0h)) {
                                break;
                            }
                        }
                        interfaceC162887jY2 = C157817af.A02.A00;
                        if (interfaceC162887jY2 != null) {
                            interfaceC162887jY2.C3V(strName2, strName, str2, c52294Pk8, null);
                        }
                    } else {
                        interfaceC162887jY2 = C157817af.A02.A00;
                        if (interfaceC162887jY2 != null) {
                        }
                    }
                }
            }
            if (heroPlayerSetting.reportExceptionAsMME && (interfaceC162887jY = C157817af.A02.A01) != null) {
                String strName3 = enumC51121OkR2.name();
                HashMap mapA0w = AnonymousClass001.A0w();
                C132016Je c132016Je = this.A1J;
                if (c132016Je != null && (c131986Jb = c132016Je.A0R) != null) {
                    String str5 = this.A1P;
                    String str6 = this.A1O;
                    mapA0w.put("player_origin", c131986Jb.A0C);
                    mapA0w.put("play_sub_origin", c131986Jb.A0D);
                    mapA0w.put(TraceFieldType.VideoId, c131986Jb.A0K);
                    mapA0w.put("is_live", String.valueOf(C18O.A1W(c131986Jb.A08, EnumC131996Jc.DASH_LIVE)));
                    mapA0w.put(TraceFieldType.StreamType, AbstractC132046Ji.A01(this.A0P));
                    mapA0w.put("video_decoder", str5);
                    mapA0w.put("audio_decoder", str6);
                }
                interfaceC162887jY.C3V(strName3, strName, str2, c52294Pk8, mapA0w);
            }
            C0T6.A00(750905385);
        } catch (Throwable th) {
            C0T6.A00(1444944232);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56023RuT
    public void CxC(C132066Jk c132066Jk) {
        C0T6.A01("HeroServicePlayer.setCaptionsState", -2030669428);
        try {
            A0D(this.A0B, this, new C132066Jk(c132066Jk.A00, c132066Jk.A01, true), 37);
            C0T6.A00(-2026356538);
        } catch (Throwable th) {
            C0T6.A00(392579928);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56023RuT
    public void CyK(boolean z, String str) {
        if (z) {
            this.A1P = str;
        } else {
            this.A1O = str;
        }
    }

    @Override // p000X.InterfaceC56023RuT
    public void D4z(String str) {
        C0T6.A01("HeroServicePlayer.setSubtitleLanguage", 1318821797);
        try {
            A0D(this.A0B, this, new C132066Jk(str, Collections.emptyList(), true), 33);
            C0T6.A00(-576462170);
        } catch (Throwable th) {
            C0T6.A00(-9072245);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56023RuT
    public void D6C() {
        this.A1Y = true;
    }

    @Override // p000X.InterfaceC56023RuT
    public void DHa(long j) {
        if (this.A0l == -9223372036854775807L) {
            this.A0l = j;
        }
    }

    @Override // p000X.InterfaceC56023RuT
    public void DI6(C6P2 c6p2) {
        this.A0G = c6p2;
        C116065d4 c116065d4AiJ = AiJ();
        if (c116065d4AiJ != null) {
            c116065d4AiJ.A00 = c6p2;
        }
    }

    @Override // p000X.InterfaceC56023RuT
    public void DJe(long j) {
        if (this.A0q == -9223372036854775807L) {
            this.A0q = j;
        }
    }

    @Override // p000X.InterfaceC56023RuT
    public long getId() {
        return this.A0y;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:692:0x039c A[Catch: all -> 0x03a3, TryCatch #3 {all -> 0x03a3, blocks: (B:690:0x0394, B:692:0x039c), top: B:1044:0x0394 }] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) throws Throwable {
        int i;
        int i2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        boolean z;
        String strA00;
        C132756Mc c132756McBCn;
        int i3;
        int i4;
        boolean z2;
        C132066Jk c132066Jk;
        int i5;
        C6JQ c6jq;
        EnumC51121OkR enumC51121OkRValueOf;
        EnumC51000OiK enumC51000OiKValueOf;
        switch (message.what) {
            case 1:
                A0I((C132016Je) ((Object[]) message.obj)[0], false);
                return true;
            case 2:
            case 55:
                A0B(((Number) ((Object[]) message.obj)[0]).longValue());
                A0C(A01(this), false);
                return true;
            case 3:
                Object[] objArr = (Object[]) message.obj;
                A0a(((Boolean) objArr[0]).booleanValue(), (String) objArr[1]);
                A0C(A01(this), true);
                return true;
            case 4:
                Object[] objArr2 = (Object[]) message.obj;
                if (objArr2 != null) {
                    long jLongValue = ((Number) objArr2[0]).longValue();
                    long jLongValue2 = ((Number) objArr2[1]).longValue();
                    boolean z3 = 1 == ((Number) objArr2[2]).longValue();
                    boolean z4 = 1 == ((Number) objArr2[3]).longValue();
                    String str = (String) objArr2[4];
                    C0T6.A01("HeroServicePlayer.seekToInternal", -10569240);
                    try {
                        A0M(this, "seekToInternal");
                        C115445br c115445br = this.A15.gen;
                        if (c115445br.respect_optimized_seek_on_pause || c115445br.respect_exact_seek_signal || this.A0g) {
                            C116755eB c116755eB = this.A1N;
                            if (z4) {
                                c116755eB.A03.D4R(C116795eF.A04);
                                C116755eB.A08(c116755eB, jLongValue);
                            } else {
                                c116755eB.A0J(jLongValue, z3);
                            }
                        } else {
                            this.A1N.A0I(jLongValue, z4);
                        }
                        this.A06 = jLongValue2;
                        this.A13.CSk(A02(A01(this), true, false), str, jLongValue);
                        i5 = 1921987395;
                        C0T6.A00(i5);
                    } catch (Throwable th) {
                        th = th;
                        i = 874064823;
                        C0T6.A00(i);
                        throw th;
                    }
                }
                A0C(A01(this), false);
                return true;
            case 5:
                A0K(this, ((Number) message.obj).floatValue());
                return true;
            case 6:
                Object[] objArr3 = (Object[]) message.obj;
                Surface surface = (Surface) objArr3[0];
                int iIntValue = ((Number) objArr3[1]).intValue();
                int iIntValue2 = ((Number) objArr3[2]).intValue();
                C0T6.A01("HeroServicePlayer.setSurfaceInternal", -179197926);
                try {
                    A0N(this, "setSurfaceInternal", new Object[0]);
                    this.A0E = surface;
                    A0F(surface, this, iIntValue, iIntValue2, this.A15.useBlockingSetSurfaceExo2);
                    i2 = 2087027744;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    i = -1579394264;
                    C0T6.A00(i);
                    throw th;
                }
            case 7:
                ResultReceiver resultReceiver = (ResultReceiver) message.obj;
                C0T6.A01("HeroServicePlayer.releaseSurfaceInternal", -366521740);
                try {
                    A0N(this, "releaseSurfaceInternal", new Object[0]);
                    try {
                        A07();
                        A0F(null, this, -1, -1, true);
                        resultReceiver.send(1, null);
                        i2 = -704305628;
                        C0T6.A00(i2);
                        return true;
                    } catch (Throwable th3) {
                        resultReceiver.send(1, null);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i = -1338133749;
                    C0T6.A00(i);
                    throw th;
                }
            case 8:
                C0T6.A01("HeroServicePlayer.releaseInternal", 1588571219);
                try {
                    A0N(this, "releaseInternal", new Object[0]);
                    if (!this.A1V) {
                        if (this.A1W && this.A15.pausePlayingVideoWhenRelease) {
                            A0a(false, null);
                        }
                        C116755eB c116755eB2 = this.A1N;
                        c116755eB2.A0X.clear();
                        c116755eB2.A03.release();
                        HandlerThread handlerThread = c116755eB2.A01;
                        if (handlerThread != null) {
                            handlerThread.quit();
                        }
                        HandlerThread handlerThread2 = this.A0z;
                        if (!AbstractC12100Xa.A15(AbstractC133716Pw.A00, handlerThread2)) {
                            if (this.A15.quitHandlerSafely) {
                                handlerThread2.quitSafely();
                            } else {
                                handlerThread2.quit();
                            }
                        }
                        this.A1V = true;
                        A06();
                        A07();
                        A0X(false);
                        C116655e1 c116655e1 = C116655e1.A04;
                        if (c116655e1.A02 && this.A0U.isEmpty()) {
                            String str2 = this.A1P;
                            if (c116655e1.A02 && str2 != null) {
                                LruCache lruCache = c116655e1.A03;
                                if (lruCache.get(str2) != null) {
                                    synchronized (c116655e1) {
                                        lruCache.remove(str2);
                                    }
                                }
                            }
                        }
                    }
                    C0T6.A00(2023042846);
                    A0C(A01(this), true);
                    return true;
                } catch (Throwable th5) {
                    th = th5;
                    i = 1792613072;
                    C0T6.A00(i);
                    throw th;
                }
            case 9:
                Object[] objArr4 = (Object[]) message.obj;
                A0A(((Number) objArr4[1]).intValue(), ((Number) objArr4[2]).longValue(), ((Number) objArr4[0]).intValue() == 1, ((Boolean) objArr4[3]).booleanValue());
                return true;
            case 10:
                A0C(A01(this), false);
                return true;
            case 11:
                A0V(true);
                return true;
            case 12:
                Object[] objArr5 = (Object[]) message.obj;
                String str3 = (String) objArr5[0];
                String str4 = (String) objArr5[1];
                String str5 = (String) objArr5[2];
                String str6 = (String) objArr5[3];
                try {
                    enumC51121OkRValueOf = EnumC51121OkR.valueOf(str3);
                } catch (IllegalArgumentException | NullPointerException unused) {
                    enumC51121OkRValueOf = EnumC51121OkR.A0Z;
                }
                try {
                    enumC51000OiKValueOf = EnumC51000OiK.valueOf(str4);
                } catch (IllegalArgumentException | NullPointerException unused2) {
                    enumC51000OiKValueOf = EnumC51000OiK.A1Z;
                }
                A0G(enumC51000OiKValueOf, enumC51121OkRValueOf, str5, str6);
                return true;
            case 13:
                C0T6.A01("HeroServicePlayer.setDeviceOrientationFrameInternal", -1457478154);
                try {
                    C116755eB c116755eB3 = this.A1N;
                    C6MZ.A00(c116755eB3.A03.AL6(c116755eB3.A0U.A00[1]), null, 10001);
                    i2 = -1172300896;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th6) {
                    th = th6;
                    i = -1682513801;
                    C0T6.A00(i);
                    throw th;
                }
            case 14:
                Object obj5 = message.obj;
                C0T6.A01("HeroServicePlayer.setSpatialAudioFocusInternal", 959010353);
                try {
                    C116755eB c116755eB4 = this.A1N;
                    C6MZ.A00(c116755eB4.A03.AL6(c116755eB4.A0U.A00[1]), obj5, 10002);
                    i2 = 869435365;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th7) {
                    th = th7;
                    i = 759804073;
                    C0T6.A00(i);
                    throw th;
                }
            case 15:
                long[] jArr = (long[]) message.obj;
                C6JQ c6jq2 = this.A1H;
                c6jq = new C6JQ(c6jq2.A0A, (int) jArr[1], c6jq2.A03, c6jq2.A07, c6jq2.A06, c6jq2.A08, jArr[0], A01(this), c6jq2.A01, c6jq2.A04, c6jq2.A05, c6jq2.A0B, c6jq2.A0C);
                A0H(c6jq);
                return true;
            case 16:
                long jLongValue3 = ((Number) message.obj).longValue();
                C0T6.A01("HeroServicePlayer.setRelativePositionInternal", 1531875354);
                try {
                    A0M(this, "setRelativePositionInternal");
                    if (this.A0P == C0RG.A0C) {
                        C116755eB c116755eB5 = this.A1N;
                        C53751QaI c53751QaI = c116755eB5.A0H;
                        if (c53751QaI != null) {
                            c53751QaI.A01(jLongValue3 * 1000);
                        } else {
                            c116755eB5.A03.D3w(jLongValue3);
                        }
                    }
                    i5 = 1263744963;
                    C0T6.A00(i5);
                    A0C(A01(this), false);
                    return true;
                } catch (Throwable th8) {
                    th = th8;
                    i = -377013209;
                    C0T6.A00(i);
                    throw th;
                }
            case 17:
                Object[] objArr6 = (Object[]) message.obj;
                C6JQ c6jq3 = this.A1H;
                A0H(new C6JQ((String) objArr6[10], c6jq3.A00, ((Number) objArr6[0]).longValue(), ((Number) objArr6[2]).longValue(), ((Number) objArr6[3]).longValue(), ((Number) objArr6[1]).longValue(), c6jq3.A02, A01(this), ((Number) objArr6[4]).longValue(), ((Number) objArr6[6]).longValue(), ((Number) objArr6[7]).longValue(), ((Boolean) objArr6[5]).booleanValue(), ((Boolean) objArr6[8]).booleanValue()));
                C132066Jk c132066Jk2 = this.A1K;
                c132066Jk = new C132066Jk(c132066Jk2.A00, (List) objArr6[9], c132066Jk2.A02);
                C0T6.A01("HeroServicePlayer.maybeUpdateCaptionsStateInternal", -1488213978);
                try {
                    if (!c132066Jk.equals(this.A1K)) {
                        this.A1K = c132066Jk;
                    }
                    i2 = 854839564;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th9) {
                    th = th9;
                    i = 1142736019;
                    C0T6.A00(i);
                    throw th;
                }
            case 18:
                boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                C0T6.A01("HeroServicePlayer.setLoopingInternal", 761931721);
                try {
                    A0N(this, "setLoopingInternal %b", Boolean.valueOf(zBooleanValue));
                    this.A0h = zBooleanValue;
                    HeroPlayerSetting heroPlayerSetting = this.A15;
                    if (heroPlayerSetting != null && heroPlayerSetting.improveLooping) {
                        this.A1N.A03.D45(zBooleanValue ? 2 : 0);
                    }
                    i2 = 1467068292;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th10) {
                    th = th10;
                    i = 969405071;
                    C0T6.A00(i);
                    throw th;
                }
            case 19:
                InterfaceC165067nH interfaceC165067nH = (InterfaceC165067nH) message.obj;
                C0T6.A01("HeroServicePlayer.leaveWarmUpInternal", 674354584);
                try {
                    A0N(this, "leaveWarmUpInternal, surface: %s", this.A0E);
                    C132086Jm c132086Jm = this.A13;
                    InterfaceC165067nH interfaceC165067nH2 = c132086Jm.A00;
                    if (interfaceC165067nH2 instanceof C132096Jn) {
                        C132096Jn c132096Jn = (C132096Jn) interfaceC165067nH2;
                        c132086Jm.CTe(c132086Jm.A01.getId());
                        c132086Jm.A00 = interfaceC165067nH;
                        c132096Jn.A00 = c132086Jm;
                        while (true) {
                            Queue queue = c132096Jn.A01;
                            if (queue.isEmpty()) {
                                this.A18.set(false);
                            } else {
                                Runnable runnable = (Runnable) queue.poll();
                                if (runnable != null) {
                                    runnable.run();
                                }
                            }
                        }
                    }
                    i2 = 1808841850;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th11) {
                    th = th11;
                    i = -1351737963;
                    C0T6.A00(i);
                    throw th;
                }
            case 20:
            case 26:
            case 32:
            default:
                return false;
            case 21:
                A0S((List) message.obj);
                return true;
            case 22:
                boolean zBooleanValue2 = ((Boolean) message.obj).booleanValue();
                C0T6.A01("HeroServicePlayer.setLiveLatencyModeInternal", 232113572);
                try {
                    A0M(this, "liveLatencyMode");
                    this.A10.A00 = zBooleanValue2;
                    i2 = -1850592421;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th12) {
                    th = th12;
                    i = 2079484657;
                    C0T6.A00(i);
                    throw th;
                }
            case 23:
                A0L(this, ((Number) message.obj).intValue());
                return true;
            case 24:
                c6jq = (C6JQ) message.obj;
                A0H(c6jq);
                return true;
            case 25:
                String str7 = (String) message.obj;
                C0T6.A01("HeroServicePlayer.setCustomQualityInternal", -1179122602);
                try {
                    C116065d4 c116065d4AiJ = AiJ();
                    if (c116065d4AiJ != null) {
                        c116065d4AiJ.A04(str7);
                    }
                    i2 = -1719658482;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th13) {
                    th = th13;
                    i = 18553202;
                    C0T6.A00(i);
                    throw th;
                }
            case 27:
                A0J(this, ((Number) message.obj).floatValue());
                return true;
            case 28:
                A0W(false);
                return true;
            case 29:
                A0U(((Boolean) message.obj).booleanValue());
                return true;
            case 30:
                boolean zBooleanValue3 = ((Boolean) message.obj).booleanValue();
                C0T6.A01("HeroServicePlayer.enableLiveLowLatencyOptimizationInternal", 1039207983);
                try {
                    A0M(this, "enableLiveLowLatencyOptimization");
                    if (this.A1M != null) {
                        C132796Mg c132796Mg = this.A1M;
                        String str8 = c132796Mg.A0W.liveLatencyManagerPlayerFormat;
                        C24750yX.A0B(str8);
                        if (str8.length() != 0) {
                            if (c132796Mg.A0J) {
                                if (!zBooleanValue3) {
                                    c132796Mg.A0J = false;
                                }
                            } else if (zBooleanValue3) {
                                c132796Mg.A0J = true;
                                C132796Mg.A03(c132796Mg);
                            }
                            AbstractC103564sq.A02("LiveLatencyManager", "Enabling low latency mode now %s ", Boolean.valueOf(zBooleanValue3));
                        }
                    }
                    i2 = 1649674161;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th14) {
                    th = th14;
                    i = -29798201;
                    C0T6.A00(i);
                    throw th;
                }
            case 31:
                int iIntValue3 = ((Number) message.obj).intValue();
                C0T6.A01("HeroServicePlayer.setStreamLatencyModeInternal", -614395617);
                try {
                    A0M(this, "setStreamLatencyMode");
                    if (this.A1M != null) {
                        C132796Mg c132796Mg2 = this.A1M;
                        C132176Jv c132176Jv = c132796Mg2.A0U;
                        if (c132176Jv.A02 != iIntValue3) {
                            c132176Jv.A02 = iIntValue3;
                            EnumC115515by enumC115515byA00 = C132176Jv.A00(c132176Jv);
                            c132176Jv.A06 = enumC115515byA00;
                            C132176Jv.A02(c132176Jv.A0C, enumC115515byA00, c132176Jv, "Toggle");
                            C132176Jv.A03(c132176Jv);
                        }
                        if (c132176Jv.A06 == EnumC115515by.A04) {
                            C132796Mg.A03(c132796Mg2);
                        }
                        AbstractC103564sq.A02("LiveLatencyManager", "Stream latency mode now %s ", Integer.valueOf(iIntValue3));
                    }
                    Preconditions.checkNotNull(this.A0K);
                    i2 = 1431553235;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th15) {
                    th = th15;
                    i = -1326670401;
                    C0T6.A00(i);
                    throw th;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C132066Jk c132066Jk3 = (C132066Jk) message.obj;
                C0T6.A01("HeroServicePlayer.setSubtitleLanguageInternal", -293766194);
                if (c132066Jk3 != null) {
                    try {
                        if (c132066Jk3.A00 == null && c132066Jk3.A02) {
                            HashSet hashSetA0y = C18N.A0y(this.A1K.A01);
                            if (hashSetA0y.size() == 1) {
                                c132066Jk3 = new C132066Jk(AnonymousClass001.A0h(hashSetA0y.iterator()), c132066Jk3.A01, true);
                            }
                        }
                        C116755eB c116755eB6 = this.A1N;
                        C6LC c6lc = new C6LC(c116755eB6.A06.A07());
                        int iA0B = c116755eB6.A0B(2);
                        if (c132066Jk3.A02) {
                            if (iA0B == -1) {
                                c6lc.A07(2, false);
                                String str9 = c132066Jk3.A00;
                                if (str9 == null) {
                                    c6lc.A0S = true;
                                } else {
                                    c6lc.A09(str9);
                                }
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (c116755eB6.A0V.enableVodTextTrackSwitching && iA0B == 0) {
                                String str10 = c132066Jk3.A00;
                                c6lc.A0S = str10 == null;
                                c6lc.A09(str10);
                            } else if (z2) {
                            }
                            c116755eB6.A06.A08(c6lc);
                        } else if (iA0B == 0) {
                            c6lc.A07(2, true);
                            c116755eB6.A06.A08(c6lc);
                        }
                        C0T6.A00(i2);
                        return true;
                    } catch (Throwable th16) {
                        th = th16;
                        i = -1254539846;
                        C0T6.A00(i);
                        throw th;
                    }
                }
                i2 = 1209642089;
                C0T6.A00(i2);
                return true;
            case 34:
                boolean zBooleanValue4 = ((Boolean) message.obj).booleanValue();
                C0T6.A01("HeroServicePlayer.enableTextTrackInternal", 1881444291);
                try {
                    A0M(this, "enableVideoTrackInternal");
                    if (this.A1N.A0B(2) == -1 && zBooleanValue4) {
                        A0O(this, "Enable Text track", new Object[0], 2, 0);
                    } else if (this.A1N.A0B(2) != -1 && !zBooleanValue4) {
                        A0O(this, "Disable Text track", new Object[0], 2, -1);
                    }
                    i2 = 1391733954;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th17) {
                    th = th17;
                    i = -1832761693;
                    C0T6.A00(i);
                    throw th;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0T6.A01("HeroServicePlayer.onBeforeRenderInternal", -844273546);
                try {
                    A0M(this, "onBeforeRenderInternal");
                    i2 = -999505082;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th18) {
                    th = th18;
                    i = 221422031;
                    C0T6.A00(i);
                    throw th;
                }
            case 36:
                C0T6.A01("HeroServicePlayer.onRenderInternal", -861630235);
                try {
                    A0M(this, "onRenderInternal");
                    i2 = 433117373;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th19) {
                    th = th19;
                    i = -906248561;
                    C0T6.A00(i);
                    throw th;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c132066Jk = (C132066Jk) message.obj;
                C0T6.A01("HeroServicePlayer.maybeUpdateCaptionsStateInternal", -1488213978);
                if (!c132066Jk.equals(this.A1K)) {
                }
                i2 = 854839564;
                C0T6.A00(i2);
                return true;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Object[] objArr7 = (Object[]) message.obj;
                int iIntValue4 = ((Number) objArr7[0]).intValue();
                long jLongValue4 = ((Number) objArr7[1]).longValue();
                C0T6.A01("HeroServicePlayer.onPositionDiscontinuity", 38056186);
                try {
                    A0N(this, AbstractC10760Rg.A0V("onPositionDiscontinuity ", iIntValue4), new Object[0]);
                    HeroPlayerSetting heroPlayerSetting2 = this.A15;
                    if (heroPlayerSetting2 != null && heroPlayerSetting2.improveLooping && ((iIntValue4 == 0 || iIntValue4 == 5) && this.A1I.A0o == this.A1N.A03.Ahj())) {
                        C6JP c6jpA02 = A02(jLongValue4, true, true);
                        long j = c6jpA02.A0P;
                        boolean z5 = c6jpA02.A0k;
                        boolean z6 = c6jpA02.A0m;
                        long j2 = c6jpA02.A0p;
                        this.A13.Bwm(new C6JP(c6jpA02.A0W, c6jpA02.A0X, c6jpA02.A0a, c6jpA02.A0Y, c6jpA02.A0Z, c6jpA02.A0e, c6jpA02.A0q, c6jpA02.A0r, c6jpA02.A0b, c6jpA02.A00, c6jpA02.A07, c6jpA02.A06, c6jpA02.A04, c6jpA02.A05, c6jpA02.A0A, c6jpA02.A08, c6jpA02.A02, c6jpA02.A03, c6jpA02.A09, c6jpA02.A0o, c6jpA02.A01, j, j2, c6jpA02.A0C, j2, j2, 0L, 0L, c6jpA02.A0Q, 0L, 0L, c6jpA02.A0I, c6jpA02.A0J, 0L, 0L, c6jpA02.A0K, c6jpA02.A0H, c6jpA02.A0G, z5, z6, false, c6jpA02.A0g, c6jpA02.A0j, c6jpA02.A0n, c6jpA02.A0s), this.A0R, this.A0S, this.A1J != null ? this.A1J.A0Z : "", false);
                    }
                    i2 = 758293409;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th20) {
                    th = th20;
                    i = -236256850;
                    C0T6.A00(i);
                    throw th;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C132756Mc c132756Mc = (C132756Mc) message.obj;
                C0T6.A01("HeroServicePlayer.handleDownstreamFormatChange", -1958350587);
                try {
                    String str11 = c132756Mc.A0X;
                    if (str11 != null) {
                        if (str11.startsWith("video")) {
                            this.A0S = c132756Mc.A0Y;
                        } else if (C6PJ.A02(c132756Mc)) {
                            this.A0R = c132756Mc.A0Y;
                        }
                    }
                    C132176Jv c132176Jv2 = this.A1M.A0U;
                    if (str11 != null && str11.startsWith("video")) {
                        c132176Jv2.A00 = c132756Mc.A05;
                        c132176Jv2.A09 = C6PB.A00(c132756Mc).A0M;
                        c132176Jv2.A06();
                    }
                    i2 = 492096197;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th21) {
                    th = th21;
                    i = -640507688;
                    C0T6.A00(i);
                    throw th;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A08();
                return true;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0T6.A01("HeroServicePlayer.stopInternal", 120095469);
                try {
                    A0M(this, "stopInternal");
                    this.A1X = true;
                    A0V(false);
                    C0T6.A00(-494462601);
                    C6P2 c6p2 = this.A0G;
                    if (c6p2 != null) {
                        i3 = c6p2.A04 + c6p2.A0E;
                        i4 = c6p2.A09;
                    } else {
                        i3 = 0;
                        i4 = 0;
                    }
                    this.A1C = i3;
                    this.A1F = i4;
                    this.A1D = 0;
                    this.A1G = 0;
                    this.A09 = 0L;
                    this.A0W.clear();
                    return true;
                } catch (Throwable th22) {
                    th = th22;
                    i = -1655103706;
                    C0T6.A00(i);
                    throw th;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C0T6.A01("HeroServicePlayer.moveToWarmupInternal", -135721345);
                try {
                    A0M(this, "moveToWarmupInternal");
                    if (this.A1J == null) {
                        i2 = 114484978;
                    } else {
                        C132096Jn c132096Jn2 = new C132096Jn();
                        C6JP c6jpA022 = A02(A01(this), false, false);
                        c132096Jn2.CM2(c6jpA022, this.A0Q);
                        if (c6jpA022.A0k) {
                            TextUtils.isEmpty(this.A0V);
                        }
                        C132086Jm c132086Jm2 = this.A13;
                        c132086Jm2.CTe(c132086Jm2.A01.getId());
                        c132086Jm2.A00 = c132096Jn2;
                        this.A18.set(true);
                        i2 = -1351004076;
                    }
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th23) {
                    th = th23;
                    i = -1645829648;
                    C0T6.A00(i);
                    throw th;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                boolean zBooleanValue5 = ((Boolean) message.obj).booleanValue();
                C0T6.A01("HeroServicePlayer.enableSRInternal", -916852617);
                try {
                    A0M(this, "enableSRInternal");
                    C116755eB c116755eB7 = this.A1N;
                    C6MZ c6mzAL6 = c116755eB7.A03.AL6(c116755eB7.A0U.A00[0]);
                    c6mzAL6.A02(10001);
                    c6mzAL6.A03(Boolean.valueOf(zBooleanValue5));
                    c6mzAL6.A01();
                    i2 = 1005381905;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th24) {
                    th = th24;
                    i = -1120272412;
                    C0T6.A00(i);
                    throw th;
                }
            case 44:
                Object[] objArr8 = (Object[]) message.obj;
                int iIntValue5 = ((Number) objArr8[0]).intValue();
                int iIntValue6 = ((Number) objArr8[1]).intValue();
                C0T6.A01("HeroServicePlayer.setVideoOutputResolutionInternal", -632346246);
                try {
                    A0M(this, "enableSetVideoOutputResolutionInternal");
                    C116755eB c116755eB8 = this.A1N;
                    C6MZ.A00(c116755eB8.A03.AL6(c116755eB8.A0U.A00[0]), new C6MU(iIntValue5, iIntValue6), 14);
                    i2 = 2126699158;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th25) {
                    th = th25;
                    i = -1817703995;
                    C0T6.A00(i);
                    throw th;
                }
            case 45:
                Object[] objArr9 = (Object[]) message.obj;
                boolean zBooleanValue6 = ((Boolean) objArr9[0]).booleanValue();
                boolean zBooleanValue7 = ((Boolean) objArr9[1]).booleanValue();
                C0T6.A01("HeroServicePlayer.selectAudioLangRoleInternal", -482505009);
                try {
                    if (this.A1N != null) {
                        C116755eB c116755eB9 = this.A1N;
                        C6NT c6ntAi6 = c116755eB9.A03.Ai6();
                        int i6 = 0;
                        while (true) {
                            if (i6 < c6ntAi6.A01) {
                                InterfaceC132646Lr interfaceC132646Lr = c6ntAi6.A02[i6];
                                if (interfaceC132646Lr == null || interfaceC132646Lr.BKd() == null || 1 != interfaceC132646Lr.BKd().A02 || (c132756McBCn = interfaceC132646Lr.BCn()) == null || c132756McBCn.A0J != 16) {
                                    i6++;
                                } else {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                        if (z != zBooleanValue6 || zBooleanValue7) {
                            C6LC c6lc2 = new C6LC(c116755eB9.A06.A07());
                            ((S0S) c6lc2).A0B = zBooleanValue6 ? 16 : 0;
                            ((S0S) c6lc2).A0D = zBooleanValue6 ? 16 : 0;
                            if (c116755eB9.A0V.gen.choose_preferred_language_when_audio_role_dub) {
                                strA00 = c116755eB9.A09.A0W;
                                if (strA00 == null || strA00.isEmpty()) {
                                    strA00 = C116885eQ.A02.A00();
                                }
                            } else {
                                strA00 = null;
                            }
                            c6lc2.A08(zBooleanValue6 ? strA00 : null);
                            c6lc2.A0K = S0S.A01((!zBooleanValue6 || strA00 == null) ? new String[0] : new String[]{strA00});
                            c116755eB9.A06.A08(c6lc2);
                        }
                    }
                    i2 = 1281249264;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th26) {
                    th = th26;
                    i = 619321719;
                    C0T6.A00(i);
                    throw th;
                }
            case 46:
                String str12 = (String) message.obj;
                C0T6.A01("HeroServicePlayer.selectPreferredAudioLangInternal", -56964164);
                try {
                    C116755eB c116755eB10 = this.A1N;
                    if (c116755eB10 != null) {
                        ImmutableList immutableList = c116755eB10.A06.A07().A0H;
                        if (immutableList.size() != 1 || !C18N.A0w(immutableList, 0).equalsIgnoreCase(str12)) {
                            C6LC c6lc3 = new C6LC(c116755eB10.A06.A07());
                            c6lc3.A08(str12);
                            c6lc3.A0K = S0S.A01(new String[]{str12});
                            c116755eB10.A06.A08(c6lc3);
                        }
                    }
                    i2 = -151374407;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th27) {
                    th = th27;
                    i = -1923056975;
                    C0T6.A00(i);
                    throw th;
                }
            case 47:
                int iIntValue7 = ((Number) message.obj).intValue();
                C0T6.A01("HeroServicePlayer.selectAudioRoleInternal", -1961032282);
                try {
                    C116755eB c116755eB11 = this.A1N;
                    if (c116755eB11 != null) {
                        C6LC c6lc4 = new C6LC(c116755eB11.A06.A07());
                        ((S0S) c6lc4).A0B = iIntValue7;
                        c6lc4.A08(null);
                        c6lc4.A0K = S0S.A01(new String[0]);
                        c116755eB11.A06.A08(c6lc4);
                    }
                    i2 = 1328287123;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th28) {
                    th = th28;
                    i = -666061089;
                    C0T6.A00(i);
                    throw th;
                }
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C0T6.A01("HeroServicePlayer.reconfigureVrPlayerInternal", -223740033);
                i2 = -1965617156;
                C0T6.A00(i2);
                return true;
            case 49:
                boolean zBooleanValue8 = ((Boolean) message.obj).booleanValue();
                C0T6.A01("HeroServicePlayer.enableAudioTrackInternal", 1055983412);
                try {
                    A0M(this, "enableAudioTrackInternal");
                    if (this.A1N.A0B(1) == -1 && zBooleanValue8) {
                        A0O(this, "Enable audio track", new Object[0], 1, 0);
                    } else if (this.A1N.A0B(1) != -1 && !zBooleanValue8) {
                        A0O(this, "Disable audio track", new Object[0], 1, -1);
                    }
                    i2 = -827241669;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th29) {
                    th = th29;
                    i = -864510051;
                    C0T6.A00(i);
                    throw th;
                }
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                Object[] objArr10 = (Object[]) message.obj;
                if (objArr10 != null && (obj3 = objArr10[0]) != null && (obj4 = objArr10[1]) != null) {
                    long jLongValue5 = ((Number) obj3).longValue();
                    final EnumC116725e8 enumC116725e8 = (EnumC116725e8) obj4;
                    C0T6.A01("HeroServicePlayer.schedulePlaybackPositionInternal", 508416636);
                    try {
                        final C116755eB c116755eB12 = this.A1N;
                        if (c116755eB12 != null) {
                            C6MZ c6mzAL62 = c116755eB12.A03.AL6(new InterfaceC55597RlK() { // from class: X.Qz5
                                @Override // p000X.InterfaceC55597RlK
                                public final void BQT(int i7, Object obj6) {
                                    C116755eB c116755eB13 = c116755eB12;
                                    EnumC116725e8 enumC116725e82 = enumC116725e8;
                                    Iterator it = c116755eB13.A0X.iterator();
                                    while (it.hasNext()) {
                                        ((C132776Me) it.next()).A00.A13.CKg(enumC116725e82);
                                    }
                                }
                            });
                            boolean z7 = !c6mzAL62.A07;
                            if (!z7) {
                                AbstractC116205dI.A06(z7);
                                throw C0RU.createAndThrow();
                            }
                            c6mzAL62.A02 = jLongValue5;
                            c6mzAL62.A01();
                        }
                        i2 = -1644182881;
                        C0T6.A00(i2);
                        return true;
                    } catch (Throwable th30) {
                        th = th30;
                        i = 1712192532;
                        C0T6.A00(i);
                        throw th;
                    }
                }
                return true;
            case 51:
                Object[] objArr11 = (Object[]) message.obj;
                A0R((Throwable) objArr11[0], (String) objArr11[1]);
                return true;
            case 52:
                InterfaceC56037Rul interfaceC56037Rul = (InterfaceC56037Rul) message.obj;
                C0T6.A01("HeroServicePlayer.setImageOutputInternal", -657285575);
                try {
                    A0M(this, "setImageOutputInternal");
                    this.A1N.A03.Czw(interfaceC56037Rul);
                    i2 = -1857264232;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th31) {
                    th = th31;
                    i = 798605172;
                    C0T6.A00(i);
                    throw th;
                }
            case 53:
                float fFloatValue = ((Number) message.obj).floatValue();
                C0T6.A01("HeroServicePlayer.maybeApplyInAppDuckingInternal", -628251970);
                try {
                    float f = this.A01;
                    if (f <= 0.0f) {
                        i2 = -366740808;
                    } else {
                        this.A1B = f;
                        this.A1N.A0G(fFloatValue);
                        i2 = -1602481551;
                    }
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th32) {
                    th = th32;
                    i = 420444276;
                    C0T6.A00(i);
                    throw th;
                }
            case 54:
                C0T6.A01("HeroServicePlayer.releaseAppDuckingInternal", 133831132);
                try {
                    float f2 = this.A1B;
                    if (f2 > 0.0f) {
                        this.A1N.A0G(f2);
                        this.A1B = -1.0f;
                    }
                    i2 = 360021448;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th33) {
                    th = th33;
                    i = 1977745521;
                    C0T6.A00(i);
                    throw th;
                }
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                long jA01 = A01(this);
                C0T6.A01("HeroServicePlayer.updatePlayerStateInternal", 2061573938);
                try {
                    C6JP c6jpA023 = A02(jA01, false, false);
                    this.A13.CL4(c6jpA023);
                    this.A1I = c6jpA023;
                    i2 = -157085535;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th34) {
                    th = th34;
                    i = 1500739464;
                    C0T6.A00(i);
                    throw th;
                }
            case 57:
                Object[] objArr12 = (Object[]) message.obj;
                if (objArr12 != null && objArr12.length == 2 && (obj = objArr12[0]) != null && (obj2 = objArr12[1]) != null) {
                    int iIntValue8 = ((Number) obj).intValue();
                    long jLongValue6 = this.A09 + ((Number) obj2).longValue();
                    this.A09 = jLongValue6;
                    int i7 = (int) (jLongValue6 / this.A05);
                    Map map = this.A0W;
                    Integer numValueOf = Integer.valueOf(i7);
                    if (!map.containsKey(numValueOf) && map.size() >= 1000) {
                        return true;
                    }
                    C18N.A1N(numValueOf, map, (map.containsKey(numValueOf) ? AnonymousClass001.A01(map.get(numValueOf)) : 0) + iIntValue8);
                    return true;
                }
                return true;
            case 58:
                boolean zBooleanValue9 = ((Boolean) message.obj).booleanValue();
                C0T6.A01("HeroServicePlayer.setScrubbingModeEnabledInternal", -2114182763);
                try {
                    A0N(this, "setScrubbingModeEnabledInternal %s", Boolean.valueOf(zBooleanValue9));
                    this.A1N.A03.D4N(zBooleanValue9);
                    i2 = 221474333;
                    C0T6.A00(i2);
                    return true;
                } catch (Throwable th35) {
                    th = th35;
                    i = 861453345;
                    C0T6.A00(i);
                    throw th;
                }
        }
    }
}
