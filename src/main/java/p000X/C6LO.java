package p000X;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

/* renamed from: X.6LO */
/* loaded from: classes4.dex */
public final class C6LO implements InterfaceC165137nQ {
    public C6LQ A00;
    public InterfaceC165017nC A01;
    public InterfaceC165097nK A02;
    public boolean A03;
    public final SparseArray A04;
    public final C132546Lh A05;
    public final C6LS A06;
    public final C6LW A07;
    public final InterfaceC111315Jt A08;

    public C6LO(InterfaceC111315Jt interfaceC111315Jt) {
        if (interfaceC111315Jt == null) {
            AbstractC116205dI.A01(interfaceC111315Jt);
            throw C0RU.createAndThrow();
        }
        this.A08 = interfaceC111315Jt;
        Looper looperMyLooper = Looper.myLooper();
        this.A00 = new C6LQ(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, interfaceC111315Jt, new InterfaceC161717hZ() { // from class: X.6LP
            @Override // p000X.InterfaceC161717hZ
            public final void BUm(C132696Lw c132696Lw, Object obj) {
            }
        });
        C6LS c6ls = new C6LS();
        this.A06 = c6ls;
        this.A07 = new C6LW();
        this.A05 = new C132546Lh(c6ls);
        this.A04 = new SparseArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C6NK A00(Timeline timeline, C132726Lz c132726Lz, int i) {
        boolean z;
        C132726Lz c132726Lz2 = c132726Lz;
        boolean zA0D = timeline.A0D();
        if (zA0D) {
            c132726Lz2 = null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (timeline.equals(this.A01.Ai2())) {
            z = i == this.A01.Ahj();
        }
        long jA0C = 0;
        if (c132726Lz2 == null || !c132726Lz2.A00()) {
            if (z) {
                jA0C = this.A01.AgL();
            } else if (!zA0D) {
                jA0C = Util.A0C(timeline.A0F(this.A07, i, 0L).A02);
            }
        } else if (z && this.A01.AhX() == c132726Lz2.A00 && this.A01.AhY() == c132726Lz2.A01) {
            jA0C = this.A01.Aho();
        }
        return new C6NK(timeline, this.A01.Ai2(), c132726Lz2, this.A05.A00, i, this.A01.Ahj(), jElapsedRealtime, jA0C, this.A01.Aho(), this.A01.BKN());
    }

    public static C6NK A01(C6LO c6lo) {
        return A03(c6lo, c6lo.A05.A00);
    }

    public static C6NK A02(C6LO c6lo) {
        return A03(c6lo, c6lo.A05.A02);
    }

    public static C6NK A03(C6LO c6lo, C132726Lz c132726Lz) {
        Timeline timeline;
        InterfaceC165017nC interfaceC165017nC = c6lo.A01;
        if (interfaceC165017nC == null) {
            AbstractC116205dI.A01(interfaceC165017nC);
            throw C0RU.createAndThrow();
        }
        if (c132726Lz != null && (timeline = (Timeline) c6lo.A05.A04.get(c132726Lz)) != null) {
            return c6lo.A00(timeline, c132726Lz, timeline.A0B(c6lo.A06, c132726Lz.A04).A00);
        }
        int iAhj = c6lo.A01.Ahj();
        Timeline timelineAi2 = c6lo.A01.Ai2();
        if (iAhj >= timelineAi2.A02()) {
            timelineAi2 = Timeline.A00;
        }
        return c6lo.A00(timelineAi2, null, iAhj);
    }

    private C6NK A04(C132726Lz c132726Lz, int i) {
        InterfaceC165017nC interfaceC165017nC = this.A01;
        if (interfaceC165017nC == null) {
            AbstractC116205dI.A01(interfaceC165017nC);
            throw C0RU.createAndThrow();
        }
        if (c132726Lz != null) {
            return this.A05.A04.get(c132726Lz) != null ? A03(this, c132726Lz) : A00(Timeline.A00, c132726Lz, i);
        }
        Timeline timelineAi2 = interfaceC165017nC.Ai2();
        if (i >= timelineAi2.A02()) {
            timelineAi2 = Timeline.A00;
        }
        return A00(timelineAi2, null, i);
    }

    public static final void A05(InterfaceC161707hY interfaceC161707hY, C6NK c6nk, C6LO c6lo, int i) {
        c6lo.A04.put(i, c6nk);
        C6LQ c6lq = c6lo.A00;
        c6lq.A03(interfaceC161707hY, i);
        c6lq.A01();
    }

    @Override // p000X.InterfaceC165137nQ
    public void A6G(InterfaceC55964RtM interfaceC55964RtM) {
        this.A00.A04(interfaceC55964RtM);
    }

    @Override // p000X.InterfaceC165137nQ
    public final void Bmh() {
        if (this.A03) {
            return;
        }
        C6NK c6nkA01 = A01(this);
        this.A03 = true;
        A05(new C50884OgL(c6nkA01, 30), c6nkA01, this, -1);
    }

    @Override // p000X.InterfaceC165137nQ
    public final void Bq4(Exception exc) {
        C6NK c6nkA02 = A02(this);
        A05(new C50949OhV(exc, c6nkA02, 12), c6nkA02, this, 1029);
    }

    @Override // p000X.InterfaceC165137nQ
    public final void Bq6() {
        C6NK c6nkA02 = A02(this);
        A05(new C50884OgL(c6nkA02, 22), c6nkA02, this, 1008);
    }

    @Override // p000X.InterfaceC165137nQ
    public final void Bq8() {
        C6NK c6nkA02 = A02(this);
        A05(new C50884OgL(c6nkA02, 15), c6nkA02, this, 1012);
    }

    @Override // p000X.InterfaceC165137nQ
    public final void BqA(C6P2 c6p2) {
        C6NK c6nkA03 = A03(this, this.A05.A01);
        A05(new C50949OhV(c6p2, c6nkA03, 8), c6nkA03, this, 1013);
    }

    @Override // p000X.InterfaceC165137nQ
    public final void BqB(C6P2 c6p2) {
        C6NK c6nkA02 = A02(this);
        A05(new C50949OhV(c6p2, c6nkA02, 1), c6nkA02, this, 1007);
    }

    @Override // p000X.InterfaceC165137nQ
    public final void BqE(C132756Mc c132756Mc, C53583QPp c53583QPp) {
        C6NK c6nkA02 = A02(this);
        A05(new C51145Okv(c132756Mc, c53583QPp, c6nkA02), c6nkA02, this, 1009);
    }

    @Override // p000X.InterfaceC165137nQ
    public final void BqI() {
        C6NK c6nkA02 = A02(this);
        A05(new C50884OgL(c6nkA02, 20), c6nkA02, this, 1010);
    }

    @Override // p000X.InterfaceC165137nQ
    public final void BqL(Exception exc) {
        C6NK c6nkA02 = A02(this);
        A05(new C50949OhV(exc, c6nkA02, 13), c6nkA02, this, 1014);
    }

    @Override // p000X.InterfaceC165137nQ
    public final void BqS() {
        C6NK c6nkA02 = A02(this);
        A05(new C50884OgL(c6nkA02, 18), c6nkA02, this, 1011);
    }

    @Override // p000X.InterfaceC56027RuY
    public void Bqb(C132686Lv c132686Lv) {
        C6NK c6nkA03 = A03(this, this.A05.A00);
        A05(new C50949OhV(c132686Lv, c6nkA03, 2), c6nkA03, this, 13);
    }

    @Override // p000X.InterfaceC161807hi
    public final void Br3(final long j, final int i) {
        C132546Lh c132546Lh = this.A05;
        final C6NK c6nkA03 = A03(this, c132546Lh.A03.isEmpty() ? null : (C132726Lz) AbstractC53412Zr.A05(c132546Lh.A03));
        A05(new InterfaceC161707hY() { // from class: X.Qye
            @Override // p000X.InterfaceC161707hY
            public final void BUk(Object obj) {
                ((InterfaceC55964RtM) obj).Br2(c6nkA03, i, j);
            }
        }, c6nkA03, this, 1006);
    }

    @Override // p000X.InterfaceC56027RuY
    public void C0Q(C6MT c6mt) {
        C6NK c6nkA01 = A01(this);
        A05(new C50949OhV(c6mt, c6nkA01, 9), c6nkA01, this, 29);
    }

    @Override // p000X.InterfaceC56027RuY
    public void C0W() {
        C6NK c6nkA01 = A01(this);
        A05(new C50884OgL(c6nkA01, 24), c6nkA01, this, 30);
    }

    @Override // p000X.InterfaceC164757mi
    public final void C1q(C6O3 c6o3, C132726Lz c132726Lz, int i) {
        C6NK c6nkA04 = A04(c132726Lz, i);
        A05(new C50949OhV(c6o3, c6nkA04, 6), c6nkA04, this, 1004);
    }

    @Override // p000X.InterfaceC55929Rsf
    public final void C2B(C132726Lz c132726Lz, int i) {
        C6NK c6nkA04 = A04(c132726Lz, i);
        A05(new C50884OgL(c6nkA04, 32), c6nkA04, this, 1023);
    }

    @Override // p000X.InterfaceC55929Rsf
    public final void C2C(C132726Lz c132726Lz, int i) {
        C6NK c6nkA04 = A04(c132726Lz, i);
        A05(new C50884OgL(c6nkA04, 29), c6nkA04, this, 1025);
    }

    @Override // p000X.InterfaceC55929Rsf
    public final void C2D(C132726Lz c132726Lz, int i, int i2) {
        C6NK c6nkA04 = A04(c132726Lz, i);
        A05(new C50884OgL(c6nkA04, 28), c6nkA04, this, 1022);
    }

    @Override // p000X.InterfaceC55929Rsf
    public final void C2E(C132726Lz c132726Lz, Exception exc, int i) {
        C6NK c6nkA04 = A04(c132726Lz, i);
        A05(new C50949OhV(exc, c6nkA04, 10), c6nkA04, this, 1024);
    }

    @Override // p000X.InterfaceC55929Rsf
    public final void C2G(C132726Lz c132726Lz, int i) {
        C6NK c6nkA04 = A04(c132726Lz, i);
        A05(new C50884OgL(c6nkA04, 33), c6nkA04, this, 1027);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CAD() {
        C6NK c6nkA03 = A03(this, this.A05.A00);
        A05(new C50884OgL(c6nkA03, 14), c6nkA03, this, 3);
    }

    @Override // p000X.InterfaceC56027RuY
    public void CAE(boolean z) {
        C6NK c6nkA03 = A03(this, this.A05.A00);
        A05(new C50884OgL(c6nkA03, 21), c6nkA03, this, 7);
    }

    @Override // p000X.InterfaceC164757mi
    public final void CC1(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i) {
        C6NK c6nkA04 = A04(c132726Lz, i);
        A05(new C51145Okv(c6nkA04, c6o1, c6o3, 0), c6nkA04, this, 1002);
    }

    @Override // p000X.InterfaceC164757mi
    public final void CC7(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i) {
        C6NK c6nkA04 = A04(c132726Lz, i);
        A05(new C51145Okv(c6nkA04, c6o1, c6o3, 1), c6nkA04, this, 1001);
    }

    @Override // p000X.InterfaceC164757mi
    public final void CCD(final C6O1 c6o1, final C6O3 c6o3, C132726Lz c132726Lz, final IOException iOException, int i, boolean z) {
        final C6NK c6nkA04 = A04(c132726Lz, i);
        A05(new InterfaceC161707hY() { // from class: X.Qyf
            @Override // p000X.InterfaceC161707hY
            public final void BUk(Object obj) {
                ((InterfaceC55964RtM) obj).CCH(c6o3, iOException);
            }
        }, c6nkA04, this, 1003);
    }

    @Override // p000X.InterfaceC164757mi
    public /* synthetic */ void CCe(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i) {
    }

    @Override // p000X.InterfaceC164757mi
    public final void CCf(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i, int i2) {
        C6NK c6nkA04 = A04(c132726Lz, i);
        A05(new C51145Okv(c6nkA04, c6o1, c6o3, 3), c6nkA04, this, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CEH(C6LV c6lv) {
        C6NK c6nkA03 = A03(this, this.A05.A00);
        A05(new C50949OhV(c6lv, c6nkA03, 3), c6nkA03, this, 1);
    }

    @Override // p000X.InterfaceC56027RuY
    public void CEL(C132526Lf c132526Lf) {
        C6NK c6nkA03 = A03(this, this.A05.A00);
        A05(new C50949OhV(c132526Lf, c6nkA03, 14), c6nkA03, this, 14);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CKO() {
        C6NK c6nkA03 = A03(this, this.A05.A00);
        A05(new C50884OgL(c6nkA03, 25), c6nkA03, this, 5);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CKc(C6K1 c6k1) {
        C6NK c6nkA01 = A01(this);
        A05(new C50949OhV(c6k1, c6nkA01, 0), c6nkA01, this, 12);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CKp(int i) {
        C6NK c6nkA03 = A03(this, this.A05.A00);
        A05(new C50884OgL(c6nkA03, 27), c6nkA03, this, 4);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CKs() {
        C6NK c6nkA01 = A01(this);
        A05(new C50884OgL(c6nkA01, 23), c6nkA01, this, 6);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CKv(C52294Pk8 c52294Pk8) {
        C132726Lz c132726Lz;
        C6NK c6nkA01 = (!(c52294Pk8 instanceof Ot0) || (c132726Lz = ((Ot0) c52294Pk8).mediaPeriodId) == null) ? A01(this) : A03(this, c132726Lz);
        A05(new C50949OhV(c52294Pk8, c6nkA01, 7), c6nkA01, this, 10);
    }

    @Override // p000X.InterfaceC56027RuY
    public void CKy(C52294Pk8 c52294Pk8) {
        C132726Lz c132726Lz;
        C6NK c6nkA01 = (!(c52294Pk8 instanceof Ot0) || (c132726Lz = ((Ot0) c52294Pk8).mediaPeriodId) == null) ? A01(this) : A03(this, c132726Lz);
        A05(new C50949OhV(c52294Pk8, c6nkA01, 5), c6nkA01, this, 10);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CL2(boolean z, int i) {
        C6NK c6nkA03 = A03(this, this.A05.A00);
        A05(new C50884OgL(c6nkA03, 19), c6nkA03, this, -1);
    }

    @Override // p000X.InterfaceC56027RuY
    public void CLE(int i) {
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CLF(final C7TR c7tr, final C7TR c7tr2, final int i) {
        if (i == 1) {
            this.A03 = false;
        }
        C132546Lh c132546Lh = this.A05;
        InterfaceC165017nC interfaceC165017nC = this.A01;
        AbstractC116205dI.A01(interfaceC165017nC);
        ImmutableList immutableList = c132546Lh.A03;
        C132726Lz c132726LzA00 = C132546Lh.A00(interfaceC165017nC, c132546Lh.A05, c132546Lh.A01, immutableList);
        c132546Lh.A00 = c132726LzA00;
        final C6NK c6nkA03 = A03(this, c132726LzA00);
        A05(new InterfaceC161707hY() { // from class: X.Qyg
            @Override // p000X.InterfaceC161707hY
            public final void BUk(Object obj) {
                InterfaceC55964RtM interfaceC55964RtM = (InterfaceC55964RtM) obj;
                interfaceC55964RtM.CLG(c7tr, i);
            }
        }, c6nkA03, this, 11);
    }

    @Override // p000X.InterfaceC165137nQ
    public void CPJ() {
        C6NK c6nkA03 = A03(this, this.A05.A02);
        A05(new C50884OgL(c6nkA03, 26), c6nkA03, this, 1033);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CPK() {
        C6NK c6nkA01 = A01(this);
        A05(new C50884OgL(c6nkA01, 31), c6nkA01, this, 8);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CUp() {
        C6NK c6nkA02 = A02(this);
        A05(new C50884OgL(c6nkA02, 17), c6nkA02, this, 23);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CYl() {
        C6NK c6nkA02 = A02(this);
        A05(new C50884OgL(c6nkA02, 34), c6nkA02, this, 24);
    }

    @Override // p000X.InterfaceC56027RuY
    public final void CaB(Timeline timeline) {
        C132546Lh c132546Lh = this.A05;
        InterfaceC165017nC interfaceC165017nC = this.A01;
        if (interfaceC165017nC == null) {
            AbstractC116205dI.A01(interfaceC165017nC);
            throw C0RU.createAndThrow();
        }
        ImmutableList immutableList = c132546Lh.A03;
        c132546Lh.A00 = C132546Lh.A00(interfaceC165017nC, c132546Lh.A05, c132546Lh.A01, immutableList);
        C132546Lh.A01(interfaceC165017nC.Ai2(), c132546Lh);
        C6NK c6nkA03 = A03(this, c132546Lh.A00);
        A05(new C50884OgL(c6nkA03, 16), c6nkA03, this, 0);
    }

    @Override // p000X.InterfaceC56027RuY
    public void Cb6(C132656Ls c132656Ls) {
        C6NK c6nkA03 = A03(this, this.A05.A00);
        A05(new C50949OhV(c132656Ls, c6nkA03, 4), c6nkA03, this, 2);
    }

    @Override // p000X.InterfaceC164757mi
    public final void Ccm(C6O3 c6o3, C132726Lz c132726Lz, int i) {
        C6NK c6nkA04 = A04(c132726Lz, i);
        A05(new C50949OhV(c6o3, c6nkA04, 11), c6nkA04, this, 1005);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000f  */
    @Override // p000X.InterfaceC165137nQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D34(Looper looper, final InterfaceC165017nC interfaceC165017nC) {
        boolean z;
        if (this.A01 != null) {
            z = this.A05.A03.isEmpty();
        }
        AbstractC116205dI.A06(z);
        AbstractC116205dI.A01(interfaceC165017nC);
        this.A01 = interfaceC165017nC;
        this.A02 = this.A08.AKX(null, looper);
        C6LQ c6lq = this.A00;
        this.A00 = new C6LQ(looper, c6lq.A02, new InterfaceC161717hZ() { // from class: X.6M4
            @Override // p000X.InterfaceC161717hZ
            public final void BUm(C132696Lw c132696Lw, Object obj) {
                InterfaceC55964RtM interfaceC55964RtM = (InterfaceC55964RtM) obj;
                interfaceC55964RtM.C3i(interfaceC165017nC, new C6NM(this.A04, c132696Lw));
            }
        }, c6lq.A05, c6lq.A00);
    }

    @Override // p000X.InterfaceC165137nQ
    public final void DIU(C132726Lz c132726Lz, List list) {
        C132546Lh c132546Lh = this.A05;
        InterfaceC165017nC interfaceC165017nC = this.A01;
        if (interfaceC165017nC != null) {
            c132546Lh.A03 = ImmutableList.copyOf((Collection) list);
            if (!list.isEmpty()) {
                c132546Lh.A01 = (C132726Lz) list.get(0);
                if (c132726Lz != null) {
                    c132546Lh.A02 = c132726Lz;
                } else {
                    AbstractC116205dI.A01(c132726Lz);
                }
            }
            if (c132546Lh.A00 == null) {
                ImmutableList immutableList = c132546Lh.A03;
                c132546Lh.A00 = C132546Lh.A00(interfaceC165017nC, c132546Lh.A05, c132546Lh.A01, immutableList);
            }
            C132546Lh.A01(interfaceC165017nC.Ai2(), c132546Lh);
            return;
        }
        AbstractC116205dI.A01(interfaceC165017nC);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165137nQ
    public void release() {
        InterfaceC165097nK interfaceC165097nK = this.A02;
        AbstractC116205dI.A02(interfaceC165097nK);
        ((C6LR) interfaceC165097nK).A00.post(new Runnable() { // from class: X.6Pv
            public static final String __redex_internal_original_name = "DefaultAnalyticsCollector$$ExternalSyntheticLambda60";

            @Override // java.lang.Runnable
            public final void run() {
                C6LO c6lo = this.A00;
                C6NK c6nkA01 = C6LO.A01(c6lo);
                C6LO.A05(new C50884OgL(c6nkA01, 13), c6nkA01, c6lo, 1028);
                c6lo.A00.A02();
            }
        });
    }
}
