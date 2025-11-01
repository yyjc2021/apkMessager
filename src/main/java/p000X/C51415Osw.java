package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import com.google.common.base.Supplier;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Osw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51415Osw extends C7AQ implements InterfaceC165147nR {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public C132346Kn A07;
    public C132526Lf A08;
    public C132526Lf A09;
    public C132526Lf A0A;
    public C6K1 A0B;
    public C132686Lv A0C;
    public C6KV A0D;
    public C6MG A0E;
    public C6MU A0F;
    public Ot0 A0G;
    public C53988QkT A0H;
    public C116795eF A0I;
    public InterfaceC165137nQ A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public InterfaceC56006RuA A0O;
    public InterfaceC161827hk A0P;
    public boolean A0Q;
    public final Handler A0R;
    public final Handler A0S;
    public final Looper A0T;
    public final C132686Lv A0U;
    public final InterfaceC165017nC A0V;
    public final C6LS A0W;
    public final InterfaceC111315Jt A0X;
    public final C6JR A0Y;
    public final R0M A0Z;
    public final C54283Qzd A0a;
    public final InterfaceC165137nQ A0b;
    public final C7B9 A0c;
    public final C132666Lt A0d;
    public final CopyOnWriteArraySet A0e;
    public final CopyOnWriteArraySet A0f;
    public final InterfaceC56110RwA[] A0g;

    public C51415Osw(InterfaceC111315Jt interfaceC111315Jt, Supplier supplier, Supplier supplier2, Supplier supplier3, Supplier supplier4, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        InterfaceC56110RwA[] interfaceC56110RwAArrALb = ((InterfaceC55598RlL) supplier3.get()).ALb(null, null);
        C7B9 c7b9 = (C7B9) supplier4.get();
        InterfaceC164887mv interfaceC164887mv = (InterfaceC164887mv) supplier2.get();
        C5Jz c5Jz = (C5Jz) supplier.get();
        this.A0J = new C54259QzD(this);
        C6JR c6jr = new C6JR();
        this.A0Y = c6jr;
        try {
            this.A0K = z4;
            int length = interfaceC56110RwAArrALb.length;
            AbstractC116205dI.A06(C18O.A1T(length));
            this.A0g = interfaceC56110RwAArrALb;
            AbstractC116205dI.A01(c7b9);
            this.A0c = c7b9;
            this.A0M = false;
            this.A04 = 0;
            C132526Lf c132526Lf = C132526Lf.A0Y;
            this.A08 = c132526Lf;
            this.A09 = c132526Lf;
            this.A0A = c132526Lf;
            this.A07 = C132346Kn.A02;
            this.A0f = new CopyOnWriteArraySet();
            this.A0b = this.A0J;
            C116795eF c116795eF = C116795eF.A03;
            this.A0I = c116795eF;
            this.A0Z = new R0M();
            C132666Lt c132666Lt = new C132666Lt(C132656Ls.A01, null, new C132636Lq[length], new InterfaceC132646Lr[length]);
            this.A0d = c132666Lt;
            this.A0W = new C6LS();
            C132676Lu c132676Lu = new C132676Lu();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28};
            int i = 0;
            do {
                c132676Lu.A01(iArr[i]);
                i++;
            } while (i < 21);
            c132676Lu.A01(29);
            C132686Lv c132686Lv = C132686Lv.A01;
            C132686Lv c132686Lv2 = new C132686Lv(c132676Lu.A00());
            this.A0U = c132686Lv2;
            C132676Lu c132676Lu2 = new C132676Lu();
            c132676Lu2.A02(c132686Lv2.A00);
            c132676Lu2.A01(4);
            c132676Lu2.A01(10);
            this.A0C = new C132686Lv(c132676Lu2.A00());
            this.A0E = C6MG.A01;
            this.A0B = C6K1.A03;
            this.A0T = Looper.myLooper();
            HandlerC51358Orc handlerC51358Orc = new HandlerC51358Orc(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper(), this, 0);
            this.A0R = handlerC51358Orc;
            this.A0X = interfaceC111315Jt;
            this.A0V = this;
            Timeline timeline = Timeline.A00;
            C6M2 c6m2 = C6M2.A03;
            this.A0H = new C53988QkT(timeline, c6m2, c132666Lt, 0L);
            boolean z11 = this.A0M;
            int i2 = this.A04;
            C6M5 c6m5 = C6M5.A03;
            C54283Qzd c54283Qzd = new C54283Qzd();
            c54283Qzd.A06 = -9223372036854775807L;
            c54283Qzd.A0T = C0RG.A00;
            c54283Qzd.A0l = interfaceC56110RwAArrALb;
            c54283Qzd.A0P = c7b9;
            c54283Qzd.A0Q = c132666Lt;
            c54283Qzd.A0I = interfaceC164887mv;
            c54283Qzd.A0R = c5Jz;
            c54283Qzd.A0b = z11;
            c54283Qzd.A03 = i2;
            c54283Qzd.A0h = false;
            c54283Qzd.A09 = handlerC51358Orc;
            c54283Qzd.A0D = interfaceC111315Jt;
            c54283Qzd.A0J = new C54053QnA();
            c54283Qzd.A0X = z3;
            c54283Qzd.A0V = z;
            c54283Qzd.A0f = z8;
            c54283Qzd.A08 = j;
            c54283Qzd.A0W = z2;
            c54283Qzd.A0j = z10;
            c54283Qzd.A0i = z9;
            c54283Qzd.A0a = z6;
            c54283Qzd.A0c = z7;
            c54283Qzd.A0Y = z5;
            int iA00 = AbstractC116625dy.A00(EnumC116635dz.A02);
            c54283Qzd.A02 = iA00 <= 0 ? 10 : iA00;
            c54283Qzd.A0Z = C18O.A1T((j > 0L ? 1 : (j == 0L ? 0 : -1)));
            c54283Qzd.A04 = interfaceC164887mv.Aan(c6m5);
            c54283Qzd.A0g = interfaceC164887mv.Csf(c6m5);
            c54283Qzd.A0M = c116795eF;
            c54283Qzd.A0K = new C53988QkT(timeline, c6m2, c132666Lt, -9223372036854775807L);
            c54283Qzd.A0G = new C53548QNn();
            InterfaceC55898Rs0[] interfaceC55898Rs0Arr = new InterfaceC55898Rs0[length];
            c54283Qzd.A0m = interfaceC55898Rs0Arr;
            for (int i3 = 0; i3 < length; i3++) {
                InterfaceC56110RwA interfaceC56110RwA = interfaceC56110RwAArrALb[i3];
                interfaceC56110RwA.BTW(interfaceC111315Jt, c6m5, i3);
                interfaceC55898Rs0Arr[i3] = interfaceC56110RwA.Ae0();
            }
            c54283Qzd.A0F = new C6M9(interfaceC111315Jt, c54283Qzd);
            c54283Qzd.A0N = new C6MA(interfaceC111315Jt);
            c54283Qzd.A0S = z10 ? new C6MD(interfaceC111315Jt) : null;
            c54283Qzd.A0U = AnonymousClass001.A0t();
            c54283Qzd.A0k = new InterfaceC56110RwA[0];
            c54283Qzd.A0C = new C6LW();
            c54283Qzd.A0B = new C6LS();
            c7b9.A00 = c54283Qzd;
            c7b9.A01 = c5Jz;
            HandlerThread handlerThreadA08 = AbstractC93744aC.A08("ExoPlayerImplInternal:Handler", -16);
            c54283Qzd.A0A = handlerThreadA08;
            c54283Qzd.A0E = interfaceC111315Jt.AKX(c54283Qzd, AbstractC50863Ofy.A0L(handlerThreadA08));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0a = c54283Qzd;
            this.A0D = C6KV.A03;
            this.A0F = C6MU.A02;
            this.A0S = AbstractC36437HSs.A0W(c54283Qzd.A0A);
            this.A0e = new CopyOnWriteArraySet();
            c6jr.A03();
        } catch (Throwable th) {
            this.A0Y.A03();
            throw th;
        }
    }

    private C53988QkT A00(int i, boolean z, boolean z2) {
        long jA0C;
        C6M2 c6m2;
        C132666Lt c132666Lt;
        if (z) {
            this.A01 = 0;
            this.A00 = 0;
            jA0C = 0;
            this.A06 = 0L;
        } else {
            this.A01 = Ahj();
            this.A00 = Ahm();
            this.A06 = Aho();
            if (A05()) {
                jA0C = this.A05;
            } else {
                long j = this.A0H.A0C;
                UUID uuid = AbstractC51151Ol2.A04;
                jA0C = Util.A0C(j);
            }
        }
        this.A05 = jA0C;
        Timeline timeline = z2 ? Timeline.A00 : this.A0H.A03;
        C53988QkT c53988QkT = this.A0H;
        C132726Lz c132726Lz = c53988QkT.A05;
        long j2 = c53988QkT.A02;
        long j3 = c53988QkT.A01;
        if (z2) {
            c6m2 = C6M2.A03;
            c132666Lt = this.A0d;
        } else {
            c6m2 = c53988QkT.A06;
            c132666Lt = c53988QkT.A07;
        }
        return new C53988QkT(timeline, c132726Lz, c132726Lz, c6m2, c132666Lt, C0RG.A00, i, j2, j3, j2, 0L, j2, false, false);
    }

    private C6MZ A01(InterfaceC55597RlK interfaceC55597RlK) {
        int iAhj = Ahj();
        C54283Qzd c54283Qzd = this.A0a;
        Timeline timeline = this.A0H.A03;
        if (iAhj == -1) {
            iAhj = 0;
        }
        return new C6MZ(c54283Qzd.A0A.getLooper(), timeline, this.A0X, c54283Qzd, interfaceC55597RlK, iAhj);
    }

    private void A02() {
        if (this.A0K) {
            this.A0Y.A01();
            Thread threadCurrentThread = Thread.currentThread();
            Looper looper = this.A0T;
            if (threadCurrentThread != looper.getThread()) {
                Log.w("ExoPlayerImpl", String.format(Locale.US, "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", threadCurrentThread.getName(), looper.getThread().getName()), this.A0Q ? null : AbstractC50863Ofy.A0g());
                this.A0Q = true;
            }
        }
    }

    private void A03(int i, int i2, Object obj) {
        for (InterfaceC56110RwA interfaceC56110RwA : this.A0g) {
            if (interfaceC56110RwA.BKj() == i) {
                C6MZ c6mzA01 = A01(interfaceC56110RwA);
                c6mzA01.A02(i2);
                c6mzA01.A03(obj);
                c6mzA01.A01();
            }
        }
    }

    public static void A04(C51415Osw c51415Osw, C53988QkT c53988QkT, int i, int i2, boolean z) {
        C53988QkT c53988QkT2 = c51415Osw.A0H;
        boolean zA1X = AbstractC93744aC.A1X(c53988QkT2.A03, c53988QkT.A03);
        boolean zA1U = AbstractC93754aD.A1U(c53988QkT2.A00, c53988QkT.A00);
        boolean zA1U2 = AbstractC93754aD.A1U(c53988QkT2.A0A ? 1 : 0, c53988QkT.A0A ? 1 : 0);
        boolean z2 = c53988QkT2.A07 != c53988QkT.A07;
        c51415Osw.A0H = c53988QkT;
        if (zA1X || i2 == 0) {
            Iterator it = c51415Osw.A0f.iterator();
            while (it.hasNext()) {
                ((InterfaceC56027RuY) it.next()).CaB(c51415Osw.A0H.A03);
            }
        }
        if (z) {
            Iterator it2 = c51415Osw.A0f.iterator();
            while (it2.hasNext()) {
                ((InterfaceC56027RuY) it2.next()).CLE(i);
            }
        }
        if (z2) {
            ((Ok2) c51415Osw.A0c).A00 = (C133446Ov) c51415Osw.A0H.A07.A02;
            Iterator it3 = c51415Osw.A0f.iterator();
            while (it3.hasNext()) {
                ((InterfaceC56027RuY) it3.next()).Cb6(c51415Osw.A0H.A07.A01);
            }
        }
        if (zA1U2) {
            Iterator it4 = c51415Osw.A0f.iterator();
            while (it4.hasNext()) {
                it4.next();
            }
        }
        if (zA1U) {
            Iterator it5 = c51415Osw.A0f.iterator();
            while (it5.hasNext()) {
                ((InterfaceC56027RuY) it5.next()).CL2(c51415Osw.A0N, c51415Osw.A0H.A00);
            }
        }
    }

    private boolean A05() {
        return this.A0H.A03.A0D() || this.A02 > 0;
    }

    @Override // p000X.C7AQ
    public void A0L(int i, long j) {
        boolean zA0D;
        long jA0B;
        if (i != -1) {
            Timeline timeline = this.A0H.A03;
            if (i < 0 || (!(zA0D = timeline.A0D()) && i >= timeline.A02())) {
                throw new C52326Pkh(timeline, i, j);
            }
            this.A02++;
            int iA06 = 0;
            if (Ba6()) {
                Log.w("ExoPlayerImpl", AbstractC93724aA.A00(1570));
                this.A0R.obtainMessage(0, 1, -1, this.A0H).sendToTarget();
                return;
            }
            this.A01 = i;
            if (zA0D) {
                this.A06 = j == -9223372036854775807L ? 0L : j;
            } else {
                if (j == -9223372036854775807L) {
                    jA0B = AbstractC93744aC.A0B(super.A00, timeline, i).A02;
                } else {
                    UUID uuid = AbstractC51151Ol2.A04;
                    jA0B = Util.A0B(j);
                }
                Pair pairA09 = timeline.A09(this.A0W, super.A00, i, jA0B);
                UUID uuid2 = AbstractC51151Ol2.A04;
                this.A06 = Util.A0C(jA0B);
                iA06 = timeline.A06(pairA09.first);
            }
            this.A00 = iA06;
            C54283Qzd c54283Qzd = this.A0a;
            UUID uuid3 = AbstractC51151Ol2.A04;
            long jA0B2 = Util.A0B(j);
            InterfaceC165097nK interfaceC165097nK = c54283Qzd.A0E;
            C52514Poh c52514Poh = new C52514Poh();
            c52514Poh.A02 = timeline;
            c52514Poh.A00 = i;
            c52514Poh.A01 = jA0B2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC165097nK.A00(interfaceC165097nK, c52514Poh, 3);
            Iterator it = this.A0f.iterator();
            while (it.hasNext()) {
                ((InterfaceC56027RuY) it.next()).CLE(1);
            }
        }
    }

    public void A0M(boolean z) {
        if (z) {
            this.A0G = null;
            this.A0O = null;
        }
        C53988QkT c53988QkTA00 = A00(1, z, z);
        this.A02++;
        this.A0a.A0E.Bmy(6, z ? 1 : 0, 0).A01();
        A04(this, c53988QkTA00, 4, 1, false);
        this.A0E = new C6MG(C17700kr.A00);
    }

    @Override // p000X.InterfaceC165147nR
    public void A5I(InterfaceC55964RtM interfaceC55964RtM) {
        InterfaceC165137nQ interfaceC165137nQ = this.A0b;
        AbstractC116205dI.A01(interfaceC55964RtM);
        interfaceC165137nQ.A6G(interfaceC55964RtM);
    }

    @Override // p000X.InterfaceC165017nC
    public void A6F(InterfaceC56027RuY interfaceC56027RuY) {
        this.A0f.add(interfaceC56027RuY);
    }

    @Override // p000X.InterfaceC165147nR
    public void A6g(InterfaceC56006RuA interfaceC56006RuA) {
    }

    @Override // p000X.InterfaceC165147nR
    public C6MZ AL6(InterfaceC55597RlK interfaceC55597RlK) {
        A02();
        return A01(interfaceC55597RlK);
    }

    @Override // p000X.InterfaceC165017nC
    public long Ace() {
        long j;
        if (Ba6()) {
            C53988QkT c53988QkT = this.A0H;
            if (!c53988QkT.A04.equals(c53988QkT.A05)) {
                return Aki();
            }
            j = this.A0H.A0B;
            UUID uuid = AbstractC51151Ol2.A04;
        } else {
            if (A05()) {
                return this.A06;
            }
            C53988QkT c53988QkT2 = this.A0H;
            if (c53988QkT2.A04.A03 != c53988QkT2.A05.A03) {
                j = AbstractC93744aC.A0B(super.A00, c53988QkT2.A03, Ahj()).A03;
            } else {
                long j2 = c53988QkT2.A0B;
                C53988QkT c53988QkT3 = this.A0H;
                C132726Lz c132726Lz = c53988QkT3.A04;
                if (c132726Lz.A00()) {
                    c53988QkT3.A03.A0B(this.A0W, c132726Lz.A04);
                    c53988QkT3 = this.A0H;
                    c132726Lz = c53988QkT3.A04;
                    j2 = 0;
                }
                Timeline timeline = c53988QkT3.A03;
                Object obj = c132726Lz.A04;
                C6LS c6ls = this.A0W;
                timeline.A0B(c6ls, obj);
                j = j2 + c6ls.A02;
            }
        }
        return Util.A0C(j);
    }

    @Override // p000X.InterfaceC165017nC
    public long AgL() {
        if (!Ba6()) {
            return Aho();
        }
        C53988QkT c53988QkT = this.A0H;
        Timeline timeline = c53988QkT.A03;
        Object obj = c53988QkT.A05.A04;
        C6LS c6ls = this.A0W;
        timeline.A0B(c6ls, obj);
        long jA0C = Util.A0C(c6ls.A02);
        long j = this.A0H.A01;
        UUID uuid = AbstractC51151Ol2.A04;
        return jA0C + Util.A0C(j);
    }

    @Override // p000X.InterfaceC165017nC
    public int AhX() {
        if (Ba6()) {
            return this.A0H.A05.A00;
        }
        return -1;
    }

    @Override // p000X.InterfaceC165017nC
    public int AhY() {
        if (Ba6()) {
            return this.A0H.A05.A01;
        }
        return -1;
    }

    @Override // p000X.InterfaceC165017nC
    public int Ahj() {
        int i;
        A02();
        if (A05()) {
            i = this.A01;
        } else {
            C53988QkT c53988QkT = this.A0H;
            i = c53988QkT.A03.A0B(this.A0W, c53988QkT.A05.A04).A00;
        }
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // p000X.InterfaceC165017nC
    public int Ahm() {
        if (A05()) {
            return this.A00;
        }
        C53988QkT c53988QkT = this.A0H;
        return c53988QkT.A03.A06(c53988QkT.A05.A04);
    }

    @Override // p000X.InterfaceC165017nC
    public long Aho() {
        if (A05()) {
            return this.A06;
        }
        C53988QkT c53988QkT = this.A0H;
        boolean zA00 = c53988QkT.A05.A00();
        long j = c53988QkT.A0C;
        UUID uuid = AbstractC51151Ol2.A04;
        long jA0C = Util.A0C(j);
        if (zA00) {
            return jA0C;
        }
        C53988QkT c53988QkT2 = this.A0H;
        C132726Lz c132726Lz = c53988QkT2.A05;
        if (c132726Lz.A00()) {
            return jA0C;
        }
        Timeline timeline = c53988QkT2.A03;
        Object obj = c132726Lz.A04;
        C6LS c6ls = this.A0W;
        timeline.A0B(c6ls, obj);
        return jA0C + Util.A0C(c6ls.A02);
    }

    @Override // p000X.InterfaceC165017nC
    public Timeline Ai2() {
        return this.A0H.A03;
    }

    @Override // p000X.InterfaceC165147nR
    public C6M2 Ai5() {
        return this.A0H.A06;
    }

    @Override // p000X.InterfaceC165147nR
    public C6NT Ai6() {
        return new C6NT(this.A0H.A07.A04);
    }

    @Override // p000X.InterfaceC165017nC
    public long Aki() {
        long jA01;
        C53988QkT c53988QkT = this.A0H;
        Timeline timeline = c53988QkT.A03;
        if (timeline.A0D()) {
            return -9223372036854775807L;
        }
        if (Ba6()) {
            C132726Lz c132726Lz = c53988QkT.A05;
            Object obj = c132726Lz.A04;
            C6LS c6ls = this.A0W;
            timeline.A0B(c6ls, obj);
            jA01 = c6ls.A01(c132726Lz.A00, c132726Lz.A01);
            UUID uuid = AbstractC51151Ol2.A04;
        } else {
            jA01 = AbstractC93744aC.A0B(super.A00, timeline, Ahj()).A03;
        }
        return Util.A0C(jA01);
    }

    @Override // p000X.InterfaceC165147nR
    public HandlerThread Au9() {
        return this.A0a.A0A;
    }

    @Override // p000X.InterfaceC165017nC
    public boolean B5x() {
        return this.A0M;
    }

    @Override // p000X.InterfaceC165017nC
    public int B67() {
        return this.A0H.A00;
    }

    @Override // p000X.InterfaceC165017nC
    public int B68() {
        return 0;
    }

    @Override // p000X.InterfaceC165017nC
    public long B9N() {
        C54283Qzd c54283Qzd = this.A0a;
        return (c54283Qzd.A0j ? c54283Qzd.A0S : c54283Qzd.A0N).B6f() / 1000;
    }

    @Override // p000X.InterfaceC165017nC
    public int B9s() {
        return this.A04;
    }

    @Override // p000X.InterfaceC165017nC
    public boolean BEA() {
        return false;
    }

    @Override // p000X.InterfaceC165017nC
    public long BKN() {
        long j = this.A0H.A0D;
        UUID uuid = AbstractC51151Ol2.A04;
        return Math.max(0L, Util.A0C(j));
    }

    @Override // p000X.InterfaceC165017nC
    public boolean BYo() {
        return this.A0H.A0A;
    }

    @Override // p000X.InterfaceC165017nC
    public boolean Ba6() {
        return !A05() && this.A0H.A05.A00();
    }

    @Override // p000X.InterfaceC165017nC
    public void CiR() {
        throw new C160187f4();
    }

    @Override // p000X.InterfaceC165147nR
    public void Cib(InterfaceC56006RuA interfaceC56006RuA, boolean z) {
        this.A0G = null;
        this.A0O = interfaceC56006RuA;
        C53988QkT c53988QkTA00 = A00(2, false, z);
        this.A0L = true;
        this.A02++;
        C6LR c6lr = (C6LR) this.A0a.A0E;
        C132736Ma c132736MaA00 = C6LR.A00();
        c132736MaA00.A00 = c6lr.A00.obtainMessage(0, 0, z ? 1 : 0, interfaceC56006RuA);
        c132736MaA00.A01 = c6lr;
        c132736MaA00.A01();
        A04(this, c53988QkTA00, 4, 1, false);
    }

    @Override // p000X.InterfaceC165017nC
    public void Cor(InterfaceC56027RuY interfaceC56027RuY) {
        this.A0f.remove(interfaceC56027RuY);
    }

    @Override // p000X.InterfaceC165017nC
    public void Cp3() {
    }

    @Override // p000X.InterfaceC165147nR
    public void Csj() {
        InterfaceC56006RuA interfaceC56006RuA = this.A0O;
        if (interfaceC56006RuA == null || this.A0H.A00 != 1) {
            return;
        }
        Cib(interfaceC56006RuA, false);
    }

    @Override // p000X.InterfaceC165147nR
    public void Czb(boolean z) {
    }

    @Override // p000X.InterfaceC165147nR
    public void Czw(InterfaceC56037Rul interfaceC56037Rul) {
        A02();
        A03(4, 15, interfaceC56037Rul);
    }

    @Override // p000X.InterfaceC165017nC
    public void D2s(boolean z) {
        if (this.A0M != z) {
            this.A0M = z;
            this.A03++;
            this.A0a.A0E.Bmy(1, z ? 1 : 0, 0).A01();
            C53988QkT c53988QkT = this.A0H;
            if (z) {
                return;
            }
            this.A0N = z;
            Iterator it = this.A0f.iterator();
            while (it.hasNext()) {
                InterfaceC56027RuY interfaceC56027RuY = (InterfaceC56027RuY) it.next();
                if (interfaceC56027RuY instanceof C132786Mf) {
                    ((C132786Mf) interfaceC56027RuY).A00(c53988QkT.A00);
                } else {
                    interfaceC56027RuY.CL2(z, c53988QkT.A00);
                }
            }
        }
    }

    @Override // p000X.InterfaceC165017nC
    public void D2u(C6K1 c6k1) {
        InterfaceC165097nK.A00(this.A0a.A0E, c6k1, 4);
    }

    @Override // p000X.InterfaceC165017nC
    public void D3w(long j) {
        C54283Qzd c54283Qzd = this.A0a;
        if (c54283Qzd.A0j) {
            c54283Qzd.A0S.A02(j * 1000);
        }
        c54283Qzd.A0N.A02(j * 1000);
    }

    @Override // p000X.InterfaceC165017nC
    public void D45(int i) {
        if (this.A04 != i) {
            this.A04 = i;
            this.A0a.A0E.Bmy(12, i, 0).A01();
            Iterator it = this.A0f.iterator();
            while (it.hasNext()) {
                ((InterfaceC56027RuY) it.next()).CPK();
            }
        }
    }

    @Override // p000X.InterfaceC165147nR
    public void D4N(boolean z) {
    }

    @Override // p000X.InterfaceC165147nR
    public void D4R(C116795eF c116795eF) {
        if (c116795eF == null) {
            c116795eF = C116795eF.A03;
        }
        InterfaceC165097nK.A00(this.A0a.A0E, c116795eF, 5);
        this.A0I = c116795eF;
    }

    @Override // p000X.InterfaceC165147nR
    public void D6E(List list) {
        A02();
        A03(2, 13, list);
    }

    @Override // p000X.InterfaceC165147nR
    public void D6G(InterfaceC161827hk interfaceC161827hk) {
        A02();
        this.A0P = interfaceC161827hk;
        C6MZ c6mzA01 = A01(this.A0Z);
        c6mzA01.A02(7);
        c6mzA01.A03(interfaceC161827hk);
        c6mzA01.A01();
    }

    @Override // p000X.InterfaceC165147nR
    public void D6X() {
        A02();
        A03(2, 4, 2);
    }

    @Override // p000X.InterfaceC165147nR
    public int getAudioSessionId() {
        A02();
        return 0;
    }

    @Override // p000X.InterfaceC165017nC
    public void release() {
        synchronized (C115885cg.class) {
        }
        this.A0O = null;
        C54283Qzd c54283Qzd = this.A0a;
        synchronized (c54283Qzd) {
            if (!c54283Qzd.A0e) {
                AbstractC50863Ofy.A1O(c54283Qzd.A0E, 7);
                boolean z = false;
                while (!c54283Qzd.A0e) {
                    try {
                        c54283Qzd.wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
                if (z) {
                    AnonymousClass001.A16();
                }
            }
        }
        this.A0R.removeCallbacksAndMessages(null);
        this.A0H = A00(1, false, false);
        this.A0E = C6MG.A01;
    }

    @Override // p000X.InterfaceC165017nC
    public void stop() {
        A0M(false);
    }
}
