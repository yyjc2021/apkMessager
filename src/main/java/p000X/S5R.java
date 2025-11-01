package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S5R extends AbstractC58634Ta7 implements UC0 {
    public S5Z A00;
    public final U7U A01;
    public final Function0 A02;

    public S5R(U7U u7u, Function0 function0) {
        this.A02 = function0;
        this.A01 = u7u;
        long jA04 = TWG.A00().A04();
        S5Z s5z = new S5Z();
        ((AbstractC57288SkM) s5z).A00 = jA04;
        C56375S3u c56375S3u = AbstractC57734SuI.A00;
        C24750yX.A0K(c56375S3u, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        s5z.A03 = c56375S3u;
        s5z.A04 = S5Z.A05;
        this.A00 = s5z;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final S5Z A00(S5Z s5z, S5R s5r, Snapshot snapshot, Function0 function0, boolean z) {
        U7U u7u;
        S5Z s5z2 = s5z;
        int i = 0;
        if (!s5z.A03(snapshot)) {
            C56375S3u c56375S3uA02 = C56375S3u.A02();
            C58531TMa c58531TMa = TKN.A00;
            TEP tep = (TEP) c58531TMa.A01();
            if (tep == null) {
                tep = new TEP();
                tep.A00 = 0;
                c58531TMa.A02(tep);
            }
            int i2 = tep.A00;
            C59779TxW c59779TxWA00 = TKN.A00();
            Object[] objArr = c59779TxWA00.A01;
            int i3 = c59779TxWA00.A00;
            for (int i4 = 0; i4 < i3; i4++) {
                ((U97) objArr[i4]).DBo();
            }
            try {
                tep.A00 = i2 + 1;
                Object objA04 = TUt.A04(function0, new C59826TyI(i2, 1, c56375S3uA02, s5r, tep));
                tep.A00 = i2;
                Object[] objArr2 = c59779TxWA00.A01;
                int i5 = c59779TxWA00.A00;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((U97) objArr2[i6]).APH();
                }
                Object obj = TWG.A08;
                synchronized (obj) {
                    try {
                        Snapshot snapshotA00 = TWG.A00();
                        Object obj2 = s5z.A04;
                        if (obj2 == S5Z.A05 || (u7u = s5r.A01) == null || !u7u.AS5(objA04, obj2)) {
                            S5Z s5z3 = s5r.A00;
                            AbstractC57288SkM abstractC57288SkMA06 = TWG.A06(s5r, s5z3);
                            abstractC57288SkMA06.A01(s5z3);
                            abstractC57288SkMA06.A00 = snapshotA00.A04();
                            s5z2 = (S5Z) abstractC57288SkMA06;
                            s5z2.A03 = c56375S3uA02;
                            s5z2.A00 = s5z2.A02(snapshotA00);
                            s5z2.A04 = objA04;
                        } else {
                            s5z.A03 = c56375S3uA02;
                            s5z.A00 = s5z.A02(snapshotA00);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                TEP tep2 = (TEP) c58531TMa.A01();
                if (tep2 != null && tep2.A00 == 0) {
                    TWG.A00().A0D();
                    synchronized (obj) {
                        Snapshot snapshotA002 = TWG.A00();
                        s5z2.A02 = snapshotA002.A04();
                        s5z2.A01 = snapshotA002.A03();
                    }
                }
            } catch (Throwable th2) {
                Object[] objArr3 = c59779TxWA00.A01;
                int i7 = c59779TxWA00.A00;
                for (int i8 = 0; i8 < i7; i8++) {
                    ((U97) objArr3[i8]).APH();
                }
                throw th2;
            }
        } else if (z) {
            C59779TxW c59779TxWA002 = TKN.A00();
            Object[] objArr4 = c59779TxWA002.A01;
            int i9 = c59779TxWA002.A00;
            for (int i10 = 0; i10 < i9; i10++) {
                ((U97) objArr4[i10]).DBo();
            }
            try {
                THL thl = s5z.A03;
                C58531TMa c58531TMa2 = TKN.A00;
                TEP tep3 = (TEP) c58531TMa2.A01();
                if (tep3 == null) {
                    tep3 = new TEP();
                    tep3.A00 = 0;
                    c58531TMa2.A02(tep3);
                }
                int i11 = tep3.A00;
                Object[] objArr5 = thl.A04;
                int[] iArr = thl.A02;
                long[] jArr = thl.A03;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j = jArr[i12];
                        if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                            int iA09 = AbstractC56224RyX.A09(i12, length);
                            while (i < iA09) {
                                if ((j & 255) < 128) {
                                    int i13 = (i12 << 3) + i;
                                    UA8 ua8 = (UA8) objArr5[i13];
                                    tep3.A00 = iArr[i13] + i11;
                                    Function1 function1A07 = snapshot.A07();
                                    if (function1A07 != null) {
                                        function1A07.invoke(ua8);
                                    }
                                }
                                j >>= 8;
                                i++;
                            }
                            if (iA09 != 8) {
                                break;
                            }
                            if (i12 == length) {
                                break;
                            }
                            i12++;
                            i = 0;
                        }
                    }
                }
                tep3.A00 = i11;
                Object[] objArr6 = c59779TxWA002.A01;
                int i14 = c59779TxWA002.A00;
                for (int i15 = 0; i15 < i14; i15++) {
                    ((U97) objArr6[i15]).APH();
                }
            } catch (Throwable th3) {
                Object[] objArr7 = c59779TxWA002.A01;
                int i16 = c59779TxWA002.A00;
                for (int i17 = 0; i17 < i16; i17++) {
                    ((U97) objArr7[i17]).APH();
                }
                throw th3;
            }
        }
        return s5z2;
    }

    public static U7U A01(Object obj) {
        U7U u7u = ((S5R) obj).A01;
        if (u7u != null) {
            return u7u;
        }
        C58616TZp c58616TZp = C58616TZp.A00;
        C24750yX.A0K(c58616TZp, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        return c58616TZp;
    }

    @Override // p000X.UC0
    public S5Z Ahv() {
        Snapshot snapshotA00 = TWG.A00();
        return A00((S5Z) TWG.A04(snapshotA00, this.A00), this, snapshotA00, this.A02, false);
    }

    @Override // p000X.UA8
    public AbstractC57288SkM Aox() {
        return this.A00;
    }

    @Override // p000X.UA8
    public void Civ(AbstractC57288SkM abstractC57288SkM) {
        C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.A00 = (S5Z) abstractC57288SkM;
    }

    @Override // p000X.U7V
    public Object getValue() {
        Function1 function1A07 = TWG.A00().A07();
        if (function1A07 != null) {
            function1A07.invoke(this);
        }
        Snapshot snapshotA00 = TWG.A00();
        return A00((S5Z) TWG.A04(snapshotA00, this.A00), this, snapshotA00, this.A02, true).A04;
    }

    public String toString() {
        TWG.A08(this.A00);
        S5Z s5z = (S5Z) TWG.A08(this.A00);
        return AbstractC10760Rg.A0H(hashCode(), "DerivedState(value=", s5z.A03(TWG.A00()) ? String.valueOf(s5z.A04) : "<Not calculated>", ")@");
    }
}
