package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class S5M extends Snapshot {
    public static final int[] A09 = new int[0];
    public int A00;
    public int A01;
    public C59569Tsc A02;
    public boolean A03;
    public int[] A04;
    public C2JQ A05;
    public List A06;
    public final Function1 A07;
    public final Function1 A08;

    public S5M(C59569Tsc c59569Tsc, Function1 function1, Function1 function12, long j) {
        super(c59569Tsc, j);
        this.A07 = function1;
        this.A08 = function12;
        this.A02 = C59569Tsc.A04;
        this.A04 = A09;
        this.A00 = 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x00eb, code lost:
    
        if (r3 == null) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x00ed, code lost:
    
        A0O();
        r8 = r3.size();
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x00f5, code lost:
    
        if (r6 >= r8) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x00f7, code lost:
    
        r0 = (p000X.C03R) r3.get(r6);
        r5 = (p000X.UA8) r0.first;
        r4 = (p000X.AbstractC57288SkM) r0.second;
        r4.A00 = r28;
        r1 = p000X.TWG.A08;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x010b, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x010c, code lost:
    
        r4.A01 = r5.Aox();
        r5.Civ(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0115, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0116, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x011c, code lost:
    
        if (r2 == null) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x011e, code lost:
    
        r3 = r2.size();
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0123, code lost:
    
        if (r1 >= r3) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0125, code lost:
    
        r25.A0D(r2.get(r1));
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x012f, code lost:
    
        r0 = r24.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0131, code lost:
    
        if (r0 == null) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0133, code lost:
    
        r2 = p000X.AbstractC12100Xa.A0e(r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0137, code lost:
    
        r24.A06 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00de A[PHI: r2 r3
      0x00de: PHI (r2v3 java.util.ArrayList) = (r2v2 java.util.ArrayList), (r2v7 java.util.ArrayList) binds: [B:96:0x0032, B:137:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r3v2 java.util.ArrayList) = (r3v1 java.util.ArrayList), (r3v5 java.util.ArrayList) binds: [B:96:0x0032, B:137:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final SZ4 A0N(C2JQ c2jq, C59569Tsc c59569Tsc, Map map, long j) {
        UA8 ua8;
        AbstractC57288SkM abstractC57288SkMAox;
        AbstractC57288SkM abstractC57288SkMA05;
        AbstractC57288SkM abstractC57288SkMA052;
        Object objBk5;
        C59569Tsc c59569TscA04 = A06().A02(A04()).A04(this.A02);
        Object[] objArr = c2jq.A03;
        long[] jArr = c2jq.A02;
        int length = jArr.length - 2;
        ArrayList arrayListA0t = null;
        ArrayList arrayListA0e = null;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j2 = jArr[i];
                if ((AbstractC56224RyX.A0M(j2) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA09 = AbstractC56224RyX.A09(i, length);
                    for (int i2 = 0; i2 < iA09; i2++) {
                        if ((j2 & 255) < 128 && (abstractC57288SkMA05 = TWG.A05(c59569Tsc, (abstractC57288SkMAox = (ua8 = (UA8) AbstractC56224RyX.A0g(objArr, i, i2)).Aox()), j)) != null && (abstractC57288SkMA052 = TWG.A05(c59569TscA04, abstractC57288SkMAox, A04())) != null && abstractC57288SkMA052.A00 != 1 && !abstractC57288SkMA05.equals(abstractC57288SkMA052)) {
                            AbstractC57288SkM abstractC57288SkMA01 = Snapshot.A01(this, abstractC57288SkMAox);
                            if (abstractC57288SkMA01 == null) {
                                throw AnonymousClass001.A0P("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
                            }
                            if ((map == null || (objBk5 = map.get(abstractC57288SkMA05)) == null) && (objBk5 = ua8.Bk5(abstractC57288SkMA052, abstractC57288SkMA05, abstractC57288SkMA01)) == null) {
                                S5N s5n = new S5N();
                                s5n.A00 = this;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return s5n;
                            }
                            if (!objBk5.equals(abstractC57288SkMA01)) {
                                if (objBk5.equals(abstractC57288SkMA05)) {
                                    if (arrayListA0t == null) {
                                        arrayListA0t = AnonymousClass001.A0t();
                                    }
                                    AbstractC22356AkH.A1V(ua8, abstractC57288SkMA05.A00(A04()), arrayListA0t);
                                    if (arrayListA0e == null) {
                                        arrayListA0e = AnonymousClass001.A0t();
                                    }
                                    arrayListA0e.add(ua8);
                                } else {
                                    if (arrayListA0t == null) {
                                        arrayListA0t = AnonymousClass001.A0t();
                                    }
                                    if (objBk5.equals(abstractC57288SkMA052)) {
                                        objBk5 = abstractC57288SkMA052.A00(A04());
                                    }
                                    AbstractC22356AkH.A1V(ua8, objBk5, arrayListA0t);
                                }
                            }
                        }
                        j2 >>= 8;
                    }
                    if (iA09 != 8) {
                        break;
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return S5O.A00;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void A0A() {
        if (super.A02) {
            return;
        }
        super.A0A();
        A0C();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void A0E() {
        for (int i : this.A04) {
            TWG.A0E(i);
        }
        super.A0E();
    }

    public C2JQ A0K() {
        return this instanceof S5I ? Snapshot.A00(this).A0K() : this.A05;
    }

    public S5M A0L(Function1 function1, Function1 function12) {
        S5H s5h;
        Function1 c59830TyM = function12;
        if (this instanceof S5I) {
            S5I s5i = (S5I) this;
            Function1 function1A0C = TWG.A0C(function1, s5i.A00, true);
            Function1 function13 = s5i.A01;
            if (function12 == null) {
                c59830TyM = function13;
            } else if (function13 != null && c59830TyM != function13) {
                c59830TyM = new C59830TyM(c59830TyM, function13, 20);
            }
            boolean z = s5i.A04;
            S5M s5m = s5i.A03;
            if (s5m == null) {
                s5m = TWG.A06;
            }
            return !z ? new S5I(s5m.A0L(null, c59830TyM), function1A0C, c59830TyM, false, true) : s5m.A0L(function1A0C, c59830TyM);
        }
        if (this instanceof S5G) {
            C59830TyM c59830TyM2 = new C59830TyM(function1, c59830TyM, 18);
            C58531TMa c58531TMa = TWG.A05;
            return (S5M) ((Snapshot) TWG.A0A(new C59831TyN((Function1) c59830TyM2, 40)));
        }
        if (super.A02) {
            throw AnonymousClass001.A0L("Cannot use a disposed snapshot");
        }
        if (this.A03 && super.A00 < 0) {
            throw AnonymousClass001.A0P("Unsupported operation on a disposed or applied snapshot");
        }
        A0P(A04());
        Object obj = TWG.A08;
        synchronized (obj) {
            long j = TWG.A00;
            TWG.A00 = j + 1;
            TWG.A01 = TWG.A01.A02(j);
            C59569Tsc c59569TscA06 = A06();
            A0H(c59569TscA06.A02(j));
            long jA04 = A04();
            while (true) {
                jA04++;
                if (C24750yX.A01(jA04, j) >= 0) {
                    break;
                }
                c59569TscA06 = c59569TscA06.A02(jA04);
            }
            Function1 function1A0C2 = TWG.A0C(function1, this.A07, true);
            Function1 function1A08 = A08();
            if (function12 == null) {
                c59830TyM = function1A08;
            } else if (function1A08 != null && c59830TyM != function1A08) {
                c59830TyM = new C59830TyM(c59830TyM, function1A08, 20);
            }
            s5h = new S5H(c59569TscA06, function1A0C2, c59830TyM, j);
            s5h.A00 = this;
            A0B();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (this.A03 || super.A02) {
            return s5h;
        }
        long jA042 = A04();
        synchronized (obj) {
            long j2 = TWG.A00;
            TWG.A00 = j2 + 1;
            super.A01 = j2;
            Snapshot.A02(this);
        }
        C59569Tsc c59569TscA062 = A06();
        long jA043 = A04();
        for (long j3 = jA042 + 1; C24750yX.A01(j3, jA043) < 0; j3++) {
            c59569TscA062 = c59569TscA062.A02(j3);
        }
        A0H(c59569TscA062);
        return s5h;
    }

    public SZ4 A0M() {
        HashMap mapA0B;
        C2JQ c2jqA0K;
        if (this instanceof S5I) {
            return Snapshot.A00(this).A0M();
        }
        if (this instanceof S5H) {
            S5H s5h = (S5H) this;
            S5M s5m = s5h.A00;
            if (s5m.A03 || ((Snapshot) s5m).A02) {
                S5N s5n = new S5N();
                s5n.A00 = s5h;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return s5n;
            }
            C2JQ c2jqA0K2 = s5h.A0K();
            long jA04 = s5h.A04();
            HashMap mapA0B2 = c2jqA0K2 != null ? TWG.A0B(s5h, s5m.A06(), s5m.A04()) : null;
            synchronized (TWG.A08) {
                TWG.A0F(s5h);
                if (c2jqA0K2 == null || c2jqA0K2.A01 == 0) {
                    s5h.A0F();
                } else {
                    SZ4 sz4A0N = s5h.A0N(c2jqA0K2, s5m.A06(), mapA0B2, s5m.A04());
                    if (!C24750yX.areEqual(sz4A0N, S5O.A00)) {
                        return sz4A0N;
                    }
                    C2JQ c2jqA0K3 = s5m.A0K();
                    if (c2jqA0K3 != null) {
                        c2jqA0K3.A08(c2jqA0K2);
                    } else {
                        s5m.A0Q(c2jqA0K2);
                        s5h.A0Q(null);
                    }
                }
                if (C24750yX.A01(s5m.A04(), jA04) < 0) {
                    s5m.A0O();
                }
                s5m.A0H(s5m.A06().A01(jA04).A03(((S5M) s5h).A02));
                s5m.A0P(jA04);
                int i = ((Snapshot) s5h).A00;
                ((Snapshot) s5h).A00 = -1;
                if (i >= 0) {
                    int[] iArr = s5m.A04;
                    C24750yX.A0G(iArr, 0);
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i;
                    s5m.A04 = iArrCopyOf;
                }
                s5m.A02 = s5m.A02.A04(((S5M) s5h).A02);
                int[] iArr2 = s5h.A04;
                int length2 = iArr2.length;
                if (length2 != 0) {
                    int[] iArr3 = s5m.A04;
                    int length3 = iArr3.length;
                    if (length3 != 0) {
                        int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length3 + length2);
                        System.arraycopy(iArr2, 0, iArrCopyOf2, length3, length2);
                        C24750yX.A0F(iArrCopyOf2);
                        iArr2 = iArrCopyOf2;
                    }
                    s5m.A04 = iArr2;
                }
                ((S5M) s5h).A03 = true;
                if (!s5h.A01) {
                    s5h.A01 = true;
                    s5h.A00.A0C();
                }
            }
        } else {
            if (this instanceof S5G) {
                throw AnonymousClass001.A0P("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
            }
            C2JQ c2jqA0K4 = A0K();
            if (c2jqA0K4 != null) {
                S5G s5g = TWG.A06;
                mapA0B = TWG.A0B(this, TWG.A01.A01(s5g.A04()), s5g.A04());
            } else {
                mapA0B = null;
            }
            List list = C17700kr.A00;
            Object obj = TWG.A08;
            synchronized (obj) {
                TWG.A0F(this);
                if (c2jqA0K4 == null || c2jqA0K4.A01 == 0) {
                    A09();
                    S5G s5g2 = TWG.A06;
                    c2jqA0K = s5g2.A0K();
                    TWG.A09(s5g2, TWG.A09);
                    if (c2jqA0K == null || c2jqA0K.A01 == 0) {
                        c2jqA0K = null;
                    } else {
                        list = TWG.A02;
                    }
                } else {
                    S5G s5g3 = TWG.A06;
                    SZ4 sz4A0N2 = A0N(c2jqA0K4, TWG.A01.A01(s5g3.A04()), mapA0B, TWG.A00);
                    if (!C24750yX.areEqual(sz4A0N2, S5O.A00)) {
                        return sz4A0N2;
                    }
                    A09();
                    c2jqA0K = s5g3.A0K();
                    TWG.A09(s5g3, TWG.A09);
                    A0Q(null);
                    s5g3.A0Q(null);
                    list = TWG.A02;
                }
                this.A03 = true;
                if (c2jqA0K != null) {
                    C59780TxX c59780TxX = new C59780TxX();
                    c59780TxX.A00 = c2jqA0K;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (!c59780TxX.isEmpty()) {
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((Function2) list.get(i2)).invoke(c59780TxX, this);
                        }
                    }
                }
                if (c2jqA0K4 != null && c2jqA0K4.A01 != 0) {
                    C59780TxX c59780TxX2 = new C59780TxX();
                    c59780TxX2.A00 = c2jqA0K4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((Function2) list.get(i3)).invoke(c59780TxX2, this);
                    }
                }
                synchronized (obj) {
                    A0E();
                    TWG.A0D();
                    if (c2jqA0K != null) {
                        Object[] objArr = c2jqA0K.A03;
                        long[] jArr = c2jqA0K.A02;
                        int length4 = jArr.length - 2;
                        if (length4 >= 0) {
                            int i4 = 0;
                            while (true) {
                                long j = jArr[i4];
                                if ((AbstractC56224RyX.A0N(j, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int iA09 = AbstractC56224RyX.A09(i4, length4);
                                    for (int i5 = 0; i5 < iA09; i5++) {
                                        if ((j & 255) < 128) {
                                            TWG.A0H((UA8) AbstractC56224RyX.A0g(objArr, i4, i5));
                                        }
                                        j >>= 8;
                                    }
                                    if (iA09 != 8) {
                                        break;
                                    }
                                }
                                if (i4 == length4) {
                                    break;
                                }
                                i4++;
                            }
                        }
                    }
                    if (c2jqA0K4 != null) {
                        Object[] objArr2 = c2jqA0K4.A03;
                        long[] jArr2 = c2jqA0K4.A02;
                        int length5 = jArr2.length - 2;
                        if (length5 >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j2 = jArr2[i6];
                                if ((AbstractC56224RyX.A0N(j2, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int iA092 = AbstractC56224RyX.A09(i6, length5);
                                    for (int i7 = 0; i7 < iA092; i7++) {
                                        if ((j2 & 255) < 128) {
                                            TWG.A0H((UA8) AbstractC56224RyX.A0g(objArr2, i6, i7));
                                        }
                                        j2 >>= 8;
                                    }
                                    if (iA092 != 8) {
                                        break;
                                    }
                                }
                                if (i6 == length5) {
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                    List list2 = this.A06;
                    if (list2 != null) {
                        int size3 = list2.size();
                        for (int i8 = 0; i8 < size3; i8++) {
                            TWG.A0H((UA8) list2.get(i8));
                        }
                    }
                    this.A06 = null;
                }
            }
        }
        return S5O.A00;
    }

    public final void A0O() {
        A0P(A04());
        if (this.A03 || super.A02) {
            return;
        }
        long jA04 = A04();
        synchronized (TWG.A08) {
            long j = TWG.A00;
            TWG.A00 = j + 1;
            if (this instanceof S5I) {
                throw AnonymousClass001.A0p();
            }
            super.A01 = j;
            Snapshot.A02(this);
        }
        C59569Tsc c59569TscA06 = A06();
        long jA042 = A04();
        for (long j2 = jA04 + 1; C24750yX.A01(j2, jA042) < 0; j2++) {
            c59569TscA06 = c59569TscA06.A02(j2);
        }
        A0H(c59569TscA06);
    }

    public final void A0P(long j) {
        synchronized (TWG.A08) {
            this.A02 = this.A02.A02(j);
        }
    }

    public void A0Q(C2JQ c2jq) {
        if (this instanceof S5I) {
            throw AnonymousClass001.A0p();
        }
        this.A05 = c2jq;
    }
}
