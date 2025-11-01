package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.hyperthrift.HyperThriftBase;
import com.facebook.logginginfra.falco.Identity;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.4Qe */
/* loaded from: classes3.dex */
public final class C91764Qe extends C4FU implements InterfaceC89204Dz {
    public AwakeTimeSinceBootClock A00;
    public C51281OpF A01;
    public C0K3 A02;
    public C77953jk A03;
    public C4US A04;
    public C1FT A05;
    public Random A06;
    public AtomicReference A07;
    public InterfaceC12750aj A08;
    public InterfaceC12750aj A09;
    public InterfaceC12750aj A0A;
    public InterfaceC12750aj A0B;
    public InterfaceC12750aj A0C;
    public InterfaceC12750aj A0D;
    public volatile int A0E;
    public volatile int A0F;
    public volatile long A0G;
    public volatile long A0H;
    public volatile C4D9 A0I;
    public volatile InterfaceC88944Cu A0J;
    public volatile C1JV A0K;
    public volatile C4J8 A0L;
    public volatile C31011Qu A0M;

    /* JADX WARN: Removed duplicated region for block: B:41:0x003a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(Identity identity, Identity identity2) {
        HyperThriftBase hyperThriftBaseA09;
        Object objA00;
        Object objA002;
        if (identity == null) {
            return identity2 == null;
        }
        if (identity2 != null) {
            HyperThriftBase hyperThriftBaseA092 = AbstractC76803hP.A09(identity, 1);
            if (hyperThriftBaseA092 != null) {
                HyperThriftBase hyperThriftBaseA093 = AbstractC76803hP.A09(identity2, 1);
                if (hyperThriftBaseA093 != null) {
                    if (!AbstractC57752iI.A00(hyperThriftBaseA092.A00(0), hyperThriftBaseA093.A00(0))) {
                        objA00 = AbstractC76803hP.A09(identity, 1).A00(2);
                        objA002 = AbstractC76803hP.A09(identity2, 1).A00(2);
                        if (!AbstractC57752iI.A00(objA00, objA002)) {
                            return true;
                        }
                    }
                }
            } else {
                HyperThriftBase hyperThriftBaseA094 = AbstractC76803hP.A09(identity, 0);
                if (hyperThriftBaseA094 != null && (hyperThriftBaseA09 = AbstractC76803hP.A09(identity2, 0)) != null && AbstractC57752iI.A00(hyperThriftBaseA094.A00(0), hyperThriftBaseA09.A00(0))) {
                    objA00 = AbstractC76803hP.A09(identity, 0).A00(1);
                    objA002 = AbstractC76803hP.A09(identity2, 0).A00(1);
                    if (!AbstractC57752iI.A00(objA00, objA002)) {
                    }
                }
            }
        }
    }

    public void A01(C4D9 c4d9) {
        this.A0I = c4d9;
        long j = this.A0G;
        long j2 = this.A0H;
        int i = this.A0E;
        int i2 = this.A0F;
        if (j != 0) {
            c4d9.AHP(Math.abs(j), i, C18O.A1T((j > 0L ? 1 : (j == 0L ? 0 : -1))));
        }
        if (j2 != 0) {
            c4d9.AHQ(Math.abs(j2), i2, j2 > 0);
        }
    }

    @Override // p000X.C0L7
    public long B0H(int i) {
        C92404Tt c92404Tt;
        int iIndexOfKey;
        if (i == 36322981) {
            return -1L;
        }
        C4VL c4vl = (C4VL) this.A07.get();
        if (this.A0M == null) {
            this.A0M = (C31011Qu) this.A0C.get();
        }
        if (c4vl == null || (c92404Tt = c4vl.A03) == null) {
            if (this.A0L == null) {
                this.A0L = (C4J8) this.A0A.get();
            }
            return this.A0L.A00(i);
        }
        InterfaceC93404Za interfaceC93404Za = c92404Tt.A00;
        if (interfaceC93404Za == null || (iIndexOfKey = interfaceC93404Za.indexOfKey(i)) < 0) {
            return 0L;
        }
        return interfaceC93404Za.valueAt(iIndexOfKey);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0061 A[PHI: r0
      0x0061: PHI (r0v33 int) = (r0v32 int), (r0v34 int) binds: [B:79:0x0057, B:81:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C0L7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long BBe(int i) {
        C92094Sh c92094Sh;
        int i2;
        int iA00;
        InterfaceC08480Fn interfaceC08480Fn;
        HyperThriftBase hyperThriftBase;
        Number number;
        int i3 = 1;
        if (i == 27792138) {
            return AbstractC063205p.A00(1, 3, 1);
        }
        if (BZ6(i)) {
            return AbstractC063205p.A00(Integer.MAX_VALUE, 19, 1);
        }
        C4VL c4vl = (C4VL) this.A07.get();
        if (c4vl == null || (c92094Sh = c4vl.A04) == null) {
            if (this.A0K == null) {
                this.A0K = (C1JV) this.A0B.get();
            }
            return this.A0K != null ? AbstractC063205p.A00(this.A0K.A00(i), 3, 1) : AbstractC063205p.A00(-1, 5, 1);
        }
        InterfaceC76473fO interfaceC76473fO = c92094Sh.A00;
        if (interfaceC76473fO == null) {
            i2 = 0;
        } else {
            i2 = interfaceC76473fO.get(i, -1);
            if (i2 == -1) {
                C77953jk c77953jk = this.A03;
                return (c77953jk == null || !C18P.A1Z(C77953jk.A01) || (iA00 = c77953jk.A00(i)) == -1) ? AbstractC063205p.A00(0, 19, 1) : AbstractC063205p.A00(iA00, 11, 1);
            }
        }
        C4VL c4vl2 = (C4VL) this.A07.get();
        if (c4vl2 != null && (interfaceC08480Fn = c4vl2.A04.A01) != null && (hyperThriftBase = (HyperThriftBase) interfaceC08480Fn.get(i)) != null && (number = (Number) hyperThriftBase.A00(0)) != null) {
            int iIntValue = number.intValue();
            int i4 = 2;
            if (iIntValue != 2) {
                i4 = 3;
                if (iIntValue == 3) {
                    i3 = i4;
                }
            }
        }
        return AbstractC063205p.A00(i2, 6, i3);
    }

    @Override // p000X.InterfaceC89204Dz
    public void Cct() {
        this.A07.set(null);
        this.A02.execute(new RunnableC92994Xk(this));
    }

    @Override // p000X.InterfaceC89204Dz
    public void Cd5() {
        this.A07.set(null);
        this.A08.get();
    }

    @Override // p000X.C0L7
    public int Ckb(int i) {
        return C1KN.A00(this.A06, i);
    }
}
