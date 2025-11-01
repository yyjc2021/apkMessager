package p000X;

import android.os.SystemClock;
import android.util.Pair;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.TreeMap;

/* renamed from: X.6Mg */
/* loaded from: classes4.dex */
public final class C132796Mg implements InterfaceC55897Rrz {
    public static C132086Jm A0c;
    public double A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public C5Jz A0D;
    public C6JQ A0E;
    public C6JP A0F;
    public UBU A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public final float A0N;
    public final InterfaceC55707Rn8 A0O;
    public final C132126Jq A0P;
    public final C132136Jr A0Q;
    public final C132806Mh A0R;
    public final QKY A0S;
    public final C115875cf A0T;
    public final C132176Jv A0U;
    public final C116755eB A0V;
    public final HeroPlayerSetting A0W;
    public final Deque A0X;
    public final TreeMap A0Y;
    public final C132106Jo A0Z;
    public final C132016Je A0a;
    public final boolean A0b;

    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C132796Mg(InterfaceC55707Rn8 interfaceC55707Rn8, C132126Jq c132126Jq, C132136Jr c132136Jr, C132106Jo c132106Jo, C132016Je c132016Je, C115875cf c115875cf, C132086Jm c132086Jm, C132176Jv c132176Jv, C116755eB c116755eB, HeroPlayerSetting heroPlayerSetting) {
        boolean z;
        String str;
        C24750yX.A0G(c116755eB, 2);
        C24750yX.A0G(c132106Jo, 3);
        C24750yX.A0G(c132086Jm, 8);
        C24750yX.A0G(c132176Jv, 9);
        C24750yX.A0G(interfaceC55707Rn8, 10);
        this.A0W = heroPlayerSetting;
        this.A0V = c116755eB;
        this.A0Z = c132106Jo;
        this.A0a = c132016Je;
        this.A0Q = c132136Jr;
        this.A0P = c132126Jq;
        this.A0T = c115875cf;
        this.A0U = c132176Jv;
        this.A0O = interfaceC55707Rn8;
        this.A0Y = new TreeMap();
        this.A0X = new ArrayDeque();
        this.A08 = -9223372036854775807L;
        this.A06 = -9223372036854775807L;
        this.A07 = -9223372036854775807L;
        this.A09 = -9223372036854775807L;
        this.A0A = -9223372036854775807L;
        this.A0B = -9223372036854775807L;
        this.A01 = 1.0f;
        A0c = c132086Jm;
        String str2 = heroPlayerSetting.liveLatencyManagerPlayerFormat;
        C24750yX.A0B(str2);
        if (str2.length() == 0 || (str = c132016Je.A0X) == null || str.length() == 0) {
            z = true;
        } else {
            String str3 = heroPlayerSetting.liveLatencyManagerPlayerFormat;
            C24750yX.A0B(str3);
            String str4 = c132016Je.A0X;
            C24750yX.A0B(str4);
            boolean zA0V = AbstractC18130li.A0V(str3, str4, false);
            z = false;
            if (zA0V) {
            }
        }
        this.A0J = z;
        boolean z2 = heroPlayerSetting.enableLiveLatencyManager && c132016Je.A01();
        this.A0b = z2;
        C132806Mh c132806Mh = new C132806Mh(c132016Je, c115875cf, heroPlayerSetting);
        this.A0R = c132806Mh;
        C132176Jv c132176Jv2 = this.A0U;
        C115525c0 c115525c0A01 = C132176Jv.A01(c132176Jv2.A06, c132176Jv2);
        boolean z3 = c115525c0A01.useSimpleSpeedController;
        boolean z4 = c115525c0A01.enableLiveBufferMeter;
        this.A00 = c115525c0A01.minTimeBetweenSpeedChangesMs;
        this.A02 = c115525c0A01.maxTimeBetweenSpeedChangesMs;
        this.A0S = z4 ? new QKY(c132806Mh, heroPlayerSetting) : null;
        this.A0G = z3 ? new C159257dL() : new C132836Mk(heroPlayerSetting);
        c132136Jr.A00 = new Object() { // from class: X.6Ml
            public C132846Ml() {
            }
        };
        c132136Jr.A01 = new C132856Mm(this);
        if (heroPlayerSetting.enableDynamicDiscontinuityDistance && z2) {
            this.A0Q.A02.set(4000L);
        }
        this.A0N = Math.max(heroPlayerSetting.expBackOffSpeedUp, 1.0f);
        A03(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00(EnumC132816Mi enumC132816Mi, C132796Mg c132796Mg, Integer num) {
        boolean z;
        C132806Mh c132806Mh = c132796Mg.A0R;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = -9223372036854775807L;
        if (c132806Mh.A03.enableSuspensionAfterBroadcasterStall) {
            long j2 = c132806Mh.A00;
            if (j2 == -9223372036854775807L || jElapsedRealtime - j2 >= 3600000) {
                Iterator it = ((List) c132806Mh.A06.get(enumC132816Mi)).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C132826Mj c132826Mj = (C132826Mj) it.next();
                    if (c132826Mj.A02.equals(num)) {
                        j = c132826Mj.A00;
                        if (j != -9223372036854775807L) {
                        }
                    }
                }
                z = false;
            } else {
                j = -1;
            }
            z = true;
        }
        AbstractC116205dI.A05(z);
        return (int) j;
    }

    public static final void A01(C6JP c6jp, EnumC132816Mi enumC132816Mi, C132796Mg c132796Mg, int i, int i2) {
        boolean z;
        C132176Jv c132176Jv = c132796Mg.A0U;
        if (C132176Jv.A01(c132176Jv.A06, c132176Jv).enableLatencyManagerRateLimiting) {
            C132126Jq c132126Jq = c132796Mg.A0P;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (c132126Jq) {
                C132126Jq.A00(c132126Jq, jElapsedRealtime);
                z = c132126Jq.A00.size() < 1;
            }
            if (!z) {
                return;
            }
        }
        String str = c132796Mg.A0T.A03.A01;
        if (str == null) {
            str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        if (AbstractC18130li.A0V("EXCELLENT", str, false)) {
            QKY qky = c132796Mg.A0S;
            if (qky == null || (qky.A05.size() == 400 && qky.A00 <= qky.A04)) {
                HeroPlayerSetting heroPlayerSetting = c132796Mg.A0W;
                if ((heroPlayerSetting.enableLiveBWEstimation && !A06(c132796Mg, 0.35f)) || i == -1 || i2 == -1) {
                    return;
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                long j = c6jp.A0B;
                if (j > 0) {
                    long j2 = c6jp.A0F;
                    if (j2 > 0) {
                        long j3 = j2 - j;
                        C116755eB c116755eB = c132796Mg.A0V;
                        long jBKN = c116755eB.A03.BKN();
                        boolean zA1T = C18O.A1T((Math.abs(j3 - jBKN) > 1000L ? 1 : (Math.abs(j3 - jBKN) == 1000L ? 0 : -1)));
                        long j4 = i;
                        if (j3 <= j4 || jBKN <= j4 || zA1T) {
                            return;
                        }
                        long j5 = i2;
                        AbstractC103564sq.A03("LiveLatencyManager", "Jump by trimming buffer: action type: %s, bufferedDurationMs: %s, threshold: %s, target: %s", enumC132816Mi, Long.valueOf(jBKN), Integer.valueOf(i), Integer.valueOf(i2));
                        c116755eB.A03.D4R(new C116795eF(1000000L, 1000000L));
                        c116755eB.A03.CuY(j2 - j5);
                        c132796Mg.A0K = true;
                        if (C132176Jv.A01(c132176Jv.A06, c132176Jv).enableLatencyManagerRateLimiting) {
                            C132126Jq c132126Jq2 = c132796Mg.A0P;
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                            synchronized (c132126Jq2) {
                                C132126Jq.A00(c132126Jq2, jElapsedRealtime3);
                                Queue queue = c132126Jq2.A00;
                                if (queue.size() < 1) {
                                    queue.offer(Long.valueOf(jElapsedRealtime3));
                                }
                            }
                        }
                        c132796Mg.A0I = true;
                        if (enumC132816Mi != EnumC132816Mi.A02) {
                            c132796Mg.A0R.A05.add(Pair.create(enumC132816Mi, Long.valueOf(jElapsedRealtime2)));
                        }
                        String string = enumC132816Mi.toString();
                        C6JQ c6jq = c132796Mg.A0E;
                        long j6 = c6jq != null ? c6jq.A02 : -9223372036854775807L;
                        C6JP c6jp2 = c132796Mg.A0F;
                        if (c6jp2 != null && heroPlayerSetting.logLatencyEvents) {
                            C132086Jm c132086Jm = A0c;
                            if (c132086Jm == null) {
                                C24750yX.A0O("heroServicePlayerCallbackStatic");
                                throw C0RU.createAndThrow();
                            }
                            c132086Jm.CBO(string, c6jp2.A0B, j5, jBKN, j6);
                        }
                        A02(c132796Mg);
                    }
                }
            }
        }
    }

    public static final void A02(C132796Mg c132796Mg) {
        QKY qky = c132796Mg.A0S;
        if (qky != null) {
            qky.A05.clear();
            qky.A03 = 0L;
            qky.A02 = Integer.MAX_VALUE;
            qky.A01 = Integer.MIN_VALUE;
            AbstractC103564sq.A02("BufferMeter", "Clearing buffer sample queue", C18N.A1Z());
        }
        c132796Mg.A08 = -9223372036854775807L;
        c132796Mg.A06 = -9223372036854775807L;
    }

    public static final void A03(C132796Mg c132796Mg) {
        A02(c132796Mg);
        C132176Jv c132176Jv = c132796Mg.A0U;
        c132796Mg.A0G = C132176Jv.A01(c132176Jv.A06, c132176Jv).useSimpleSpeedController ? new C159257dL() : new C132836Mk(c132796Mg.A0W);
        c132796Mg.A0P.A00.clear();
        c132796Mg.A04 = 0;
        c132796Mg.A03 = 0;
        c132796Mg.A07 = -9223372036854775807L;
        c132796Mg.A0K = false;
        c132796Mg.A0Y.clear();
        c132796Mg.A0X.clear();
        c132796Mg.A0C = SystemClock.elapsedRealtime();
        c132796Mg.A0I = false;
        if (Math.abs(c132796Mg.A01 - 1.0f) >= 1.0E-4f) {
            c132796Mg.A01 = 1.0f;
            c132796Mg.A0V.A0F(1.0f);
        }
        c132796Mg.A0H = false;
        C132806Mh c132806Mh = c132796Mg.A0R;
        SystemClock.elapsedRealtime();
        c132806Mh.A00 = -9223372036854775807L;
        C132806Mh.A00(c132806Mh);
    }

    public static final boolean A04(C132796Mg c132796Mg) {
        int i = c132796Mg.A0a.A0R.A01;
        return i >= 0 && i < c132796Mg.A0W.goodVsrScoreThreshold;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A05(C132796Mg c132796Mg) {
        if (c132796Mg.A0b && c132796Mg.A0U.A06 != EnumC115515by.A04) {
            C6JQ c6jq = c132796Mg.A0E;
            boolean z = c132796Mg.A0W.disableLatencyManagerOnStaticManifest;
            if (z && c132796Mg.A0L && c6jq != null && !c6jq.A0C) {
                c132796Mg.A0L = false;
                A03(c132796Mg);
            } else {
                if (z && c6jq != null && !c6jq.A0C) {
                    return false;
                }
                C132106Jo c132106Jo = c132796Mg.A0Z;
                boolean z2 = c132106Jo.A00;
                if (c132796Mg.A0M && z2) {
                    A03(c132796Mg);
                    AbstractC103564sq.A02("LiveLatencyManager", "Transition from %s to %s", "rewind state", "live");
                }
                c132796Mg.A0M = !z2;
                if (c132796Mg.A0J && c132106Jo.A00) {
                    c132796Mg.A0L = true;
                    return true;
                }
                if (Math.abs(c132796Mg.A01 - 1.0f) >= 1.0E-4f) {
                }
            }
        } else if (Math.abs(c132796Mg.A01 - 1.0f) >= 1.0E-4f) {
            c132796Mg.A01 = 1.0f;
            c132796Mg.A0V.A0F(1.0f);
            return false;
        }
        return false;
    }

    public static final boolean A06(C132796Mg c132796Mg, float f) {
        C132756Mc c132756McBCn;
        C09U c09uA00 = C09T.A00(c132796Mg.A0V.A03.Ai6().A00());
        while (c09uA00.hasNext()) {
            InterfaceC132646Lr interfaceC132646Lr = (InterfaceC132646Lr) c09uA00.next();
            C5Jz c5Jz = c132796Mg.A0D;
            if (c5Jz != null && c5Jz.getBitrateEstimate() != -1 && interfaceC132646Lr != null && (c132756McBCn = interfaceC132646Lr.BCn()) != null && c132756McBCn.A05 != -1) {
                float bitrateEstimate = c5Jz.getBitrateEstimate() * f;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C6M3 c6m3BKd = interfaceC132646Lr.BKd();
                int i = c6m3BKd.A01;
                for (int i2 = 0; i2 < i; i2++) {
                    C132756Mc c132756Mc = c6m3BKd.A04[i2];
                    C24750yX.A0C(c132756Mc);
                    arrayListA0t.add(c132756Mc);
                }
                if (!(arrayListA0t instanceof Collection) || !arrayListA0t.isEmpty()) {
                    Iterator it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                        if (bitrateEstimate < ((C132756Mc) it.next()).A05) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC55897Rrz
    public void BsL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, int i, boolean z) {
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbD(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
        this.A05 = this.A0V.A03.BKN();
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbI(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }
}
