package p000X;

import android.util.Pair;
import androidx.media3.common.Timeline;

/* renamed from: X.6Ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133056Ng {
    public long A00;
    public C133056Ng A01;
    public C133046Nf A02;
    public C6M2 A03;
    public C132666Lt A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final InterfaceC165217nY A08;
    public final Object A09;
    public final InterfaceC55898Rs0[] A0A;
    public final InterfaceC133076Ni[] A0B;
    public final InterfaceC161747hc A0C;
    public final C7B9 A0D;
    public final boolean[] A0E;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.6Pr] */
    public C133056Ng(C133046Nf c133046Nf, C6MC c6mc, C7B9 c7b9, C132666Lt c132666Lt, InterfaceC163387kN interfaceC163387kN, InterfaceC55898Rs0[] interfaceC55898Rs0Arr, long j) {
        this.A0A = interfaceC55898Rs0Arr;
        this.A00 = j;
        this.A0D = c7b9;
        C133066Nh c133066Nh = new C133066Nh(this, c6mc);
        this.A0C = c133066Nh;
        C132726Lz c132726Lz = c133046Nf.A04;
        Object obj = c132726Lz.A04;
        this.A09 = obj;
        this.A02 = c133046Nf;
        this.A03 = C6M2.A03;
        this.A04 = c132666Lt;
        int length = interfaceC55898Rs0Arr.length;
        this.A0B = new InterfaceC133076Ni[length];
        this.A0E = new boolean[length];
        long j2 = c133046Nf.A03;
        long j3 = c133046Nf.A01;
        C6MC c6mc2 = c133066Nh.A01;
        Timeline timeline = Timeline.A00;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        C132726Lz c132726LzA01 = c132726Lz.A01(pair.second);
        Object obj3 = c6mc2.A09.get(obj2);
        if (obj3 == null) {
            AbstractC116205dI.A01(obj3);
            throw C0RU.createAndThrow();
        }
        C6NB c6nb = (C6NB) obj3;
        c6mc2.A0A.add(c6nb);
        C6NX c6nx = (C6NX) c6mc2.A06.get(c6nb);
        if (c6nx != null) {
            c6nx.A02.AQL(c6nx.A01);
        }
        c6nb.A04.add(c132726LzA01);
        C133086Nj c133086NjALM = c6nb.A02.ALM(c132726LzA01, interfaceC163387kN, j2);
        c6mc2.A07.put(c133086NjALM, c6nb);
        C6MC.A02(c6mc2);
        this.A08 = j3 != -9223372036854775807L ? new C133666Pr(c133086NjALM, 0L, j3) : c133086NjALM;
    }

    private void A00() {
        if (this.A01 != null) {
            return;
        }
        int i = 0;
        while (true) {
            C132666Lt c132666Lt = this.A04;
            if (i >= c132666Lt.A00) {
                return;
            }
            boolean z = c132666Lt.A03[i] != null;
            InterfaceC132646Lr interfaceC132646Lr = c132666Lt.A04[i];
            if (z && interfaceC132646Lr != null) {
                interfaceC132646Lr.disable();
            }
            i++;
        }
    }

    private void A01() {
        if (this.A01 != null) {
            return;
        }
        int i = 0;
        while (true) {
            C132666Lt c132666Lt = this.A04;
            if (i >= c132666Lt.A00) {
                return;
            }
            boolean z = c132666Lt.A03[i] != null;
            InterfaceC132646Lr interfaceC132646Lr = c132666Lt.A04[i];
            if (z && interfaceC132646Lr != null) {
                interfaceC132646Lr.enable();
            }
            i++;
        }
    }

    public long A02() {
        if (!this.A07) {
            return this.A02.A03;
        }
        if (this.A06) {
            long jAcf = this.A08.Acf();
            if (jAcf != Long.MIN_VALUE) {
                return jAcf;
            }
        }
        return this.A02.A00;
    }

    public long A03(C132666Lt c132666Lt, boolean[] zArr, long j, boolean z) {
        int length;
        C132666Lt c132666Lt2;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= c132666Lt.A00) {
                break;
            }
            boolean[] zArr2 = this.A0E;
            if (z || (c132666Lt2 = this.A04) == null || !AbstractC57752iI.A00(c132666Lt.A03[i], c132666Lt2.A03[i]) || !AbstractC57752iI.A00(c132666Lt.A04[i], c132666Lt2.A04[i])) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        InterfaceC133076Ni[] interfaceC133076NiArr = this.A0B;
        int i2 = 0;
        while (true) {
            length = this.A0A.length;
            if (i2 >= length) {
                break;
            }
            i2++;
        }
        A00();
        this.A04 = c132666Lt;
        A01();
        InterfaceC165217nY interfaceC165217nY = this.A08;
        InterfaceC132646Lr[] interfaceC132646LrArr = c132666Lt.A04;
        long jCul = interfaceC165217nY.Cul(interfaceC133076NiArr, interfaceC132646LrArr, this.A0E, zArr, j);
        for (int i3 = 0; i3 < length; i3++) {
        }
        this.A06 = false;
        for (int i4 = 0; i4 < interfaceC133076NiArr.length; i4++) {
            if (interfaceC133076NiArr[i4] != null) {
                if (c132666Lt.A03[i4] == null) {
                    AbstractC116205dI.A06(false);
                    throw C0RU.createAndThrow();
                }
                this.A06 = true;
            } else {
                if (interfaceC132646LrArr[i4] != null) {
                    AbstractC116205dI.A06(false);
                    throw C0RU.createAndThrow();
                }
            }
        }
        return jCul;
    }

    public C132666Lt A04(Timeline timeline, float f) {
        C132666Lt c132666LtA04 = this.A0D.A04(timeline, this.A02.A04, this.A03, this.A0A);
        for (InterfaceC132646Lr interfaceC132646Lr : c132666LtA04.A04) {
            if (interfaceC132646Lr != null) {
                interfaceC132646Lr.CKl(f);
            }
        }
        return c132666LtA04;
    }

    public void A05() {
        A00();
        InterfaceC161747hc interfaceC161747hc = this.A0C;
        InterfaceC165217nY interfaceC165217nY = this.A08;
        try {
            if (interfaceC165217nY instanceof C133666Pr) {
                interfaceC165217nY = ((C133666Pr) interfaceC165217nY).A06;
            }
            interfaceC161747hc.Cmz(interfaceC165217nY);
        } catch (RuntimeException e) {
            AbstractC116545dq.A05("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public void A06() {
        InterfaceC165217nY interfaceC165217nY = this.A08;
        if (interfaceC165217nY instanceof C133666Pr) {
            long j = this.A02.A01;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            C133666Pr c133666Pr = (C133666Pr) interfaceC165217nY;
            c133666Pr.A01 = 0L;
            c133666Pr.A00 = j;
        }
    }

    public void A07(long j) {
        if (this.A01 != null) {
            AbstractC116205dI.A06(false);
            throw C0RU.createAndThrow();
        }
        if (this.A07) {
            this.A08.Cln(j - this.A00);
        }
    }

    public void A08(Timeline timeline, float f) {
        this.A07 = true;
        this.A03 = this.A08.BKe();
        long jA03 = A03(A04(timeline, f), new boolean[this.A0A.length], this.A02.A03, false);
        long j = this.A00;
        C133046Nf c133046NfA01 = this.A02;
        long j2 = c133046NfA01.A03;
        this.A00 = j + (j2 - jA03);
        if (jA03 != j2) {
            c133046NfA01 = c133046NfA01.A01(jA03);
        }
        this.A02 = c133046NfA01;
    }

    public void A09(C133056Ng c133056Ng) {
        if (c133056Ng != this.A01) {
            A00();
            this.A01 = c133056Ng;
            A01();
        }
    }

    public boolean A0A() {
        if (this.A07) {
            return !this.A06 || this.A08.Acf() == Long.MIN_VALUE;
        }
        return false;
    }

    public C133056Ng(C133046Nf c133046Nf, InterfaceC56006RuA interfaceC56006RuA, C7B9 c7b9, C132666Lt c132666Lt, InterfaceC163387kN interfaceC163387kN, InterfaceC55898Rs0[] interfaceC55898Rs0Arr, long j) {
        this.A0A = interfaceC55898Rs0Arr;
        long j2 = c133046Nf.A03;
        this.A00 = j - j2;
        this.A0D = c7b9;
        C132726Lz c132726Lz = c133046Nf.A04;
        Object obj = c132726Lz.A04;
        AbstractC116205dI.A01(obj);
        this.A09 = obj;
        this.A02 = c133046Nf;
        this.A03 = C6M2.A03;
        this.A04 = c132666Lt;
        int length = interfaceC55898Rs0Arr.length;
        this.A0B = new InterfaceC133076Ni[length];
        this.A0E = new boolean[length];
        C54252Qz4 c54252Qz4 = new C54252Qz4(this, interfaceC56006RuA);
        this.A0C = c54252Qz4;
        long j3 = c133046Nf.A01;
        InterfaceC165217nY interfaceC165217nYA00 = c54252Qz4.A00(c132726Lz, interfaceC163387kN, j2);
        this.A08 = j3 != -9223372036854775807L ? new C133666Pr(interfaceC165217nYA00, 0L, j3) : interfaceC165217nYA00;
    }
}
