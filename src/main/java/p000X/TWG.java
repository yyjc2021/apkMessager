package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TWG {
    public static long A00;
    public static C59569Tsc A01;
    public static List A02;
    public static List A03;
    public static C59904Tzd A04;
    public static final S5G A06;
    public static final TLA A07;
    public static final Snapshot A0A;
    public static final TCR A0B;
    public static final Function1 A09 = new C59820TyC(39);
    public static final C58531TMa A05 = new C58531TMa();
    public static final Object A08 = AnonymousClass001.A0S();

    static {
        C59569Tsc c59569Tsc = C59569Tsc.A04;
        A01 = c59569Tsc;
        A00 = 2L;
        A07 = new TLA();
        A0B = new TCR();
        C17700kr c17700kr = C17700kr.A00;
        A02 = c17700kr;
        A03 = c17700kr;
        A00 = 3L;
        S5G s5g = new S5G(c59569Tsc, null, new C59820TyC(38), 2L);
        Snapshot.A02(s5g);
        A06 = s5g;
        A0A = s5g;
        A04 = new C59904Tzd(0);
    }

    public static final Snapshot A00() {
        Snapshot snapshot = (Snapshot) A05.A01();
        return snapshot == null ? A06 : snapshot;
    }

    public static final Snapshot A01(Snapshot snapshot, Function1 function1, boolean z) {
        S5M s5m;
        if (snapshot instanceof S5M) {
            s5m = (S5M) snapshot;
        } else {
            if (snapshot != null) {
                return new S5L(snapshot, function1, false, z);
            }
            s5m = null;
        }
        return new S5I(s5m, function1, null, false, z);
    }

    public static final AbstractC57288SkM A02(Snapshot snapshot, UA8 ua8, AbstractC57288SkM abstractC57288SkM) {
        AbstractC57288SkM abstractC57288SkMA05;
        if (snapshot.A0J()) {
            snapshot.A0I(ua8);
        }
        long jA04 = snapshot.A04();
        AbstractC57288SkM abstractC57288SkMA052 = A05(snapshot.A06(), abstractC57288SkM, jA04);
        if (abstractC57288SkMA052 == null) {
            throw AnonymousClass001.A0P("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
        }
        if (abstractC57288SkMA052.A00 == snapshot.A04()) {
            return abstractC57288SkMA052;
        }
        synchronized (A08) {
            abstractC57288SkMA05 = A05(snapshot.A06(), ua8.Aox(), jA04);
            if (abstractC57288SkMA05 == null) {
                throw AnonymousClass001.A0P("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
            }
            if (abstractC57288SkMA05.A00 != jA04) {
                AbstractC57288SkM abstractC57288SkMA06 = A06(ua8, abstractC57288SkMA05);
                abstractC57288SkMA06.A01(abstractC57288SkMA05);
                abstractC57288SkMA06.A00 = snapshot.A04();
                abstractC57288SkMA05 = abstractC57288SkMA06;
            }
        }
        if (abstractC57288SkMA052.A00 != 1) {
            snapshot.A0I(ua8);
        }
        return abstractC57288SkMA05;
    }

    public static final AbstractC57288SkM A03(Snapshot snapshot, UA8 ua8, AbstractC57288SkM abstractC57288SkM, AbstractC57288SkM abstractC57288SkM2) {
        AbstractC57288SkM abstractC57288SkMA06;
        if (snapshot.A0J()) {
            snapshot.A0I(ua8);
        }
        long jA04 = snapshot.A04();
        if (abstractC57288SkM2.A00 == jA04) {
            return abstractC57288SkM2;
        }
        synchronized (A08) {
            abstractC57288SkMA06 = A06(ua8, abstractC57288SkM);
        }
        abstractC57288SkMA06.A00 = jA04;
        if (abstractC57288SkM2.A00 != 1) {
            snapshot.A0I(ua8);
        }
        return abstractC57288SkMA06;
    }

    public static final AbstractC57288SkM A04(Snapshot snapshot, AbstractC57288SkM abstractC57288SkM) {
        AbstractC57288SkM abstractC57288SkMA01 = Snapshot.A01(snapshot, abstractC57288SkM);
        if (abstractC57288SkMA01 == null) {
            synchronized (A08) {
                abstractC57288SkMA01 = Snapshot.A01(snapshot, abstractC57288SkM);
            }
            if (abstractC57288SkMA01 == null) {
                throw AnonymousClass001.A0P("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
            }
        }
        return abstractC57288SkMA01;
    }

    public static final AbstractC57288SkM A05(C59569Tsc c59569Tsc, AbstractC57288SkM abstractC57288SkM, long j) {
        AbstractC57288SkM abstractC57288SkM2 = null;
        while (abstractC57288SkM != null) {
            long j2 = abstractC57288SkM.A00;
            if (j2 != 0 && C24750yX.A01(j2, j) <= 0 && !c59569Tsc.A05(j2) && (abstractC57288SkM2 == null || C24750yX.A01(abstractC57288SkM2.A00, abstractC57288SkM.A00) < 0)) {
                abstractC57288SkM2 = abstractC57288SkM;
            }
            abstractC57288SkM = abstractC57288SkM.A01;
        }
        if (abstractC57288SkM2 != null) {
            return abstractC57288SkM2;
        }
        return null;
    }

    public static final AbstractC57288SkM A06(UA8 ua8, AbstractC57288SkM abstractC57288SkM) {
        AbstractC57288SkM abstractC57288SkMAox = ua8.Aox();
        TLA tla = A07;
        long j = A00;
        if (tla.A01 > 0) {
            j = tla.A04[0];
        }
        long j2 = j - 1;
        C59569Tsc c59569Tsc = C59569Tsc.A04;
        AbstractC57288SkM abstractC57288SkM2 = null;
        while (true) {
            if (abstractC57288SkMAox == null) {
                abstractC57288SkMAox = null;
                break;
            }
            if (abstractC57288SkMAox.A00 == 0) {
                break;
            }
            long j3 = abstractC57288SkMAox.A00;
            if (j3 != 0 && C24750yX.A01(j3, j2) <= 0 && !c59569Tsc.A05(j3)) {
                if (abstractC57288SkM2 == null) {
                    abstractC57288SkM2 = abstractC57288SkMAox;
                } else if (C24750yX.A01(abstractC57288SkMAox.A00, abstractC57288SkM2.A00) >= 0) {
                    abstractC57288SkMAox = abstractC57288SkM2;
                }
            }
            abstractC57288SkMAox = abstractC57288SkMAox.A01;
        }
        if (abstractC57288SkMAox != null) {
            abstractC57288SkMAox.A00 = Long.MAX_VALUE;
            return abstractC57288SkMAox;
        }
        AbstractC57288SkM abstractC57288SkMA00 = abstractC57288SkM.A00(Long.MAX_VALUE);
        abstractC57288SkMA00.A01 = ua8.Aox();
        ua8.Civ(abstractC57288SkMA00);
        return abstractC57288SkMA00;
    }

    public static final AbstractC57288SkM A07(UA8 ua8, AbstractC57288SkM abstractC57288SkM) {
        Snapshot snapshotA00 = A00();
        Function1 function1A07 = snapshotA00.A07();
        if (function1A07 != null) {
            function1A07.invoke(ua8);
        }
        AbstractC57288SkM abstractC57288SkMA01 = Snapshot.A01(snapshotA00, abstractC57288SkM);
        if (abstractC57288SkMA01 == null) {
            synchronized (A08) {
                Snapshot snapshotA002 = A00();
                AbstractC57288SkM abstractC57288SkMAox = ua8.Aox();
                C24750yX.A0K(abstractC57288SkMAox, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
                abstractC57288SkMA01 = Snapshot.A01(snapshotA002, abstractC57288SkMAox);
                if (abstractC57288SkMA01 == null) {
                    throw AnonymousClass001.A0P("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
                }
            }
        }
        return abstractC57288SkMA01;
    }

    public static final AbstractC57288SkM A08(AbstractC57288SkM abstractC57288SkM) {
        AbstractC57288SkM abstractC57288SkMA01 = Snapshot.A01(A00(), abstractC57288SkM);
        if (abstractC57288SkMA01 == null) {
            synchronized (A08) {
                abstractC57288SkMA01 = Snapshot.A01(A00(), abstractC57288SkM);
            }
            if (abstractC57288SkMA01 == null) {
                throw AnonymousClass001.A0P("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
            }
        }
        return abstractC57288SkMA01;
    }

    public static final Object A09(S5G s5g, Function1 function1) {
        long jA04 = s5g.A04();
        Object objInvoke = function1.invoke(A01.A01(jA04));
        long j = A00;
        A00 = 1 + j;
        C59569Tsc c59569TscA01 = A01.A01(jA04);
        A01 = c59569TscA01;
        ((Snapshot) s5g).A01 = j;
        s5g.A0H(c59569TscA01);
        s5g.A0G(0);
        s5g.A0Q(null);
        int i = ((Snapshot) s5g).A00;
        if (i >= 0) {
            A0E(i);
            ((Snapshot) s5g).A00 = -1;
        }
        A01 = A01.A02(j);
        return objInvoke;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A0A(Function1 function1) {
        C2JQ c2jqA0K;
        Object objA09;
        S5G s5g = A06;
        Object obj = A08;
        synchronized (obj) {
            c2jqA0K = s5g.A0K();
            if (c2jqA0K != null) {
                A04.addAndGet(1);
            }
            objA09 = A09(s5g, function1);
        }
        if (c2jqA0K != null) {
            try {
                List list = A02;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Function2 function2 = (Function2) list.get(i);
                    C59780TxX c59780TxX = new C59780TxX();
                    c59780TxX.A00 = c2jqA0K;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function2.invoke(c59780TxX, s5g);
                }
            } finally {
                A04.addAndGet(-1);
            }
        }
        synchronized (obj) {
            A0D();
            if (c2jqA0K != null) {
                Object[] objArr = c2jqA0K.A03;
                long[] jArr = c2jqA0K.A02;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                            int iA06 = 8 - AbstractC56224RyX.A06(i2, length);
                            for (int i3 = 0; i3 < iA06; i3++) {
                                if ((255 & j) < 128) {
                                    A0H((UA8) AbstractC56224RyX.A0g(objArr, i2, i3));
                                }
                                j >>= 8;
                            }
                            if (iA06 != 8) {
                                break;
                            }
                            if (i2 == length) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
        return objA09;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0089 A[PHI: r1
      0x0089: PHI (r1v3 java.util.HashMap) = (r1v2 java.util.HashMap), (r1v5 java.util.HashMap) binds: [B:53:0x0036, B:73:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HashMap A0B(S5M s5m, C59569Tsc c59569Tsc, long j) {
        UA8 ua8;
        AbstractC57288SkM abstractC57288SkMAox;
        AbstractC57288SkM abstractC57288SkMA05;
        AbstractC57288SkM abstractC57288SkMA052;
        C2JQ c2jqA0K = s5m.A0K();
        if (c2jqA0K != null) {
            C59569Tsc c59569TscA04 = s5m.A06().A02(s5m.A04()).A04(s5m.A02);
            Object[] objArr = c2jqA0K.A03;
            long[] jArr = c2jqA0K.A02;
            int length = jArr.length - 2;
            if (length >= 0) {
                HashMap mapA0w = null;
                int i = 0;
                loop0: while (true) {
                    long j2 = jArr[i];
                    if ((AbstractC56224RyX.A0M(j2) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA09 = AbstractC56224RyX.A09(i, length);
                        for (int i2 = 0; i2 < iA09; i2++) {
                            if ((255 & j2) < 128 && (abstractC57288SkMA05 = A05(c59569Tsc, (abstractC57288SkMAox = (ua8 = (UA8) AbstractC56224RyX.A0g(objArr, i, i2)).Aox()), j)) != null && (abstractC57288SkMA052 = A05(c59569TscA04, abstractC57288SkMAox, j)) != null && !abstractC57288SkMA05.equals(abstractC57288SkMA052)) {
                                AbstractC57288SkM abstractC57288SkMA01 = Snapshot.A01(s5m, abstractC57288SkMAox);
                                if (abstractC57288SkMA01 == null) {
                                    throw AnonymousClass001.A0P("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
                                }
                                AbstractC57288SkM abstractC57288SkMBk5 = ua8.Bk5(abstractC57288SkMA052, abstractC57288SkMA05, abstractC57288SkMA01);
                                if (abstractC57288SkMBk5 == null) {
                                    break loop0;
                                }
                                if (mapA0w == null) {
                                    mapA0w = AnonymousClass001.A0w();
                                }
                                mapA0w.put(abstractC57288SkMA05, abstractC57288SkMBk5);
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
                return mapA0w;
            }
        }
        return null;
    }

    public static final Function1 A0C(Function1 function1, Function1 function12, boolean z) {
        if (!z) {
            function12 = null;
        }
        return function1 != null ? (function12 == null || function1 == function12) ? function1 : new C59830TyM(function1, function12, 19) : function12;
    }

    public static final void A0D() {
        T t;
        TCR tcr = A0B;
        int i = tcr.A00;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            C59892TzQ c59892TzQ = tcr.A02[i3];
            if (c59892TzQ != null && (t = c59892TzQ.get()) != 0 && A0I((UA8) t)) {
                if (i2 != i3) {
                    tcr.A02[i2] = c59892TzQ;
                    int[] iArr = tcr.A01;
                    iArr[i2] = iArr[i3];
                }
                i2++;
            }
        }
        for (int i4 = i2; i4 < i; i4++) {
            tcr.A02[i4] = null;
            tcr.A01[i4] = 0;
        }
        if (i2 != i) {
            tcr.A00 = i2;
        }
    }

    public static final void A0E(int i) {
        TLA tla = A07;
        int[] iArr = tla.A02;
        int i2 = iArr[i];
        int i3 = tla.A01 - 1;
        TLA.A00(tla, i2, i3);
        tla.A01 = i3;
        int i4 = i2;
        long[] jArr = tla.A04;
        long j = jArr[i2];
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (C24750yX.A01(jArr[i5], j) <= 0) {
                break;
            }
            TLA.A00(tla, i5, i4);
            i4 = i5;
        }
        int i6 = i3 >> 1;
        while (i2 < i6) {
            int i7 = (i2 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < i3 && C24750yX.A01(jArr[i7], jArr[i8]) < 0) {
                if (C24750yX.A01(jArr[i7], jArr[i2]) >= 0) {
                    break;
                }
                TLA.A00(tla, i7, i2);
                i2 = i7;
            } else {
                if (C24750yX.A01(jArr[i8], jArr[i2]) >= 0) {
                    break;
                }
                TLA.A00(tla, i8, i2);
                i2 = i8;
            }
        }
        iArr[i] = tla.A00;
        tla.A00 = i;
    }

    public static final void A0F(Snapshot snapshot) {
        long j;
        S5M s5m;
        if (A01.A05(snapshot.A04())) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Snapshot is not open: snapshotId=");
        sbA0k.append(snapshot.A04());
        sbA0k.append(", disposed=");
        sbA0k.append(snapshot.A02);
        sbA0k.append(", applied=");
        sbA0k.append((!(snapshot instanceof S5M) || (s5m = (S5M) snapshot) == null) ? "read-only" : Boolean.valueOf(s5m.A03));
        sbA0k.append(", lowestPin=");
        synchronized (A08) {
            TLA tla = A07;
            j = tla.A01 > 0 ? tla.A04[0] : -1L;
        }
        sbA0k.append(j);
        throw AbstractC50864Ofz.A0q(sbA0k);
    }

    public static final void A0G(Snapshot snapshot, UA8 ua8) {
        snapshot.A0G(snapshot.A03() + 1);
        Function1 function1A08 = snapshot.A08();
        if (function1A08 != null) {
            function1A08.invoke(ua8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0053, code lost:
    
        if (r6[r8] != r5) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0055, code lost:
    
        r0 = r4[r8];
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0057, code lost:
    
        if (r0 == null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0059, code lost:
    
        r0 = r0.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x005d, code lost:
    
        if (r0 != r10) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0060, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0062, code lost:
    
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0063, code lost:
    
        r0 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x004d, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x004f, code lost:
    
        if (r8 >= r7) goto L131;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0H(UA8 ua8) {
        int i;
        int i2;
        if (A0I(ua8)) {
            TCR tcr = A0B;
            int i3 = tcr.A00;
            int iIdentityHashCode = System.identityHashCode(ua8);
            if (i3 > 0) {
                int i4 = i3 - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i2 = i5 + 1;
                        break;
                    }
                    i = (i5 + i4) >>> 1;
                    int[] iArr = tcr.A01;
                    int i6 = iArr[i];
                    if (i6 < iIdentityHashCode) {
                        i5 = i + 1;
                    } else if (i6 > iIdentityHashCode) {
                        i4 = i - 1;
                    } else {
                        C59892TzQ[] c59892TzQArr = tcr.A02;
                        C59892TzQ c59892TzQ = c59892TzQArr[i];
                        if (ua8 != (c59892TzQ != null ? c59892TzQ.get() : null)) {
                            int i7 = i - 1;
                            while (true) {
                                if (-1 >= i7 || iArr[i7] != iIdentityHashCode) {
                                    break;
                                }
                                C59892TzQ c59892TzQ2 = c59892TzQArr[i7];
                                if ((c59892TzQ2 != null ? c59892TzQ2.get() : null) == ua8) {
                                    return;
                                } else {
                                    i7--;
                                }
                            }
                        }
                    }
                }
                i = -i2;
                if (i >= 0) {
                    return;
                }
            } else {
                i = -1;
            }
            int i8 = -(i + 1);
            C59892TzQ[] c59892TzQArr2 = tcr.A02;
            int length = c59892TzQArr2.length;
            if (i3 == length) {
                int i9 = length * 2;
                C59892TzQ[] c59892TzQArr3 = new C59892TzQ[i9];
                int[] iArr2 = new int[i9];
                int i10 = i8 + 1;
                System.arraycopy(c59892TzQArr2, i8, c59892TzQArr3, i10, i3 - i8);
                System.arraycopy(tcr.A02, 0, c59892TzQArr3, 0, i8);
                C14O.A0N(tcr.A01, iArr2, i10, i8, i3);
                C14O.A0N(tcr.A01, iArr2, 0, 0, i8);
                tcr.A02 = c59892TzQArr3;
                tcr.A01 = iArr2;
            } else {
                int i11 = i8 + 1;
                System.arraycopy(c59892TzQArr2, i8, c59892TzQArr2, i11, i3 - i8);
                int[] iArr3 = tcr.A01;
                C14O.A0N(iArr3, iArr3, i11, i8, i3);
            }
            tcr.A02[i8] = new C59892TzQ(ua8);
            tcr.A01[i8] = iIdentityHashCode;
            tcr.A00++;
        }
    }

    public static final boolean A0I(UA8 ua8) {
        TLA tla = A07;
        long j = A00;
        if (tla.A01 > 0) {
            j = tla.A04[0];
        }
        AbstractC57288SkM abstractC57288SkM = null;
        AbstractC57288SkM abstractC57288SkMAox = null;
        int i = 0;
        for (AbstractC57288SkM abstractC57288SkMAox2 = ua8.Aox(); abstractC57288SkMAox2 != null; abstractC57288SkMAox2 = abstractC57288SkMAox2.A01) {
            long j2 = abstractC57288SkMAox2.A00;
            if (j2 != 0) {
                if (C24750yX.A01(j2, j) >= 0) {
                    i++;
                } else if (abstractC57288SkM == null) {
                    i++;
                    abstractC57288SkM = abstractC57288SkMAox2;
                } else {
                    AbstractC57288SkM abstractC57288SkM2 = abstractC57288SkMAox2;
                    if (C24750yX.A01(abstractC57288SkMAox2.A00, abstractC57288SkM.A00) < 0) {
                        abstractC57288SkM2 = abstractC57288SkM;
                        abstractC57288SkM = abstractC57288SkMAox2;
                    }
                    if (abstractC57288SkMAox == null) {
                        abstractC57288SkMAox = ua8.Aox();
                        AbstractC57288SkM abstractC57288SkM3 = abstractC57288SkMAox;
                        while (true) {
                            if (abstractC57288SkMAox == null) {
                                abstractC57288SkMAox = abstractC57288SkM3;
                                break;
                            }
                            if (C24750yX.A01(abstractC57288SkMAox.A00, j) >= 0) {
                                break;
                            }
                            if (C24750yX.A01(abstractC57288SkM3.A00, abstractC57288SkMAox.A00) < 0) {
                                abstractC57288SkM3 = abstractC57288SkMAox;
                            }
                            abstractC57288SkMAox = abstractC57288SkMAox.A01;
                        }
                    }
                    abstractC57288SkM.A00 = 0L;
                    abstractC57288SkM.A01(abstractC57288SkMAox);
                    abstractC57288SkM = abstractC57288SkM2;
                }
            }
        }
        return i > 1;
    }
}
