package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Log;
import android.util.LruCache;
import android.util.Pair;
import android.view.Surface;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.video.heroplayer.client.HeroClientResultReceiver;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.5ih */
/* loaded from: classes4.dex */
public final class C118835ih implements Handler.Callback {
    public C50914Ogu A02;
    public C7n8 A03;
    public InterfaceC51007OiR A04;
    public C50933OhF A05;
    public C6JN A06;
    public InterfaceC165067nH A07;
    public HeroPlayerSetting A08;
    public boolean A0C;
    public boolean A0D;
    public final Handler A0F;
    public final C50921Oh3 A0I;
    public final C50970Ohq A0R;
    public volatile float A0U;
    public volatile int A0V;
    public volatile long A0X;
    public volatile long A0Y;
    public volatile long A0Z;
    public volatile String A0a;
    public volatile boolean A0b;
    public volatile boolean A0c;
    public volatile boolean A0d;
    public static final AtomicLong A0h = new AtomicLong(0);
    public static final AtomicInteger A0g = new AtomicInteger();
    public static final Set A0e = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    public static final Set A0f = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    public final C50950OhW A0H = new C50950OhW(this);
    public final Object A0K = new Object();
    public final long[] A0Q = {0, 0};
    public final AtomicBoolean A0S = new AtomicBoolean(false);
    public final AtomicReference A0P = new AtomicReference(new C6JP());
    public final AtomicReference A0O = new AtomicReference(C6JQ.A0D);
    public final List A0M = new LinkedList();
    public final TreeMap A0N = new TreeMap();
    public String A09 = "";
    public long A01 = -1;
    public boolean A0B = false;
    public volatile long A0W = 0;
    public volatile float A0T = 1.0f;
    public long A00 = -1;
    public boolean A0E = false;
    public List A0A = new ArrayList();
    public final Object A0J = new Object();
    public final Object A0L = new Object();
    public final C6JR A0G = new C6JR();

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C118835ih(Handler handler, Looper looper, C7n8 c7n8, InterfaceC51007OiR interfaceC51007OiR, InterfaceC56032Rue interfaceC56032Rue, final C115635cD c115635cD, C6JN c6jn, HeroPlayerSetting heroPlayerSetting, Set set) {
        boolean z;
        this.A0C = false;
        Object[] objArr = new Object[0];
        if (this.A0B) {
            A0A(this, "Create HeroPlayer", objArr);
        }
        this.A0F = new Handler(looper, this);
        C50921Oh3 c50921Oh3 = new C50921Oh3(handler, interfaceC56032Rue, heroPlayerSetting);
        this.A0I = c50921Oh3;
        C50970Ohq c50970Ohq = new C50970Ohq(this, heroPlayerSetting, set);
        this.A0R = c50970Ohq;
        c50921Oh3.A00.add(c50970Ohq);
        this.A04 = interfaceC51007OiR;
        if (c6jn != null) {
            this.A06 = c6jn;
            this.A08 = heroPlayerSetting;
            this.A0B |= heroPlayerSetting.enableDebugLogs;
            boolean z2 = this.A0C;
            C115445br c115445br = heroPlayerSetting.gen;
            if (c115445br != null) {
                z = c115445br.enable_stacktrace_logging;
            }
            this.A0C = z2 | z;
            this.A07 = new C50919Oh1(this);
            A0e.add(this);
            this.A05 = new C50933OhF(25, heroPlayerSetting.enablePlayerActionStateLoggingInFlytrap);
            this.A03 = c7n8;
            return;
        }
        boolean z3 = false;
        this.A06 = new C6JN(new InterfaceC162877jX() { // from class: X.R9O
            @Override // p000X.InterfaceC162877jX
            public final C115635cD AW8() {
                C115635cD c115635cD2 = c115635cD;
                AtomicLong atomicLong = C118835ih.A0h;
                return c115635cD2;
            }
        }, false);
        this.A08 = heroPlayerSetting;
        this.A0B |= heroPlayerSetting.enableDebugLogs;
        boolean z4 = this.A0C;
        C115445br c115445br2 = heroPlayerSetting.gen;
        if (c115445br2 != null && c115445br2.enable_stacktrace_logging) {
            z3 = true;
        }
        this.A0C = z4 | z3;
        this.A07 = new C50919Oh1(this);
        A0e.add(this);
        this.A05 = new C50933OhF(25, heroPlayerSetting.enablePlayerActionStateLoggingInFlytrap);
        this.A03 = c7n8;
        this.A0H.A08 = c115635cD;
    }

    public static int A00() {
        Iterator it = AnonymousClass001.A0v(A0e).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((C118835ih) it.next()).A0X()) {
                i++;
            }
        }
        return i;
    }

    public static QXJ A01(C118835ih c118835ih) {
        long j;
        int i;
        int i2;
        int i3;
        long j2;
        long j3;
        int i4;
        int i5;
        long j4;
        List<C155827Qu> list = c118835ih.A0M;
        synchronized (list) {
            j = 0;
            i = 0;
            i2 = 0;
            i3 = 0;
            j2 = 0;
            j3 = 0;
            i4 = 0;
            i5 = 0;
            for (C155827Qu c155827Qu : list) {
                long j5 = c155827Qu.A00;
                long j6 = c155827Qu.A01;
                if (j5 <= j6 || j6 <= 0 || j5 <= 0) {
                    A09(c118835ih, "stallStartMs = %d, stallEndMs = %d", AnonymousClass001.A0P("Start stall time is greater or equal to end stall time"), Long.valueOf(j6), Long.valueOf(j5));
                } else {
                    long j7 = j5 - j6;
                    j += j7;
                    i++;
                    boolean z = c155827Qu.A02;
                    if (z) {
                        i4++;
                        j3 += j7;
                    }
                    C132016Je c132016Je = c118835ih.A0H.A07;
                    if (c132016Je != null && c132016Je.A0R != null && c132016Je.A01() && AbstractC103564sq.A05(c118835ih.A0N, c118835ih.A08.staleManifestThreshold, j6, j5)) {
                        i3++;
                        j2 += j7;
                    }
                    if (j7 > 200) {
                        i2++;
                    }
                    if (z && j7 > c118835ih.A08.audioStallCountThresholdMs) {
                        i5++;
                    }
                }
            }
            j4 = c118835ih.A00;
            list.clear();
            c118835ih.A0N.clear();
            c118835ih.A00 = -1L;
        }
        return new QXJ(i, i2, i3, i4, i5, j, j4, j2, j3);
    }

    public static void A02(Message message, C118835ih c118835ih) {
        if (c118835ih.A0C && c118835ih.A0B) {
            A0A(c118835ih, "what=%s trace=%s", Integer.valueOf(message.what), Log.getStackTraceString(new Exception()));
        }
        c118835ih.A0F.sendMessage(message);
    }

    public static void A03(C50950OhW c50950OhW, C118835ih c118835ih, String str) {
        A0A(c118835ih, str, new Object[0]);
        C50950OhW.A06(c50950OhW, true);
    }

    public static void A04(C118835ih c118835ih) {
        C50914Ogu c50914Ogu = c118835ih.A02;
        if (c50914Ogu != null && c118835ih.A08.loggerSDKConfig.mEnableMoveRequestCloseToFbLegacy) {
            C6JP c6jp = (C6JP) c118835ih.A0P.get();
            C115415bo c115415bo = c50914Ogu.A0E;
            if (!c115415bo.mEnableMoveRequestedPlayingCallback || c115415bo.mEnableMoveRequestCloseToFbLegacy) {
                C50914Ogu.A0E(c50914Ogu, c6jp);
            }
        }
        c118835ih.A0I.Cdm((C6JP) c118835ih.A0P.get());
    }

    public static void A05(C118835ih c118835ih, EnumC51000OiK enumC51000OiK, EnumC51121OkR enumC51121OkR, String str) {
        A0A(c118835ih, "onWarn", C18N.A1Z());
        c118835ih.A0I.Cei(new C53860QhX(enumC51000OiK, enumC51121OkR, str));
    }

    public static void A06(C118835ih c118835ih, EnumC51000OiK enumC51000OiK, EnumC51121OkR enumC51121OkR, String str, String str2, Throwable th) {
        A09(c118835ih, str, th, C18N.A1Z());
        QXJ qxjA01 = c118835ih.A08.logStallOnPauseOnError ? A01(c118835ih) : null;
        synchronized (c118835ih.A0L) {
            C50914Ogu c50914Ogu = c118835ih.A02;
            if (c50914Ogu != null) {
                c50914Ogu.A0M(new C53860QhX(enumC51000OiK, enumC51121OkR, str, ""), (C6JQ) c118835ih.A0O.get(), (C6JP) c118835ih.A0P.get(), str2);
            }
        }
        c118835ih.A0I.CKY(qxjA01, new C53860QhX(enumC51000OiK, enumC51121OkR, str, ""), (C6JQ) c118835ih.A0O.get(), (C6JP) c118835ih.A0P.get(), str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A07(C118835ih c118835ih, C6JP c6jp, boolean z) {
        boolean z2;
        C50950OhW c50950OhW = c118835ih.A0H;
        C50950OhW.A05(c50950OhW, c6jp);
        if (c118835ih.A08.broadcastBufferLoading) {
            boolean z3 = c118835ih.A0E;
            boolean z4 = c6jp.A0i;
            if (z3 != z4) {
                c118835ih.A0E = z4;
                c118835ih.A0I.CAC(z4);
            }
        }
        long j = c6jp.A0N;
        if (j > 0 && c6jp.A0O >= j) {
            c118835ih.A0B(c6jp, z);
        }
        boolean z5 = c118835ih.A0D;
        boolean z6 = c6jp.A0m;
        if (z5 != z6) {
            c118835ih.A0D = z6;
            Surface surface = c50950OhW.A0B;
            if (surface != null) {
                z2 = surface.isValid();
            }
            A0A(c118835ih, "onVisualPlayStateChanged", new Object[0]);
            c118835ih.A0I.CeX(z6, z2);
        }
    }

    public static void A08(C118835ih c118835ih, String str) {
        A0A(c118835ih, str, new Object[0]);
    }

    public static void A09(C118835ih c118835ih, String str, Throwable th, Object... objArr) {
        if (c118835ih.A0B) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(c118835ih.hashCode());
            sbA0k.append(", playerId[");
            sbA0k.append(c118835ih.A0W);
            sbA0k.append("]: ");
            sbA0k.append(str);
            sbA0k.append(", message = ");
            AbstractC93734aB.A1X(AnonymousClass001.A0e(th.getMessage(), sbA0k), "HeroPlayer", th, objArr);
        }
    }

    public static void A0A(C118835ih c118835ih, String str, Object... objArr) {
        if (c118835ih.A0B) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(c118835ih.hashCode());
            sbA0k.append(", playerId[");
            sbA0k.append(c118835ih.A0W);
            AbstractC103564sq.A03("HeroPlayer", C18P.A0n("]: ", str, sbA0k), objArr);
        }
    }

    private void A0B(C6JP c6jp, boolean z) {
        long jA00 = c6jp.A00();
        long j = c6jp.A0N;
        long j2 = c6jp.A0O;
        boolean z2 = c6jp.A0g;
        A0A(this, "onBufferingStopped, %dms", C18N.A1a(j2 - j));
        HeroPlayerSetting heroPlayerSetting = this.A08;
        if (j2 > heroPlayerSetting.reportStallThresholdMs + j) {
            List list = this.A0M;
            synchronized (list) {
                C155827Qu c155827Qu = new C155827Qu();
                c155827Qu.A01 = j;
                c155827Qu.A00 = j2;
                c155827Qu.A02 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list.add(c155827Qu);
                if (this.A00 == -1 && j2 > heroPlayerSetting.gen.first_start_stall_position_threshold_ms + j) {
                    this.A00 = jA00;
                }
            }
        }
        C50914Ogu c50914Ogu = this.A02;
        if (c50914Ogu != null && c50914Ogu.A0E.mEnableMoveOffListenerDispatcher) {
            C50914Ogu.A0F(c50914Ogu, c6jp, jA00, z2);
        }
        this.A0I.CWy(c6jp, jA00, j2 - j, z, !c6jp.A0k, z2);
    }

    public int A0C() {
        C132016Je c132016Je = this.A0H.A07;
        if (A0W()) {
            AtomicReference atomicReference = this.A0P;
            if (atomicReference.get() != null && ((C6JP) atomicReference.get()).A09 != 0) {
                return ((C6JP) atomicReference.get()).A09;
            }
        }
        if (c132016Je != null) {
            return c132016Je.A0G;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A0D() {
        long jElapsedRealtime;
        if (!A0W()) {
            return 0L;
        }
        if (this.A0c && SystemClock.elapsedRealtime() - this.A0Z <= this.A08.returnRequestedSeekTimeTimeoutMs) {
            return this.A0X;
        }
        AtomicReference atomicReference = this.A0P;
        long j = ((C6JP) atomicReference.get()).A0B;
        if (A0W()) {
            C6JP c6jp = (C6JP) atomicReference.get();
            jElapsedRealtime = (!c6jp.A0k || c6jp.A0h) ? 0L : SystemClock.elapsedRealtime() - c6jp.A0P;
        }
        return j + jElapsedRealtime;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A0E() {
        long jElapsedRealtime;
        C132016Je c132016Je;
        if (!A0W()) {
            return 0L;
        }
        C50950OhW c50950OhW = this.A0H;
        if (c50950OhW.A07 != null && this.A0c && SystemClock.elapsedRealtime() - this.A0Z <= this.A08.returnRequestedSeekTimeTimeoutMs && ((c132016Je = c50950OhW.A07) == null || !c132016Je.A01())) {
            return this.A0X;
        }
        AtomicReference atomicReference = this.A0P;
        long jA00 = ((C6JP) atomicReference.get()).A00();
        if (A0W()) {
            C6JP c6jp = (C6JP) atomicReference.get();
            jElapsedRealtime = (!c6jp.A0k || c6jp.A0h) ? 0L : SystemClock.elapsedRealtime() - c6jp.A0P;
        }
        return jA00 + jElapsedRealtime;
    }

    public long A0F() {
        C6JQ c6jq = (C6JQ) this.A0O.get();
        if (A0W()) {
            return c6jq.A08;
        }
        return 0L;
    }

    public long A0G() {
        AtomicReference atomicReference = this.A0P;
        long j = ((C6JP) atomicReference.get()).A0p;
        long j2 = ((C6JP) atomicReference.get()).A0S;
        if (this.A08.alwaysRespectMinTrackDuration && j2 > 0) {
            return j2;
        }
        if (j < 0) {
            return -1L;
        }
        return j;
    }

    public C133586Pj A0H(C132016Je c132016Je, boolean z) {
        C115635cD c115635cDA00;
        R9I r9i;
        Object[] objArr = new Object[0];
        boolean z2 = this.A0B;
        if (z2) {
            A0A(this, "trySwitchToWarmupPlayer", objArr);
        }
        this.A0a = null;
        this.A0V = 0;
        HeroPlayerSetting heroPlayerSetting = this.A08;
        boolean z3 = heroPlayerSetting.enableNonBlockingHeroManagerInitOnWarmup;
        C6JN c6jn = this.A06;
        if (z3) {
            c115635cDA00 = c6jn.A00;
            if (c115635cDA00 == null) {
                if (c6jn.A03) {
                    C6JM c6jm = c6jn.A01;
                    if (c6jm != null) {
                        c115635cDA00 = c6jm.A00.A0Y;
                    }
                } else {
                    c115635cDA00 = c6jn.A00();
                }
            }
            return null;
        }
        c115635cDA00 = c6jn.A00();
        if (c115635cDA00 != null) {
            C116605dw c116605dw = c115635cDA00.A0P;
            C133586Pj c133586PjA00 = C116605dw.A00(c116605dw, C116605dw.A01(c132016Je, c116605dw.A05));
            if (c133586PjA00 != null) {
                if (heroPlayerSetting.checkForCompatibleSurface && !z && (c133586PjA00.A06 != null || ((r9i = c133586PjA00.A00) != null && r9i.A00 != null))) {
                    return null;
                }
                Object[] objArr2 = new Object[0];
                if (z2) {
                    A0A(this, "found warmup player", objArr2);
                }
                A02(this.A0F.obtainMessage(21, c133586PjA00), this);
                this.A0a = c132016Je.A0R.A0K;
                this.A0V = c133586PjA00.A03;
                C115445br c115445br = heroPlayerSetting.gen;
                if (c115445br != null && c115445br.enable_player_priority_update) {
                    long j = c133586PjA00.A04;
                    EnumC132056Jj enumC132056Jj = EnumC132056Jj.IN_PLAY;
                    C0T6.A01("HeroManager.updatePlayerPriority", 860769836);
                    try {
                        Long lValueOf = Long.valueOf(j);
                        AbstractC116665e2.A02("updatePlayerPriority to %s, %d", "IN_PLAY", lValueOf);
                        C116395db c116395db = c115635cDA00.A0g;
                        C0T6.A01("HeroServicePlayerPool.updatePlayerPriority", 1825574894);
                        try {
                            c116395db.A03.A0B(enumC132056Jj, lValueOf);
                            C0T6.A00(1945781176);
                            C0T6.A00(-1974187538);
                        } catch (Throwable th) {
                            C0T6.A00(-29045356);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        C0T6.A00(1465291098);
                        throw th2;
                    }
                }
                return c133586PjA00;
            }
        }
        return null;
    }

    public List A0I() {
        synchronized (this.A0J) {
            if (this.A0A.isEmpty()) {
                return null;
            }
            List list = this.A0A;
            this.A0A = AnonymousClass001.A0t();
            return list;
        }
    }

    public void A0J() {
        Object[] objArr = new Object[0];
        if (this.A0B) {
            A0A(this, "play", objArr);
        }
        HeroPlayerSetting heroPlayerSetting = this.A08;
        if (heroPlayerSetting.blockDRMPlaybackOnHDMI && heroPlayerSetting.fixDRMPlaybackOnHDMI && A0Y() && C131746Ic.A00().A00.get()) {
            AbstractC103564sq.A01(0, "HeroPlayer", "Pausing DRM playback because HDMI is connected.");
            A0U(null);
            return;
        }
        C50914Ogu c50914Ogu = this.A02;
        if (c50914Ogu != null && !heroPlayerSetting.loggerSDKConfig.mEnableMoveRequestCloseToFbLegacy) {
            C6JP c6jp = (C6JP) this.A0P.get();
            C115415bo c115415bo = c50914Ogu.A0E;
            if (!c115415bo.mEnableMoveRequestedPlayingCallback || c115415bo.mEnableMoveRequestCloseToFbLegacy) {
                C50914Ogu.A0E(c50914Ogu, c6jp);
            }
        }
        A02(this.A0F.obtainMessage(2, -1L), this);
    }

    public void A0K() {
        Object[] objArr = new Object[0];
        if (this.A0B) {
            A0A(this, "release", objArr);
        }
        A02(this.A0F.obtainMessage(8, true), this);
    }

    public void A0L(float f) {
        Object[] objArr = new Object[0];
        if (this.A0B) {
            A0A(this, "setPlaybackSpeed", objArr);
        }
        A02(this.A0F.obtainMessage(26, Float.valueOf(f)), this);
    }

    @Deprecated
    public void A0M(int i, String str, boolean z) {
        A0A(this, "seekTo: seekTimeMsWithPreview: %d", AnonymousClass001.A1Z(i));
        this.A0X = i;
        this.A0Y = A0h.incrementAndGet();
        this.A0Z = SystemClock.elapsedRealtime();
        A02(this.A0F.obtainMessage(4, new Object[]{Long.valueOf(this.A0X), Long.valueOf(this.A0Y), Long.valueOf(AbstractC93754aD.A07(z ? 1 : 0)), 0L, str}), this);
    }

    public void A0N(long j) {
        Long lValueOf = Long.valueOf(j);
        Object[] objArr = {lValueOf};
        if (this.A0B) {
            A0A(this, "Play with position: %dms", objArr);
        }
        HeroPlayerSetting heroPlayerSetting = this.A08;
        if (heroPlayerSetting.blockDRMPlaybackOnHDMI && A0Y() && C131746Ic.A00().A00.get()) {
            AbstractC103564sq.A01(0, "HeroPlayer", "Pausing DRM playback because HDMI is connected.");
            A0U(null);
            return;
        }
        C50914Ogu c50914Ogu = this.A02;
        if (c50914Ogu != null && !heroPlayerSetting.loggerSDKConfig.mEnableMoveRequestCloseToFbLegacy) {
            C6JP c6jp = (C6JP) this.A0P.get();
            C115415bo c115415bo = c50914Ogu.A0E;
            if (!c115415bo.mEnableMoveRequestedPlayingCallback || c115415bo.mEnableMoveRequestCloseToFbLegacy) {
                C50914Ogu.A0E(c50914Ogu, c6jp);
            }
        }
        A02(this.A0F.obtainMessage(2, lValueOf), this);
    }

    public void A0O(Surface surface) {
        Object[] objArr = {Integer.valueOf(surface == null ? 0 : surface.hashCode())};
        if (this.A0B) {
            A0A(this, "setSurface %x", objArr);
        }
        A02(this.A0F.obtainMessage(6, new Object[]{surface, -1, -1}), this);
        A0f.add(surface);
    }

    public void A0P(C50914Ogu c50914Ogu) {
        synchronized (this.A0L) {
            this.A02 = c50914Ogu;
        }
    }

    public void A0Q(C201019gE c201019gE, String str) {
        int i = c201019gE.A00;
        A0A(this, "seekTo: seekTimeMsWithPreview: %d, jumpSeek: %s", Integer.valueOf(i), false);
        this.A0X = i;
        this.A0Y = A0h.incrementAndGet();
        this.A0Z = SystemClock.elapsedRealtime();
        A02(this.A0F.obtainMessage(4, new Object[]{Long.valueOf(this.A0X), Long.valueOf(this.A0Y), Long.valueOf(AbstractC93754aD.A07(c201019gE.A01 ? 1 : 0)), C18O.A0Z(), str}), this);
    }

    public void A0R(InterfaceC163877lC interfaceC163877lC) {
        String strA07;
        C116325dU c116325dU;
        C116755eB c116755eB;
        Object objA0D;
        C6JP c6jp;
        Object obj;
        interfaceC163877lC.AQ9("HeroPlayer", "mPlayerId", String.valueOf(this.A0W));
        long[] jArr = this.A0Q;
        interfaceC163877lC.AQ9("HeroPlayer", "mRecentTwoPlayerIds0", String.valueOf(jArr[0]));
        interfaceC163877lC.AQ9("HeroPlayer", "mRecentTwoPlayerIds1", String.valueOf(jArr[1]));
        interfaceC163877lC.AQ9("HeroPlayer", "mSeekRequestPositionMs", String.valueOf(this.A0X));
        interfaceC163877lC.AQ9("HeroPlayer", "mSeekRequestSeqNum", String.valueOf(this.A0Y));
        interfaceC163877lC.AQ9("HeroPlayer", "mVolume", String.valueOf(this.A0U));
        interfaceC163877lC.AQ9("HeroPlayer", "mPlaybackSpeed", String.valueOf(this.A0T));
        interfaceC163877lC.AQ9("HeroPlayer", "mLooping", String.valueOf(this.A0b));
        interfaceC163877lC.AQ9("HeroPlayer", "mWarmedVideoId", this.A0a);
        interfaceC163877lC.AQ9("HeroPlayer", "mWarmedStartPositionMs", String.valueOf(this.A0V));
        interfaceC163877lC.AQ9("HeroPlayer", "mIsVisuallyPlaying", String.valueOf(this.A0D));
        C115635cD c115635cDA02 = C115635cD.A02();
        if (c115635cDA02 != null) {
            C116395db c116395db = c115635cDA02.A0g;
            interfaceC163877lC.AQ9("HeroPlayer", "HeroplayerPoolSize", String.valueOf(c116395db != null ? c116395db.A03.A06().size() : c115635cDA02.A0M.playerPoolSize));
            if (this.A08.gen.enable_player_pool_snapshot_logging) {
                LinkedList linkedList = new LinkedList();
                C116395db c116395db2 = c115635cDA02.A0g;
                LinkedList linkedList2 = new LinkedList();
                Iterator itA0u = C18O.A0u(c116395db2.A03.A06());
                while (itA0u.hasNext()) {
                    linkedList2.add(new C53558QNz((C118845ii) itA0u.next()));
                }
                Iterator it = linkedList2.iterator();
                while (it.hasNext()) {
                    C18N.A1L(it.next(), linkedList);
                }
                interfaceC163877lC.AQ9("HeroPlayer", "HeroServicePlayerPool", AbstractC10760Rg.A0Z("\n", AbstractC863840k.A00("\n", linkedList)));
            }
        }
        List<C155827Qu> list = this.A0M;
        synchronized (list) {
            interfaceC163877lC.AQ9("HeroPlayer", "mFirstStallVideoPosition", String.valueOf(this.A00));
            for (C155827Qu c155827Qu : list) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(c155827Qu.A01);
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                sbA0k.append(c155827Qu.A00);
                interfaceC163877lC.AQ9("HeroPlayer", "Stall", sbA0k.toString());
            }
        }
        C50950OhW c50950OhW = this.A0H;
        C115635cD c115635cD = c50950OhW.A08;
        if (c115635cD == null) {
            interfaceC163877lC.AQ9("HeroPlayerInternal", "HeroServiceDisconnected", "");
        } else {
            interfaceC163877lC.AQ9("HeroPlayerInternal", "ServiceApi", AbstractC93744aC.A0s(c115635cD));
            C116265dO c116265dO = c115635cD.A06;
            if (c116265dO == null || (c116325dU = c116265dO.A05) == null) {
                strA07 = "";
            } else {
                if (c116325dU.A03) {
                    strA07 = c116325dU.A01.A07();
                } else {
                    synchronized (c116325dU.A02) {
                        strA07 = c116325dU.A01.A07();
                    }
                }
                C24750yX.A0C(strA07);
            }
            interfaceC163877lC.AQ9("HeroPlayerInternal", "LockedSpanStatus", strA07);
        }
        interfaceC163877lC.AQ9("HeroPlayerInternal", "mSurface", c50950OhW.A0B == null ? "" : AbstractC93744aC.A0s(c50950OhW.A0B));
        interfaceC163877lC.AQ9("HeroPlayerInternal", "mSurfaceValid", c50950OhW.A0B == null ? "false" : String.valueOf(c50950OhW.A0B.isValid()));
        Surface surface = c50950OhW.A06;
        interfaceC163877lC.AQ9("HeroPlayerInternal", "mLastSentSurface", surface != null ? AbstractC93744aC.A0s(surface) : "");
        Surface surface2 = c50950OhW.A06;
        interfaceC163877lC.AQ9("HeroPlayerInternal", "mLastSentSurfaceValid", surface2 != null ? String.valueOf(surface2.isValid()) : "false");
        interfaceC163877lC.AQ9("HeroPlayerInternal", "mShouldPlay", String.valueOf(c50950OhW.A0A));
        interfaceC163877lC.AQ9("HeroPlayerInternal", "mSeekTimeMs", String.valueOf(c50950OhW.A01));
        interfaceC163877lC.AQ9("HeroPlayerInternal", "mRelativePositionMs", String.valueOf(c50950OhW.A00));
        interfaceC163877lC.AQ9("HeroPlayerInternal", "mAbsolutePositionBeforeCrash", String.valueOf(c50950OhW.A04));
        interfaceC163877lC.AQ9("HeroPlayerInternal", "mRelativePositionBeforeCrash", String.valueOf(c50950OhW.A05));
        interfaceC163877lC.AQ9("HeroPlayerInternal", "mEnsureAndRecoverServicePlayerNeeded", String.valueOf(c50950OhW.A09));
        C132016Je c132016Je = c50950OhW.A07;
        if (c132016Je != null) {
            interfaceC163877lC.AQ8(c132016Je);
            Object obj2 = c132016Je.A0R;
            if (obj2 != null) {
                interfaceC163877lC.AQ8(obj2);
            }
        } else {
            interfaceC163877lC.AQ9("HeroPlayerInternal", "Error", "PlayerRequestNotExist");
        }
        AtomicReference atomicReference = this.A0P;
        interfaceC163877lC.AQ8(atomicReference.get());
        interfaceC163877lC.AQ8(this.A0O.get());
        HeroPlayerSetting heroPlayerSetting = this.A08;
        if (heroPlayerSetting.gen.enable_exo_playback_stats && (c6jp = (C6JP) atomicReference.get()) != null && (obj = c6jp.A0U) != null) {
            interfaceC163877lC.AQ8(obj);
        }
        if (!heroPlayerSetting.gen.enable_exo_playback_stats_on_demand || c115635cDA02 == null) {
            return;
        }
        long j = this.A0W;
        C118845ii c118845iiA04 = C115635cD.A04(c115635cDA02, "id [%d]: getExoPlaybackStats", C18N.A1a(j), j);
        if (c118845iiA04 == null || (c116755eB = c118845iiA04.A1N) == null || (objA0D = c116755eB.A0D()) == null) {
            return;
        }
        interfaceC163877lC.AQ8(objA0D);
    }

    public void A0S(C132016Je c132016Je) {
        C131986Jb c131986Jb = c132016Je.A0R;
        Object[] objArr = {c131986Jb};
        boolean z = this.A0B;
        if (z) {
            A0A(this, "setVideoPlaybackParams: %s", objArr);
        }
        Pair pairA03 = c132016Je.A0R.A03();
        if (!((Boolean) pairA03.first).booleanValue()) {
            IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("Invalid video source");
            A06(this, EnumC51000OiK.A0c, EnumC51121OkR.A0R, AbstractC10760Rg.A0Z("Invalid video source: ", (String) pairA03.second), c132016Je.A0Z, illegalArgumentExceptionA0L);
        } else {
            Object[] objArr2 = {c131986Jb.A0B};
            if (z) {
                A0A(this, "dash manifest: %s", objArr2);
            }
            A02(this.A0F.obtainMessage(1, c132016Je), this);
        }
    }

    public void A0T(Runnable runnable) {
        A0A(this, "releaseSurface", C18N.A1Z());
        HeroClientResultReceiver heroClientResultReceiver = new HeroClientResultReceiver(null);
        heroClientResultReceiver.A00 = runnable;
        A02(this.A0F.obtainMessage(7, heroClientResultReceiver), this);
    }

    public void A0U(String str) {
        Object[] objArr = new Object[0];
        if (this.A0B) {
            A0A(this, "pause", objArr);
        }
        A02(this.A0F.obtainMessage(3, str), this);
        synchronized (this.A0L) {
            C50914Ogu c50914Ogu = this.A02;
            if (c50914Ogu != null) {
                long jA0E = A0E();
                C132016Je c132016Je = this.A0H.A07;
                c50914Ogu.A0J(jA0E, str, c132016Je != null ? c132016Je.A0Z : null);
            }
        }
    }

    public void A0V(String str, float f) {
        Float fValueOf = Float.valueOf(f);
        Object[] objArr = {fValueOf, str};
        if (this.A0B) {
            A0A(this, "setVolume %f, trigger: %s", objArr);
        }
        if (this.A08.gen.enable_set_volume_dedup && f == this.A0U) {
            return;
        }
        A02(this.A0F.obtainMessage(5, new Object[]{fValueOf, str}), this);
    }

    public boolean A0W() {
        return this.A0W != 0;
    }

    public boolean A0X() {
        if (A0W() && ((C6JP) this.A0P.get()).A0k) {
            return (this.A08.gen.hero_player_cache_pause_state_until_done && this.A0H.A0C) ? false : true;
        }
        return false;
    }

    public boolean A0Y() {
        C132016Je c132016Je;
        C131986Jb c131986Jb;
        C50950OhW c50950OhW = this.A0H;
        if (c50950OhW == null || (c132016Je = c50950OhW.A07) == null || (c131986Jb = c132016Je.A0R) == null) {
            AbstractC103564sq.A01(0, "HeroPlayer", "Couldn't find isProtectedContent status. Considering it as non-protected.");
            return false;
        }
        if (c131986Jb.A0B != null) {
            return c131986Jb.A05();
        }
        return false;
    }

    public boolean A0Z() {
        C132016Je c132016Je;
        String str = this.A0a;
        return (str == null || (c132016Je = this.A0H.A07) == null || !str.equals(c132016Je.A0R.A0K)) ? false : true;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x14fd: IGET (r5 I:X.5ih) = (r6 I:X.OhW) X.OhW.A0E X.5ih, block:B:2045:0x14fd */
    /* JADX WARN: Removed duplicated region for block: B:1574:0x0a89  */
    /* JADX WARN: Removed duplicated region for block: B:1830:0x1006  */
    /* JADX WARN: Removed duplicated region for block: B:1832:0x100f A[Catch: all -> 0x108d, PHI: r1
      0x100f: PHI (r1v23 android.os.Handler) = (r1v22 android.os.Handler), (r1v25 android.os.Handler) binds: [B:1829:0x1004, B:1831:0x1008] A[DONT_GENERATE, DONT_INLINE], TryCatch #41 {all -> 0x108d, blocks: (B:1799:0x0f5b, B:1802:0x0f6e, B:1805:0x0f76, B:1810:0x0f91, B:1812:0x0faa, B:1814:0x0fb2, B:1816:0x0fb6, B:1817:0x0fb9, B:1828:0x0ffe, B:1831:0x1008, B:1832:0x100f, B:1825:0x0ff2, B:1820:0x0fc2, B:1822:0x0fcc, B:1824:0x0fda, B:1846:0x1086, B:1847:0x108c, B:1806:0x0f7e, B:1808:0x0f86, B:1809:0x0f8b), top: B:2145:0x0f5b, inners: #36 }] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.OhW] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) throws Throwable {
        C118835ih c118835ih;
        String str;
        ?? r6;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        Handler handler;
        C50933OhF c50933OhF;
        String str2;
        C118835ih c118835ih2;
        String str3;
        String str4;
        Object[] objArr;
        String str5;
        Object[] objArr2;
        String str6;
        Object[] objArr3;
        int i6;
        String str7;
        Object[] objArr4;
        String str8;
        Object[] objArr5;
        HeroPlayerSetting heroPlayerSetting;
        C118835ih c118835ih3;
        C132016Je c132016Je;
        C131986Jb c131986Jb;
        String str9;
        C132016Je c132016Je2;
        C132016Je c132016Je3;
        try {
            try {
                switch (message.what) {
                    case 1:
                        C50950OhW c50950OhW = this.A0H;
                        C132016Je c132016Je4 = (C132016Je) message.obj;
                        C118835ih c118835ih4 = c50950OhW.A0E;
                        C131986Jb c131986Jb2 = c132016Je4.A0R;
                        Object[] objArr6 = {c131986Jb2.A08.toString(), c131986Jb2.A06};
                        if (c118835ih4.A0B) {
                            A0A(c118835ih4, "prepareInternal, playRequest: %s, url: %s", objArr6);
                        }
                        if ("QUEUE_PLAYER_TYPE".equals(c132016Je4.A0X) || (c132016Je2 = c50950OhW.A07) == null || !c132016Je4.A0R.equals(c132016Je2.A0R)) {
                            C50950OhW.A04(c50950OhW);
                            c50950OhW.A07 = c132016Je4;
                            c50950OhW.A09 = true;
                            boolean z = c118835ih4.A08.enableFixForOnPreparingCallback;
                            if (z) {
                                A0A(c118835ih4, "onPreparing", new Object[0]);
                                A0g.incrementAndGet();
                                c118835ih4.A0I.CM7();
                            }
                            try {
                                C50950OhW.A02(c50950OhW);
                            } catch (RemoteException e) {
                                A09(c118835ih4, "Error occurs while ensureAndRecoverServicePlayer in prepare", e, new Object[0]);
                            }
                            if (!z) {
                                A0A(c118835ih4, "onPreparing", new Object[0]);
                                A0g.incrementAndGet();
                                c118835ih4.A0I.CM7();
                            }
                            c118835ih4.A03.Bgd(c50950OhW.A07, Integer.toHexString(c118835ih4.hashCode()), String.valueOf(C50950OhW.A01(c50950OhW)), c118835ih4.A0W);
                        } else {
                            A08(c118835ih4, "prepareInternal, unchanged video source, skip preparing");
                            if (c118835ih4.A08.gen.enable_session_id_update && (c132016Je3 = c50950OhW.A07) != null) {
                                c132016Je3.A0Z = c132016Je4.A0Z;
                            }
                        }
                        c50933OhF = this.A05;
                        str2 = "prepare";
                        c50933OhF.A01(str2);
                        return true;
                    case 2:
                        C50950OhW c50950OhW2 = this.A0H;
                        long jLongValue = ((Number) message.obj).longValue();
                        C118835ih c118835ih5 = c50950OhW2.A0E;
                        HeroPlayerSetting heroPlayerSetting2 = c118835ih5.A08;
                        if (heroPlayerSetting2.gen.enable_move_request_playing) {
                            A04(c118835ih5);
                        }
                        if (c50950OhW2.A09) {
                            try {
                                C50950OhW.A02(c50950OhW2);
                            } catch (RemoteException e2) {
                                A09(c118835ih5, "Error occurs while ensureAndRecoverServicePlayer in play", e2, new Object[0]);
                            }
                        }
                        if (!heroPlayerSetting2.gen.enable_move_request_playing) {
                            A04(c118835ih5);
                        }
                        c50950OhW2.A0A = true;
                        c50950OhW2.A0D = true;
                        c50950OhW2.A0C = false;
                        try {
                        } catch (RemoteException e3) {
                            A09(c118835ih5, "Error occurs while sending play request", e3, new Object[0]);
                        }
                        if (c118835ih5.A0W()) {
                            C115635cD c115635cDA00 = c50950OhW2.A08;
                            if (c115635cDA00 == null) {
                                c115635cDA00 = C50950OhW.A00(c50950OhW2);
                            }
                            long j2 = c118835ih5.A0W;
                            C0T6.A01("HeroManager.play", 1095148257);
                            try {
                                AbstractC116665e2.A02("id [%d]: play", Long.valueOf(j2));
                                C118845ii c118845iiA00 = c115635cDA00.A0g.A00(j2);
                                if (c118845iiA00 != null) {
                                    c118845iiA00.A0f(jLongValue, c115635cDA00.A0W.compareAndSet(true, false));
                                    HeroPlayerSetting heroPlayerSetting3 = c115635cDA00.A0M;
                                    if (heroPlayerSetting3.enableBoostOngoingPrefetchPriorityPlay && (c132016Je = c118845iiA00.A1J) != null && (c131986Jb = c132016Je.A0R) != null && (str9 = c131986Jb.A0K) != null) {
                                        C115635cD.A0A(c115635cDA00, str9);
                                    }
                                    if (!heroPlayerSetting3.gen.enable_pause_all_in_volume_set) {
                                        C115635cD.A09(c115635cDA00, c118845iiA00);
                                    }
                                    C0T6.A00(-1659039460);
                                    c118835ih5.A03.BgQ(c118835ih5.A0W, Integer.toHexString(c118835ih5.hashCode()), jLongValue, String.valueOf(C50950OhW.A01(c50950OhW2)));
                                    c50933OhF = this.A05;
                                    str2 = "play";
                                    c50933OhF.A01(str2);
                                    return true;
                                }
                                C0T6.A00(-1018288732);
                                A03(c50950OhW2, c118835ih5, "When play(), service player is noticed to be evicted earlier. Recover now");
                            } catch (Throwable th) {
                                C0T6.A00(-86017410);
                                throw th;
                            }
                        } else {
                            A08(c118835ih5, "Before play(), service player was evicted. Recover now");
                        }
                        C50950OhW.A02(c50950OhW2);
                        c118835ih5.A03.BgQ(c118835ih5.A0W, Integer.toHexString(c118835ih5.hashCode()), jLongValue, String.valueOf(C50950OhW.A01(c50950OhW2)));
                        c50933OhF = this.A05;
                        str2 = "play";
                        c50933OhF.A01(str2);
                        return true;
                    case 3:
                        C50950OhW c50950OhW3 = this.A0H;
                        String str10 = (String) message.obj;
                        c50950OhW3.A0A = false;
                        c50950OhW3.A0D = false;
                        c50950OhW3.A0C = true;
                        try {
                            C118835ih c118835ih6 = c50950OhW3.A0E;
                            if (c118835ih6.A0W()) {
                                C115635cD c115635cDA002 = c50950OhW3.A08;
                                if (c115635cDA002 == null) {
                                    c115635cDA002 = C50950OhW.A00(c50950OhW3);
                                }
                                long j3 = c118835ih6.A0W;
                                if (str10 == null) {
                                    str10 = "";
                                }
                                if (!c115635cDA002.A0R(str10, j3, false)) {
                                    A03(c50950OhW3, c118835ih6, "When pause(), service player is noticed to be evicted earlier. Lazy recover at next play()");
                                }
                            } else {
                                A08(c118835ih6, "Before pause(), service player was evicted. Lazy recover at next play()");
                            }
                            c118835ih6.A03.BgO(c118835ih6.A0W, Integer.toHexString(c118835ih6.hashCode()), c118835ih6.A0E(), String.valueOf(C50950OhW.A01(c50950OhW3)));
                        } catch (RemoteException e4) {
                            A09(c50950OhW3.A0E, "Error occurs while pausing the video", e4, new Object[0]);
                        }
                        c50933OhF = this.A05;
                        str2 = "pause";
                        c50933OhF.A01(str2);
                        return true;
                    case 4:
                        Object[] objArr7 = (Object[]) message.obj;
                        if (objArr7 != null) {
                            C50950OhW c50950OhW4 = this.A0H;
                            int iIntValue = ((Number) objArr7[0]).intValue();
                            long jLongValue2 = ((Number) objArr7[1]).longValue();
                            boolean z2 = 1 == ((Number) objArr7[2]).longValue();
                            boolean z3 = 1 == ((Number) objArr7[3]).longValue();
                            String str11 = (String) objArr7[4];
                            c50950OhW4.A01 = iIntValue;
                            try {
                                C118835ih c118835ih7 = c50950OhW4.A0E;
                                if (!c118835ih7.A0W()) {
                                    A08(c118835ih7, "Before seekTo(), service player was evicted. Lazy recover at next play()");
                                    c118835ih7.A0Y = 0L;
                                } else if (!C50950OhW.A00(c50950OhW4).A0Q(str11, c118835ih7.A0W, c50950OhW4.A01, jLongValue2, z2, z3)) {
                                    A03(c50950OhW4, c118835ih7, "When seekTo(), service player is noticed to be evicted earlier. Lazy recover at next play()");
                                }
                                c118835ih7.A03.BhD(c118835ih7.A0W, Integer.toHexString(c118835ih7.hashCode()), c50950OhW4.A01, String.valueOf(C50950OhW.A01(c50950OhW4)));
                            } catch (RemoteException e5) {
                                C118835ih c118835ih8 = c50950OhW4.A0E;
                                c118835ih8.A0Y = 0L;
                                A09(c118835ih8, "Error occurs while seeking the video", e5, new Object[0]);
                            }
                        }
                        c50933OhF = this.A05;
                        str2 = "seek";
                        c50933OhF.A01(str2);
                        return true;
                    case 5:
                        Object[] objArr8 = (Object[]) message.obj;
                        C50950OhW c50950OhW5 = this.A0H;
                        float fFloatValue = ((Number) objArr8[0]).floatValue();
                        String str12 = (String) objArr8[1];
                        if (fFloatValue < 0.0f || fFloatValue > 1.0f) {
                            A08(c50950OhW5.A0E, "Trying to set volume with invalid value");
                        }
                        C118835ih c118835ih9 = c50950OhW5.A0E;
                        c118835ih9.A0U = Math.max(0.0f, Math.min(1.0f, fFloatValue));
                        c118835ih9.A0d = true;
                        try {
                            if (c118835ih9.A0W()) {
                                C115635cD c115635cDA003 = c50950OhW5.A08;
                                if (c115635cDA003 == null) {
                                    c115635cDA003 = C50950OhW.A00(c50950OhW5);
                                }
                                long j4 = c118835ih9.A0W;
                                float f = c118835ih9.A0U;
                                C0T6.A01("HeroManager.setVolume", -2114808923);
                                try {
                                    AbstractC116665e2.A02("id [%d]: setVolume", Long.valueOf(j4));
                                    C118845ii c118845iiA002 = c115635cDA003.A0g.A00(j4);
                                    if (c118845iiA002 == null) {
                                        C0T6.A00(1740029262);
                                        A03(c50950OhW5, c118835ih9, "When setVolume(), service player is noticed to be evicted earlier. Lazy recover at next play()");
                                    } else {
                                        if (c115635cDA003.A0M.gen.enable_pause_all_in_volume_set && f > 0.0f) {
                                            C115635cD.A09(c115635cDA003, c118845iiA002);
                                        }
                                        c118845iiA002.A0e(f);
                                        C0T6.A00(-1108804714);
                                    }
                                } catch (Throwable th2) {
                                    C0T6.A00(-1401785675);
                                    throw th2;
                                }
                            } else {
                                C132016Je c132016Je5 = c118835ih9.A0H.A07;
                                if ((c132016Je5 == null || !c132016Je5.A0g) && (!c118835ih9.A08.gen.enable_eager_recover_groot_player || fFloatValue <= 0.0f)) {
                                    A08(c118835ih9, "Before setVolume(), service player was evicted. Lazy recover at next play()");
                                } else {
                                    try {
                                        C50950OhW.A02(c50950OhW5);
                                    } catch (RemoteException e6) {
                                        A09(c118835ih9, "Before setVolume(), service player was evicted. eager recover player", e6, new Object[0]);
                                    }
                                }
                            }
                            c118835ih9.A03.BhJ(Integer.toHexString(c118835ih9.hashCode()), String.valueOf(C50950OhW.A01(c50950OhW5)), str12, c118835ih9.A0U, c118835ih9.A0W, c118835ih9.A0E());
                            return true;
                        } catch (RemoteException e7) {
                            A09(c118835ih9, "Error occurs while setting volume", e7, new Object[0]);
                            return true;
                        }
                    case 6:
                        Object[] objArr9 = (Object[]) message.obj;
                        Surface surface = (Surface) objArr9[0];
                        int iIntValue2 = ((Number) objArr9[1]).intValue();
                        int iIntValue3 = ((Number) objArr9[2]).intValue();
                        C50950OhW c50950OhW6 = this.A0H;
                        c50950OhW6.A0B = surface;
                        c50950OhW6.A03 = iIntValue2;
                        c50950OhW6.A02 = iIntValue3;
                        if (surface == null || surface != c50950OhW6.A06) {
                            try {
                                C118835ih c118835ih10 = c50950OhW6.A0E;
                                if (c118835ih10.A0W()) {
                                    C115635cD c115635cDA004 = c50950OhW6.A08;
                                    if (c115635cDA004 == null) {
                                        c115635cDA004 = C50950OhW.A00(c50950OhW6);
                                    }
                                    if (c115635cDA004.A0O(c50950OhW6.A0B, iIntValue2, iIntValue3, c118835ih10.A0W)) {
                                        c50950OhW6.A06 = c50950OhW6.A0B;
                                    } else {
                                        A03(c50950OhW6, c118835ih10, "When setSurface(), service player is noticed to be evicted earlier. Lazy recover at next play()");
                                    }
                                } else {
                                    A08(c118835ih10, "Before setSurface(), service player was evicted. Lazy recover at next play()");
                                }
                                c118835ih10.A03.BhI(Integer.toHexString(c118835ih10.hashCode()), c118835ih10.A0W, String.valueOf(C50950OhW.A01(c50950OhW6)), AbstractC18990nK.A00(surface));
                            } catch (RemoteException e8) {
                                A09(c50950OhW6.A0E, "Error occurs while setting surface", e8, new Object[0]);
                            }
                        } else {
                            C118835ih c118835ih11 = c50950OhW6.A0E;
                            Object[] objArr10 = {surface};
                            if (c118835ih11.A0B) {
                                A0A(c118835ih11, "surface already sent, skipping send again: %s", objArr10);
                            }
                        }
                        c50933OhF = this.A05;
                        str2 = "setSurface";
                        c50933OhF.A01(str2);
                        return true;
                    case 7:
                        ResultReceiver resultReceiver = (ResultReceiver) message.obj;
                        C50950OhW c50950OhW7 = this.A0H;
                        try {
                            try {
                                c50950OhW7.A0B = null;
                                c50950OhW7.A03 = -1;
                                c50950OhW7.A02 = -1;
                                C118835ih c118835ih12 = c50950OhW7.A0E;
                                if (!c118835ih12.A0W()) {
                                    A08(c118835ih12, "Before releaseSurface(), service player was evicted. Lazy recover at next play()");
                                } else if (C50950OhW.A00(c50950OhW7).A0N(resultReceiver, c118835ih12.A0W)) {
                                    A08(c118835ih12, "Surface release request already sent, let it complete");
                                    try {
                                        c50950OhW7.A06 = null;
                                        resultReceiver = null;
                                    } catch (RemoteException e9) {
                                        e = e9;
                                        resultReceiver = null;
                                        A09(c50950OhW7.A0E, "Error occurs while releasing surface", e, new Object[0]);
                                        if (resultReceiver != null) {
                                            resultReceiver.send(1, null);
                                        }
                                        c50933OhF = this.A05;
                                        str2 = "releaseSurface";
                                        c50933OhF.A01(str2);
                                        return true;
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                } else {
                                    A03(c50950OhW7, c118835ih12, "When releaseSurface(), service player is noticed to be evicted earlier. Lazy recover at next play()");
                                }
                                c118835ih12.A03.Bh1(Integer.toHexString(c118835ih12.hashCode()), c118835ih12.A0W, String.valueOf(C50950OhW.A01(c50950OhW7)));
                            } catch (RemoteException e10) {
                                e = e10;
                            }
                            if (resultReceiver != null) {
                                resultReceiver.send(1, null);
                            }
                            c50933OhF = this.A05;
                            str2 = "releaseSurface";
                            c50933OhF.A01(str2);
                            return true;
                        } finally {
                        }
                    case 8:
                        C50950OhW c50950OhW8 = this.A0H;
                        boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                        try {
                            try {
                                c118835ih3 = c50950OhW8.A0E;
                                if (c118835ih3.A0W()) {
                                    C50950OhW.A00(c50950OhW8).A0H(c118835ih3.A0W, false);
                                } else {
                                    Object[] objArr11 = new Object[0];
                                    if (c118835ih3.A0B) {
                                        A0A(c118835ih3, "Before release(), service player was evicted. Skip releasing", objArr11);
                                    }
                                }
                                c118835ih3.A03.Bgz(Integer.toHexString(c118835ih3.hashCode()), c118835ih3.A0W, String.valueOf(C50950OhW.A01(c50950OhW8)));
                            } catch (Throwable th4) {
                                C50950OhW.A04(c50950OhW8);
                                C118835ih c118835ih13 = c50950OhW8.A0E;
                                c118835ih13.A0U = 0.0f;
                                c118835ih13.A0d = false;
                                c118835ih13.A0W = 0L;
                                long[] jArr = c118835ih13.A0Q;
                                jArr[1] = 0;
                                jArr[0] = 0;
                                throw th4;
                            }
                        } catch (RemoteException e11) {
                            c118835ih3 = c50950OhW8.A0E;
                            A09(c118835ih3, "Error occurs while release player", e11, new Object[0]);
                        }
                        C50950OhW.A04(c50950OhW8);
                        c118835ih3.A0U = 0.0f;
                        c118835ih3.A0d = false;
                        c118835ih3.A0W = 0L;
                        long[] jArr2 = c118835ih3.A0Q;
                        jArr2[1] = 0;
                        jArr2[0] = 0;
                        if (zBooleanValue) {
                            Handler handler2 = c118835ih3.A0F;
                            Thread thread = handler2.getLooper().getThread();
                            if ("HeroPlayerInternalThread".equals(thread.getName()) && !AbstractC12100Xa.A15(AbstractC133716Pw.A00, thread)) {
                                boolean z4 = c118835ih3.A08.quitHandlerSafely;
                                Looper looper = handler2.getLooper();
                                if (z4) {
                                    looper.quitSafely();
                                } else {
                                    looper.quit();
                                }
                            }
                        }
                        c50933OhF = this.A05;
                        str2 = "release";
                        c50933OhF.A01(str2);
                        return true;
                    case 9:
                        C50950OhW c50950OhW9 = this.A0H;
                        boolean zBooleanValue2 = ((Boolean) message.obj).booleanValue();
                        try {
                            C118835ih c118835ih14 = c50950OhW9.A0E;
                            if (c118835ih14.A08.disableRecoverInBackground && zBooleanValue2) {
                                c50950OhW9.A09 = true;
                            } else {
                                C50950OhW.A02(c50950OhW9);
                            }
                            A0A(c118835ih14, "onVideoServiceConnected", new Object[0]);
                            c118835ih14.A0I.Cdn();
                            c118835ih14.A03.BhF(Integer.toHexString(c118835ih14.hashCode()), c118835ih14.A0W, String.valueOf(C50950OhW.A01(c50950OhW9)));
                        } catch (RemoteException e12) {
                            A09(c50950OhW9.A0E, "Error occurs in handleServiceConnected", e12, new Object[0]);
                        }
                        c50933OhF = this.A05;
                        str2 = "connected";
                        c50933OhF.A01(str2);
                        return true;
                    case 10:
                        C50950OhW c50950OhW10 = this.A0H;
                        c50950OhW10.A08 = null;
                        c50950OhW10.A06 = null;
                        C118835ih c118835ih15 = c50950OhW10.A0E;
                        c50950OhW10.A04 = c118835ih15.A0D();
                        C132016Je c132016Je6 = c50950OhW10.A07;
                        c50950OhW10.A05 = (c132016Je6 == null || !c132016Je6.A01()) ? 0L : c118835ih15.A0E();
                        C6JP c6jp = (C6JP) c118835ih15.A0P.get();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        long j5 = c6jp.A0B;
                        long j6 = (!c6jp.A0k || c6jp.A0h) ? 0L : jElapsedRealtime - c6jp.A0P;
                        c6jp.A0B = j5 + j6;
                        c6jp.A0L += j6;
                        c6jp.A0h = true;
                        c6jp.A0P = jElapsedRealtime;
                        Object obj = c118835ih15.A0K;
                        synchronized (obj) {
                            obj.notifyAll();
                        }
                        c118835ih15.A03.BhG(Integer.toHexString(c118835ih15.hashCode()), c118835ih15.A0W, String.valueOf(C50950OhW.A01(c50950OhW10)));
                        c50933OhF = this.A05;
                        str2 = "disconnected";
                        c50933OhF.A01(str2);
                        return true;
                    case 11:
                        C50950OhW.A05(this.A0H, (C6JP) message.obj);
                        return true;
                    case 12:
                        C50950OhW.A06(this.A0H, ((Boolean) ((Object[]) message.obj)[0]).booleanValue());
                        c50933OhF = this.A05;
                        str2 = "servicePlayerRelease";
                        c50933OhF.A01(str2);
                        return true;
                    case 13:
                        C50950OhW c50950OhW11 = this.A0H;
                        Object obj2 = message.obj;
                        try {
                            C118835ih c118835ih16 = c50950OhW11.A0E;
                            if (!c118835ih16.A0W()) {
                                A08(c118835ih16, "Before setCustomQuality(), service player was evicted. Skip setting custom quality");
                                return true;
                            }
                            C115635cD c115635cDA005 = C50950OhW.A00(c50950OhW11);
                            long j7 = c118835ih16.A0W;
                            C0T6.A01("HeroManager.setCustomQuality", -723820070);
                            try {
                                C118845ii c118845iiA04 = C115635cD.A04(c115635cDA005, "id [%d]: setCustomQuality: %s", new Object[]{Long.valueOf(j7), obj2}, j7);
                                if (c118845iiA04 != null) {
                                    C0T6.A01("HeroServicePlayer.setCustomQuality", -404718750);
                                    try {
                                        C118845ii.A0D(c118845iiA04.A0B, c118845iiA04, obj2, 25);
                                        C0T6.A00(1382367829);
                                    } catch (Throwable th5) {
                                        C0T6.A00(1554039647);
                                        throw th5;
                                    }
                                }
                                C0T6.A00(-1099816807);
                                return true;
                            } catch (Throwable th6) {
                                C0T6.A00(405076788);
                                throw th6;
                            }
                        } catch (RemoteException e13) {
                            e = e13;
                            c118835ih = c50950OhW11.A0E;
                            str = "Error occurs while setting custom quality";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case 14:
                        C50950OhW.A03(this.A0H);
                        c50933OhF = this.A05;
                        str2 = "reset";
                        c50933OhF.A01(str2);
                        return true;
                    case 15:
                        C50950OhW c50950OhW12 = this.A0H;
                        try {
                            C118835ih c118835ih17 = c50950OhW12.A0E;
                            if (!c118835ih17.A0W()) {
                                A08(c118835ih17, "Before setDeviceOrientationFrame(), service player was evicted. Skip setting device orientation frame");
                                return true;
                            }
                            C115635cD c115635cDA006 = C50950OhW.A00(c50950OhW12);
                            long j8 = c118835ih17.A0W;
                            C0T6.A01("HeroManager.setDeviceOrientationFrame", 795042845);
                            try {
                                C118845ii c118845iiA042 = C115635cD.A04(c115635cDA006, "id [%d]: setDeviceOrientationFrame", new Object[]{Long.valueOf(j8)}, j8);
                                if (c118845iiA042 != null) {
                                    C0T6.A01("HeroServicePlayer.setDeviceOrientationFrame", -1538552584);
                                    try {
                                        C118845ii.A0D(c118845iiA042.A0B, c118845iiA042, null, 13);
                                        C0T6.A00(2134121076);
                                    } catch (Throwable th7) {
                                        C0T6.A00(2057704207);
                                        throw th7;
                                    }
                                }
                                C0T6.A00(-237024710);
                                return true;
                            } catch (Throwable th8) {
                                C0T6.A00(1505860920);
                                throw th8;
                            }
                        } catch (RemoteException e14) {
                            e = e14;
                            c118835ih = c50950OhW12.A0E;
                            str = "Error occurs while setting device orientation frame";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case 16:
                        C50950OhW c50950OhW13 = this.A0H;
                        Object obj3 = message.obj;
                        try {
                            C118835ih c118835ih18 = c50950OhW13.A0E;
                            if (!c118835ih18.A0W()) {
                                A08(c118835ih18, "Before setSpatialAudioFocus(), service player was evicted. Skip setting spatial audio focus");
                                return true;
                            }
                            C115635cD c115635cDA007 = C50950OhW.A00(c50950OhW13);
                            long j9 = c118835ih18.A0W;
                            C0T6.A01("HeroManager.setSpatialAudioFocus", -642001100);
                            try {
                                C118845ii c118845iiA043 = C115635cD.A04(c115635cDA007, "id [%d]: setSpatialAudioFocus", new Object[]{Long.valueOf(j9)}, j9);
                                if (c118845iiA043 != null) {
                                    C0T6.A01("HeroServicePlayer.setSpatialAudioFocus", 1631792035);
                                    try {
                                        C118845ii.A0D(c118845iiA043.A0B, c118845iiA043, obj3, 14);
                                        C0T6.A00(-707779736);
                                    } catch (Throwable th9) {
                                        C0T6.A00(881980161);
                                        throw th9;
                                    }
                                }
                                C0T6.A00(-910684315);
                                return true;
                            } catch (Throwable th10) {
                                C0T6.A00(-1699704054);
                                throw th10;
                            }
                        } catch (RemoteException e15) {
                            e = e15;
                            c118835ih = c50950OhW13.A0E;
                            str = "Error occurs while setting spatial audio focus";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case 17:
                        String[] strArr = (String[]) message.obj;
                        C50950OhW c50950OhW14 = this.A0H;
                        String str13 = strArr[0];
                        String str14 = strArr[1];
                        String str15 = strArr[2];
                        String str16 = strArr[3];
                        String str17 = strArr[4];
                        C132016Je c132016Je7 = c50950OhW14.A07;
                        if (c132016Je7 == null || !c132016Je7.A01()) {
                            C118835ih c118835ih19 = c50950OhW14.A0E;
                            QXJ qxjA01 = c118835ih19.A08.logStallOnPauseOnError ? A01(c118835ih19) : null;
                            C50914Ogu c50914Ogu = c118835ih19.A02;
                            if (c50914Ogu != null) {
                                c50914Ogu.A0M(new C53860QhX(EnumC51000OiK.valueOf(str14), EnumC51121OkR.valueOf(str13), str15, str16), (C6JQ) c118835ih19.A0O.get(), (C6JP) c118835ih19.A0P.get(), str17);
                            }
                            c118835ih19.A0I.CKY(qxjA01, new C53860QhX(EnumC51000OiK.valueOf(str14), EnumC51121OkR.valueOf(str13), str15, str16), (C6JQ) c118835ih19.A0O.get(), (C6JP) c118835ih19.A0P.get(), str17);
                            return true;
                        }
                        Integer num = C0RG.A0C;
                        int iOrdinal = c132016Je7.A0R.A08.ordinal();
                        if (iOrdinal != 1) {
                            if (iOrdinal == 0) {
                                num = C0RG.A01;
                            } else if (iOrdinal == 3) {
                                num = C0RG.A0j;
                            } else if (iOrdinal == 2) {
                                num = C0RG.A0N;
                            }
                        }
                        C118835ih c118835ih20 = c50950OhW14.A0E;
                        A08(c118835ih20, "force live video to complete upon 410 dismiss error");
                        if (c50950OhW14.A0A) {
                            QXJ qxjA012 = A01(c118835ih20);
                            C6JP c6jp2 = (C6JP) c118835ih20.A0P.get();
                            if (c6jp2 == null) {
                                A08(c118835ih20, "Force Video To End terminated early");
                                return true;
                            }
                            if (c6jp2.A01()) {
                                c6jp2.A0h = false;
                                c6jp2.A0N = -1L;
                                c6jp2.A0O = -1L;
                            }
                            if (!c6jp2.A0k) {
                                C50914Ogu c50914Ogu2 = c118835ih20.A02;
                                if (c50914Ogu2 != null) {
                                    C6JQ c6jq = (C6JQ) c118835ih20.A0O.get();
                                    C24750yX.A0G(c6jq, 1);
                                    if (c50914Ogu2.A0E.mEnableMoveOffListenerDispatcher) {
                                        C50914Ogu.A0A(c50914Ogu2, c6jq, c6jp2, null);
                                    }
                                }
                                c118835ih20.A0I.Cdw((C6JQ) c118835ih20.A0O.get(), c6jp2, null, null, AbstractC51081Oji.A00(C0RG.A00), null, null, null, c132016Je7.A0Z, -1L, false, false);
                            }
                            C50914Ogu c50914Ogu3 = c118835ih20.A02;
                            if (c50914Ogu3 != null) {
                                C6JQ c6jq2 = (C6JQ) c118835ih20.A0O.get();
                                boolean z5 = c118835ih20.A0b;
                                String str18 = c132016Je7.A0Z;
                                C24750yX.A0G(c6jq2, 1);
                                C24750yX.A0G(str18, 3);
                                if (c50914Ogu3.A0E.mEnableMoveOffListenerDispatcher) {
                                    C50914Ogu.A0C(c50914Ogu3, c6jq2, c6jp2, str18, z5);
                                }
                            }
                            c118835ih20.A0I.CdT(qxjA012, (C6JQ) c118835ih20.A0O.get(), c6jp2, num, null, null, c132016Je7.A0Z, false, c118835ih20.A0b);
                            return true;
                        }
                        return true;
                    case 18:
                        C50950OhW c50950OhW15 = this.A0H;
                        c50950OhW15.A00 = message.arg1;
                        try {
                            C118835ih c118835ih21 = c50950OhW15.A0E;
                            if (!c118835ih21.A0W()) {
                                A08(c118835ih21, "Before setRelativePosition(), service player was evicted. Lazy recover at next play()");
                                return true;
                            }
                            if (!C50950OhW.A00(c50950OhW15).A0M(c118835ih21.A0W, c50950OhW15.A00)) {
                                A03(c50950OhW15, c118835ih21, "When setRelativePosition(), service player is noticed to be evicted earlier. Lazy recover at next play()");
                                return true;
                            }
                            return true;
                        } catch (RemoteException e16) {
                            e = e16;
                            c118835ih = c50950OhW15.A0E;
                            str = "Error occurs while setting relative position of the video";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case 19:
                        C50950OhW c50950OhW16 = this.A0H;
                        boolean zBooleanValue3 = ((Boolean) message.obj).booleanValue();
                        c118835ih2 = c50950OhW16.A0E;
                        c118835ih2.A0b = zBooleanValue3;
                        try {
                            if (!c118835ih2.A0W()) {
                                A08(c118835ih2, "Before setLooping(), service player was evicted. Lazy recover at next play()");
                                return true;
                            }
                            C115635cD c115635cDA008 = C50950OhW.A00(c50950OhW16);
                            long j10 = c118835ih2.A0W;
                            C0T6.A01("HeroManager.setLooping", -1693064784);
                            try {
                                C118845ii c118845iiA044 = C115635cD.A04(c115635cDA008, "id [%d]: setLooping %s", new Object[]{Long.valueOf(j10), Boolean.valueOf(zBooleanValue3)}, j10);
                                if (c118845iiA044 == null) {
                                    C0T6.A00(-311562609);
                                    A03(c50950OhW16, c118835ih2, "When setLooping(), service player is noticed to be evicted earlier. Lazy recover at next play()");
                                    return true;
                                }
                                c118845iiA044.A0k(zBooleanValue3);
                                C0T6.A00(440083633);
                                return true;
                            } catch (Throwable th11) {
                                C0T6.A00(-751485947);
                                throw th11;
                            }
                        } catch (RemoteException e17) {
                            e = e17;
                            str3 = "Error occurs while setting looping";
                            A09(c118835ih2, str3, e, new Object[0]);
                            return true;
                        }
                    case 20:
                    case 25:
                    case 34:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    default:
                        return false;
                    case 21:
                        C50950OhW c50950OhW17 = this.A0H;
                        C133586Pj c133586Pj = (C133586Pj) message.obj;
                        C118835ih c118835ih22 = c50950OhW17.A0E;
                        long j11 = c133586Pj.A04;
                        Object[] objArr12 = {Long.valueOf(j11), c133586Pj.A00()};
                        if (c118835ih22.A0B) {
                            A0A(c118835ih22, "switchToWarmupPlayer: player id: %d, surface: %s", objArr12);
                        }
                        C132016Je c132016Je8 = c50950OhW17.A07;
                        if (c132016Je8 != null && c133586Pj.A08.equals(C116605dw.A01(c132016Je8, c118835ih22.A08))) {
                            A05(c118835ih22, EnumC51000OiK.A1U, EnumC51121OkR.A0W, "Switch to warmup player before prepare");
                        }
                        try {
                            if (c118835ih22.A0W()) {
                                C50950OhW.A00(c50950OhW17).A0H(c118835ih22.A0W, true);
                            }
                        } catch (RemoteException e18) {
                            A09(c118835ih22, "Error occurs while release player", e18, new Object[0]);
                        }
                        c118835ih22.A0W = j11;
                        String str19 = c133586Pj.A0D;
                        if (str19 != null && (heroPlayerSetting = c118835ih22.A08) != null && heroPlayerSetting.gen.enable_warmup_time_tracker) {
                            AbstractC139466fw.A00(EnumC139456fv.A08, str19);
                        }
                        long[] jArr3 = c118835ih22.A0Q;
                        jArr3[1] = jArr3[0];
                        jArr3[0] = c118835ih22.A0W;
                        Surface surfaceA00 = c133586Pj.A00();
                        if (surfaceA00 != null) {
                            c50950OhW17.A0B = surfaceA00;
                            c50950OhW17.A06 = surfaceA00;
                            return true;
                        }
                        return true;
                    case 22:
                        C50950OhW c50950OhW18 = this.A0H;
                        boolean zBooleanValue4 = ((Boolean) message.obj).booleanValue();
                        c118835ih2 = c50950OhW18.A0E;
                        Integer numValueOf = Integer.valueOf(zBooleanValue4 ? 1 : 0);
                        A0A(c118835ih2, "liveLatencyMode: %d", numValueOf);
                        try {
                            C115635cD c115635cDA009 = C50950OhW.A00(c50950OhW18);
                            long j12 = c118835ih2.A0W;
                            C0T6.A01("HeroManager.setLiveLatencyMode", 1458164123);
                            try {
                                C118845ii c118845iiA045 = C115635cD.A04(c115635cDA009, "id [%d]: liveLatencyMode %d", new Object[]{Long.valueOf(j12), numValueOf}, j12);
                                if (c118845iiA045 == null) {
                                    C0T6.A00(1628769641);
                                    str8 = "Fail to setLiveLatencyMode to : %d";
                                    objArr5 = new Object[1];
                                } else {
                                    C0T6.A01("HeroServicePlayer.setRewindableVideoMode", 1938176343);
                                    try {
                                        C118845ii.A0N(c118845iiA045, "Set rewindableVideoMode: %d", numValueOf);
                                        C118845ii.A0D(c118845iiA045.A0B, c118845iiA045, Boolean.valueOf(zBooleanValue4), 22);
                                        C0T6.A00(-22896549);
                                        C0T6.A00(-610891880);
                                        str8 = "setLiveLatencyMode successfully to : %d";
                                        objArr5 = new Object[1];
                                    } catch (Throwable th12) {
                                        C0T6.A00(-1045186318);
                                        throw th12;
                                    }
                                }
                                objArr5[0] = numValueOf;
                                A0A(c118835ih2, str8, objArr5);
                                return true;
                            } catch (Throwable th13) {
                                C0T6.A00(-1266881643);
                                throw th13;
                            }
                        } catch (RemoteException e19) {
                            e = e19;
                            str3 = "Error occurs while setting liveLatencyMode the video";
                            A09(c118835ih2, str3, e, new Object[0]);
                            return true;
                        }
                    case 23:
                        C50950OhW c50950OhW19 = this.A0H;
                        Integer num2 = (Integer) message.obj;
                        int iIntValue4 = num2.intValue();
                        c118835ih2 = c50950OhW19.A0E;
                        Object[] objArr13 = {num2};
                        boolean z6 = c118835ih2.A0B;
                        if (z6) {
                            A0A(c118835ih2, "setAudioUsage: %d", objArr13);
                        }
                        try {
                            if (c118835ih2.A0W()) {
                                C115635cD c115635cDA0010 = c50950OhW19.A08;
                                if (c115635cDA0010 == null) {
                                    c115635cDA0010 = C50950OhW.A00(c50950OhW19);
                                }
                                long j13 = c118835ih2.A0W;
                                C0T6.A01("HeroManager.setAudioUsage", 651222180);
                                try {
                                    AbstractC116665e2.A02("id [%d]: setAudioUsage %d", Long.valueOf(j13), num2);
                                    C118845ii c118845iiA003 = c115635cDA0010.A0g.A00(j13);
                                    if (c118845iiA003 != null) {
                                        C0T6.A01("HeroServicePlayer.setAudioUsage", -2065962722);
                                        try {
                                            C118845ii.A0N(c118845iiA003, "Set audioUsage: %d", num2);
                                            if (c118845iiA003.A15.gen.fix_audio_constants_mapping) {
                                                i6 = 1;
                                                if (iIntValue4 != 1) {
                                                    i6 = 2;
                                                    if (iIntValue4 != 2) {
                                                        i6 = 0;
                                                    }
                                                }
                                                C118845ii.A0E(c118845iiA003.A0B.obtainMessage(23, Integer.valueOf(i6)), c118845iiA003);
                                                C0T6.A00(-741104950);
                                                C0T6.A00(-1657712094);
                                                str7 = "setAudioUsage successfully to : %d";
                                                objArr4 = new Object[1];
                                            } else {
                                                if (iIntValue4 == 0) {
                                                    i6 = 1;
                                                } else if (iIntValue4 == 2) {
                                                    i6 = 2;
                                                }
                                                C118845ii.A0E(c118845iiA003.A0B.obtainMessage(23, Integer.valueOf(i6)), c118845iiA003);
                                                C0T6.A00(-741104950);
                                                C0T6.A00(-1657712094);
                                                str7 = "setAudioUsage successfully to : %d";
                                                objArr4 = new Object[1];
                                            }
                                            return true;
                                        } catch (Throwable th14) {
                                            C0T6.A00(1662766466);
                                            throw th14;
                                        }
                                    }
                                    C0T6.A00(-2118535822);
                                    str7 = "failed to setAudioUsage to : %d";
                                    objArr4 = new Object[1];
                                    objArr4[0] = num2;
                                } catch (Throwable th15) {
                                    C0T6.A00(1878583411);
                                    throw th15;
                                }
                            } else {
                                str7 = "player must be valid before updating the audioUsage";
                                objArr4 = new Object[0];
                            }
                            if (z6) {
                                A0A(c118835ih2, str7, objArr4);
                                return true;
                            }
                            return true;
                        } catch (RemoteException e20) {
                            e = e20;
                            str3 = "error occurred while setting audio usage";
                            A09(c118835ih2, str3, e, new Object[0]);
                            return true;
                        }
                    case 24:
                        C50950OhW c50950OhW20 = this.A0H;
                        c118835ih2 = c50950OhW20.A0E;
                        A0A(c118835ih2, "Force Video To End triggered", new Object[0]);
                        try {
                            if (!c118835ih2.A0W()) {
                                A08(c118835ih2, "Before pause(), service player was evicted. Lazy recover at next play()");
                                return true;
                            }
                            if (!C50950OhW.A00(c50950OhW20).A0R("", c118835ih2.A0W, true)) {
                                A03(c50950OhW20, c118835ih2, "When pause(), service player is noticed to be evicted earlier. Lazy recover at next play()");
                                return true;
                            }
                            return true;
                        } catch (RemoteException e21) {
                            e = e21;
                            str3 = "Error occurs while pausing the video";
                            A09(c118835ih2, str3, e, new Object[0]);
                            return true;
                        }
                    case 26:
                        C50950OhW c50950OhW21 = this.A0H;
                        float fFloatValue2 = ((Number) message.obj).floatValue();
                        if (fFloatValue2 < 0.25f || fFloatValue2 > 4.0f) {
                            A08(c50950OhW21.A0E, "Trying to set playback speed with invalid value");
                        }
                        c118835ih2 = c50950OhW21.A0E;
                        c118835ih2.A0T = Math.max(0.25f, Math.min(4.0f, fFloatValue2));
                        try {
                            if (!c118835ih2.A0W()) {
                                A08(c118835ih2, "Before setPlaybackSpeed(), service player was evicted. Lazy recover at next play()");
                                return true;
                            }
                            C115635cD c115635cDA0011 = c50950OhW21.A08;
                            if (c115635cDA0011 == null) {
                                c115635cDA0011 = C50950OhW.A00(c50950OhW21);
                            }
                            long j14 = c118835ih2.A0W;
                            float f2 = c118835ih2.A0T;
                            C0T6.A01("HeroManager.setPlaybackSpeed", -93257849);
                            try {
                                AbstractC116665e2.A02("id [%d]: setPlaybackSpeed", Long.valueOf(j14));
                                C118845ii c118845iiA004 = c115635cDA0011.A0g.A00(j14);
                                if (c118845iiA004 == null) {
                                    C0T6.A00(-1217620661);
                                    A03(c50950OhW21, c118835ih2, "When setPlaybackSpeed(), service player is noticed to be evicted earlier. Lazy recover at next play()");
                                    return true;
                                }
                                C0T6.A01("HeroServicePlayer.setPlaybackSpeed", 2066026626);
                                try {
                                    C118845ii.A0N(c118845iiA004, "Set playback speed", new Object[0]);
                                    C118845ii.A0E(c118845iiA004.A0B.obtainMessage(27, Float.valueOf(f2)), c118845iiA004);
                                    C0T6.A00(-1648226630);
                                    C0T6.A00(1253682310);
                                    return true;
                                } catch (Throwable th16) {
                                    C0T6.A00(-80918138);
                                    throw th16;
                                }
                            } catch (Throwable th17) {
                                C0T6.A00(-17675209);
                                throw th17;
                            }
                        } catch (RemoteException e22) {
                            e = e22;
                            str3 = "Error occurs while setting playback speed";
                            A09(c118835ih2, str3, e, new Object[0]);
                            return true;
                        }
                    case 27:
                        C50950OhW c50950OhW22 = this.A0H;
                        String str20 = (String) message.obj;
                        C132016Je c132016Je9 = c50950OhW22.A07;
                        if (c132016Je9 != null) {
                            c132016Je9.A0X = str20;
                            return true;
                        }
                        return true;
                    case 28:
                        C50950OhW c50950OhW23 = this.A0H;
                        try {
                            C118835ih c118835ih23 = c50950OhW23.A0E;
                            if (!c118835ih23.A0W()) {
                                A08(c118835ih23, "Before retry(), service player was evicted. Lazy recover at next play()");
                                return true;
                            }
                            C115635cD c115635cDA0012 = C50950OhW.A00(c50950OhW23);
                            long j15 = c118835ih23.A0W;
                            C0T6.A01("HeroManager.retry", 48316324);
                            try {
                                C118845ii c118845iiA046 = C115635cD.A04(c115635cDA0012, "id [%d]: retry playback", new Object[]{Long.valueOf(j15)}, j15);
                                if (c118845iiA046 != null) {
                                    C0T6.A01("HeroServicePlayer.retry", -2124220119);
                                    try {
                                        C118845ii.A0M(c118845iiA046, "retry");
                                        C118845ii.A0E(c118845iiA046.A0B.obtainMessage(28), c118845iiA046);
                                        C0T6.A00(1817201865);
                                    } catch (Throwable th18) {
                                        C0T6.A00(-2118727231);
                                        throw th18;
                                    }
                                }
                                C0T6.A00(-1310613317);
                                return true;
                            } catch (Throwable th19) {
                                C0T6.A00(-1954946331);
                                throw th19;
                            }
                        } catch (RemoteException e23) {
                            e = e23;
                            c118835ih = c50950OhW23.A0E;
                            str = "Error occurs while retrying the same video playback";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case 29:
                        C50950OhW c50950OhW24 = this.A0H;
                        boolean zBooleanValue5 = ((Boolean) message.obj).booleanValue();
                        C118835ih c118835ih24 = c50950OhW24.A0E;
                        if (!c118835ih24.A0W()) {
                            A08(c118835ih24, "Before enableVideoTrack(), service player was evicted. Skip it");
                            return true;
                        }
                        C115635cD c115635cDA0013 = C50950OhW.A00(c50950OhW24);
                        long j16 = c118835ih24.A0W;
                        C0T6.A01("HeroManager.enableVideoTrack", -1072110060);
                        try {
                            Long lValueOf = Long.valueOf(j16);
                            Boolean boolValueOf = Boolean.valueOf(zBooleanValue5);
                            C118845ii c118845iiA047 = C115635cD.A04(c115635cDA0013, "id [%d]: enable video track %b", new Object[]{lValueOf, boolValueOf}, j16);
                            if (c118845iiA047 != null) {
                                C0T6.A01("HeroServicePlayer.enableVideoTrack", 1498406686);
                                try {
                                    C118845ii.A0M(c118845iiA047, "Enable Video Track");
                                    C118845ii.A0D(c118845iiA047.A0B, c118845iiA047, boolValueOf, 29);
                                    C0T6.A00(-1446824852);
                                } catch (Throwable th20) {
                                    C0T6.A00(-1534596268);
                                    throw th20;
                                }
                            }
                            C0T6.A00(147099831);
                            return true;
                        } catch (Throwable th21) {
                            th = th21;
                            i3 = -1610691268;
                            C0T6.A00(i3);
                            throw th;
                        }
                    case 30:
                        C50950OhW c50950OhW25 = this.A0H;
                        Object obj4 = message.obj;
                        c118835ih2 = c50950OhW25.A0E;
                        A0A(c118835ih2, "should enable live low latency optimization: %s", obj4);
                        try {
                            C115635cD c115635cDA0014 = C50950OhW.A00(c50950OhW25);
                            long j17 = c118835ih2.A0W;
                            C0T6.A01("HeroManager.setLiveLowLatencyOptimization", 1170377497);
                            try {
                                C118845ii c118845iiA048 = C115635cD.A04(c115635cDA0014, "id [%d]: setFullScreen %s", new Object[]{Long.valueOf(j17), obj4}, j17);
                                if (c118845iiA048 == null) {
                                    C0T6.A00(1794715840);
                                    str6 = "Fail to enable live low latency optimization to : %s";
                                    objArr3 = new Object[1];
                                } else {
                                    C0T6.A01("HeroServicePlayer.setLiveLowLatencyOptimization", -833210419);
                                    try {
                                        C118845ii.A0M(c118845iiA048, "Enable live low latency optimization");
                                        C118845ii.A0D(c118845iiA048.A0B, c118845iiA048, obj4, 30);
                                        C0T6.A00(-173440790);
                                        C0T6.A00(-1065517877);
                                        str6 = "enable live low latency optimization successfully to : %s";
                                        objArr3 = new Object[1];
                                    } catch (Throwable th22) {
                                        C0T6.A00(1401119917);
                                        throw th22;
                                    }
                                }
                                objArr3[0] = obj4;
                                A0A(c118835ih2, str6, objArr3);
                                return true;
                            } catch (Throwable th23) {
                                C0T6.A00(1682080988);
                                throw th23;
                            }
                        } catch (RemoteException e24) {
                            e = e24;
                            str3 = "Error occurs while enabling live low latency optimization";
                            A09(c118835ih2, str3, e, new Object[0]);
                            return true;
                        }
                    case 31:
                        C50950OhW c50950OhW26 = this.A0H;
                        Object obj5 = message.obj;
                        c118835ih2 = c50950OhW26.A0E;
                        A0A(c118835ih2, "streamLatencyMode: %d", obj5);
                        try {
                            C115635cD c115635cDA0015 = C50950OhW.A00(c50950OhW26);
                            long j18 = c118835ih2.A0W;
                            C0T6.A01("HeroManager.setStreamLatencyMode", 1015048769);
                            try {
                                C118845ii c118845iiA049 = C115635cD.A04(c115635cDA0015, "id [%d]: streamLatencyMode %d", new Object[]{Long.valueOf(j18), obj5}, j18);
                                if (c118845iiA049 == null) {
                                    C0T6.A00(29516563);
                                    str5 = "Fail to streamLatencyMode to : %d";
                                    objArr2 = new Object[1];
                                } else {
                                    C0T6.A01("HeroServicePlayer.setStreamLatencyMode", -499177358);
                                    try {
                                        C118845ii.A0M(c118845iiA049, "Enable stream latency toggle");
                                        C118845ii.A0D(c118845iiA049.A0B, c118845iiA049, obj5, 31);
                                        C0T6.A00(1556302105);
                                        C0T6.A00(-1468587423);
                                        str5 = "streamLatencyMode successfully to : %d";
                                        objArr2 = new Object[1];
                                    } catch (Throwable th24) {
                                        C0T6.A00(-698683589);
                                        throw th24;
                                    }
                                }
                                objArr2[0] = obj5;
                                A0A(c118835ih2, str5, objArr2);
                                return true;
                            } catch (Throwable th25) {
                                C0T6.A00(-2004768929);
                                throw th25;
                            }
                        } catch (RemoteException e25) {
                            e = e25;
                            str3 = "Error occurs while setting streamLatencyMode the video";
                            A09(c118835ih2, str3, e, new Object[0]);
                            return true;
                        }
                    case 32:
                        this.A0H.A09 = true;
                        return true;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        C50950OhW c50950OhW27 = this.A0H;
                        Boolean bool = (Boolean) message.obj;
                        boolean zBooleanValue6 = bool.booleanValue();
                        c118835ih2 = c50950OhW27.A0E;
                        A0A(c118835ih2, "enableWakeLock: %s", bool);
                        try {
                            C115635cD c115635cDA0016 = C50950OhW.A00(c50950OhW27);
                            long j19 = c118835ih2.A0W;
                            C0T6.A01("HeroManager.setWakeLock", -839902824);
                            try {
                                C118845ii c118845iiA0410 = C115635cD.A04(c115635cDA0016, "id [%d]: enableWakeLock %d", new Object[]{Long.valueOf(j19), Integer.valueOf(zBooleanValue6 ? 1 : 0)}, j19);
                                if (c118845iiA0410 == null) {
                                    C0T6.A00(1909188874);
                                    str4 = "Fail to enableWakeLock to : %s";
                                    objArr = new Object[1];
                                } else {
                                    c118845iiA0410.A0l(zBooleanValue6);
                                    C0T6.A00(-1447123274);
                                    str4 = "enableWakeLock successfully to : %s";
                                    objArr = new Object[1];
                                }
                                objArr[0] = bool;
                                A0A(c118835ih2, str4, objArr);
                                return true;
                            } catch (Throwable th26) {
                                C0T6.A00(1442727604);
                                throw th26;
                            }
                        } catch (RemoteException e26) {
                            e = e26;
                            str3 = "Error occurs while setting enableWakeLock to the video";
                            A09(c118835ih2, str3, e, new Object[0]);
                            return true;
                        }
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                        C50950OhW c50950OhW28 = this.A0H;
                        long jLongValue3 = ((Number) message.obj).longValue();
                        try {
                            C118835ih c118835ih25 = c50950OhW28.A0E;
                            if (!c118835ih25.A0W()) {
                                A08(c118835ih25, "Before onBeforeRender(), service player was evicted. Skip it");
                                return true;
                            }
                            C115635cD c115635cDA0017 = C50950OhW.A00(c50950OhW28);
                            long j20 = c118835ih25.A0W;
                            C0T6.A01("HeroManager.onBeforeRender", -710048955);
                            try {
                                Long lValueOf2 = Long.valueOf(j20);
                                Long lValueOf3 = Long.valueOf(jLongValue3);
                                C118845ii c118845iiA0411 = C115635cD.A04(c115635cDA0017, "id [%d]: onBeforeRender %d", new Object[]{lValueOf2, lValueOf3}, j20);
                                if (c118845iiA0411 != null) {
                                    C0T6.A01("HeroServicePlayer.onBeforeRender", 1029048739);
                                    try {
                                        C118845ii.A0M(c118845iiA0411, "onBeforeRender");
                                        C118845ii.A0D(c118845iiA0411.A0B, c118845iiA0411, lValueOf3, 35);
                                        C0T6.A00(-1564127842);
                                    } catch (Throwable th27) {
                                        C0T6.A00(642307555);
                                        throw th27;
                                    }
                                }
                                C0T6.A00(790814728);
                                return true;
                            } catch (Throwable th28) {
                                C0T6.A00(-43023827);
                                throw th28;
                            }
                        } catch (RemoteException e27) {
                            e = e27;
                            c118835ih = c50950OhW28.A0E;
                            str = "Error occurs while set onBeforeRender";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case 36:
                        C50950OhW c50950OhW29 = this.A0H;
                        boolean zBooleanValue7 = ((Boolean) message.obj).booleanValue();
                        try {
                            C118835ih c118835ih26 = c50950OhW29.A0E;
                            if (!c118835ih26.A0W()) {
                                A08(c118835ih26, "Before onRender(), service player was evicted. Skip it");
                                return true;
                            }
                            C115635cD c115635cDA0018 = C50950OhW.A00(c50950OhW29);
                            long j21 = c118835ih26.A0W;
                            C0T6.A01("HeroManager.onRender", -1597599956);
                            try {
                                Long lValueOf4 = Long.valueOf(j21);
                                Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue7);
                                C118845ii c118845iiA0412 = C115635cD.A04(c115635cDA0018, "id [%d]: onRender %b", new Object[]{lValueOf4, boolValueOf2}, j21);
                                if (c118845iiA0412 != null) {
                                    C0T6.A01("HeroServicePlayer.onRender", 1912835989);
                                    try {
                                        C118845ii.A0M(c118845iiA0412, "onRender");
                                        C118845ii.A0D(c118845iiA0412.A0B, c118845iiA0412, boolValueOf2, 36);
                                        C0T6.A00(-1808996956);
                                    } catch (Throwable th29) {
                                        C0T6.A00(-402369958);
                                        throw th29;
                                    }
                                }
                                C0T6.A00(-1117154827);
                                return true;
                            } catch (Throwable th30) {
                                C0T6.A00(-1958149867);
                                throw th30;
                            }
                        } catch (RemoteException e28) {
                            e = e28;
                            c118835ih = c50950OhW29.A0E;
                            str = "Error occurs while set onRender ";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                        C50950OhW c50950OhW30 = this.A0H;
                        try {
                            C118835ih c118835ih27 = c50950OhW30.A0E;
                            if (c118835ih27.A0W()) {
                                C115635cD c115635cDA0019 = C50950OhW.A00(c50950OhW30);
                                long j22 = c118835ih27.A0W;
                                C0T6.A01("HeroManager.stop", 1076602415);
                                try {
                                    C118845ii c118845iiA0413 = C115635cD.A04(c115635cDA0019, "id [%d]: stop", new Object[]{Long.valueOf(j22)}, j22);
                                    if (c118845iiA0413 != null) {
                                        c118845iiA0413.A0d();
                                    }
                                    C0T6.A00(-538638982);
                                } catch (Throwable th31) {
                                    C0T6.A00(-124430298);
                                    throw th31;
                                }
                            } else {
                                A08(c118835ih27, "Before stop(), service player was evicted. Skip it");
                            }
                        } catch (RemoteException e29) {
                            A09(c50950OhW30.A0E, "Error occurs while stop player", e29, new Object[0]);
                        }
                        c50933OhF = this.A05;
                        str2 = "stop";
                        c50933OhF.A01(str2);
                        return true;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                        C50950OhW c50950OhW31 = this.A0H;
                        final C133586Pj c133586Pj2 = (C133586Pj) message.obj;
                        C118835ih c118835ih28 = c50950OhW31.A0E;
                        if (c118835ih28.A0W()) {
                            C6JN c6jn = c118835ih28.A06;
                            if (c6jn.A00() != null) {
                                C115635cD c115635cDA0020 = c6jn.A00();
                                long j23 = c118835ih28.A0W;
                                C0T6.A01("HeroManager.moveToWarmup", -1233846637);
                                try {
                                    C118845ii c118845iiA0414 = C115635cD.A04(c115635cDA0020, "id [%d]: moveToWarmup", new Object[]{Long.valueOf(j23)}, j23);
                                    if (c118845iiA0414 == null) {
                                        i5 = 1726335241;
                                    } else {
                                        C132016Je c132016Je10 = c118845iiA0414.A1J;
                                        Surface surface2 = c118845iiA0414.A0E;
                                        if (c132016Je10 == null || surface2 == null) {
                                            i5 = -2015410252;
                                        } else {
                                            C0T6.A01("HeroServicePlayer.moveToWarmup", -526243928);
                                            try {
                                                if (c118845iiA0414.A15.gen.fix_player_stuck_when_reuse_from_warmup) {
                                                    c118845iiA0414.A18.set(true);
                                                }
                                                C118845ii.A0M(c118845iiA0414, "moveToWarmup");
                                                C0T6.A00(-295200254);
                                                C118845ii.A0E(c118845iiA0414.A0B.obtainMessage(42), c118845iiA0414);
                                                final C116605dw c116605dw = c115635cDA0020.A0P;
                                                boolean z7 = c133586Pj2.A01;
                                                LruCache lruCache = c116605dw.A01;
                                                if (z7) {
                                                    String str21 = c133586Pj2.A08;
                                                    if (lruCache.get(str21) == null) {
                                                        LruCache lruCache2 = c116605dw.A03;
                                                        if (lruCache2 != null) {
                                                            lruCache2.put(str21, c133586Pj2);
                                                        }
                                                        C0T6.A00(-301603913);
                                                    }
                                                    j = c133586Pj2.A05;
                                                    if (j > 0 && j != -1) {
                                                        Looper looperMyLooper = Looper.myLooper();
                                                        handler = c116605dw.A00;
                                                        if (handler != null) {
                                                            String str22 = c133586Pj2.A0D;
                                                            handler.removeCallbacksAndMessages(str22);
                                                            c116605dw.A00.postAtTime(new Runnable() { // from class: X.TvC
                                                                public static final String __redex_internal_original_name = "WarmupPool$$ExternalSyntheticLambda0";

                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    C116605dw c116605dw2 = c116605dw;
                                                                    C133586Pj c133586PjA00 = C116605dw.A00(c116605dw2, c133586Pj2.A08);
                                                                    if (c133586PjA00 != null) {
                                                                        C116605dw.A02(c133586PjA00, c116605dw2.A04.A00, c116605dw2);
                                                                    }
                                                                }
                                                            }, str22, j + SystemClock.uptimeMillis());
                                                        } else if (looperMyLooper != null) {
                                                            handler = new Handler(looperMyLooper);
                                                            c116605dw.A00 = handler;
                                                            String str222 = c133586Pj2.A0D;
                                                            handler.removeCallbacksAndMessages(str222);
                                                            c116605dw.A00.postAtTime(new Runnable() { // from class: X.TvC
                                                                public static final String __redex_internal_original_name = "WarmupPool$$ExternalSyntheticLambda0";

                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    C116605dw c116605dw2 = c116605dw;
                                                                    C133586Pj c133586PjA00 = C116605dw.A00(c116605dw2, c133586Pj2.A08);
                                                                    if (c133586PjA00 != null) {
                                                                        C116605dw.A02(c133586PjA00, c116605dw2.A04.A00, c116605dw2);
                                                                    }
                                                                }
                                                            }, str222, j + SystemClock.uptimeMillis());
                                                        }
                                                        return true;
                                                    }
                                                    C0T6.A00(-301603913);
                                                } else if (lruCache.size() == lruCache.maxSize()) {
                                                    Iterator itA12 = AnonymousClass001.A12(lruCache.snapshot());
                                                    if (itA12.hasNext()) {
                                                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                        lruCache.remove(entryA13.getKey());
                                                        c116605dw.A02.put(entryA13.getKey(), entryA13.getValue());
                                                    }
                                                }
                                                lruCache.put(c133586Pj2.A08, c133586Pj2);
                                                j = c133586Pj2.A05;
                                                if (j > 0) {
                                                    Looper looperMyLooper2 = Looper.myLooper();
                                                    handler = c116605dw.A00;
                                                    if (handler != null) {
                                                    }
                                                    return true;
                                                }
                                                C0T6.A00(-301603913);
                                            } catch (Throwable th32) {
                                                C0T6.A00(422598407);
                                                throw th32;
                                            }
                                        }
                                    }
                                    C0T6.A00(i5);
                                    A08(c118835ih28, "When pause(), service player is noticed to be evicted earlier. Lazy recover at next play()");
                                    if (c118835ih28.A08.gen.fix_invalid_reuse_release) {
                                        try {
                                            if (c118835ih28.A0W()) {
                                                C50950OhW.A00(c50950OhW31).A0H(c118835ih28.A0W, true);
                                            }
                                        } catch (RemoteException e30) {
                                            A09(c118835ih28, "Error occurs while release player", e30, new Object[0]);
                                        }
                                    } else {
                                        C50950OhW.A06(c50950OhW31, true);
                                    }
                                } catch (Throwable th33) {
                                    C0T6.A00(921047400);
                                    throw th33;
                                }
                            }
                            c118835ih28.A03.BgO(c118835ih28.A0W, Integer.toHexString(c118835ih28.hashCode()), c118835ih28.A0E(), String.valueOf(C50950OhW.A01(c50950OhW31)));
                            C50950OhW.A04(c50950OhW31);
                            c118835ih28.A0W = 0L;
                            c50933OhF = this.A05;
                            str2 = "moveToWarmup";
                            c50933OhF.A01(str2);
                            return true;
                        }
                        A08(c118835ih28, "Before pause(), service player was evicted. Lazy recover at next play()");
                        C50950OhW.A03(c50950OhW31);
                        c50933OhF = this.A05;
                        str2 = "moveToWarmup";
                        c50933OhF.A01(str2);
                        return true;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                        C50950OhW c50950OhW32 = this.A0H;
                        boolean zBooleanValue8 = ((Boolean) message.obj).booleanValue();
                        try {
                            C118835ih c118835ih29 = c50950OhW32.A0E;
                            if (!c118835ih29.A0W()) {
                                A08(c118835ih29, "Before enableSR(), service player was evicted. Skip it");
                                return true;
                            }
                            C115635cD c115635cDA0021 = C50950OhW.A00(c50950OhW32);
                            long j24 = c118835ih29.A0W;
                            C0T6.A01("HeroManager.enableSR", 1606445560);
                            try {
                                C118845ii c118845iiA0415 = C115635cD.A04(c115635cDA0021, "id [%d]: enableSR %d", new Object[]{Long.valueOf(j24), Integer.valueOf(zBooleanValue8 ? 1 : 0)}, j24);
                                if (c118845iiA0415 != null) {
                                    C0T6.A01("HeroServicePlayer.enableSR", 368593216);
                                    try {
                                        C118845ii.A0M(c118845iiA0415, AbstractC10760Rg.A1D("Enabling SR: ", zBooleanValue8));
                                        C118845ii.A0D(c118845iiA0415.A0B, c118845iiA0415, Boolean.valueOf(zBooleanValue8), 43);
                                        C0T6.A00(749180540);
                                    } catch (Throwable th34) {
                                        C0T6.A00(354661370);
                                        throw th34;
                                    }
                                }
                                C0T6.A00(-1808125308);
                                return true;
                            } catch (Throwable th35) {
                                C0T6.A00(656163686);
                                throw th35;
                            }
                        } catch (RemoteException e31) {
                            e = e31;
                            c118835ih = c50950OhW32.A0E;
                            str = "Error occurs while set enableSR ";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                        Object[] objArr14 = (Object[]) message.obj;
                        C50950OhW c50950OhW33 = this.A0H;
                        boolean zBooleanValue9 = ((Boolean) objArr14[1]).booleanValue();
                        try {
                            C118835ih c118835ih30 = c50950OhW33.A0E;
                            if (!c118835ih30.A0W()) {
                                A08(c118835ih30, "Before reconfigureVrPlayer, service player was evicted. Skip it");
                                return true;
                            }
                            C115635cD c115635cDA0022 = C50950OhW.A00(c50950OhW33);
                            long j25 = c118835ih30.A0W;
                            C0T6.A01("HeroManager.reconfigureVrPlayer", -1579861360);
                            try {
                                C118845ii c118845iiA0416 = C115635cD.A04(c115635cDA0022, "id [%d]: reconfigureVrPlayer %d", new Object[]{Long.valueOf(j25), Integer.valueOf(zBooleanValue9 ? 1 : 0)}, j25);
                                if (c118845iiA0416 != null) {
                                    C0T6.A01("HeroServicePlayer.reconfigureVrPlayer", -926987695);
                                    try {
                                        C115275bZ c115275bZ = c118845iiA0416.A15.exoPlayerUpgradeSetting;
                                        if (c115275bZ == null || !c115275bZ.disableVerifyApplicationThread) {
                                            C118845ii.A0M(c118845iiA0416, "reconfigureVrPlayer");
                                            C118845ii.A0D(c118845iiA0416.A0B, c118845iiA0416, new Object[]{null, Boolean.valueOf(zBooleanValue9)}, 48);
                                        } else {
                                            C0T6.A01("HeroServicePlayer.reconfigureVrPlayerInternal", -223740033);
                                            C0T6.A00(-1965617156);
                                        }
                                        C0T6.A00(-362216076);
                                    } catch (Throwable th36) {
                                        C0T6.A00(-1986033163);
                                        throw th36;
                                    }
                                }
                                C0T6.A00(-1243936411);
                                return true;
                            } catch (Throwable th37) {
                                C0T6.A00(-434565796);
                                throw th37;
                            }
                        } catch (RemoteException e32) {
                            e = e32;
                            c118835ih = c50950OhW33.A0E;
                            str = "Error occurs while reconfigureVrPlayer ";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                        Object[] objArr15 = (Object[]) message.obj;
                        int iIntValue5 = ((Number) objArr15[0]).intValue();
                        int iIntValue6 = ((Number) objArr15[1]).intValue();
                        C50950OhW c50950OhW34 = this.A0H;
                        try {
                            C118835ih c118835ih31 = c50950OhW34.A0E;
                            if (!c118835ih31.A0W()) {
                                A08(c118835ih31, "Before setVideoOutputResolution, service player was evicted. Skip it");
                                return true;
                            }
                            C115635cD c115635cDA0023 = C50950OhW.A00(c50950OhW34);
                            long j26 = c118835ih31.A0W;
                            C0T6.A01("HeroManager.setVideoOutputResolution", -765680669);
                            try {
                                C118845ii c118845iiA0417 = C115635cD.A04(c115635cDA0023, "id [%d]: setVideoOutputResolution", new Object[]{Long.valueOf(j26)}, j26);
                                if (c118845iiA0417 == null) {
                                    i4 = -999423880;
                                } else {
                                    C0T6.A01("HeroServicePlayer.setVideoOutputResolution", 338757363);
                                    try {
                                        C118845ii.A0M(c118845iiA0417, "setVideoOutputResolution");
                                        C118845ii.A0D(c118845iiA0417.A0B, c118845iiA0417, new Object[]{Integer.valueOf(iIntValue5), Integer.valueOf(iIntValue6)}, 44);
                                        C0T6.A00(738370104);
                                        i4 = 1565526369;
                                    } catch (Throwable th38) {
                                        C0T6.A00(696048877);
                                        throw th38;
                                    }
                                }
                                C0T6.A00(i4);
                                return true;
                            } catch (Throwable th39) {
                                C0T6.A00(763594939);
                                throw th39;
                            }
                        } catch (RemoteException e33) {
                            e = e33;
                            c118835ih = c50950OhW34.A0E;
                            str = "Error occurs while setVideoOutputResolution";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case 44:
                        Object[] objArr16 = (Object[]) message.obj;
                        C50950OhW c50950OhW35 = this.A0H;
                        boolean zBooleanValue10 = ((Boolean) objArr16[0]).booleanValue();
                        boolean zBooleanValue11 = ((Boolean) objArr16[1]).booleanValue();
                        C118835ih c118835ih32 = c50950OhW35.A0E;
                        if (!c118835ih32.A0W()) {
                            A08(c118835ih32, "Before selectAudioLangRole(), service player was evicted. Skip it");
                            return true;
                        }
                        C115635cD c115635cDA0024 = C50950OhW.A00(c50950OhW35);
                        long j27 = c118835ih32.A0W;
                        C0T6.A01("HeroManager.selectAudioLangRole", -794540629);
                        try {
                            Long lValueOf5 = Long.valueOf(j27);
                            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue10);
                            C118845ii c118845iiA0418 = C115635cD.A04(c115635cDA0024, "id [%d]: selectAudioLangRole: %b", new Object[]{lValueOf5, boolValueOf3}, j27);
                            if (c118845iiA0418 != null) {
                                C0T6.A01("HeroServicePlayer.selectAudioLangRole", -1572216001);
                                try {
                                    C118845ii.A0M(c118845iiA0418, "setAudioLangRole");
                                    C118845ii.A0D(c118845iiA0418.A0B, c118845iiA0418, new Object[]{boolValueOf3, Boolean.valueOf(zBooleanValue11)}, 45);
                                    C0T6.A00(-1011627621);
                                } catch (Throwable th40) {
                                    C0T6.A00(-996142415);
                                    throw th40;
                                }
                            }
                            C0T6.A00(-933156969);
                            return true;
                        } catch (Throwable th41) {
                            th = th41;
                            i = -1754895584;
                            C0T6.A00(i);
                            throw th;
                        }
                    case 45:
                        C50950OhW c50950OhW36 = this.A0H;
                        Object obj6 = message.obj;
                        try {
                            C118835ih c118835ih33 = c50950OhW36.A0E;
                            if (!c118835ih33.A0W()) {
                                A08(c118835ih33, "Before selectPreferredAudioLang(), service player was evicted. Skip it");
                                return true;
                            }
                            C115635cD c115635cDA0025 = C50950OhW.A00(c50950OhW36);
                            long j28 = c118835ih33.A0W;
                            C0T6.A01("HeroManager.selectPreferredAudioLang", 1274829847);
                            try {
                                C118845ii c118845iiA0419 = C115635cD.A04(c115635cDA0025, "id [%d]: selectPreferredAudioLang: %s", new Object[]{Long.valueOf(j28), obj6}, j28);
                                if (c118845iiA0419 != null) {
                                    C0T6.A01("HeroServicePlayer.selectPreferredAudioLang", 1138873374);
                                    try {
                                        C118845ii.A0M(c118845iiA0419, "setPreferredAudioLang");
                                        C118845ii.A0D(c118845iiA0419.A0B, c118845iiA0419, obj6, 46);
                                        C0T6.A00(-390331455);
                                    } catch (Throwable th42) {
                                        C0T6.A00(1203576304);
                                        throw th42;
                                    }
                                }
                                C0T6.A00(-2103501151);
                                return true;
                            } catch (Throwable th43) {
                                C0T6.A00(-1976545169);
                                throw th43;
                            }
                        } catch (RemoteException e34) {
                            e = e34;
                            c118835ih = c50950OhW36.A0E;
                            str = "Error occurs while selectPreferredAudioLang";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case 46:
                        C50950OhW c50950OhW37 = this.A0H;
                        int iIntValue7 = ((Number) message.obj).intValue();
                        try {
                            C118835ih c118835ih34 = c50950OhW37.A0E;
                            if (!c118835ih34.A0W()) {
                                A08(c118835ih34, "Before selectAudioRole(), service player was evicted. Skip it");
                                return true;
                            }
                            C115635cD c115635cDA0026 = C50950OhW.A00(c50950OhW37);
                            long j29 = c118835ih34.A0W;
                            C0T6.A01("HeroManager.selectAudioRole", -286938463);
                            try {
                                Long lValueOf6 = Long.valueOf(j29);
                                Integer numValueOf2 = Integer.valueOf(iIntValue7);
                                C118845ii c118845iiA0420 = C115635cD.A04(c115635cDA0026, "id [%d]: selectAudioRole: %b", new Object[]{lValueOf6, numValueOf2}, j29);
                                if (c118845iiA0420 != null) {
                                    C0T6.A01("HeroServicePlayer.selectAudioRole", -5472484);
                                    try {
                                        C118845ii.A0M(c118845iiA0420, "selectAudioRole");
                                        C118845ii.A0D(c118845iiA0420.A0B, c118845iiA0420, numValueOf2, 47);
                                        C0T6.A00(595802859);
                                    } catch (Throwable th44) {
                                        C0T6.A00(-1484675321);
                                        throw th44;
                                    }
                                }
                                C0T6.A00(-914643740);
                                return true;
                            } catch (Throwable th45) {
                                C0T6.A00(-1836227910);
                                throw th45;
                            }
                        } catch (RemoteException e35) {
                            e = e35;
                            c118835ih = c50950OhW37.A0E;
                            str = "Error occurs while selectAudioRole";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case 47:
                        C50950OhW c50950OhW38 = this.A0H;
                        boolean zBooleanValue12 = ((Boolean) message.obj).booleanValue();
                        C118835ih c118835ih35 = c50950OhW38.A0E;
                        if (!c118835ih35.A0W()) {
                            A08(c118835ih35, "Before enableAudioTrack(), service player was evicted. Skip it");
                            return true;
                        }
                        C115635cD c115635cDA0027 = C50950OhW.A00(c50950OhW38);
                        long j30 = c118835ih35.A0W;
                        C0T6.A01("HeroManager.enableAudioTrack", 1552581764);
                        try {
                            Long lValueOf7 = Long.valueOf(j30);
                            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue12);
                            C118845ii c118845iiA0421 = C115635cD.A04(c115635cDA0027, "id [%d]: enable audio track %b", new Object[]{lValueOf7, boolValueOf4}, j30);
                            if (c118845iiA0421 != null) {
                                C0T6.A01("HeroServicePlayer.enableAudioTrack", -1882885994);
                                try {
                                    C118845ii.A0M(c118845iiA0421, "Enable Audio Track");
                                    C118845ii.A0D(c118845iiA0421.A0B, c118845iiA0421, boolValueOf4, 49);
                                    C0T6.A00(-550048679);
                                } catch (Throwable th46) {
                                    C0T6.A00(1879605346);
                                    throw th46;
                                }
                            }
                            C0T6.A00(-1428594061);
                            return true;
                        } catch (Throwable th47) {
                            th = th47;
                            i3 = -421112771;
                            C0T6.A00(i3);
                            throw th;
                        }
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                        Object[] objArr17 = (Object[]) message.obj;
                        C50950OhW c50950OhW39 = this.A0H;
                        long jLongValue4 = ((Number) objArr17[0]).longValue();
                        Object obj7 = objArr17[1];
                        try {
                            C118835ih c118835ih36 = c50950OhW39.A0E;
                            if (!c118835ih36.A0W()) {
                                A08(c118835ih36, "Before schedulePlaybackPosition(), service player was evicted. Skip it");
                                return true;
                            }
                            C115635cD c115635cDA0028 = C50950OhW.A00(c50950OhW39);
                            long j31 = c118835ih36.A0W;
                            C0T6.A01("HeroManager.schedulePlaybackPosition", -533924381);
                            try {
                                C118845ii c118845iiA0422 = C115635cD.A04(c115635cDA0028, "id [%d]: schedulePlaybackPosition", new Object[]{Long.valueOf(j31)}, j31);
                                if (c118845iiA0422 != null) {
                                    C0T6.A01("HeroServicePlayer.schedulePlaybackPosition", 100160963);
                                    try {
                                        C118845ii.A0M(c118845iiA0422, "schedulePlaybackPosition");
                                        C118845ii.A0D(c118845iiA0422.A0B, c118845iiA0422, new Object[]{Long.valueOf(jLongValue4), obj7}, 50);
                                        C0T6.A00(1835238664);
                                    } catch (Throwable th48) {
                                        C0T6.A00(1322339772);
                                        throw th48;
                                    }
                                }
                                C0T6.A00(1923028066);
                                return true;
                            } catch (Throwable th49) {
                                C0T6.A00(-1060354317);
                                throw th49;
                            }
                        } catch (RemoteException e36) {
                            e = e36;
                            c118835ih = c50950OhW39.A0E;
                            str = "Error occurs while schedulePlaybackPosition";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case 49:
                        Object[] objArr18 = (Object[]) message.obj;
                        Object obj8 = objArr18[0];
                        Object obj9 = objArr18[1];
                        C50950OhW c50950OhW40 = this.A0H;
                        C118835ih c118835ih37 = c50950OhW40.A0E;
                        if (!c118835ih37.A0W()) {
                            A08(c118835ih37, "Before handleExternalError(), service player was evicted. Skip it");
                            return true;
                        }
                        C115635cD c115635cDA0029 = C50950OhW.A00(c50950OhW40);
                        long j32 = c118835ih37.A0W;
                        C0T6.A01("HeroManager.handleExternalError", -1310749305);
                        try {
                            C118845ii c118845iiA0423 = C115635cD.A04(c115635cDA0029, "id [%d]: handleExternalError", new Object[]{Long.valueOf(j32)}, j32);
                            if (c118845iiA0423 == null) {
                                i2 = -59365845;
                            } else {
                                C0T6.A01("HeroServicePlayer.handleExternalError", 1505335602);
                                try {
                                    C118845ii.A0M(c118845iiA0423, "handleExternalError");
                                    C118845ii.A0D(c118845iiA0423.A0B, c118845iiA0423, new Object[]{obj8, obj9}, 51);
                                    C0T6.A00(2136483629);
                                    i2 = 1177322939;
                                } catch (Throwable th50) {
                                    C0T6.A00(-1083805346);
                                    throw th50;
                                }
                            }
                            C0T6.A00(i2);
                            return true;
                        } catch (Throwable th51) {
                            th = th51;
                            i = -1353944669;
                            C0T6.A00(i);
                            throw th;
                        }
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                        Object obj10 = message.obj;
                        C50950OhW c50950OhW41 = this.A0H;
                        try {
                            C118835ih c118835ih38 = c50950OhW41.A0E;
                            if (!c118835ih38.A0W()) {
                                A08(c118835ih38, "Before setImageOutput(), service player was evicted. Skip it");
                                return true;
                            }
                            C115635cD c115635cDA0030 = C50950OhW.A00(c50950OhW41);
                            long j33 = c118835ih38.A0W;
                            C0T6.A01("HeroManager.setImageOutput", 1802900398);
                            try {
                                C118845ii c118845iiA0424 = C115635cD.A04(c115635cDA0030, "id [%d]: setImageOutput", new Object[]{Long.valueOf(j33)}, j33);
                                if (c118845iiA0424 != null) {
                                    C0T6.A01("HeroServicePlayer.setImageOutput", 1280638298);
                                    try {
                                        C118845ii.A0M(c118845iiA0424, "setImageOutput");
                                        C118845ii.A0D(c118845iiA0424.A0B, c118845iiA0424, obj10, 52);
                                        C0T6.A00(1212702476);
                                    } catch (Throwable th52) {
                                        C0T6.A00(143595956);
                                        throw th52;
                                    }
                                }
                                C0T6.A00(-454206071);
                                return true;
                            } catch (Throwable th53) {
                                C0T6.A00(-2101672270);
                                throw th53;
                            }
                        } catch (RemoteException e37) {
                            e = e37;
                            c118835ih = c50950OhW41.A0E;
                            str = "Error occurs while setImageOutput";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                    case 51:
                        C50950OhW c50950OhW42 = this.A0H;
                        boolean zBooleanValue13 = ((Boolean) message.obj).booleanValue();
                        try {
                            C118835ih c118835ih39 = c50950OhW42.A0E;
                            if (!c118835ih39.A0W()) {
                                A08(c118835ih39, "Before setScrubbingModeEnabled(), service player was evicted. Lazy recover at next play()");
                                return true;
                            }
                            C115635cD c115635cDA0031 = C50950OhW.A00(c50950OhW42);
                            long j34 = c118835ih39.A0W;
                            C0T6.A01("HeroManager.setScrubbingModeEnabled", 1845783740);
                            try {
                                Long lValueOf8 = Long.valueOf(j34);
                                Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue13);
                                C118845ii c118845iiA0425 = C115635cD.A04(c115635cDA0031, "id [%d]: setScrubbingModeEnabled %s", new Object[]{lValueOf8, boolValueOf5}, j34);
                                if (c118845iiA0425 != null) {
                                    C0T6.A01("HeroServicePlayer.setScrubbingModeEnabled", -639379006);
                                    try {
                                        C118845ii.A0M(c118845iiA0425, "Set scrubbing mode enabled");
                                        C118845ii.A0D(c118845iiA0425.A0B, c118845iiA0425, boolValueOf5, 58);
                                        C0T6.A00(-2056076196);
                                    } catch (Throwable th54) {
                                        C0T6.A00(580846804);
                                        throw th54;
                                    }
                                }
                                C0T6.A00(-2136878574);
                                return true;
                            } catch (Throwable th55) {
                                C0T6.A00(-346199175);
                                throw th55;
                            }
                        } catch (Exception e38) {
                            e = e38;
                            c118835ih = c50950OhW42.A0E;
                            str = "Error occurs while setting scrubbing mode";
                            A09(c118835ih, str, e, new Object[0]);
                            return true;
                        }
                }
            } catch (RemoteException e39) {
                e = e39;
                c118835ih = 3.A0E;
                str = "Error occurs while set video track visibilty";
            }
        } catch (RemoteException e40) {
            e = e40;
            c118835ih = r6.A0E;
            str = "Error occurs while selectAudioLangRole";
        }
    }
}
