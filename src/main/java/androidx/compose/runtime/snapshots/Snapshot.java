package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC12100Xa;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56240Ryp;
import p000X.AbstractC57288SkM;
import p000X.AnonymousClass001;
import p000X.C14O;
import p000X.C24750yX;
import p000X.C2JP;
import p000X.C2JQ;
import p000X.C58531TMa;
import p000X.C59569Tsc;
import p000X.C59831TyN;
import p000X.S5G;
import p000X.S5I;
import p000X.S5J;
import p000X.S5K;
import p000X.S5L;
import p000X.S5M;
import p000X.TLA;
import p000X.TWG;
import p000X.UA8;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class Snapshot {
    public int A00;
    public long A01;
    public boolean A02;
    public C59569Tsc A03;

    public Snapshot(C59569Tsc c59569Tsc, long j) {
        int i;
        long j2;
        int iNumberOfTrailingZeros;
        this.A03 = c59569Tsc;
        this.A01 = j;
        C58531TMa c58531TMa = TWG.A05;
        if (j != 0) {
            C59569Tsc c59569TscA06 = A06();
            long[] jArr = c59569TscA06.A03;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = c59569TscA06.A01;
                if (j3 != 0) {
                    j2 = c59569TscA06.A00;
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = c59569TscA06.A02;
                    if (j4 != 0) {
                        j2 = c59569TscA06.A00 + 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = j2 + iNumberOfTrailingZeros;
            }
            synchronized (TWG.A08) {
                TLA tla = TWG.A07;
                int i2 = tla.A01 + 1;
                long[] jArr2 = tla.A04;
                int length = jArr2.length;
                if (i2 > length) {
                    int i3 = length * 2;
                    long[] jArr3 = new long[i3];
                    int[] iArr = new int[i3];
                    System.arraycopy(jArr2, 0, jArr3, 0, length);
                    int[] iArr2 = tla.A03;
                    C14O.A0N(iArr2, iArr, 0, 0, iArr2.length);
                    tla.A04 = jArr3;
                    tla.A03 = iArr;
                }
                int i4 = tla.A01;
                tla.A01 = i4 + 1;
                int[] iArr3 = tla.A02;
                int length2 = iArr3.length;
                if (tla.A00 >= length2) {
                    int i5 = length2 * 2;
                    int[] iArr4 = new int[i5];
                    int i6 = 0;
                    while (i6 < i5) {
                        int i7 = i6 + 1;
                        iArr4[i6] = i7;
                        i6 = i7;
                    }
                    C14O.A0N(iArr3, iArr4, 0, 0, length2);
                    tla.A02 = iArr4;
                    iArr3 = iArr4;
                }
                i = tla.A00;
                tla.A00 = iArr3[i];
                long[] jArr4 = tla.A04;
                jArr4[i4] = j;
                tla.A03[i4] = i;
                iArr3[i] = i4;
                while (true) {
                    int i8 = i4;
                    if (i4 <= 0) {
                        break;
                    }
                    i4 = ((i4 + 1) >> 1) - 1;
                    if (C24750yX.A01(jArr4[i4], j) <= 0) {
                        break;
                    } else {
                        TLA.A00(tla, i4, i8);
                    }
                }
            }
        } else {
            i = -1;
        }
        this.A00 = i;
    }

    public static S5M A00(Object obj) {
        S5M s5m = ((S5I) obj).A03;
        return s5m == null ? TWG.A06 : s5m;
    }

    public static AbstractC57288SkM A01(Snapshot snapshot, AbstractC57288SkM abstractC57288SkM) {
        return TWG.A05(snapshot.A06(), abstractC57288SkM, snapshot.A04());
    }

    public static void A02(Snapshot snapshot) {
        TWG.A01 = TWG.A01.A02(snapshot.A04());
    }

    public int A03() {
        if (!(this instanceof S5M)) {
            return 0;
        }
        S5M s5m = (S5M) this;
        return s5m instanceof S5I ? A00(s5m).A03() : s5m.A01;
    }

    public long A04() {
        Snapshot snapshotA00;
        if (this instanceof S5L) {
            snapshotA00 = ((S5L) this).A02;
            if (snapshotA00 == null) {
                snapshotA00 = TWG.A06;
            }
        } else {
            if (!(this instanceof S5I)) {
                return this.A01;
            }
            snapshotA00 = A00(this);
        }
        return snapshotA00.A04();
    }

    public Snapshot A05(Function1 function1) {
        S5J s5j;
        Function1 function12;
        boolean z;
        Function1 function1A0C;
        boolean z2;
        Snapshot snapshot;
        long jA04;
        C59569Tsc c59569TscA06;
        Function1 function1A0C2;
        Snapshot snapshot2;
        if (!(this instanceof S5L)) {
            if (this instanceof S5K) {
                S5K s5k = (S5K) this;
                TWG.A0F(s5k);
                jA04 = s5k.A04();
                c59569TscA06 = s5k.A06();
                function1A0C2 = TWG.A0C(function1, s5k.A01, true);
                snapshot2 = s5k;
            } else if (this instanceof S5J) {
                S5J s5j2 = (S5J) this;
                jA04 = s5j2.A04();
                c59569TscA06 = s5j2.A06();
                function1A0C2 = TWG.A0C(function1, s5j2.A01, true);
                snapshot2 = s5j2.A00;
            } else {
                S5M s5m = (S5M) this;
                if (!(s5m instanceof S5I)) {
                    if (s5m instanceof S5G) {
                        C59831TyN c59831TyN = new C59831TyN(function1, 39);
                        C58531TMa c58531TMa = TWG.A05;
                        return (Snapshot) TWG.A0A(new C59831TyN((Function1) c59831TyN, 40));
                    }
                    if (((Snapshot) s5m).A02) {
                        throw AnonymousClass001.A0L("Cannot use a disposed snapshot");
                    }
                    if (s5m.A03 && ((Snapshot) s5m).A00 < 0) {
                        throw AnonymousClass001.A0P("Unsupported operation on a disposed or applied snapshot");
                    }
                    long jA042 = s5m.A04();
                    s5m.A0P(s5m.A04());
                    Object obj = TWG.A08;
                    synchronized (obj) {
                        long j = TWG.A00;
                        TWG.A00 = j + 1;
                        TWG.A01 = TWG.A01.A02(j);
                        C59569Tsc c59569TscA062 = s5m.A06();
                        for (long j2 = jA042 + 1; C24750yX.A01(j2, j) < 0; j2++) {
                            c59569TscA062 = c59569TscA062.A02(j2);
                        }
                        Function1 function1A0C3 = TWG.A0C(function1, s5m.A07, true);
                        s5j = new S5J(c59569TscA062, j);
                        s5j.A01 = function1A0C3;
                        s5j.A00 = s5m;
                        s5m.A0B();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    if (!s5m.A03 && !((Snapshot) s5m).A02) {
                        long jA043 = s5m.A04();
                        synchronized (obj) {
                            long j3 = TWG.A00;
                            TWG.A00 = j3 + 1;
                            ((Snapshot) s5m).A01 = j3;
                            A02(s5m);
                        }
                        C59569Tsc c59569TscA063 = s5m.A06();
                        long jA044 = s5m.A04();
                        for (long j4 = jA043 + 1; C24750yX.A01(j4, jA044) < 0; j4++) {
                            c59569TscA063 = c59569TscA063.A02(j4);
                        }
                        s5m.A0H(c59569TscA063);
                    }
                    return s5j;
                }
                S5I s5i = (S5I) s5m;
                function12 = null;
                z = true;
                function1A0C = TWG.A0C(function1, s5i.A00, true);
                z2 = s5i.A04;
                snapshot = s5i.A03;
            }
            S5J s5j3 = new S5J(c59569TscA06, jA04);
            s5j3.A01 = function1A0C2;
            s5j3.A00 = snapshot2;
            snapshot2.A0B();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return s5j3;
        }
        S5L s5l = (S5L) this;
        function12 = null;
        z = true;
        function1A0C = TWG.A0C(function1, s5l.A00, true);
        z2 = s5l.A03;
        snapshot = s5l.A02;
        if (snapshot == null) {
            snapshot = TWG.A06;
        }
        return !z2 ? TWG.A01(snapshot.A05(function12), function1A0C, z) : snapshot.A05(function1A0C);
    }

    public C59569Tsc A06() {
        Snapshot snapshotA00;
        if (this instanceof S5L) {
            snapshotA00 = ((S5L) this).A02;
            if (snapshotA00 == null) {
                snapshotA00 = TWG.A06;
            }
        } else {
            if (!(this instanceof S5I)) {
                return this.A03;
            }
            snapshotA00 = A00(this);
        }
        return snapshotA00.A06();
    }

    public Function1 A07() {
        if (this instanceof S5L) {
            return ((S5L) this).A00;
        }
        if (this instanceof S5K) {
            return ((S5K) this).A01;
        }
        if (this instanceof S5J) {
            return ((S5J) this).A01;
        }
        S5M s5m = (S5M) this;
        return s5m instanceof S5I ? ((S5I) s5m).A00 : s5m.A07;
    }

    public Function1 A08() {
        if ((this instanceof S5L) || (this instanceof S5K) || (this instanceof S5J)) {
            return null;
        }
        S5M s5m = (S5M) this;
        return s5m instanceof S5I ? ((S5I) s5m).A01 : s5m.A08;
    }

    public void A09() {
        C59569Tsc c59569TscA01;
        if (this instanceof S5M) {
            S5M s5m = (S5M) this;
            c59569TscA01 = TWG.A01.A01(s5m.A04()).A03(s5m.A02);
        } else {
            c59569TscA01 = TWG.A01.A01(A04());
        }
        TWG.A01 = c59569TscA01;
    }

    public void A0A() {
        this.A02 = true;
        synchronized (TWG.A08) {
            int i = this.A00;
            if (i >= 0) {
                TWG.A0E(i);
                this.A00 = -1;
            }
        }
    }

    public void A0B() {
        if (this instanceof S5L) {
            throw AnonymousClass001.A0p();
        }
        if (this instanceof S5K) {
            ((S5K) this).A00++;
        } else {
            if (this instanceof S5J) {
                throw AnonymousClass001.A0p();
            }
            S5M s5m = (S5M) this;
            if (s5m instanceof S5I) {
                throw AnonymousClass001.A0p();
            }
            if (s5m instanceof S5G) {
                throw AnonymousClass001.A0p();
            }
            s5m.A00++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00b3  */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.S5M, androidx.compose.runtime.snapshots.Snapshot] */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.runtime.snapshots.Snapshot] */
    /* JADX WARN: Type inference failed for: r10v4, types: [X.S5K] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0C() {
        ?? r10;
        if (this instanceof S5L) {
            throw AnonymousClass001.A0p();
        }
        if (this instanceof S5K) {
            r10 = (S5K) this;
            int i = r10.A00 - 1;
            r10.A00 = i;
            if (i != 0) {
                return;
            }
        } else {
            if (this instanceof S5J) {
                throw AnonymousClass001.A0p();
            }
            r10 = (S5M) this;
            if (r10 instanceof S5I) {
                throw AnonymousClass001.A0p();
            }
            if (r10 instanceof S5G) {
                throw AnonymousClass001.A0p();
            }
            int i2 = r10.A00;
            if (i2 <= 0) {
                throw AnonymousClass001.A0L("no pending nested snapshots");
            }
            int i3 = i2 - 1;
            r10.A00 = i3;
            if (i3 != 0 || r10.A03) {
                return;
            }
            C2JQ c2jqA0K = r10.A0K();
            if (c2jqA0K != null) {
                r10.A0Q(null);
                long jA04 = r10.A04();
                Object[] objArr = c2jqA0K.A03;
                long[] jArr = c2jqA0K.A02;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr[i4];
                        if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                            int iA06 = 8 - AbstractC56224RyX.A06(i4, length);
                            for (int i5 = 0; i5 < iA06; i5++) {
                                if ((255 & j) < 128) {
                                    for (AbstractC57288SkM abstractC57288SkMAox = ((UA8) AbstractC56224RyX.A0g(objArr, i4, i5)).Aox(); abstractC57288SkMAox != null; abstractC57288SkMAox = abstractC57288SkMAox.A01) {
                                        long j2 = abstractC57288SkMAox.A00;
                                        if (j2 == jA04 || AbstractC12100Xa.A15(r10.A02, Long.valueOf(j2))) {
                                            C58531TMa c58531TMa = TWG.A05;
                                            abstractC57288SkMAox.A00 = 0L;
                                        }
                                    }
                                }
                                j >>= 8;
                            }
                            if (iA06 != 8) {
                                break;
                            } else if (i4 == length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
            }
        }
        r10.A0F();
    }

    public void A0D() {
        Snapshot snapshotA00;
        if (this instanceof S5L) {
            snapshotA00 = ((S5L) this).A02;
            if (snapshotA00 == null) {
                snapshotA00 = TWG.A06;
            }
        } else {
            if ((this instanceof S5K) || (this instanceof S5J)) {
                return;
            }
            S5M s5m = (S5M) this;
            if (!(s5m instanceof S5I)) {
                if (s5m instanceof S5G) {
                    TWG.A0A(TWG.A09);
                    return;
                } else {
                    if (s5m.A03 || ((Snapshot) s5m).A02) {
                        return;
                    }
                    s5m.A0O();
                    return;
                }
            }
            snapshotA00 = A00(s5m);
        }
        snapshotA00.A0D();
    }

    public void A0E() {
        int i = this.A00;
        if (i >= 0) {
            TWG.A0E(i);
            this.A00 = -1;
        }
    }

    public final void A0F() {
        synchronized (TWG.A08) {
            A09();
            A0E();
        }
    }

    public void A0G(int i) {
        if (!(this instanceof S5M)) {
            throw AnonymousClass001.A0P("Updating write count is not supported for this snapshot");
        }
        S5M s5m = (S5M) this;
        if (s5m instanceof S5I) {
            A00(s5m).A0G(i);
        } else {
            s5m.A01 = i;
        }
    }

    public void A0H(C59569Tsc c59569Tsc) {
        if (this instanceof S5I) {
            throw AnonymousClass001.A0p();
        }
        this.A03 = c59569Tsc;
    }

    public void A0I(UA8 ua8) {
        Snapshot snapshotA00;
        if (this instanceof S5L) {
            snapshotA00 = ((S5L) this).A02;
            if (snapshotA00 == null) {
                snapshotA00 = TWG.A06;
            }
        } else {
            if (this instanceof S5K) {
                C58531TMa c58531TMa = TWG.A05;
                throw AnonymousClass001.A0P("Cannot modify a state object in a read-only snapshot");
            }
            if (this instanceof S5J) {
                C58531TMa c58531TMa2 = TWG.A05;
                throw AnonymousClass001.A0P("Cannot modify a state object in a read-only snapshot");
            }
            S5M s5m = (S5M) this;
            if (!(s5m instanceof S5I)) {
                C2JQ c2jqA0K = s5m.A0K();
                if (c2jqA0K == null) {
                    C2JQ c2jq = C2JP.A00;
                    c2jqA0K = AbstractC56240Ryp.A04();
                    s5m.A0Q(c2jqA0K);
                }
                c2jqA0K.A0C(ua8);
                return;
            }
            snapshotA00 = A00(s5m);
        }
        snapshotA00.A0I(ua8);
    }

    public boolean A0J() {
        Snapshot snapshotA00;
        if (this instanceof S5L) {
            snapshotA00 = ((S5L) this).A02;
            if (snapshotA00 == null) {
                snapshotA00 = TWG.A06;
            }
        } else {
            if ((this instanceof S5K) || (this instanceof S5J)) {
                return true;
            }
            S5M s5m = (S5M) this;
            if (!(s5m instanceof S5I)) {
                return false;
            }
            snapshotA00 = A00(s5m);
        }
        return snapshotA00.A0J();
    }
}
