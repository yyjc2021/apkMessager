package p000X;

import android.os.RemoteException;
import android.os.SystemClock;
import android.view.Surface;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.OhW */
/* loaded from: classes10.dex */
public final class C50950OhW {
    public int A00;
    public int A01;
    public long A04;
    public long A05;
    public Surface A06;
    public C132016Je A07;
    public C115635cD A08;
    public boolean A09;
    public boolean A0A;
    public volatile Surface A0B;
    public volatile boolean A0C;
    public volatile boolean A0D;
    public final /* synthetic */ C118835ih A0E;
    public int A03 = -1;
    public int A02 = -1;

    public C50950OhW(C118835ih c118835ih) {
        this.A0E = c118835ih;
    }

    public static C115635cD A00(C50950OhW c50950OhW) {
        C115635cD c115635cD = c50950OhW.A08;
        if (c115635cD != null) {
            return c115635cD;
        }
        throw new RemoteException("No service api available");
    }

    public static String A01(C50950OhW c50950OhW) {
        C131986Jb c131986Jb;
        C132016Je c132016Je = c50950OhW.A07;
        if (c132016Je == null || (c131986Jb = c132016Je.A0R) == null) {
            return null;
        }
        return c131986Jb.A0K;
    }

    public static void A02(C50950OhW c50950OhW) {
        int i;
        String str;
        C118835ih c118835ih = c50950OhW.A0E;
        AtomicLong atomicLong = C118835ih.A0h;
        C115635cD c115635cDA00 = c118835ih.A06.A00();
        c50950OhW.A08 = c115635cDA00;
        if (c50950OhW.A07 != null) {
            try {
                long jA0D = c115635cDA00.A0D(EnumC132056Jj.IN_PLAY, c50950OhW.A07, c118835ih.A07, c118835ih.A0W);
                if (jA0D != c118835ih.A0W) {
                    c118835ih.A0V = 0;
                    c50950OhW.A06 = null;
                    if (!c118835ih.A08.reassignWarmedVideoId) {
                        c118835ih.A0a = null;
                    }
                }
                c118835ih.A0W = jA0D;
                long[] jArr = c118835ih.A0Q;
                jArr[1] = jArr[0];
                jArr[0] = c118835ih.A0W;
            } catch (IllegalStateException | NullPointerException e) {
                String strA00 = AbstractC165597oP.A00(315);
                if (c118835ih.A08.enableLogExceptionMessageOnError) {
                    strA00 = AnonymousClass001.A0Z(e, "Error occurs while creating player with exception ", AnonymousClass001.A0k());
                }
                C118835ih.A06(c118835ih, EnumC51000OiK.A0I, EnumC51121OkR.A0T, strA00, c50950OhW.A07.A0Z, e);
                c118835ih.A0W = 0L;
                throw new RemoteException(AbstractC10760Rg.A1C("Failed ensure service player, ", e));
            }
        }
        if (c50950OhW.A0B != null && c50950OhW.A0B != c50950OhW.A06) {
            if (c50950OhW.A08.A0O(c50950OhW.A0B, c50950OhW.A03, c50950OhW.A02, c118835ih.A0W)) {
                c50950OhW.A06 = c50950OhW.A0B;
            }
        }
        C132016Je c132016Je = c50950OhW.A07;
        if (c132016Je != null) {
            if (c50950OhW.A04 > 0) {
                if (c132016Je.A01()) {
                    c50950OhW.A08.A0M(c118835ih.A0W, c50950OhW.A05);
                } else {
                    long jIncrementAndGet = C118835ih.A0h.incrementAndGet();
                    if (c50950OhW.A08.A0Q("", c118835ih.A0W, c50950OhW.A04, jIncrementAndGet, false, false)) {
                        c118835ih.A0X = c50950OhW.A04;
                        c118835ih.A0Y = jIncrementAndGet;
                        c118835ih.A0Z = SystemClock.elapsedRealtime();
                    } else {
                        c118835ih.A0Y = 0L;
                    }
                }
                c50950OhW.A04 = 0L;
                c50950OhW.A05 = 0L;
            } else {
                if (c50950OhW.A01 > 0) {
                    long jIncrementAndGet2 = C118835ih.A0h.incrementAndGet();
                    if (c50950OhW.A08.A0Q("", c118835ih.A0W, c50950OhW.A01, jIncrementAndGet2, false, false)) {
                        c118835ih.A0X = c50950OhW.A01;
                        c118835ih.A0Y = jIncrementAndGet2;
                        c118835ih.A0Z = SystemClock.elapsedRealtime();
                    } else {
                        c118835ih.A0Y = 0L;
                    }
                }
                if (c50950OhW.A00 > 0) {
                    c50950OhW.A08.A0M(c118835ih.A0W, c50950OhW.A00);
                }
            }
            C115635cD c115635cD = c50950OhW.A08;
            long j = c118835ih.A0W;
            C132016Je c132016Je2 = c50950OhW.A07;
            boolean zA1X = AbstractC50864Ofz.A1X(c50950OhW.A0A ? 1 : 0);
            float f = c132016Je2.A01;
            if (f <= 0.0f) {
                f = c118835ih.A0U;
            }
            boolean zA1X2 = AbstractC50864Ofz.A1X(c118835ih.A0b ? 1 : 0);
            C0T6.A01("HeroManager.prepareAndMayPlay", -1150656529);
            try {
                AbstractC116665e2.A02("id [%d]: prepareAndMayPlay, shouldPlay=%b, videoSource=%s", Long.valueOf(j), Boolean.valueOf(zA1X), c132016Je2.A0R);
                C118845ii c118845iiA00 = c115635cD.A0g.A00(j);
                if (c118845iiA00 == null) {
                    i = 27716639;
                } else {
                    boolean zCompareAndSet = zA1X ? c115635cD.A0W.compareAndSet(true, false) : false;
                    C0T6.A01("HeroServicePlayer.prepareAndMayPlay", -1115378532);
                    try {
                        c118845iiA00.A0e(f);
                        c118845iiA00.A0h(c132016Je2);
                        c118845iiA00.A0k(zA1X2);
                        if (zA1X) {
                            c118845iiA00.A0f(-1L, zCompareAndSet);
                        } else {
                            c118845iiA00.A0j(false);
                        }
                        C0T6.A00(-2018308221);
                        C131986Jb c131986Jb = c132016Je2.A0R;
                        if (c131986Jb != null && (str = c131986Jb.A0K) != null) {
                            HeroPlayerSetting heroPlayerSetting = c115635cD.A0M;
                            if (heroPlayerSetting.enableCancelPrefetchInQueuePrepare) {
                                c115635cD.A0K(str, AbstractC50917Ogz.A00(C0RG.A1G), false);
                            }
                            if (heroPlayerSetting.enableBoostOngoingPrefetchPriorityPrepare) {
                                C115635cD.A0A(c115635cD, str);
                            }
                        }
                        i = 1327033229;
                    } catch (Throwable th) {
                        C0T6.A00(1858523531);
                        throw th;
                    }
                }
                C0T6.A00(i);
            } catch (Throwable th2) {
                C0T6.A00(-933802250);
                throw th2;
            }
        }
        c50950OhW.A09 = false;
    }

    public static void A03(C50950OhW c50950OhW) {
        C118835ih c118835ih = c50950OhW.A0E;
        AtomicLong atomicLong = C118835ih.A0h;
        synchronized (c118835ih.A0L) {
            C50914Ogu c50914Ogu = c118835ih.A02;
            if (c50914Ogu != null) {
                long jA0E = c118835ih.A0E();
                String strA02 = c50914Ogu.A07;
                if (strA02 == null) {
                    strA02 = C50914Ogu.A02(c50914Ogu);
                }
                C50915Ogv c50915Ogv = c50914Ogu.A0D;
                C50915Ogv.A00(EnumC51012OiW.A0L, c50915Ogv, strA02);
                C50915Ogv.A01(c50915Ogv, strA02);
                c50914Ogu.A07 = null;
                C50974Ohu c50974OhuA00 = c50914Ogu.A0C.A00(c50914Ogu.A02, strA02);
                if (c50974OhuA00 != null) {
                    C6JP c6jpBDK = c50914Ogu.A0B.BDK();
                    C115415bo c115415bo = c50914Ogu.A0E;
                    if (c115415bo.gen.enable_dropped_frames_metadata && c6jpBDK != null) {
                        C50914Ogu.A05(c50914Ogu);
                        c50914Ogu.A0K(C7V9.A00(c6jpBDK));
                    }
                    C50974Ohu.A01(null, c50974OhuA00, c6jpBDK != null ? c6jpBDK.A0X : null, null, null, c115415bo.mEnableResetEvent ? "reset" : "requested_pause", strA02, null, jA0E, c50914Ogu.A01, SystemClock.elapsedRealtime(), false);
                }
            }
        }
        try {
            try {
                if (c118835ih.A0W()) {
                    C115635cD c115635cDA00 = A00(c50950OhW);
                    long j = c118835ih.A0W;
                    C0T6.A01("HeroManager.reset", 1274503794);
                    try {
                        AbstractC116665e2.A02("id [%d]: reset", Long.valueOf(j));
                        C118845ii c118845iiA00 = c115635cDA00.A0g.A00(j);
                        if (c118845iiA00 == null) {
                            C0T6.A00(-1670584120);
                            C118835ih.A0A(c118835ih, "When reset(), service player is noticed to be evicted earlier. Lazy recover at next play()", new Object[0]);
                            A06(c50950OhW, true);
                        } else {
                            c118845iiA00.A0c();
                            C0T6.A00(238475109);
                        }
                    } catch (Throwable th) {
                        C0T6.A00(-315098791);
                        throw th;
                    }
                } else {
                    C118835ih.A0A(c118835ih, "Before reset(), service player was evicted. Lazy recover at next play()", new Object[0]);
                }
                c118835ih.A03.Bh5(AbstractC165617oR.A0v(c118835ih), c118835ih.A0W, String.valueOf(A01(c50950OhW)));
            } catch (RemoteException e) {
                C118835ih.A09(c118835ih, AbstractC93724aA.A00(655), e, new Object[0]);
            }
        } finally {
            A04(c50950OhW);
        }
    }

    public static void A04(C50950OhW c50950OhW) {
        c50950OhW.A0A = false;
        c50950OhW.A0D = false;
        c50950OhW.A0C = false;
        c50950OhW.A01 = 0;
        c50950OhW.A00 = 0;
        c50950OhW.A07 = null;
        C118835ih c118835ih = c50950OhW.A0E;
        AtomicLong atomicLong = C118835ih.A0h;
        c118835ih.A0T = 1.0f;
        c50950OhW.A04 = 0L;
        c50950OhW.A05 = 0L;
        c118835ih.A0Y = 0L;
        c118835ih.A0b = false;
        c118835ih.A0P.set(new C6JP());
        c118835ih.A0O.set(C6JQ.A0D);
        List list = c118835ih.A0M;
        synchronized (list) {
            list.clear();
            c118835ih.A00 = -1L;
        }
    }

    public static void A05(C50950OhW c50950OhW, C6JP c6jp) {
        boolean z;
        C118835ih c118835ih = c50950OhW.A0E;
        AtomicLong atomicLong = C118835ih.A0h;
        AtomicReference atomicReference = c118835ih.A0P;
        synchronized (atomicReference) {
            if (((C6JP) atomicReference.get()).A0P <= c6jp.A0P) {
                atomicReference.set(c6jp);
                if (c118835ih.A08.gen.enable_sync_player_state_api) {
                    c118835ih.A0G.A03();
                }
                if (c6jp.A0J >= c118835ih.A0Y) {
                    z = c6jp.A0k ? false : true;
                }
                c118835ih.A0c = z;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(C50950OhW c50950OhW, boolean z) {
        C118835ih c118835ih = c50950OhW.A0E;
        AtomicLong atomicLong = C118835ih.A0h;
        c118835ih.A0Y = 0L;
        long[] jArr = c118835ih.A0Q;
        jArr[1] = 0;
        jArr[0] = 0;
        boolean z2 = c50950OhW.A0D;
        HeroPlayerSetting heroPlayerSetting = c118835ih.A08;
        C115445br c115445br = heroPlayerSetting.gen;
        if (!c115445br.eager_player_recover_when_evicted || !z2) {
            if (c115445br.eager_recover_player_while_playing) {
                AtomicReference atomicReference = c118835ih.A0P;
                if (atomicReference.get() != null && ((C6JP) atomicReference.get()).A0k) {
                    if (z) {
                        try {
                            A02(c50950OhW);
                            return;
                        } catch (RemoteException e) {
                            C118835ih.A09(c118835ih, "Error occurs while ensureAndRecoverServicePlayer in handleServicePlayerRelease", e, new Object[0]);
                            return;
                        }
                    }
                }
            }
        }
        if (heroPlayerSetting.enableEvictedReleaseCallback && z) {
            c118835ih.A0I.C6f();
        }
        if (c118835ih.A0W()) {
            c118835ih.A0W = 0L;
            c50950OhW.A06 = null;
            if (z && AbstractC50864Ofz.A0d(c118835ih).A0k && heroPlayerSetting.gen.enable_evicted_while_playing_logging) {
                C118835ih.A05(c118835ih, EnumC51000OiK.A13, EnumC51121OkR.A0W, "evicted while playing");
            }
            c118835ih.A03.BhH(AbstractC165617oR.A0v(c118835ih), c118835ih.A0W, String.valueOf(A01(c50950OhW)));
        }
    }
}
