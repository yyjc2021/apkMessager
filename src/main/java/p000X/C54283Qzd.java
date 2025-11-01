package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qzd */
/* loaded from: classes10.dex */
public final class C54283Qzd implements InterfaceC56111RwB, Handler.Callback, InterfaceC161737hb, InterfaceC55604RlR, InterfaceC161797hh, InterfaceC161757hd {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public Handler A09;
    public HandlerThread A0A;
    public C6LS A0B;
    public C6LW A0C;
    public InterfaceC111315Jt A0D;
    public InterfaceC165097nK A0E;
    public C6M9 A0F;
    public C53548QNn A0G;
    public C52514Poh A0H;
    public InterfaceC164887mv A0I;
    public C54053QnA A0J;
    public C53988QkT A0K;
    public InterfaceC56110RwA A0L;
    public C116795eF A0M;
    public C6MA A0N;
    public InterfaceC56006RuA A0O;
    public C7B9 A0P;
    public C132666Lt A0Q;
    public C5Jz A0R;
    public C6MD A0S;
    public Integer A0T;
    public ArrayList A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public InterfaceC56110RwA[] A0k;
    public InterfaceC56110RwA[] A0l;
    public InterfaceC55898Rs0[] A0m;

    private long A00() {
        C133056Ng c133056Ng = this.A0J.A04;
        if (c133056Ng != null) {
            long jMin = Long.MAX_VALUE;
            for (InterfaceC133076Ni interfaceC133076Ni : c133056Ng.A0B) {
                if (interfaceC133076Ni instanceof InterfaceC55518Rjj) {
                    C6P1 c6p1 = (C6P1) ((InterfaceC55518Rjj) interfaceC133076Ni);
                    C133126Nn c133126Nn = c6p1.A01;
                    Map map = C133126Nn.A0e;
                    jMin = Math.min(jMin, c133126Nn.A0H[c6p1.A00].A06());
                }
            }
            if (jMin != Long.MAX_VALUE && jMin != -9223372036854775807L) {
                return c133056Ng.A08.Acc(jMin);
            }
        }
        return 0L;
    }

    private long A01() {
        long j = this.A0K.A0B;
        C133056Ng c133056Ng = this.A0J.A04;
        if (c133056Ng == null) {
            return 0L;
        }
        return j - (this.A07 - c133056Ng.A00);
    }

    private long A02(C132726Lz c132726Lz, long j, boolean z) throws Ot0 {
        A09();
        this.A0d = false;
        A0B(2);
        C54053QnA c54053QnA = this.A0J;
        C133056Ng c133056Ng = c54053QnA.A05;
        C133056Ng c133056NgA06 = c133056Ng;
        while (true) {
            if (c133056NgA06 == null) {
                break;
            }
            if (c132726Lz.equals(c133056NgA06.A02.A04) && c133056NgA06.A07) {
                C53988QkT c53988QkT = this.A0K;
                c53988QkT.A03.A0B(this.A0B, c53988QkT.A05.A04);
                c54053QnA.A0A(c133056NgA06);
                break;
            }
            c133056NgA06 = c54053QnA.A06();
        }
        if (c133056Ng != c133056NgA06 || z) {
            for (InterfaceC56110RwA interfaceC56110RwA : this.A0k) {
                A0G(interfaceC56110RwA);
            }
            this.A0k = new InterfaceC56110RwA[0];
            c133056Ng = null;
        }
        if (c133056NgA06 != null) {
            A0D(c133056Ng);
            if (c133056NgA06.A06) {
                InterfaceC165217nY interfaceC165217nY = c133056NgA06.A08;
                j = interfaceC165217nY.Cuf(j);
                interfaceC165217nY.AOY(j - this.A04, this.A0g);
            }
            A0C(j);
            A0J(this.A0V);
        } else {
            c54053QnA.A09(true);
            A0C(j);
        }
        A0I(false);
        AbstractC50863Ofy.A1O(this.A0E, 2);
        return j;
    }

    private Pair A03(C52514Poh c52514Poh, boolean z) {
        Timeline timeline = this.A0K.A03;
        Timeline timeline2 = c52514Poh.A02;
        if (!timeline.A0D()) {
            if (timeline2.A0D()) {
                timeline2 = timeline;
            }
            try {
                C6LW c6lw = this.A0C;
                C6LS c6ls = this.A0B;
                Pair pairA09 = timeline2.A09(c6ls, c6lw, c52514Poh.A00, c52514Poh.A01);
                if (timeline == timeline2 || timeline.A06(pairA09.first) != -1) {
                    return pairA09;
                }
                if (z && A05(timeline2, timeline, pairA09.first) != null) {
                    int i = timeline.A0E(c6ls, -1, false).A00;
                    return timeline.A09(this.A0B, this.A0C, i, -9223372036854775807L);
                }
            } catch (IndexOutOfBoundsException unused) {
                throw new C52326Pkh(timeline, c52514Poh.A00, c52514Poh.A01);
            }
        }
        return null;
    }

    private C132726Lz A04() {
        Timeline timeline = this.A0K.A03;
        if (timeline.A0D()) {
            return C53988QkT.A0E;
        }
        return new C132726Lz(timeline.A0C(AbstractC93744aC.A0B(this.A0C, timeline, timeline.A07(this.A0h)).A00));
    }

    private Object A05(Timeline timeline, Timeline timeline2, Object obj) {
        int iA06 = timeline.A06(obj);
        int iA01 = timeline.A01();
        int iA062 = -1;
        for (int i = 0; i < iA01 && iA062 == -1; i++) {
            iA06 = timeline.A05(this.A0B, this.A0C, iA06, this.A03, this.A0h);
            if (iA06 == -1) {
                return null;
            }
            iA062 = timeline2.A06(timeline.A0C(iA06));
        }
        if (iA062 != -1) {
            return timeline2.A0C(iA062);
        }
        return null;
    }

    private void A06() {
        C53548QNn c53548QNn = this.A0G;
        C53988QkT c53988QkT = this.A0K;
        if (c53988QkT != c53548QNn.A02 || c53548QNn.A01 > 0 || c53548QNn.A03) {
            this.A09.obtainMessage(0, c53548QNn.A01, c53548QNn.A03 ? c53548QNn.A00 : -1, c53988QkT).sendToTarget();
            c53548QNn.A02 = this.A0K;
            c53548QNn.A01 = 0;
            c53548QNn.A03 = false;
        }
    }

    private void A07() {
        C54053QnA c54053QnA = this.A0J;
        C133056Ng c133056Ng = c54053QnA.A04;
        C133056Ng c133056Ng2 = c54053QnA.A06;
        if (c133056Ng == null || c133056Ng.A07) {
            return;
        }
        if (c133056Ng2 == null || c133056Ng2.A01 == c133056Ng) {
            for (InterfaceC56110RwA interfaceC56110RwA : this.A0k) {
                if (!interfaceC56110RwA.BRm()) {
                    return;
                }
            }
            c133056Ng.A08.Bjj();
        }
    }

    private void A08() {
        this.A0d = false;
        C6M9 c6m9 = this.A0F;
        c6m9.A03 = true;
        c6m9.A06.A00();
        this.A0N.A00();
        if (this.A0j) {
            this.A0S.A00();
        }
        for (InterfaceC56110RwA interfaceC56110RwA : this.A0k) {
            interfaceC56110RwA.start();
        }
    }

    private void A09() {
        C6M9 c6m9 = this.A0F;
        c6m9.A03 = false;
        c6m9.A06.A01();
        this.A0N.A01();
        if (this.A0j) {
            this.A0S.A01();
        }
        for (InterfaceC56110RwA interfaceC56110RwA : this.A0k) {
            if (interfaceC56110RwA.BFJ() == 2) {
                interfaceC56110RwA.stop();
            }
        }
    }

    private void A0A() {
        RKC rkc;
        int i;
        C54053QnA c54053QnA = this.A0J;
        C133056Ng c133056Ng = c54053QnA.A05;
        if (c133056Ng != null) {
            long jCku = c133056Ng.A08.Cku();
            if (jCku != -9223372036854775807L) {
                A0C(jCku);
                if (jCku != this.A0K.A0C) {
                    C53988QkT c53988QkT = this.A0K;
                    this.A0K = c53988QkT.A01(c53988QkT.A05, jCku, c53988QkT.A01, A01());
                    this.A0G.A00(4);
                }
            } else {
                long jA00 = this.A0F.A00(AbstractC93744aC.A1X(c133056Ng, c54053QnA.A06));
                this.A07 = jA00;
                long j = jA00 - c133056Ng.A00;
                long j2 = this.A0K.A0C;
                ArrayList arrayList = this.A0U;
                if (!arrayList.isEmpty()) {
                    C53988QkT c53988QkT2 = this.A0K;
                    C132726Lz c132726Lz = c53988QkT2.A05;
                    if (!c132726Lz.A00()) {
                        if (c53988QkT2.A02 == j2) {
                            j2--;
                        }
                        int iA06 = c53988QkT2.A03.A06(c132726Lz.A04);
                        int i2 = this.A00;
                        while (i2 > 0) {
                            RKC rkc2 = (RKC) arrayList.get(i2 - 1);
                            if (rkc2 == null || (rkc2.A00 <= iA06 && (rkc2.A00 != iA06 || rkc2.A01 <= j2))) {
                                break;
                            }
                            i2--;
                            this.A00 = i2;
                        }
                        while (i2 < arrayList.size() && (rkc = (RKC) arrayList.get(i2)) != null) {
                            if (rkc.A03 == null || ((i = rkc.A00) >= iA06 && (i != iA06 || rkc.A01 > j2))) {
                                while (rkc.A03 != null && rkc.A00 == iA06) {
                                    long j3 = rkc.A01;
                                    if (j3 <= j2 || j3 > j) {
                                        break;
                                    }
                                    A0E(rkc.A02);
                                    int i3 = this.A00;
                                    arrayList.remove(i3);
                                    if (i3 >= arrayList.size() || (rkc = (RKC) arrayList.get(i3)) == null) {
                                        break;
                                    }
                                }
                            } else {
                                i2++;
                                this.A00 = i2;
                            }
                        }
                    }
                }
                this.A0K.A0C = j;
            }
            this.A0K.A0B = c54053QnA.A04.A02();
            this.A0K.A0D = A01();
            C53988QkT c53988QkT3 = this.A0K;
            c53988QkT3.A0D = c133056Ng.A08.Acc(c53988QkT3.A0C);
        }
    }

    private void A0B(int i) {
        C53988QkT c53988QkT = this.A0K;
        if (c53988QkT.A00 != i) {
            Timeline timeline = c53988QkT.A03;
            C132726Lz c132726Lz = c53988QkT.A05;
            long j = c53988QkT.A02;
            long j2 = c53988QkT.A01;
            boolean z = c53988QkT.A0A;
            C53988QkT c53988QkT2 = new C53988QkT(timeline, c132726Lz, c53988QkT.A04, c53988QkT.A06, c53988QkT.A07, c53988QkT.A08, i, j, j2, c53988QkT.A0B, c53988QkT.A0D, c53988QkT.A0C, z, c53988QkT.A09);
            C53988QkT.A00(c53988QkT, c53988QkT2);
            this.A0K = c53988QkT2;
            this.A05 = i == 2 ? System.currentTimeMillis() : -1L;
        }
    }

    private void A0C(long j) {
        C133056Ng c133056Ng = this.A0J.A05;
        if (AnonymousClass001.A1S(c133056Ng)) {
            j += c133056Ng.A00;
        }
        this.A07 = j;
        this.A0F.A06.A02(j);
        for (InterfaceC56110RwA interfaceC56110RwA : this.A0k) {
            interfaceC56110RwA.Cs3(this.A07);
        }
    }

    private void A0D(C133056Ng c133056Ng) throws Ot0 {
        C133056Ng c133056Ng2 = this.A0J.A05;
        if (c133056Ng2 == null || c133056Ng == c133056Ng2) {
            return;
        }
        InterfaceC56110RwA[] interfaceC56110RwAArr = this.A0l;
        int length = interfaceC56110RwAArr.length;
        boolean[] zArr = new boolean[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            InterfaceC56110RwA interfaceC56110RwA = interfaceC56110RwAArr[i2];
            zArr[i2] = AnonymousClass001.A1N(interfaceC56110RwA.BFJ());
            C132636Lq[] c132636LqArr = c133056Ng2.A04.A03;
            if (c132636LqArr[i2] != null) {
                i++;
            }
            if (zArr[i2] && (c132636LqArr[i2] == null || (interfaceC56110RwA.BWF() && interfaceC56110RwA.BG3() == c133056Ng.A0B[i2]))) {
                A0G(interfaceC56110RwA);
            }
        }
        this.A0K = this.A0K.A02(c133056Ng2.A03, c133056Ng2.A04);
        A0O(zArr, i);
    }

    private void A0E(C6MZ c6mz) {
        Looper looper = c6mz.A03;
        InterfaceC165097nK interfaceC165097nK = this.A0E;
        if (looper != ((C6LR) interfaceC165097nK).A00.getLooper()) {
            InterfaceC165097nK.A00(interfaceC165097nK, c6mz, 15);
            return;
        }
        A0F(c6mz);
        int i = this.A0K.A00;
        if (i == 3 || i == 2) {
            AbstractC50863Ofy.A1O(interfaceC165097nK, 2);
        }
    }

    public static void A0F(C6MZ c6mz) {
        synchronized (c6mz) {
        }
        try {
            c6mz.A09.BQT(c6mz.A01, c6mz.A04);
        } finally {
            c6mz.A04(true);
        }
    }

    private void A0G(InterfaceC56110RwA interfaceC56110RwA) {
        C6M9 c6m9 = this.A0F;
        if (interfaceC56110RwA == c6m9.A01) {
            c6m9.A00 = null;
            c6m9.A01 = null;
            c6m9.A02 = true;
        }
        if (interfaceC56110RwA.BFJ() == 2) {
            interfaceC56110RwA.stop();
        }
        interfaceC56110RwA.disable();
    }

    private void A0H(C6M2 c6m2, C132666Lt c132666Lt) {
        InterfaceC164887mv interfaceC164887mv = this.A0I;
        C6M5 c6m5 = C6M5.A03;
        C53988QkT c53988QkT = this.A0K;
        Timeline timeline = c53988QkT.A03;
        C132726Lz c132726Lz = c53988QkT.A04;
        long j = c53988QkT.A0C;
        long jA01 = A01();
        interfaceC164887mv.Cb8(new C6O7(timeline, c6m5, c132726Lz, this.A0F.B61().A01, j, jA01, -9223372036854775807L, this.A05, this.A0b, this.A0d), c6m2, c132666Lt.A04);
    }

    private void A0I(boolean z) {
        C133056Ng c133056Ng = this.A0J.A04;
        C132726Lz c132726Lz = c133056Ng == null ? this.A0K.A05 : c133056Ng.A02.A04;
        if (!this.A0K.A04.equals(c132726Lz)) {
            C53988QkT c53988QkT = this.A0K;
            Timeline timeline = c53988QkT.A03;
            C132726Lz c132726Lz2 = c53988QkT.A05;
            long j = c53988QkT.A02;
            long j2 = c53988QkT.A01;
            C132726Lz c132726Lz3 = c132726Lz;
            this.A0K = new C53988QkT(timeline, c132726Lz2, c132726Lz3, c53988QkT.A06, c53988QkT.A07, c53988QkT.A08, c53988QkT.A00, j, j2, c53988QkT.A0B, c53988QkT.A0D, c53988QkT.A0C, c53988QkT.A0A, c53988QkT.A09);
        } else if (!z) {
            return;
        }
        if (c133056Ng == null || !c133056Ng.A07) {
            return;
        }
        A0H(c133056Ng.A03, c133056Ng.A04);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0J(boolean z) {
        long jAcc;
        boolean z2;
        C133056Ng c133056Ng;
        C54053QnA c54053QnA = this.A0J;
        C133056Ng c133056Ng2 = c54053QnA.A04;
        long jB20 = !c133056Ng2.A07 ? 0L : c133056Ng2.A08.B20();
        if (jB20 == Long.MIN_VALUE) {
            A0L(false);
            return;
        }
        long j = this.A07 - c133056Ng2.A00;
        if (!this.A0i || c133056Ng2 == (c133056Ng = c54053QnA.A05) || c133056Ng == null) {
            if (AbstractC116625dy.A02(EnumC116615dx.A0R)) {
                long jA02 = c133056Ng2.A02();
                C133056Ng c133056Ng3 = this.A0J.A04;
                jAcc = c133056Ng3 == null ? 0L : jA02 - (this.A07 - c133056Ng3.A00);
            } else {
                jAcc = c133056Ng2.A08.Acc(j);
            }
            if (this.A0a) {
                for (C133056Ng c133056Ng4 = c54053QnA.A05; c133056Ng4 != null && c133056Ng4 != c133056Ng2; c133056Ng4 = c133056Ng4.A01) {
                    jAcc += c133056Ng4.A08.Acc(this.A07 - c133056Ng4.A00);
                }
            }
        } else {
            jAcc = A00();
        }
        Timeline timeline = this.A0K.A03;
        C132726Lz c132726Lz = c133056Ng2.A02.A04;
        C6M9 c6m9 = this.A0F;
        float f = c6m9.B61().A01;
        if (!this.A0b) {
            z2 = z;
        }
        boolean zD7a = this.A0I.D7a(new C6O7(timeline, null, c132726Lz, f, j, jAcc, -9223372036854775807L, this.A05, z2, this.A0d));
        if (this.A0f && this.A0b && this.A0d && !zD7a && this.A0K.A00 == 2) {
            AbstractC93734aB.A1I(this.A09, String.format(Locale.US, "PlaybackPositionMs: %d, bufferedDurationMs: %d, nextLoadPositionMs: %d", Long.valueOf(j / 1000), Long.valueOf(jAcc / 1000), Long.valueOf(jB20 / 1000)), 5);
            this.A0f = false;
        }
        A0L(zD7a);
        if (zD7a) {
            long j2 = this.A07 - c133056Ng2.A00;
            float f2 = c6m9.B61().A01;
            if (f2 > 0.0f || f2 == -3.4028235E38f) {
                C6OA c6oa = new C6OA(f2, -9223372036854775807L, j2);
                if (c133056Ng2.A01 == null) {
                    c133056Ng2.A08.AIC(c6oa);
                    return;
                }
                AbstractC116205dI.A06(false);
            } else {
                AbstractC116205dI.A05(false);
            }
            throw C0RU.createAndThrow();
        }
    }

    private void A0K(boolean z) throws Ot0 {
        C132726Lz c132726Lz = this.A0J.A05.A02.A04;
        long jA02 = A02(c132726Lz, this.A0K.A0C, true);
        if (jA02 != this.A0K.A0C) {
            C53988QkT c53988QkT = this.A0K;
            this.A0K = c53988QkT.A01(c132726Lz, jA02, c53988QkT.A01, A01());
            if (z) {
                this.A0G.A00(4);
            }
        }
    }

    private void A0L(boolean z) {
        C53988QkT c53988QkT = this.A0K;
        if (c53988QkT.A0A != z) {
            Timeline timeline = c53988QkT.A03;
            C132726Lz c132726Lz = c53988QkT.A05;
            long j = c53988QkT.A02;
            long j2 = c53988QkT.A01;
            int i = c53988QkT.A00;
            C6M2 c6m2 = c53988QkT.A06;
            C132666Lt c132666Lt = c53988QkT.A07;
            C53988QkT c53988QkT2 = new C53988QkT(timeline, c132726Lz, c53988QkT.A04, c6m2, c132666Lt, c53988QkT.A08, i, j, j2, c53988QkT.A0B, c53988QkT.A0D, c53988QkT.A0C, z, c53988QkT.A09);
            C53988QkT.A00(c53988QkT, c53988QkT2);
            this.A0K = c53988QkT2;
        }
    }

    private void A0M(boolean z, boolean z2) {
        A0N(true, z, z);
        this.A0G.A01 += this.A01 + (z2 ? 1 : 0);
        this.A01 = 0;
        this.A0I.CX7(C6M5.A03);
        A0B(1);
    }

    private void A0N(boolean z, boolean z2, boolean z3) {
        C132726Lz c132726LzA04;
        long j;
        long j2;
        C6M2 c6m2;
        C132666Lt c132666Lt;
        InterfaceC56006RuA interfaceC56006RuA;
        ((C6LR) this.A0E).A00.removeMessages(2);
        this.A0d = false;
        C6M9 c6m9 = this.A0F;
        c6m9.A03 = false;
        c6m9.A06.A01();
        this.A0N.A01();
        if (this.A0j) {
            this.A0S.A01();
        }
        this.A07 = 0L;
        for (InterfaceC56110RwA interfaceC56110RwA : this.A0k) {
            try {
                A0G(interfaceC56110RwA);
            } catch (Ot0 | RuntimeException e) {
                Log.e("ExoPlayerImplInternal", "Stop failed.", e);
            }
        }
        this.A0k = new InterfaceC56110RwA[0];
        this.A0J.A09(!z2);
        A0L(false);
        if (z2) {
            this.A0H = null;
        }
        if (z3) {
            ArrayList arrayList = this.A0U;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((RKC) it.next()).A02.A04(false);
            }
            arrayList.clear();
            this.A00 = 0;
        }
        if (z2) {
            c132726LzA04 = A04();
            j2 = -9223372036854775807L;
            j = -9223372036854775807L;
        } else {
            C53988QkT c53988QkT = this.A0K;
            c132726LzA04 = c53988QkT.A05;
            j = c53988QkT.A0C;
            j2 = this.A0K.A01;
        }
        Timeline timeline = z3 ? Timeline.A00 : this.A0K.A03;
        C53988QkT c53988QkT2 = this.A0K;
        int i = c53988QkT2.A00;
        if (z3) {
            c6m2 = C6M2.A03;
            c132666Lt = this.A0Q;
        } else {
            c6m2 = c53988QkT2.A06;
            c132666Lt = c53988QkT2.A07;
        }
        this.A0K = new C53988QkT(timeline, c132726LzA04, c132726LzA04, c6m2, c132666Lt, C0RG.A00, i, j, j2, j, 0L, j, false, false);
        if (!z || (interfaceC56006RuA = this.A0O) == null) {
            return;
        }
        interfaceC56006RuA.Cn2(this);
        this.A0O = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0O(boolean[] zArr, int i) throws Ot0 {
        this.A0k = new InterfaceC56110RwA[i];
        C133056Ng c133056Ng = this.A0J.A05;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            InterfaceC56110RwA[] interfaceC56110RwAArr = this.A0l;
            if (i2 >= interfaceC56110RwAArr.length) {
                return;
            }
            if (c133056Ng.A04.A03[i2] != null) {
                boolean z = zArr[i2];
                int i4 = i3 + 1;
                C54053QnA c54053QnA = this.A0J;
                C133056Ng c133056Ng2 = c54053QnA.A05;
                InterfaceC56110RwA interfaceC56110RwA = interfaceC56110RwAArr[i2];
                this.A0k[i3] = interfaceC56110RwA;
                if (interfaceC56110RwA.BFJ() == 0) {
                    C133056Ng c133056Ng3 = c54053QnA.A06;
                    boolean zA1W = C18O.A1W(c133056Ng3, c133056Ng2);
                    C132666Lt c132666Lt = c133056Ng2.A04;
                    C132636Lq c132636Lq = c132666Lt.A03[i2];
                    InterfaceC132646Lr interfaceC132646Lr = c132666Lt.A04[i2];
                    int length = interfaceC132646Lr != null ? interfaceC132646Lr.length() : 0;
                    C132756Mc[] c132756McArr = new C132756Mc[length];
                    for (int i5 = 0; i5 < length; i5++) {
                        c132756McArr[i5] = interfaceC132646Lr.ApV(i5);
                    }
                    if (this.A0b) {
                        boolean z2 = this.A0K.A00 == 3;
                        if (!z) {
                            boolean z3 = z2;
                            interfaceC56110RwA.AQM(c132636Lq, c133056Ng3.A02.A04, c133056Ng2.A0B[i2], c132756McArr, this.A07, !this.A0Y ? c133056Ng3.A00 : c133056Ng3.A02.A03 + c133056Ng3.A00, c133056Ng2.A00, z3, zA1W);
                            this.A0F.A01(interfaceC56110RwA);
                            if (z2) {
                                interfaceC56110RwA.start();
                            }
                        }
                    }
                }
                i3 = i4;
            }
            i2++;
        }
    }

    private boolean A0P() {
        C133056Ng c133056Ng = this.A0J.A05;
        C133056Ng c133056Ng2 = c133056Ng.A01;
        long j = c133056Ng.A02.A00;
        if (j == -9223372036854775807L || this.A0K.A0C < j) {
            return true;
        }
        if (c133056Ng2 != null) {
            return c133056Ng2.A07 || c133056Ng2.A02.A04.A00();
        }
        return false;
    }

    private boolean A0Q(RKC rkc) {
        Object obj = rkc.A03;
        if (obj == null) {
            C6MZ c6mz = rkc.A02;
            Timeline timeline = c6mz.A08;
            int i = c6mz.A00;
            long j = c6mz.A02;
            UUID uuid = AbstractC51151Ol2.A04;
            long jA0B = Util.A0B(j);
            C52514Poh c52514Poh = new C52514Poh();
            c52514Poh.A02 = timeline;
            c52514Poh.A00 = i;
            c52514Poh.A01 = jA0B;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Pair pairA03 = A03(c52514Poh, false);
            if (pairA03 == null) {
                return false;
            }
            int iA06 = this.A0K.A03.A06(pairA03.first);
            long jA07 = AnonymousClass001.A07(pairA03.second);
            Object obj2 = pairA03.first;
            rkc.A00 = iA06;
            rkc.A01 = jA07;
            rkc.A03 = obj2;
        } else {
            int iA062 = this.A0K.A03.A06(obj);
            if (iA062 == -1) {
                return false;
            }
            rkc.A00 = iA062;
        }
        return true;
    }

    @Override // p000X.InterfaceC55605RlS
    public /* bridge */ /* synthetic */ void ByI(InterfaceC55948Rt3 interfaceC55948Rt3) {
        InterfaceC165097nK.A00(this.A0E, interfaceC55948Rt3, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0028 -> B:25:0x0010). Please report as a decompilation issue!!! */
    @Override // p000X.InterfaceC161737hb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CKc(C6K1 c6k1) {
        AbstractC93734aB.A1I(this.A09, c6k1, 1);
        float f = c6k1.A01;
        C54053QnA c54053QnA = this.A0J;
        C133056Ng c133056Ng = c54053QnA.A05;
        if (c133056Ng == null) {
            c133056Ng = c54053QnA.A04;
        } else {
            if (c133056Ng.A07) {
                return;
            }
            for (InterfaceC132646Lr interfaceC132646Lr : c133056Ng.A04.A04) {
                if (interfaceC132646Lr != null) {
                    interfaceC132646Lr.CKl(f);
                }
            }
            c133056Ng = c133056Ng.A01;
        }
        if (c133056Ng == null) {
            return;
        }
        if (c133056Ng.A07) {
        }
    }

    @Override // p000X.InterfaceC56111RwB
    public void CM0(InterfaceC165217nY interfaceC165217nY) {
        InterfaceC165097nK.A00(this.A0E, interfaceC165217nY, 9);
    }

    @Override // p000X.InterfaceC55604RlR
    public void CVK(Timeline timeline, InterfaceC56006RuA interfaceC56006RuA) {
        InterfaceC165097nK interfaceC165097nK = this.A0E;
        C52427Pn8 c52427Pn8 = new C52427Pn8();
        c52427Pn8.A01 = interfaceC56006RuA;
        c52427Pn8.A00 = timeline;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC165097nK.A00(interfaceC165097nK, c52427Pn8, 8);
    }

    @Override // p000X.InterfaceC161797hh
    public void Cb5() {
        AbstractC50863Ofy.A1O(this.A0E, 11);
    }

    @Override // p000X.InterfaceC161757hd
    public synchronized void Cv9(C6MZ c6mz) {
        if (this.A0e) {
            Log.w("ExoPlayerImplInternal", AbstractC93724aA.A00(727));
            c6mz.A04(false);
        } else {
            InterfaceC165097nK.A00(this.A0E, c6mz, 14);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1194:0x0ac3, code lost:
    
        if (r25 == false) goto L1195;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0c02: INVOKE (r0 I:X.Qzd), (r3 I:boolean), (r3 I:boolean) DIRECT call: X.Qzd.A0M(boolean, boolean):void A[MD:(boolean, boolean):void (m)], block:B:1244:0x0bfb */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0c16: INVOKE (r0 I:X.Qzd), (r3 I:boolean), (r3 I:boolean) DIRECT call: X.Qzd.A0M(boolean, boolean):void A[MD:(boolean, boolean):void (m)], block:B:1246:0x0c0f */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0c24: INVOKE (r0 I:X.Qzd), (r3 I:boolean), (r3 I:boolean) DIRECT call: X.Qzd.A0M(boolean, boolean):void A[MD:(boolean, boolean):void (m)], block:B:1248:0x0c1d */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0c34: INVOKE (r0 I:X.Qzd) DIRECT call: X.Qzd.A06():void A[MD:():void (m)], block:B:1249:0x0c2f */
    /* JADX WARN: Removed duplicated region for block: B:1007:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:1035:0x0812 A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:1037:0x0818 A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, LOOP:10: B:1037:0x0818->B:1046:0x0834, LOOP_START, PHI: r9
      0x0818: PHI (r9v8 int) = (r9v7 int), (r9v9 int) binds: [B:988:0x0757, B:1046:0x0834] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:1062:0x0884 A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:1068:0x0895  */
    /* JADX WARN: Removed duplicated region for block: B:1072:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:1141:0x098c A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:1152:0x09f4 A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:1153:0x09fa  */
    /* JADX WARN: Removed duplicated region for block: B:1161:0x0a14  */
    /* JADX WARN: Removed duplicated region for block: B:1187:0x0aae A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:1189:0x0ab6 A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:1199:0x0ad7  */
    /* JADX WARN: Removed duplicated region for block: B:1222:0x0b7f A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:1224:0x0b87 A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:1228:0x0b94  */
    /* JADX WARN: Removed duplicated region for block: B:1235:0x0bc0  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:846:0x0441 A[Catch: all -> 0x045e, TRY_LEAVE, TryCatch #6 {all -> 0x045e, blocks: (B:820:0x03dc, B:822:0x03e0, B:826:0x03e8, B:827:0x03f2, B:829:0x03fc, B:835:0x0409, B:836:0x0411, B:838:0x0423, B:840:0x0429, B:842:0x0433, B:845:0x043d, B:846:0x0441), top: B:1258:0x03dc }] */
    /* JADX WARN: Removed duplicated region for block: B:849:0x0457 A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:945:0x066a A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, PHI: r6
      0x066a: PHI (r6v21 X.6Ng) = (r6v20 X.6Ng), (r6v30 X.6Ng) binds: [B:936:0x0647, B:944:0x0668] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:970:0x06f5 A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:986:0x074f A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:989:0x0759 A[Catch: RuntimeException -> 0x0bfa, Ot0 -> 0x0c0e, IOException -> 0x0c1c, TryCatch #7 {Ot0 -> 0x0c0e, IOException -> 0x0c1c, RuntimeException -> 0x0bfa, blocks: (B:670:0x0007, B:671:0x000d, B:673:0x0011, B:675:0x0020, B:676:0x0025, B:678:0x0029, B:680:0x002d, B:682:0x003c, B:686:0x0061, B:688:0x0079, B:683:0x0046, B:685:0x0056, B:687:0x0066, B:689:0x0089, B:691:0x008f, B:696:0x00b2, B:800:0x0353, B:694:0x00a0, B:697:0x00b9, B:699:0x00c3, B:701:0x00c7, B:709:0x0104, B:702:0x00cd, B:704:0x00d7, B:706:0x00db, B:708:0x00f5, B:710:0x0109, B:712:0x0113, B:713:0x0169, B:715:0x016d, B:717:0x0179, B:718:0x0188, B:720:0x0196, B:722:0x01a4, B:762:0x0274, B:735:0x01e4, B:736:0x01ec, B:740:0x01fe, B:774:0x02cb, B:730:0x01c5, B:732:0x01cd, B:734:0x01d3, B:725:0x01b0, B:727:0x01be, B:741:0x0206, B:743:0x020c, B:745:0x0210, B:746:0x0212, B:748:0x0219, B:750:0x0221, B:752:0x0249, B:754:0x024d, B:756:0x0259, B:757:0x0262, B:760:0x0269, B:773:0x02bd, B:763:0x027f, B:765:0x0289, B:767:0x0297, B:770:0x029e, B:772:0x02a8, B:775:0x02cf, B:777:0x02db, B:781:0x02e4, B:793:0x0323, B:795:0x0329, B:796:0x0341, B:783:0x02ef, B:785:0x02fb, B:787:0x0301, B:789:0x0311, B:791:0x0319, B:797:0x0348, B:799:0x0350, B:801:0x0358, B:803:0x035e, B:804:0x0365, B:805:0x036d, B:807:0x037a, B:808:0x037d, B:810:0x0381, B:811:0x0386, B:813:0x03a3, B:847:0x0443, B:849:0x0457, B:851:0x045f, B:853:0x0473, B:854:0x0478, B:814:0x03b2, B:818:0x03ce, B:855:0x0479, B:876:0x04cd, B:922:0x05f6, B:923:0x05ff, B:877:0x04d8, B:879:0x04e2, B:881:0x04e8, B:882:0x0510, B:1242:0x0bf9, B:883:0x0518, B:885:0x051e, B:887:0x052a, B:889:0x052e, B:891:0x0553, B:893:0x0559, B:894:0x0579, B:896:0x057f, B:898:0x0589, B:900:0x0591, B:901:0x0593, B:903:0x0597, B:905:0x059d, B:906:0x05a1, B:908:0x05a5, B:909:0x05aa, B:910:0x05ad, B:912:0x05c7, B:913:0x05d6, B:914:0x05ea, B:924:0x0600, B:926:0x0608, B:928:0x060c, B:932:0x063a, B:934:0x0642, B:935:0x0645, B:937:0x0649, B:939:0x064f, B:941:0x0655, B:943:0x0664, B:961:0x06db, B:963:0x06e2, B:965:0x06e8, B:967:0x06ee, B:968:0x06f1, B:970:0x06f5, B:971:0x06f8, B:974:0x06fe, B:976:0x0706, B:981:0x0716, B:982:0x0719, B:985:0x0721, B:977:0x0709, B:987:0x0753, B:989:0x0759, B:991:0x075d, B:994:0x0762, B:996:0x0767, B:999:0x0775, B:1002:0x077d, B:1003:0x0780, B:1005:0x0786, B:1008:0x078c, B:1011:0x07a9, B:1014:0x07b3, B:1016:0x07b9, B:1018:0x07c5, B:1020:0x07cb, B:1026:0x07d7, B:1027:0x07db, B:1029:0x07df, B:1030:0x07e8, B:1032:0x07f7, B:1033:0x07fa, B:1034:0x080a, B:1035:0x0812, B:1036:0x0815, B:1037:0x0818, B:1039:0x081d, B:1041:0x0825, B:1043:0x082b, B:1045:0x0831, B:1046:0x0834, B:986:0x074f, B:945:0x066a, B:947:0x0670, B:950:0x0689, B:951:0x068f, B:953:0x06a1, B:954:0x06a3, B:956:0x06ac, B:959:0x06bb, B:960:0x06c1, B:957:0x06af, B:948:0x0681, B:929:0x060f, B:931:0x0615, B:1048:0x0844, B:1050:0x084c, B:1052:0x0859, B:1054:0x085d, B:1056:0x0863, B:1058:0x0867, B:1060:0x0871, B:1062:0x0884, B:1107:0x091c, B:1109:0x0920, B:1063:0x0887, B:1066:0x088d, B:1070:0x0899, B:1073:0x08a3, B:1075:0x08a9, B:1077:0x08af, B:1079:0x08b7, B:1081:0x08bb, B:1085:0x08c3, B:1096:0x08fe, B:1106:0x0918, B:1087:0x08c8, B:1089:0x08d4, B:1091:0x08d8, B:1093:0x08e3, B:1095:0x08f8, B:1097:0x0901, B:1113:0x092a, B:1114:0x092d, B:1118:0x0935, B:1120:0x093b, B:1122:0x0941, B:1123:0x094d, B:1124:0x0950, B:1128:0x0961, B:1130:0x0969, B:1132:0x096f, B:1203:0x0b27, B:1150:0x09ec, B:1152:0x09f4, B:1205:0x0b2e, B:1206:0x0b30, B:1219:0x0b76, B:1208:0x0b35, B:1210:0x0b41, B:1212:0x0b45, B:1214:0x0b50, B:1216:0x0b65, B:1217:0x0b6c, B:1220:0x0b7b, B:1222:0x0b7f, B:1232:0x0ba6, B:1233:0x0ba9, B:1237:0x0bdd, B:1238:0x0be4, B:1224:0x0b87, B:1226:0x0b8f, B:1231:0x0b9a, B:1133:0x0975, B:1135:0x097d, B:1137:0x0982, B:1139:0x0988, B:1141:0x098c, B:1143:0x0996, B:1145:0x09a2, B:1146:0x09e2, B:1148:0x09e6, B:1149:0x09e9, B:1155:0x09ff, B:1157:0x0a03, B:1159:0x0a0d, B:1162:0x0a15, B:1164:0x0a19, B:1167:0x0a21, B:1178:0x0a5e, B:1179:0x0a64, B:1182:0x0a69, B:1184:0x0aa2, B:1186:0x0aaa, B:1177:0x0a53, B:1170:0x0a2a, B:1172:0x0a32, B:1175:0x0a3f, B:1176:0x0a47, B:1187:0x0aae, B:1189:0x0ab6, B:1191:0x0abb, B:1195:0x0ac5, B:1197:0x0acd, B:1200:0x0ad9, B:1202:0x0ae1, B:1236:0x0bc1, B:1239:0x0be7, B:1241:0x0beb), top: B:1259:0x0007 }] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) throws OlL {
        C54283Qzd c54283QzdA0M;
        Handler handler;
        Ot0 e;
        C54283Qzd c54283QzdA0M2;
        C54283Qzd c54283QzdA06;
        C54283Qzd c54283QzdA0M3;
        long jAcc;
        C133056Ng c133056Ng;
        InterfaceC56110RwA interfaceC56110RwA;
        int i;
        long j;
        boolean z;
        C133056Ng c133056Ng2;
        C133056Ng c133056Ng3;
        C133056Ng c133056Ng4;
        int i2;
        long j2;
        long j3;
        long jA08;
        C132726Lz c132726LzA08;
        long jA082;
        boolean zA1O;
        long jAY9;
        Object obj;
        long jA083;
        C133046Nf c133046NfA00;
        long j4;
        C53988QkT c53988QkTA01;
        Pair pairA09;
        final C6MZ c6mz;
        try {
            switch (message.what) {
                case 0:
                    InterfaceC56006RuA interfaceC56006RuA = (InterfaceC56006RuA) message.obj;
                    boolean zA1N = AnonymousClass001.A1N(message.arg1);
                    boolean zA1N2 = AnonymousClass001.A1N(message.arg2);
                    this.A01++;
                    A0N(true, zA1N, zA1N2);
                    InterfaceC164887mv interfaceC164887mv = this.A0I;
                    C6M5 c6m5 = C6M5.A03;
                    interfaceC164887mv.CLz(c6m5);
                    this.A0O = interfaceC56006RuA;
                    A0B(2);
                    ((AbstractC51019Oid) interfaceC56006RuA).Ciq(null, c6m5, this);
                    AbstractC50863Ofy.A1O(this.A0E, 2);
                    A06();
                    return true;
                case 1:
                    boolean zA1N3 = AnonymousClass001.A1N(message.arg1);
                    try {
                        this.A0d = false;
                        this.A0b = zA1N3;
                        for (C133056Ng c133056Ng5 = this.A0J.A04; c133056Ng5 != null; c133056Ng5 = c133056Ng5.A01) {
                            for (InterfaceC132646Lr interfaceC132646Lr : c133056Ng5.A04.A04) {
                                if (interfaceC132646Lr != null) {
                                    interfaceC132646Lr.CKN(zA1N3);
                                }
                            }
                        }
                        if (zA1N3) {
                            int i3 = this.A0K.A00;
                            if (i3 == 3) {
                                A08();
                                AbstractC50863Ofy.A1O(this.A0E, 2);
                            } else if (i3 == 2) {
                                AbstractC50863Ofy.A1O(this.A0E, 2);
                            }
                        } else {
                            A09();
                            A0A();
                            C54053QnA c54053QnA = this.A0J;
                            long j5 = this.A07;
                            C133056Ng c133056Ng6 = c54053QnA.A04;
                            if (c133056Ng6 != null) {
                                c133056Ng6.A07(j5);
                            }
                        }
                        AbstractC93734aB.A1I(this.A09, Boolean.valueOf(zA1N3), 3);
                        A06();
                        return true;
                    } catch (Throwable th) {
                        AbstractC93734aB.A1I(this.A09, Boolean.valueOf(zA1N3), 3);
                        throw th;
                    }
                case 2:
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    InterfaceC56006RuA interfaceC56006RuA2 = this.A0O;
                    if (interfaceC56006RuA2 != null) {
                        if (this.A01 <= 0) {
                            C54053QnA c54053QnA2 = this.A0J;
                            long j6 = this.A07;
                            C133056Ng c133056Ng7 = c54053QnA2.A04;
                            if (c133056Ng7 != null) {
                                c133056Ng7.A07(j6);
                            }
                            C133056Ng c133056Ng8 = c54053QnA2.A04;
                            if (c133056Ng8 == null) {
                                long j7 = this.A07;
                                C53988QkT c53988QkT = this.A0K;
                                C133046Nf c133046NfA01 = c133056Ng8 == null ? C54053QnA.A01(c53988QkT.A03, c54053QnA2, c53988QkT.A05, c53988QkT.A01, c53988QkT.A02) : C54053QnA.A00(c53988QkT.A03, c133056Ng8, c54053QnA2, j7);
                                if (c133046NfA01 == null) {
                                    this.A0O.Bjk();
                                } else {
                                    InterfaceC55898Rs0[] interfaceC55898Rs0Arr = this.A0m;
                                    C7B9 c7b9 = this.A0P;
                                    InterfaceC163387kN interfaceC163387kNAYe = this.A0I.AYe();
                                    InterfaceC56006RuA interfaceC56006RuA3 = this.A0O;
                                    C132666Lt c132666Lt = this.A0Q;
                                    C133056Ng c133056Ng9 = c54053QnA2.A04;
                                    C133056Ng c133056Ng10 = new C133056Ng(c133046NfA01, interfaceC56006RuA3, c7b9, c132666Lt, interfaceC163387kNAYe, interfaceC55898Rs0Arr, c133056Ng9 == null ? c133046NfA01.A03 : c133056Ng9.A00 + c133056Ng9.A02.A00);
                                    C133056Ng c133056Ng11 = c54053QnA2.A04;
                                    if (c133056Ng11 != null) {
                                        AbstractC116205dI.A06(AnonymousClass001.A1S(c54053QnA2.A05));
                                        c133056Ng11.A09(c133056Ng10);
                                    }
                                    c54053QnA2.A07 = null;
                                    c54053QnA2.A04 = c133056Ng10;
                                    c54053QnA2.A00++;
                                    c133056Ng10.A08.CiS(this, c133046NfA01.A03);
                                    A0L(true);
                                    A0I(false);
                                }
                                C54053QnA c54053QnA3 = this.A0J;
                                c133056Ng3 = c54053QnA3.A04;
                                int i4 = 0;
                                if (c133056Ng3 != null || c133056Ng3.A0A()) {
                                    A0L(false);
                                } else if (!this.A0K.A0A) {
                                    A0J(false);
                                }
                                c133056Ng4 = c54053QnA3.A05;
                                if (c133056Ng4 != null) {
                                    C133056Ng c133056Ng12 = c54053QnA3.A06;
                                    boolean z2 = false;
                                    while (this.A0b && c133056Ng4 != c133056Ng12) {
                                        long j8 = this.A07;
                                        C133056Ng c133056Ng13 = c133056Ng4.A01;
                                        if (j8 >= (!this.A0Y ? c133056Ng13.A00 : c133056Ng13.A02.A03 + c133056Ng13.A00)) {
                                            if (z2) {
                                                A06();
                                            }
                                            int i5 = 3;
                                            if (c133056Ng4.A02.A07) {
                                                i5 = 0;
                                            }
                                            C133056Ng c133056NgA06 = c54053QnA3.A06();
                                            A0D(c133056Ng4);
                                            C53988QkT c53988QkT2 = this.A0K;
                                            C133046Nf c133046Nf = c133056NgA06.A02;
                                            this.A0K = c53988QkT2.A01(c133046Nf.A04, c133046Nf.A03, c133046Nf.A02, A01());
                                            this.A0G.A00(i5);
                                            A0A();
                                            c133056Ng4 = c133056NgA06;
                                            z2 = true;
                                        } else if (c133056Ng12.A02.A05) {
                                            C133056Ng c133056Ng14 = c133056Ng12.A01;
                                            if (c133056Ng14 != null && c133056Ng14.A07) {
                                                while (true) {
                                                    InterfaceC56110RwA[] interfaceC56110RwAArr = this.A0l;
                                                    int length = interfaceC56110RwAArr.length;
                                                    if (i2 < length) {
                                                        InterfaceC56110RwA interfaceC56110RwA2 = interfaceC56110RwAArr[i2];
                                                        InterfaceC133076Ni interfaceC133076Ni = c133056Ng12.A0B[i2];
                                                        i2 = (interfaceC56110RwA2.BG3() == interfaceC133076Ni && (interfaceC133076Ni == null || interfaceC56110RwA2.BRm())) ? i2 + 1 : 0;
                                                    } else {
                                                        C132666Lt c132666Lt2 = c133056Ng12.A04;
                                                        C133056Ng c133056Ng15 = c54053QnA3.A06;
                                                        if (c133056Ng15 != null) {
                                                            boolean z3 = c133056Ng15.A01 != null;
                                                            AbstractC116205dI.A06(z3);
                                                            C133056Ng c133056Ng16 = c133056Ng15.A01;
                                                            c54053QnA3.A06 = c133056Ng16;
                                                            C132666Lt c132666Lt3 = c133056Ng16.A04;
                                                            boolean zA1N4 = AnonymousClass001.A1N((c133056Ng16.A08.Cku() > (-9223372036854775807L) ? 1 : (c133056Ng16.A08.Cku() == (-9223372036854775807L) ? 0 : -1)));
                                                            for (int i6 = 0; i6 < length; i6++) {
                                                                InterfaceC56110RwA interfaceC56110RwA3 = interfaceC56110RwAArr[i6];
                                                                C132636Lq[] c132636LqArr = c132666Lt2.A03;
                                                                if (c132636LqArr[i6] != null) {
                                                                    if (zA1N4) {
                                                                        interfaceC56110RwA3.Cy0();
                                                                    } else if (!interfaceC56110RwA3.BWF()) {
                                                                        InterfaceC132646Lr interfaceC132646Lr2 = c132666Lt3.A04[i6];
                                                                        C132636Lq[] c132636LqArr2 = c132666Lt3.A03;
                                                                        boolean zA1S = AnonymousClass001.A1S(c132636LqArr2[i6]);
                                                                        C132636Lq c132636Lq = c132636LqArr[i6];
                                                                        C132636Lq c132636Lq2 = c132636LqArr2[i6];
                                                                        if (zA1S && c132636Lq2.equals(c132636Lq)) {
                                                                            int length2 = interfaceC132646Lr2 != null ? interfaceC132646Lr2.length() : 0;
                                                                            C132756Mc[] c132756McArr = new C132756Mc[length2];
                                                                            for (int i7 = 0; i7 < length2; i7++) {
                                                                                c132756McArr[i7] = interfaceC132646Lr2.ApV(i7);
                                                                            }
                                                                            Log.e("ExoPlayerImplInternal", "replaceStream");
                                                                            InterfaceC133076Ni interfaceC133076Ni2 = c133056Ng16.A0B[i6];
                                                                            if (this.A0Y) {
                                                                                long j9 = c133056Ng16.A02.A03;
                                                                                j2 = c133056Ng16.A00;
                                                                                j3 = j9 + j2;
                                                                            } else {
                                                                                j3 = c133056Ng16.A00;
                                                                                j2 = j3;
                                                                            }
                                                                            interfaceC56110RwA3.CqI(c133056Ng16.A02.A04, interfaceC133076Ni2, c132756McArr, j3, j2);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                InterfaceC56110RwA[] interfaceC56110RwAArr2 = this.A0l;
                                                if (i4 < interfaceC56110RwAArr2.length) {
                                                    InterfaceC56110RwA interfaceC56110RwA4 = interfaceC56110RwAArr2[i4];
                                                    InterfaceC133076Ni interfaceC133076Ni3 = c133056Ng12.A0B[i4];
                                                    if (interfaceC133076Ni3 != null && interfaceC56110RwA4.BG3() == interfaceC133076Ni3 && interfaceC56110RwA4.BRm()) {
                                                        interfaceC56110RwA4.Cy0();
                                                    }
                                                    i4++;
                                                }
                                            }
                                        }
                                    }
                                    if (c133056Ng12.A02.A05) {
                                    }
                                }
                            } else {
                                if (!c133056Ng8.A02.A05 && c133056Ng8.A0A()) {
                                    c133056Ng8 = c54053QnA2.A04;
                                    if (c133056Ng8.A02.A00 != -9223372036854775807L && c54053QnA2.A00 < 100) {
                                    }
                                }
                                C54053QnA c54053QnA32 = this.A0J;
                                c133056Ng3 = c54053QnA32.A04;
                                int i42 = 0;
                                if (c133056Ng3 != null) {
                                    A0L(false);
                                    c133056Ng4 = c54053QnA32.A05;
                                    if (c133056Ng4 != null) {
                                    }
                                }
                            }
                            A06();
                            return true;
                        }
                        interfaceC56006RuA2.Bjk();
                    }
                    C54053QnA c54053QnA4 = this.A0J;
                    C133056Ng c133056Ng17 = c54053QnA4.A05;
                    if (c133056Ng17 != null) {
                        C133056Ng c133056Ng18 = c54053QnA4.A06;
                        AbstractC115865ce.A01("doSomeWork");
                        A0A();
                        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
                        c133056Ng17.A08.AOY(this.A0K.A0C - this.A04, this.A0g);
                        InterfaceC56110RwA[] interfaceC56110RwAArr3 = this.A0k;
                        int length3 = interfaceC56110RwAArr3.length;
                        boolean zA1W = AbstractC165627oS.A1W(length3, 1);
                        int i8 = 0;
                        boolean z4 = true;
                        boolean zBX2 = true;
                        boolean z5 = false;
                        while (true) {
                            String strA00 = AbstractC93724aA.A00(862);
                            if (i8 < length3) {
                                InterfaceC56110RwA interfaceC56110RwA5 = interfaceC56110RwAArr3[i8];
                                interfaceC56110RwA5.Cpp(this.A07, jElapsedRealtime);
                                if (c133056Ng18.A02.A05) {
                                    if (this.A0a) {
                                        if (interfaceC56110RwA5.BRm()) {
                                            interfaceC56110RwA5.Cy0();
                                        } else if (!this.A0X && this.A0K.A0C != -1) {
                                            long j10 = this.A0K.A0C - this.A0K.A02;
                                            UUID uuid = AbstractC51151Ol2.A04;
                                            if (Util.A0C(j10) > 1000) {
                                            }
                                        }
                                    } else if (!this.A0X || interfaceC56110RwA5.BRm()) {
                                    }
                                }
                                if (!(interfaceC56110RwA5 instanceof C132436Kw)) {
                                    if (zA1W) {
                                        zA1W = true;
                                        if (!interfaceC56110RwA5.BX2()) {
                                            zA1W = false;
                                        }
                                    }
                                }
                                if (zBX2) {
                                    zBX2 = interfaceC56110RwA5.BX2();
                                }
                                if (interfaceC56110RwA5.BaO() || interfaceC56110RwA5.BX2() || ((c133056Ng2 = this.A0J.A06.A01) != null && c133056Ng2.A07 && interfaceC56110RwA5.BRm())) {
                                    z = true;
                                } else {
                                    z = false;
                                    try {
                                        interfaceC56110RwA5.Bjl();
                                    } catch (OlL e2) {
                                        if (!e2.getClass().equals(OlL.class) || !this.A0Z) {
                                            throw e2;
                                        }
                                        long j11 = this.A06;
                                        if (j11 == -9223372036854775807L) {
                                            Log.w("ExoPlayerImplInternal", AbstractC10760Rg.A1C(strA00, e2));
                                            this.A06 = System.currentTimeMillis();
                                            if (this.A0W) {
                                                AbstractC93734aB.A1I(this.A09, e2, 4);
                                            }
                                        } else if (AbstractC50863Ofy.A0K(j11) > this.A08) {
                                            throw e2;
                                        }
                                    }
                                    this.A0L = interfaceC56110RwA5;
                                    z5 = true;
                                }
                                if (z4) {
                                    z4 = true;
                                    if (!z) {
                                        z4 = false;
                                    }
                                }
                                i8++;
                            } else {
                                if (!z4) {
                                    A07();
                                }
                                if (this.A0c && zA1W && !zBX2) {
                                    for (InterfaceC56110RwA interfaceC56110RwA6 : this.A0k) {
                                        if (interfaceC56110RwA6 instanceof C132436Kw) {
                                            interfaceC56110RwA6.Cpp(9223372036854775806L, 9223372036854775806L);
                                            zBX2 = interfaceC56110RwA6.BX2();
                                        }
                                    }
                                }
                                long j12 = c133056Ng17.A02.A00;
                                if (!zBX2 || ((j12 != -9223372036854775807L && j12 > this.A0K.A0C) || !c133056Ng17.A02.A05)) {
                                    C53988QkT c53988QkT3 = this.A0K;
                                    if (c53988QkT3.A00 != 2) {
                                        if (this.A0K.A00 == 3) {
                                            if (this.A0k.length == 0) {
                                                if (A0P()) {
                                                }
                                                this.A0d = this.A0b;
                                                InterfaceC56110RwA interfaceC56110RwA7 = this.A0L;
                                                if (interfaceC56110RwA7 != null) {
                                                    boolean z6 = interfaceC56110RwA7.BKj() == 1;
                                                    C53988QkT c53988QkT4 = this.A0K;
                                                    if (c53988QkT4.A00 != 2) {
                                                        C53988QkT c53988QkT5 = new C53988QkT(c53988QkT4.A03, c53988QkT4.A05, c53988QkT4.A04, c53988QkT4.A06, c53988QkT4.A07, c53988QkT4.A08, 2, c53988QkT4.A02, c53988QkT4.A01, c53988QkT4.A0B, c53988QkT4.A0D, c53988QkT4.A0C, c53988QkT4.A0A, z6);
                                                        C53988QkT.A00(c53988QkT4, c53988QkT5);
                                                        this.A0K = c53988QkT5;
                                                        this.A05 = System.currentTimeMillis();
                                                    }
                                                }
                                            }
                                        }
                                        if (this.A0K.A00 == 2) {
                                            InterfaceC56110RwA[] interfaceC56110RwAArr4 = this.A0k;
                                            int length4 = interfaceC56110RwAArr4.length;
                                            int i9 = 0;
                                            while (i9 < length4) {
                                                try {
                                                    interfaceC56110RwAArr4[i9].Bjl();
                                                } catch (OlL e3) {
                                                    if (!e3.getClass().equals(OlL.class) || !this.A0Z) {
                                                        throw e3;
                                                    }
                                                    long j13 = this.A06;
                                                    if (j13 == -9223372036854775807L) {
                                                        Log.w("ExoPlayerImplInternal", AbstractC10760Rg.A1C(strA00, e3));
                                                        this.A06 = System.currentTimeMillis();
                                                        if (this.A0W) {
                                                            AbstractC93734aB.A1I(this.A09, e3, 4);
                                                        }
                                                    } else if (AbstractC50863Ofy.A0K(j13) > this.A08) {
                                                        throw e3;
                                                    }
                                                }
                                                i9++;
                                                z5 = true;
                                            }
                                        }
                                        if ((!this.A0b && this.A0K.A00 == 3) || (i = this.A0K.A00) == 2) {
                                            j = this.A02;
                                        } else if (this.A0k.length != 0 || i == 4) {
                                            ((C6LR) this.A0E).A00.removeMessages(2);
                                            if (!z5) {
                                                this.A06 = -9223372036854775807L;
                                            }
                                            AbstractC115865ce.A00();
                                        } else {
                                            j = 1000;
                                        }
                                        InterfaceC165097nK interfaceC165097nK = this.A0E;
                                        ((C6LR) interfaceC165097nK).A00.removeMessages(2);
                                        ((C6LR) interfaceC165097nK).A00.sendEmptyMessageAtTime(2, jUptimeMillis + j);
                                        if (!z5) {
                                        }
                                        AbstractC115865ce.A00();
                                    } else if (this.A0k.length == 0) {
                                        if (A0P()) {
                                            interfaceC56110RwA = this.A0L;
                                            if (interfaceC56110RwA == null) {
                                                boolean z7 = interfaceC56110RwA.BKj() == 1;
                                                Integer num = this.A0T;
                                                C53988QkT c53988QkT6 = this.A0K;
                                                if (c53988QkT6.A00 != 3) {
                                                    C53988QkT c53988QkT7 = new C53988QkT(c53988QkT6.A03, c53988QkT6.A05, c53988QkT6.A04, c53988QkT6.A06, c53988QkT6.A07, num, 3, c53988QkT6.A02, c53988QkT6.A01, c53988QkT6.A0B, c53988QkT6.A0D, c53988QkT6.A0C, c53988QkT6.A0A, z7);
                                                    C53988QkT.A00(c53988QkT6, c53988QkT7);
                                                    this.A0K = c53988QkT7;
                                                    this.A05 = -1L;
                                                }
                                                if (this.A0b) {
                                                    A08();
                                                }
                                                this.A0L = null;
                                            }
                                        }
                                        if (this.A0K.A00 == 2) {
                                        }
                                        if (!this.A0b) {
                                            if (this.A0k.length != 0) {
                                            }
                                            ((C6LR) this.A0E).A00.removeMessages(2);
                                            if (!z5) {
                                            }
                                            AbstractC115865ce.A00();
                                        } else {
                                            if (this.A0k.length != 0) {
                                            }
                                            ((C6LR) this.A0E).A00.removeMessages(2);
                                            if (!z5) {
                                            }
                                            AbstractC115865ce.A00();
                                        }
                                    } else {
                                        if (z4) {
                                            if (c53988QkT3.A0A) {
                                                C54053QnA c54053QnA5 = this.A0J;
                                                C133056Ng c133056Ng19 = c54053QnA5.A04;
                                                if (c133056Ng19.A0A()) {
                                                    boolean z8 = c133056Ng19.A02.A05;
                                                    if (this.A0i && (c133056Ng = c54053QnA5.A05) != c54053QnA5.A04 && c133056Ng != null) {
                                                        C133056Ng c133056Ng20 = this.A0J.A05;
                                                        jAcc = (c133056Ng20 == null ? 0L : c133056Ng20.A08.Acc(this.A07 - c133056Ng20.A00)) + A00();
                                                    } else if (AbstractC116625dy.A02(EnumC116615dx.A0R)) {
                                                        long jA02 = c133056Ng19.A02();
                                                        C133056Ng c133056Ng21 = this.A0J.A04;
                                                        jAcc = c133056Ng21 == null ? 0L : jA02 - (this.A07 - c133056Ng21.A00);
                                                    } else {
                                                        jAcc = c133056Ng19.A08.Acc(this.A07 - c133056Ng19.A00);
                                                    }
                                                    C133056Ng c133056Ng22 = c54053QnA5.A05;
                                                    if (c133056Ng22 != null) {
                                                        c133056Ng19 = c133056Ng22;
                                                    }
                                                    C6O7 c6o7 = new C6O7(this.A0K.A03, C6M5.A03, c133056Ng19.A02.A04, this.A0F.B61().A01, this.A07 - c133056Ng19.A00, jAcc, -9223372036854775807L, this.A05, this.A0b, this.A0d);
                                                    if (!z8 && !this.A0I.D8u(c6o7)) {
                                                        this.A0T = C0RG.A0u;
                                                    }
                                                }
                                            }
                                            interfaceC56110RwA = this.A0L;
                                            if (interfaceC56110RwA == null) {
                                            }
                                        }
                                        if (this.A0K.A00 == 3) {
                                        }
                                        if (this.A0K.A00 == 2) {
                                        }
                                        if (!this.A0b) {
                                        }
                                    }
                                } else {
                                    A0B(4);
                                }
                                A09();
                                if (this.A0K.A00 == 2) {
                                }
                                if (!this.A0b) {
                                }
                            }
                        }
                    } else {
                        A07();
                        InterfaceC165097nK interfaceC165097nK2 = this.A0E;
                        ((C6LR) interfaceC165097nK2).A00.removeMessages(2);
                        ((C6LR) interfaceC165097nK2).A00.sendEmptyMessageAtTime(2, jUptimeMillis + 10);
                    }
                    A06();
                    return true;
                case 3:
                    C52514Poh c52514Poh = (C52514Poh) message.obj;
                    C53548QNn c53548QNn = this.A0G;
                    c53548QNn.A01++;
                    Pair pairA03 = A03(c52514Poh, true);
                    try {
                        if (pairA03 == null) {
                            c132726LzA08 = A04();
                            jA082 = -9223372036854775807L;
                            jA08 = -9223372036854775807L;
                        } else {
                            Object obj2 = pairA03.first;
                            jA08 = AbstractC93734aB.A08(pairA03.second);
                            c132726LzA08 = this.A0J.A08(this.A0K.A03, obj2);
                            if (!c132726LzA08.A00()) {
                                jA082 = AbstractC93734aB.A08(pairA03.second);
                                zA1O = AnonymousClass001.A1O((c52514Poh.A01 > (-9223372036854775807L) ? 1 : (c52514Poh.A01 == (-9223372036854775807L) ? 0 : -1)));
                                if (this.A0O != null || this.A01 > 0) {
                                    this.A0H = c52514Poh;
                                } else if (jA082 == -9223372036854775807L) {
                                    A0B(4);
                                    A0N(false, true, false);
                                } else {
                                    if (c132726LzA08.equals(this.A0K.A05)) {
                                        C133056Ng c133056Ng23 = this.A0J.A05;
                                        jAY9 = (c133056Ng23 == null || jA082 == 0) ? jA082 : c133056Ng23.A08.AY9(this.A0M, jA082);
                                        UUID uuid2 = AbstractC51151Ol2.A04;
                                        if (Util.A0C(jAY9) == Util.A0C(this.A0K.A0C)) {
                                            jA082 = this.A0K.A0C;
                                        }
                                    } else {
                                        jAY9 = jA082;
                                    }
                                    C54053QnA c54053QnA6 = this.A0J;
                                    long jA022 = A02(c132726LzA08, jAY9, AbstractC93744aC.A1X(c54053QnA6.A05, c54053QnA6.A06));
                                    zA1O |= jA082 != jA022;
                                    jA082 = jA022;
                                }
                                this.A0K = this.A0K.A01(c132726LzA08, jA082, jA08, A01());
                                if (zA1O) {
                                    c53548QNn.A00(2);
                                }
                                A06();
                                return true;
                            }
                            jA082 = 0;
                        }
                        if (this.A0O != null) {
                            this.A0H = c52514Poh;
                            this.A0K = this.A0K.A01(c132726LzA08, jA082, jA08, A01());
                            if (zA1O) {
                            }
                        }
                        A06();
                        return true;
                    } catch (Throwable th2) {
                        this.A0K = this.A0K.A01(c132726LzA08, jA082, jA08, A01());
                        if (zA1O) {
                            c53548QNn.A00(2);
                        }
                        throw th2;
                    }
                    zA1O = true;
                    break;
                case 4:
                    C6K1 c6k1 = (C6K1) message.obj;
                    this.A0F.D2u(c6k1);
                    C6MD c6md = this.A0S;
                    if (c6md != null) {
                        c6md.D2u(c6k1);
                    }
                    C6MA c6ma = this.A0N;
                    if (c6ma != null) {
                        c6ma.D2u(c6k1);
                    }
                    A06();
                    return true;
                case 5:
                    this.A0M = (C116795eF) message.obj;
                    A06();
                    return true;
                case 6:
                    A0M(AnonymousClass001.A1N(message.arg1), true);
                    A06();
                    return true;
                case 7:
                    A0N(true, true, true);
                    this.A0I.COu(C6M5.A03);
                    A0B(1);
                    this.A0A.quit();
                    synchronized (this) {
                        try {
                            this.A0e = true;
                            notifyAll();
                        } finally {
                        }
                    }
                    return true;
                case 8:
                    C52427Pn8 c52427Pn8 = (C52427Pn8) message.obj;
                    if (c52427Pn8.A01 == this.A0O) {
                        C53988QkT c53988QkT8 = this.A0K;
                        Timeline timeline = c53988QkT8.A03;
                        Timeline timeline2 = c52427Pn8.A00;
                        C53988QkT c53988QkT9 = new C53988QkT(timeline2, c53988QkT8.A05, c53988QkT8.A04, c53988QkT8.A06, c53988QkT8.A07, c53988QkT8.A08, c53988QkT8.A00, c53988QkT8.A02, c53988QkT8.A01, c53988QkT8.A0B, c53988QkT8.A0D, c53988QkT8.A0C, c53988QkT8.A0A, c53988QkT8.A09);
                        C53988QkT.A00(c53988QkT8, c53988QkT9);
                        this.A0K = c53988QkT9;
                        ArrayList arrayList = this.A0U;
                        int size = arrayList.size();
                        while (true) {
                            size--;
                            if (size < 0) {
                                Collections.sort(arrayList);
                                int i10 = this.A01;
                                if (i10 > 0) {
                                    this.A0G.A01 += i10;
                                    this.A01 = 0;
                                    C52514Poh c52514Poh2 = this.A0H;
                                    if (c52514Poh2 != null) {
                                        pairA09 = A03(c52514Poh2, true);
                                        this.A0H = null;
                                        if (pairA09 == null) {
                                            A0B(4);
                                            A0N(false, true, false);
                                        }
                                        obj = pairA09.first;
                                        jA083 = AbstractC93734aB.A08(pairA09.second);
                                        C132726Lz c132726LzA082 = this.A0J.A08(timeline2, obj);
                                        C53988QkT c53988QkT10 = this.A0K;
                                        c53988QkTA01 = c53988QkT10.A01(c132726LzA082, c132726LzA082.A00() ? 0L : jA083, jA083, c53988QkT10.A0D);
                                    } else if (this.A0K.A02 == -9223372036854775807L) {
                                        if (!timeline2.A0D()) {
                                            pairA09 = timeline2.A09(this.A0B, this.A0C, timeline2.A07(this.A0h), -9223372036854775807L);
                                            obj = pairA09.first;
                                            jA083 = AbstractC93734aB.A08(pairA09.second);
                                            C132726Lz c132726LzA0822 = this.A0J.A08(timeline2, obj);
                                            C53988QkT c53988QkT102 = this.A0K;
                                            c53988QkTA01 = c53988QkT102.A01(c132726LzA0822, c132726LzA0822.A00() ? 0L : jA083, jA083, c53988QkT102.A0D);
                                        }
                                        A0B(4);
                                        A0N(false, true, false);
                                    }
                                    this.A0K = c53988QkTA01;
                                } else {
                                    C53988QkT c53988QkT11 = this.A0K;
                                    obj = c53988QkT11.A05.A04;
                                    jA083 = c53988QkT11.A01;
                                    if (!timeline.A0D()) {
                                        C54053QnA c54053QnA7 = this.A0J;
                                        C133056Ng c133056Ng24 = c54053QnA7.A05;
                                        if (c133056Ng24 == null) {
                                            c133056Ng24 = c54053QnA7.A04;
                                        }
                                        if (c133056Ng24 != null) {
                                            obj = c133056Ng24.A09;
                                        }
                                        int iA06 = timeline2.A06(obj);
                                        if (iA06 == -1) {
                                            Object objA05 = A05(timeline, timeline2, obj);
                                            if (objA05 != null) {
                                                Pair pairA092 = timeline2.A09(this.A0B, this.A0C, timeline2.A0B(this.A0B, objA05).A00, -9223372036854775807L);
                                                Object obj3 = pairA092.first;
                                                long jA084 = AbstractC93734aB.A08(pairA092.second);
                                                C132726Lz c132726LzA083 = c54053QnA7.A08(timeline2, obj3);
                                                if (c133056Ng24 != null) {
                                                    while (c133056Ng24.A01 != null) {
                                                        c133056Ng24 = c133056Ng24.A01;
                                                        if (c133056Ng24.A02.A04.equals(c132726LzA083)) {
                                                            c133056Ng24.A02 = c54053QnA7.A07(timeline2, c133056Ng24.A02);
                                                        }
                                                    }
                                                }
                                                j4 = c132726LzA083.A00() ? 0L : jA084;
                                                C54053QnA c54053QnA8 = this.A0J;
                                                c53988QkTA01 = this.A0K.A01(c132726LzA083, A02(c132726LzA083, j4, AbstractC93744aC.A1X(c54053QnA8.A05, c54053QnA8.A06)), jA084, A01());
                                            }
                                            A0B(4);
                                            A0N(false, true, false);
                                        } else {
                                            C132726Lz c132726Lz = this.A0K.A05;
                                            if (c132726Lz.A00()) {
                                                C132726Lz c132726LzA084 = c54053QnA7.A08(timeline2, Integer.valueOf(iA06));
                                                if (!c132726LzA084.equals(c132726Lz)) {
                                                    j4 = c132726LzA084.A00() ? 0L : jA083;
                                                    C54053QnA c54053QnA9 = this.A0J;
                                                    c53988QkTA01 = this.A0K.A01(c132726LzA084, A02(c132726LzA084, j4, AbstractC93744aC.A1X(c54053QnA9.A05, c54053QnA9.A06)), jA083, A01());
                                                }
                                            }
                                            long j14 = this.A07;
                                            int iA062 = timeline2.A06(c132726Lz.A04);
                                            C133056Ng c133056Ng25 = c54053QnA7.A05;
                                            if (c133056Ng25 == null) {
                                                c133056Ng25 = c54053QnA7.A04;
                                            }
                                            C133056Ng c133056Ng26 = c133056Ng25;
                                            C133056Ng c133056Ng27 = null;
                                            while (c133056Ng25 != null) {
                                                if (c133056Ng27 == null) {
                                                    c133056Ng25.A02 = c54053QnA7.A07(timeline2, c133056Ng25.A02);
                                                } else {
                                                    if (iA062 != -1 && c133056Ng25.A09.equals(timeline2.A0C(iA062)) && (c133046NfA00 = C54053QnA.A00(timeline2, c133056Ng27, c54053QnA7, j14)) != null) {
                                                        C133046Nf c133046NfA07 = c54053QnA7.A07(timeline2, c133056Ng25.A02);
                                                        c133056Ng25.A02 = c133046NfA07;
                                                        if (c133046NfA07.A03 != c133046NfA00.A03 || c133046NfA07.A01 != c133046NfA00.A01 || !c133046NfA07.A04.equals(c133046NfA00.A04)) {
                                                        }
                                                    }
                                                    if (!(!c54053QnA7.A0A(c133056Ng27))) {
                                                        A0K(false);
                                                    }
                                                    A0I(false);
                                                }
                                                if (c133056Ng25.A02.A07) {
                                                    iA062 = timeline2.A05(c54053QnA7.A09, c54053QnA7.A0A, iA062, c54053QnA7.A01, c54053QnA7.A08);
                                                }
                                                c133056Ng25 = c133056Ng25.A01;
                                                c133056Ng27 = c133056Ng26;
                                                c133056Ng26 = c133056Ng25;
                                            }
                                            A0I(false);
                                        }
                                        this.A0K = c53988QkTA01;
                                    } else if (!timeline2.A0D()) {
                                        C132726Lz c132726LzA08222 = this.A0J.A08(timeline2, obj);
                                        C53988QkT c53988QkT1022 = this.A0K;
                                        c53988QkTA01 = c53988QkT1022.A01(c132726LzA08222, c132726LzA08222.A00() ? 0L : jA083, jA083, c53988QkT1022.A0D);
                                        this.A0K = c53988QkTA01;
                                    }
                                }
                            } else if (!A0Q((RKC) arrayList.get(size))) {
                                ((RKC) arrayList.get(size)).A02.A04(false);
                                arrayList.remove(size);
                            }
                        }
                    }
                    A06();
                    return true;
                case 9:
                    InterfaceC165217nY interfaceC165217nY = (InterfaceC165217nY) message.obj;
                    C54053QnA c54053QnA10 = this.A0J;
                    C133056Ng c133056Ng28 = c54053QnA10.A04;
                    if (c133056Ng28 != null && c133056Ng28.A08 == interfaceC165217nY) {
                        c133056Ng28.A08(this.A0K.A03, this.A0F.B61().A01);
                        A0H(c133056Ng28.A03, c133056Ng28.A04);
                        if (c54053QnA10.A05 == null) {
                            A0C(c54053QnA10.A06().A02.A03);
                            A0D(null);
                        }
                        A0J(false);
                    }
                    A06();
                    return true;
                case 10:
                    InterfaceC165217nY interfaceC165217nY2 = (InterfaceC165217nY) message.obj;
                    C133056Ng c133056Ng29 = this.A0J.A04;
                    if (c133056Ng29 != null && c133056Ng29.A08 == interfaceC165217nY2) {
                        c133056Ng29.A07(this.A07);
                        A0J(false);
                    }
                    A06();
                    return true;
                case 11:
                    C54053QnA c54053QnA11 = this.A0J;
                    if (c54053QnA11.A05 != null) {
                        float f = this.A0F.B61().A01;
                        C133056Ng c133056Ng30 = c54053QnA11.A05;
                        if (c133056Ng30 != null && c133056Ng30.A07) {
                            C132666Lt c132666LtA04 = c133056Ng30.A04(this.A0K.A03, f);
                            C133056Ng c133056Ng31 = c54053QnA11.A05;
                            boolean zA0A = c54053QnA11.A0A(c133056Ng31);
                            InterfaceC56110RwA[] interfaceC56110RwAArr5 = this.A0l;
                            int length5 = interfaceC56110RwAArr5.length;
                            boolean[] zArr = new boolean[length5];
                            long jA03 = c133056Ng31.A03(c132666LtA04, zArr, this.A0K.A0C, zA0A);
                            C53988QkT c53988QkT12 = this.A0K;
                            if (c53988QkT12.A00 != 4 && jA03 != c53988QkT12.A0C) {
                                C53988QkT c53988QkT13 = this.A0K;
                                this.A0K = c53988QkT13.A01(c53988QkT13.A05, jA03, c53988QkT13.A01, A01());
                                this.A0G.A00(4);
                                A0C(jA03);
                            }
                            boolean[] zArr2 = new boolean[length5];
                            int i11 = 0;
                            for (int i12 = 0; i12 < length5; i12++) {
                                InterfaceC56110RwA interfaceC56110RwA8 = interfaceC56110RwAArr5[i12];
                                zArr2[i12] = AnonymousClass001.A1N(interfaceC56110RwA8.BFJ());
                                InterfaceC133076Ni interfaceC133076Ni4 = c133056Ng31.A0B[i12];
                                if (interfaceC133076Ni4 != null) {
                                    i11++;
                                }
                                if (zArr2[i12]) {
                                    if (interfaceC133076Ni4 != interfaceC56110RwA8.BG3()) {
                                        A0G(interfaceC56110RwA8);
                                    } else if (zArr[i12]) {
                                        interfaceC56110RwA8.Cs3(this.A07);
                                    }
                                }
                            }
                            this.A0K = this.A0K.A02(c133056Ng31.A03, c133056Ng31.A04);
                            A0O(zArr2, i11);
                            A0I(true);
                            if (this.A0K.A00 != 4) {
                                A0J(false);
                                A0A();
                                AbstractC50863Ofy.A1O(this.A0E, 2);
                            }
                        }
                    }
                    A06();
                    return true;
                case 12:
                    int i13 = message.arg1;
                    this.A03 = i13;
                    C54053QnA c54053QnA12 = this.A0J;
                    Timeline timeline3 = this.A0K.A03;
                    c54053QnA12.A01 = i13;
                    if (!C54053QnA.A04(timeline3, c54053QnA12)) {
                        A0K(true);
                    }
                    A0I(false);
                    A06();
                    return true;
                case 13:
                    boolean zA1N5 = AnonymousClass001.A1N(message.arg1);
                    this.A0h = zA1N5;
                    C54053QnA c54053QnA13 = this.A0J;
                    Timeline timeline4 = this.A0K.A03;
                    c54053QnA13.A08 = zA1N5;
                    if (!C54053QnA.A04(timeline4, c54053QnA13)) {
                        A0K(true);
                    }
                    A0I(false);
                    A06();
                    return true;
                case 14:
                    c6mz = (C6MZ) message.obj;
                    if (c6mz.A02 == -9223372036854775807L) {
                        A0E(c6mz);
                    } else if (this.A0O == null || this.A01 > 0) {
                        ArrayList arrayList2 = this.A0U;
                        RKC rkc = new RKC();
                        rkc.A02 = c6mz;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayList2.add(rkc);
                    } else {
                        RKC rkc2 = new RKC();
                        rkc2.A02 = c6mz;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (A0Q(rkc2)) {
                            ArrayList arrayList3 = this.A0U;
                            arrayList3.add(rkc2);
                            Collections.sort(arrayList3);
                        } else {
                            c6mz.A04(false);
                        }
                    }
                    A06();
                    return true;
                case 15:
                    c6mz = (C6MZ) message.obj;
                    Looper looper = c6mz.A03;
                    if (looper.getThread().isAlive()) {
                        this.A0D.AKX(null, looper).A00.post(new Runnable() { // from class: X.RPO
                            public static final String __redex_internal_original_name = "ExoPlayerImplInternal$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    C54283Qzd.A0F(c6mz);
                                } catch (Ot0 e4) {
                                    Log.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e4);
                                    throw AnonymousClass001.A0U(e4);
                                }
                            }
                        });
                        A06();
                        return true;
                    }
                    Log.w("TAG", AbstractC93724aA.A00(869));
                    c6mz.A04(false);
                    A06();
                    return true;
                case 16:
                    A06();
                    return true;
                case 17:
                    this.A0G.A01++;
                    throw AnonymousClass001.A0R("mediaPeriodId");
                case 18:
                    throw AnonymousClass001.A0R("periodPositionUs");
                default:
                    return false;
            }
        } catch (Ot0 e4) {
            e = e4;
            Log.e("ExoPlayerImplInternal", "Playback error.", e);
            c54283QzdA0M3.A0M(false, false);
            handler = c54283QzdA0M3.A09;
            AbstractC93734aB.A1I(handler, e, 2);
            c54283QzdA06.A06();
            return true;
        } catch (IOException e5) {
            Log.e("ExoPlayerImplInternal", "Source error.", e5);
            c54283QzdA0M2.A0M(false, false);
            handler = c54283QzdA0M2.A09;
            e = Ot0.A01(e5, 2000);
            AbstractC93734aB.A1I(handler, e, 2);
            c54283QzdA06.A06();
            return true;
        } catch (RuntimeException e6) {
            Log.e("ExoPlayerImplInternal", "Internal runtime error.", e6);
            c54283QzdA0M.A0M(false, false);
            handler = c54283QzdA0M.A09;
            e = Ot0.A02(e6, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            AbstractC93734aB.A1I(handler, e, 2);
            c54283QzdA06.A06();
            return true;
        }
    }
}
