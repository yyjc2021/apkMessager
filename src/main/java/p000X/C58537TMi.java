package p000X;

import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TMi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58537TMi {
    public U7Z A00;
    public C58413TDv A01;
    public boolean A02;
    public boolean A03;
    public final Function1 A08;
    public final AtomicReference A07 = new AtomicReference(null);
    public final Function2 A09 = new C59832TyO(this, 7);
    public final Function1 A0A = C59831TyN.A00(this, 42);
    public final C59779TxW A05 = C59779TxW.A02(new C58413TDv[16]);
    public final Object A06 = AnonymousClass001.A0S();
    public long A04 = -1;

    public C58537TMi(Function1 function1) {
        this.A08 = function1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:291:0x0510, code lost:
    
        return r28;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f4 A[PHI: r37
      0x01f4: PHI (r37v41 boolean) = (r37v40 boolean), (r37v42 boolean) binds: [B:99:0x01cd, B:109:0x01f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x024e A[EDGE_INSN: B:133:0x024e->B:316:0x0258 BREAK  A[LOOP:10: B:121:0x021c->B:134:0x0250], PHI: r37
      0x024e: PHI (r37v35 boolean) = (r37v34 boolean), (r37v36 boolean) binds: [B:122:0x0227, B:132:0x024c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0263 A[PHI: r37
      0x0263: PHI (r37v29 boolean) = (r37v28 boolean), (r37v30 boolean) binds: [B:29:0x0088, B:138:0x0261] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x033f A[EDGE_INSN: B:185:0x033f->B:369:0x0350 BREAK  A[LOOP:18: B:172:0x030b->B:186:0x0341], PHI: r37
      0x033f: PHI (r37v22 boolean) = (r37v21 boolean), (r37v23 boolean) binds: [B:174:0x0315, B:184:0x033d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x035c A[PHI: r37
      0x035c: PHI (r37v17 boolean) = (r37v16 boolean), (r37v18 boolean) binds: [B:158:0x02bb, B:192:0x035a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03c8 A[PHI: r37
      0x03c8: PHI (r37v12 boolean) = (r37v11 boolean), (r37v13 boolean) binds: [B:205:0x039d, B:215:0x03c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0424 A[EDGE_INSN: B:239:0x0424->B:360:0x026f BREAK  A[LOOP:22: B:227:0x03f0->B:240:0x0426], PHI: r37
      0x0424: PHI (r37v5 boolean) = (r37v4 boolean), (r37v6 boolean) binds: [B:228:0x03fa, B:238:0x0422] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04a6 A[EDGE_INSN: B:266:0x04a6->B:343:0x04bd BREAK  A[LOOP:13: B:253:0x0467->B:267:0x04a8]] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016c A[EDGE_INSN: B:78:0x016c->B:325:0x017d BREAK  A[LOOP:6: B:64:0x0138->B:79:0x016e], PHI: r37
      0x016c: PHI (r37v51 boolean) = (r37v50 boolean), (r37v52 boolean) binds: [B:66:0x0142, B:77:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0189 A[PHI: r37
      0x0189: PHI (r37v46 boolean) = (r37v45 boolean), (r37v47 boolean) binds: [B:49:0x00e6, B:85:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(C58537TMi c58537TMi) {
        boolean z;
        Set set;
        boolean z2;
        int i;
        char c;
        Object objA04;
        char c2;
        int i2;
        char c3;
        int i3;
        int i4;
        char c4;
        Object objA042;
        char c5;
        int i5;
        char c6;
        Object obj = c58537TMi.A06;
        synchronized (obj) {
            z = c58537TMi.A03;
        }
        if (z) {
            return false;
        }
        boolean z3 = false;
        while (true) {
            AtomicReference atomicReference = c58537TMi.A07;
            Object obj2 = atomicReference.get();
            Object objSubList = null;
            if (obj2 == null) {
                break;
            }
            if (obj2 instanceof Set) {
                set = (Set) obj2;
            } else {
                if (!(obj2 instanceof List)) {
                    AbstractC11020Sm.A0I("Unexpected notification");
                    throw C0RU.createAndThrow();
                }
                List list = (List) obj2;
                set = (Set) list.get(0);
                if (list.size() == 2) {
                    objSubList = list.get(1);
                } else if (list.size() > 2) {
                    objSubList = list.subList(1, list.size());
                }
            }
            if (C1GT.A00(atomicReference, obj2, objSubList)) {
                if (set == null) {
                    break;
                }
                synchronized (obj) {
                    C59779TxW c59779TxW = c58537TMi.A05;
                    Object[] objArr = c59779TxW.A01;
                    int i6 = c59779TxW.A00;
                    for (int i7 = 0; i7 < i6; i7++) {
                        C58413TDv c58413TDv = (C58413TDv) objArr[i7];
                        C42121sv c42121sv = c58413TDv.A03;
                        HashMap map = c58413TDv.A0A;
                        C42121sv c42121sv2 = c58413TDv.A05;
                        C2JQ c2jq = c58413TDv.A06;
                        if (set instanceof C59780TxX) {
                            AbstractC56240Ryp abstractC56240Ryp = ((C59780TxX) set).A00;
                            Object[] objArr2 = abstractC56240Ryp.A03;
                            long[] jArr = abstractC56240Ryp.A02;
                            int length = jArr.length - 2;
                            z2 = false;
                            if (length >= 0) {
                                int i8 = 0;
                                while (true) {
                                    long j = jArr[i8];
                                    if ((AbstractC56224RyX.A0N(j, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int iA09 = AbstractC56224RyX.A09(i8, length);
                                        for (int i9 = 0; i9 < iA09; i9++) {
                                            if ((j & 255) < 128) {
                                                Object objA0g = AbstractC56224RyX.A0g(objArr2, i8, i9);
                                                if (!(objA0g instanceof AbstractC58634Ta7) || (((AbstractC58634Ta7) objA0g).A00.get() & 2) != 0) {
                                                    if (c42121sv.A06(objA0g) && (objA042 = c42121sv.A04(objA0g)) != null) {
                                                        if (objA042 instanceof C2JQ) {
                                                            C2JQ c2jq2 = (C2JQ) objA042;
                                                            Object[] objArr3 = c2jq2.A03;
                                                            long[] jArr2 = c2jq2.A02;
                                                            int length2 = jArr2.length - 2;
                                                            if (length2 >= 0) {
                                                                int i10 = 0;
                                                                while (true) {
                                                                    long j2 = jArr2[i10];
                                                                    if ((j2 & ((j2 ^ (-1)) << 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int iA092 = AbstractC56224RyX.A09(i10, length2);
                                                                        for (int i11 = 0; i11 < iA092; i11++) {
                                                                            if ((j2 & 255) < 128) {
                                                                                UC0 uc0 = (UC0) AbstractC56224RyX.A0g(objArr3, i10, i11);
                                                                                C24750yX.A0K(uc0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                                                if (S5R.A01(uc0).AS5(uc0.Ahv().A04, map.get(uc0))) {
                                                                                    c58413TDv.A08.A0E(uc0);
                                                                                } else {
                                                                                    Object objA043 = c42121sv2.A04(uc0);
                                                                                    if (objA043 != null) {
                                                                                        if (objA043 instanceof C2JQ) {
                                                                                            C2JQ c2jq3 = (C2JQ) objA043;
                                                                                            Object[] objArr4 = c2jq3.A03;
                                                                                            long[] jArr3 = c2jq3.A02;
                                                                                            int length3 = jArr3.length - 2;
                                                                                            if (length3 >= 0) {
                                                                                                while (true) {
                                                                                                    long j3 = jArr3[i5];
                                                                                                    if ((AbstractC56224RyX.A0N(j3, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                                        int iA093 = AbstractC56224RyX.A09(i5, length3);
                                                                                                        for (int i12 = 0; i12 < iA093; i12++) {
                                                                                                            if ((j3 & 255) < 128) {
                                                                                                                c2jq.A0C(AbstractC56224RyX.A0g(objArr4, i5, i12));
                                                                                                                c6 = '\b';
                                                                                                                z2 = true;
                                                                                                            } else {
                                                                                                                c6 = '\b';
                                                                                                            }
                                                                                                            j3 >>= c6;
                                                                                                        }
                                                                                                        if (iA093 == 8) {
                                                                                                            i5 = i5 != length3 ? i5 + 1 : 0;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            c2jq.A0C(objA043);
                                                                                            z2 = true;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            j2 >>= 8;
                                                                        }
                                                                        if (iA092 != 8) {
                                                                            break;
                                                                        }
                                                                        if (i10 == length2) {
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            UC0 uc02 = (UC0) objA042;
                                                            if (S5R.A01(uc02).AS5(uc02.Ahv().A04, map.get(uc02))) {
                                                                c58413TDv.A08.A0E(uc02);
                                                            } else {
                                                                Object objA044 = c42121sv2.A04(uc02);
                                                                if (objA044 != null) {
                                                                    if (objA044 instanceof C2JQ) {
                                                                        C2JQ c2jq4 = (C2JQ) objA044;
                                                                        Object[] objArr5 = c2jq4.A03;
                                                                        long[] jArr4 = c2jq4.A02;
                                                                        int length4 = jArr4.length - 2;
                                                                        if (length4 >= 0) {
                                                                            int i13 = 0;
                                                                            while (true) {
                                                                                long j4 = jArr4[i13];
                                                                                if ((((j4 ^ (-1)) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                    int iA094 = AbstractC56224RyX.A09(i13, length4);
                                                                                    for (int i14 = 0; i14 < iA094; i14++) {
                                                                                        if ((j4 & 255) < 128) {
                                                                                            c2jq.A0C(AbstractC56224RyX.A0g(objArr5, i13, i14));
                                                                                            c5 = '\b';
                                                                                            z2 = true;
                                                                                        } else {
                                                                                            c5 = '\b';
                                                                                        }
                                                                                        j4 >>= c5;
                                                                                    }
                                                                                    if (iA094 != 8) {
                                                                                        break;
                                                                                    }
                                                                                    if (i13 == length4) {
                                                                                        break;
                                                                                    }
                                                                                    i13++;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        c2jq.A0C(objA044);
                                                                        z2 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Object objA045 = c42121sv2.A04(objA0g);
                                                    if (objA045 != null) {
                                                        if (objA045 instanceof C2JQ) {
                                                            C2JQ c2jq5 = (C2JQ) objA045;
                                                            Object[] objArr6 = c2jq5.A03;
                                                            long[] jArr5 = c2jq5.A02;
                                                            int length5 = jArr5.length - 2;
                                                            if (length5 >= 0) {
                                                                while (true) {
                                                                    long j5 = jArr5[i4];
                                                                    if ((((j5 ^ (-1)) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int iA095 = AbstractC56224RyX.A09(i4, length5);
                                                                        for (int i15 = 0; i15 < iA095; i15++) {
                                                                            if ((j5 & 255) < 128) {
                                                                                c2jq.A0C(AbstractC56224RyX.A0g(objArr6, i4, i15));
                                                                                c4 = '\b';
                                                                                z2 = true;
                                                                            } else {
                                                                                c4 = '\b';
                                                                            }
                                                                            j5 >>= c4;
                                                                        }
                                                                        if (iA095 == 8) {
                                                                            i4 = i4 != length5 ? i4 + 1 : 0;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            c2jq.A0C(objA045);
                                                            z2 = true;
                                                        }
                                                    }
                                                }
                                            }
                                            j >>= 8;
                                        }
                                        if (iA09 != 8) {
                                            break;
                                        }
                                        if (i8 == length) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            z2 = false;
                            for (Object obj3 : set) {
                                if (!(obj3 instanceof AbstractC58634Ta7) || (((AbstractC58634Ta7) obj3).A00.get() & 2) != 0) {
                                    if (c42121sv.A06(obj3) && (objA04 = c42121sv.A04(obj3)) != null) {
                                        if (objA04 instanceof C2JQ) {
                                            C2JQ c2jq6 = (C2JQ) objA04;
                                            Object[] objArr7 = c2jq6.A03;
                                            long[] jArr6 = c2jq6.A02;
                                            int length6 = jArr6.length - 2;
                                            if (length6 >= 0) {
                                                int i16 = 0;
                                                while (true) {
                                                    long j6 = jArr6[i16];
                                                    if ((((j6 ^ (-1)) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int iA096 = AbstractC56224RyX.A09(i16, length6);
                                                        for (int i17 = 0; i17 < iA096; i17++) {
                                                            if ((j6 & 255) < 128) {
                                                                UC0 uc03 = (UC0) AbstractC56224RyX.A0g(objArr7, i16, i17);
                                                                C24750yX.A0K(uc03, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                                if (S5R.A01(uc03).AS5(uc03.Ahv().A04, map.get(uc03))) {
                                                                    c58413TDv.A08.A0E(uc03);
                                                                } else {
                                                                    Object objA046 = c42121sv2.A04(uc03);
                                                                    if (objA046 != null) {
                                                                        if (objA046 instanceof C2JQ) {
                                                                            C2JQ c2jq7 = (C2JQ) objA046;
                                                                            Object[] objArr8 = c2jq7.A03;
                                                                            long[] jArr7 = c2jq7.A02;
                                                                            int length7 = jArr7.length - 2;
                                                                            if (length7 >= 0) {
                                                                                while (true) {
                                                                                    long j7 = jArr7[i2];
                                                                                    if ((AbstractC56224RyX.A0N(j7, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                        int iA097 = AbstractC56224RyX.A09(i2, length7);
                                                                                        for (int i18 = 0; i18 < iA097; i18++) {
                                                                                            if ((j7 & 255) < 128) {
                                                                                                c2jq.A0C(AbstractC56224RyX.A0g(objArr8, i2, i18));
                                                                                                c3 = '\b';
                                                                                                z2 = true;
                                                                                            } else {
                                                                                                c3 = '\b';
                                                                                            }
                                                                                            j7 >>= c3;
                                                                                        }
                                                                                        if (iA097 == 8) {
                                                                                            i2 = i2 != length7 ? i2 + 1 : 0;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            c2jq.A0C(objA046);
                                                                            z2 = true;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            j6 >>= 8;
                                                        }
                                                        if (iA096 != 8) {
                                                            break;
                                                        }
                                                        if (i16 == length6) {
                                                            break;
                                                        }
                                                        i16++;
                                                    }
                                                }
                                            }
                                        } else {
                                            UC0 uc04 = (UC0) objA04;
                                            if (S5R.A01(uc04).AS5(uc04.Ahv().A04, map.get(uc04))) {
                                                c58413TDv.A08.A0E(uc04);
                                            } else {
                                                Object objA047 = c42121sv2.A04(uc04);
                                                if (objA047 != null) {
                                                    if (objA047 instanceof C2JQ) {
                                                        C2JQ c2jq8 = (C2JQ) objA047;
                                                        Object[] objArr9 = c2jq8.A03;
                                                        long[] jArr8 = c2jq8.A02;
                                                        int length8 = jArr8.length - 2;
                                                        if (length8 >= 0) {
                                                            int i19 = 0;
                                                            while (true) {
                                                                long j8 = jArr8[i19];
                                                                if ((((j8 ^ (-1)) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int iA098 = AbstractC56224RyX.A09(i19, length8);
                                                                    for (int i20 = 0; i20 < iA098; i20++) {
                                                                        if ((j8 & 255) < 128) {
                                                                            c2jq.A0C(AbstractC56224RyX.A0g(objArr9, i19, i20));
                                                                            c2 = '\b';
                                                                            z2 = true;
                                                                        } else {
                                                                            c2 = '\b';
                                                                        }
                                                                        j8 >>= c2;
                                                                    }
                                                                    if (iA098 != 8) {
                                                                        break;
                                                                    }
                                                                    if (i19 == length8) {
                                                                        break;
                                                                    }
                                                                    i19++;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        c2jq.A0C(objA047);
                                                        z2 = true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    Object objA048 = c42121sv2.A04(obj3);
                                    if (objA048 != null) {
                                        if (objA048 instanceof C2JQ) {
                                            C2JQ c2jq9 = (C2JQ) objA048;
                                            Object[] objArr10 = c2jq9.A03;
                                            long[] jArr9 = c2jq9.A02;
                                            int length9 = jArr9.length - 2;
                                            if (length9 >= 0) {
                                                while (true) {
                                                    long j9 = jArr9[i];
                                                    if ((((j9 ^ (-1)) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int iA099 = AbstractC56224RyX.A09(i, length9);
                                                        for (int i21 = 0; i21 < iA099; i21++) {
                                                            if ((j9 & 255) < 128) {
                                                                c2jq.A0C(AbstractC56224RyX.A0g(objArr10, i, i21));
                                                                c = '\b';
                                                                z2 = true;
                                                            } else {
                                                                c = '\b';
                                                            }
                                                            j9 >>= c;
                                                        }
                                                        if (iA099 == 8) {
                                                            i = i != length9 ? i + 1 : 0;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            c2jq.A0C(objA048);
                                            z2 = true;
                                        }
                                    }
                                }
                            }
                        }
                        C59779TxW c59779TxW2 = c58413TDv.A08;
                        int i22 = c59779TxW2.A00;
                        if (i22 != 0) {
                            Object[] objArr11 = c59779TxW2.A01;
                            for (int i23 = 0; i23 < i22; i23++) {
                                UC0 uc05 = (UC0) objArr11[i23];
                                C42121sv c42121sv3 = c58413TDv.A04;
                                int iA00 = C18O.A00(TWG.A00().A04());
                                Object objA049 = c58413TDv.A05.A04(uc05);
                                if (objA049 != null) {
                                    if (objA049 instanceof C2JQ) {
                                        C2JQ c2jq10 = (C2JQ) objA049;
                                        Object[] objArr12 = c2jq10.A03;
                                        long[] jArr10 = c2jq10.A02;
                                        int length10 = jArr10.length - 2;
                                        if (length10 >= 0) {
                                            while (true) {
                                                long j10 = jArr10[i3];
                                                if (((((-1) ^ j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int iA0910 = AbstractC56224RyX.A09(i3, length10);
                                                    for (int i24 = 0; i24 < iA0910; i24++) {
                                                        if ((j10 & 255) < 128) {
                                                            Object objA0g2 = AbstractC56224RyX.A0g(objArr12, i3, i24);
                                                            C56375S3u c56375S3uA02 = (C56375S3u) c42121sv3.A04(objA0g2);
                                                            if (c56375S3uA02 == null) {
                                                                c56375S3uA02 = C56375S3u.A02();
                                                                c42121sv3.A0E(objA0g2, c56375S3uA02);
                                                            }
                                                            C58413TDv.A00(c56375S3uA02, c58413TDv, uc05, objA0g2, iA00);
                                                        }
                                                        j10 >>= 8;
                                                    }
                                                    if (iA0910 == 8) {
                                                        i3 = i3 != length10 ? i3 + 1 : 0;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        C56375S3u c56375S3uA022 = (C56375S3u) c42121sv3.A04(objA049);
                                        if (c56375S3uA022 == null) {
                                            c56375S3uA022 = C56375S3u.A02();
                                            c42121sv3.A0E(objA049, c56375S3uA022);
                                        }
                                        C58413TDv.A00(c56375S3uA022, c58413TDv, uc05, objA049, iA00);
                                    }
                                }
                            }
                            c59779TxW2.A08();
                        }
                        if (!z2) {
                            boolean z4 = z3;
                            z3 = false;
                            if (z4) {
                                z3 = true;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void A01() {
        synchronized (this.A06) {
            C59779TxW c59779TxW = this.A05;
            Object[] objArr = c59779TxW.A01;
            int i = c59779TxW.A00;
            for (int i2 = 0; i2 < i; i2++) {
                C58413TDv c58413TDv = (C58413TDv) objArr[i2];
                c58413TDv.A05.A0B();
                c58413TDv.A04.A0B();
                c58413TDv.A03.A0B();
                c58413TDv.A0A.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(Object obj, Function0 function0, Function1 function1) {
        Object obj2;
        C58413TDv c58413TDv;
        synchronized (this.A06) {
            C59779TxW c59779TxW = this.A05;
            Object[] objArr = c59779TxW.A01;
            int i = c59779TxW.A00;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i2];
                if (((C58413TDv) obj2).A0B == function1) {
                    break;
                } else {
                    i2++;
                }
            }
            c58413TDv = (C58413TDv) obj2;
            if (c58413TDv == null) {
                C24750yX.A0K(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                C07260Aa.A04(function1, 1);
                c58413TDv = new C58413TDv();
                c58413TDv.A0B = function1;
                c58413TDv.A00 = -1;
                long[] jArr = AbstractC42111su.A00;
                c58413TDv.A05 = new C42121sv(6);
                c58413TDv.A04 = new C42121sv(6);
                c58413TDv.A06 = new C2JQ(6);
                c58413TDv.A08 = C59779TxW.A02(new UC0[16]);
                c58413TDv.A07 = new C58605TZd(c58413TDv);
                c58413TDv.A03 = new C42121sv(6);
                c58413TDv.A0A = AnonymousClass001.A0w();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59779TxW.A0E(c58413TDv);
            }
        }
        boolean z = this.A02;
        C58413TDv c58413TDv2 = this.A01;
        long j = this.A04;
        if (j != -1) {
            Thread threadCurrentThread = Thread.currentThread();
            if (j != threadCurrentThread.getId()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Detected multithreaded access to SnapshotStateObserver: previousThreadId=");
                sbA0k.append(j);
                sbA0k.append("), currentThread={id=");
                sbA0k.append(threadCurrentThread.getId());
                sbA0k.append(AbstractC93724aA.A00(105));
                sbA0k.append(threadCurrentThread.getName());
                throw AnonymousClass001.A0L(AnonymousClass001.A0e("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.", sbA0k));
            }
        }
        try {
            this.A02 = false;
            this.A01 = c58413TDv;
            this.A04 = Thread.currentThread().getId();
            Function1 function12 = this.A0A;
            Object obj3 = c58413TDv.A09;
            C56375S3u c56375S3u = c58413TDv.A02;
            int i3 = c58413TDv.A00;
            c58413TDv.A09 = obj;
            c58413TDv.A02 = (C56375S3u) c58413TDv.A04.A04(obj);
            if (c58413TDv.A00 == -1) {
                c58413TDv.A00 = C18O.A00(TWG.A00().A04());
            }
            U97 u97 = c58413TDv.A07;
            C59779TxW c59779TxWA00 = TKN.A00();
            try {
                c59779TxWA00.A0E(u97);
                TUt.A04(function0, function12);
                c59779TxWA00.A06(c59779TxWA00.A00 - 1);
                Object obj4 = c58413TDv.A09;
                C24750yX.A0F(obj4);
                int i4 = c58413TDv.A00;
                C56375S3u c56375S3u2 = c58413TDv.A02;
                if (c56375S3u2 != null) {
                    long[] jArr2 = c56375S3u2.A03;
                    int length = jArr2.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j2 = jArr2[i5];
                            if ((AbstractC56224RyX.A0M(j2) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA06 = 8 - AbstractC56224RyX.A06(i5, length);
                                for (int i6 = 0; i6 < iA06; i6++) {
                                    if ((255 & j2) < 128) {
                                        int i7 = (i5 << 3) + i6;
                                        Object obj5 = c56375S3u2.A04[i7];
                                        if (c56375S3u2.A02[i7] != i4) {
                                            C42121sv c42121sv = c58413TDv.A05;
                                            AbstractC58544TNc.A02(c42121sv, obj5, obj4);
                                            if ((obj5 instanceof UC0) && !c42121sv.A06(obj5)) {
                                                AbstractC58544TNc.A00(c58413TDv.A03, obj5);
                                                c58413TDv.A0A.remove(obj5);
                                            }
                                            c56375S3u2.A01--;
                                            long[] jArr3 = c56375S3u2.A03;
                                            C18Q.A0c(jArr3, i7, ((THL) c56375S3u2).A00, C18Q.A05(jArr3, i7));
                                            c56375S3u2.A04[i7] = null;
                                        }
                                    }
                                    j2 >>= 8;
                                }
                                if (iA06 != 8) {
                                    break;
                                } else if (i5 == length) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                }
                c58413TDv.A09 = obj3;
                c58413TDv.A02 = c56375S3u;
                c58413TDv.A00 = i3;
            } catch (Throwable th) {
                c59779TxWA00.A06(c59779TxWA00.A00 - 1);
                throw th;
            }
        } finally {
            this.A01 = c58413TDv2;
            this.A02 = z;
            this.A04 = j;
        }
    }
}
