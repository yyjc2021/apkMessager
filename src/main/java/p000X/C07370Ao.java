package p000X;

import java.util.Arrays;

/* renamed from: X.0Ao */
/* loaded from: classes.dex */
public class C07370Ao extends AbstractC11830Vx implements InterfaceC17500kW, InterfaceC12030Wt, InterfaceC17490kV {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public Object[] A04;
    public final int A05;
    public final int A06;
    public final Integer A07;

    public static final /* synthetic */ void A08(C07480Bb c07480Bb, C07370Ao c07370Ao) {
        synchronized (c07370Ao) {
            long j = c07480Bb.A00;
            if (j >= Math.min(c07370Ao.A02, c07370Ao.A03)) {
                Object[] objArr = c07370Ao.A04;
                C24750yX.A0F(objArr);
                int length = (objArr.length - 1) & ((int) j);
                if (objArr[length] == c07480Bb) {
                    objArr[length] = C0Am.A00;
                    c07370Ao.A04();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object, java.lang.Object[]] */
    private final InterfaceC09350Kg[] A0A(InterfaceC09350Kg[] interfaceC09350KgArr) {
        AbstractC11820Vw[] abstractC11820VwArr;
        C07470Ba c07470Ba;
        InterfaceC09350Kg interfaceC09350Kg;
        int length = interfaceC09350KgArr.length;
        if (super.A00 != 0 && (abstractC11820VwArr = super.A01) != null) {
            int length2 = abstractC11820VwArr.length;
            int i = 0;
            interfaceC09350KgArr = interfaceC09350KgArr;
            while (i < length2) {
                AbstractC11820Vw abstractC11820Vw = abstractC11820VwArr[i];
                if (abstractC11820Vw != null && (interfaceC09350Kg = (c07470Ba = (C07470Ba) abstractC11820Vw).A01) != null && A00(c07470Ba) >= 0) {
                    int length3 = interfaceC09350KgArr.length;
                    interfaceC09350KgArr = interfaceC09350KgArr;
                    if (length >= length3) {
                        ?? CopyOf = Arrays.copyOf(interfaceC09350KgArr, Math.max(2, interfaceC09350KgArr.length * 2));
                        C24750yX.A0C(CopyOf);
                        interfaceC09350KgArr = CopyOf;
                    }
                    interfaceC09350KgArr[length] = interfaceC09350Kg;
                    c07470Ba.A01 = null;
                    length++;
                }
                i++;
                interfaceC09350KgArr = interfaceC09350KgArr;
            }
        }
        return interfaceC09350KgArr;
    }

    @Override // p000X.AbstractC11830Vx
    public /* bridge */ /* synthetic */ AbstractC11820Vw[] A0E() {
        return new C07470Ba[2];
    }

    @Override // p000X.InterfaceC12030Wt
    public void Cs4() {
        synchronized (this) {
            long j = this.A02;
            long jMin = Math.min(j, this.A03) + this.A00;
            A06(jMin, j, jMin, jMin + this.A01);
        }
    }

    private final long A00(C07470Ba c07470Ba) {
        long j = c07470Ba.A00;
        long jMin = Math.min(this.A02, this.A03);
        if (j < jMin + this.A00 || (this.A05 <= 0 && j <= jMin && this.A01 != 0)) {
            return j;
        }
        return -1L;
    }

    private final Object A01(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C07480Bb c07480Bb;
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        InterfaceC09350Kg[] interfaceC09350KgArrA0A = C0Au.A00;
        synchronized (this) {
            if (A09(obj)) {
                c42811uK.resumeWith(C0Es.A00);
                interfaceC09350KgArrA0A = A0A(interfaceC09350KgArrA0A);
                c07480Bb = null;
            } else {
                long jMin = Math.min(this.A02, this.A03);
                int i = this.A00;
                int i2 = this.A01;
                c07480Bb = new C07480Bb(obj, c42811uK, this, i + i2 + jMin);
                A07(c07480Bb);
                this.A01 = i2 + 1;
                if (this.A05 == 0) {
                    interfaceC09350KgArrA0A = A0A(interfaceC09350KgArrA0A);
                }
            }
        }
        if (c07480Bb != null) {
            AbstractC43171uy.A02(c42811uK, c07480Bb);
        }
        for (InterfaceC09350Kg interfaceC09350Kg2 : interfaceC09350KgArrA0A) {
            if (interfaceC09350Kg2 != null) {
                interfaceC09350Kg2.resumeWith(C0Es.A00);
            }
        }
        Object objA0F = c42811uK.A0F();
        return objA0F != C0AY.A02 ? C0Es.A00 : objA0F;
    }

    private final Object A02(InterfaceC09350Kg interfaceC09350Kg, C07470Ba c07470Ba) {
        C0Es c0Es;
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        synchronized (this) {
            if (A00(c07470Ba) < 0) {
                c07470Ba.A01 = c42811uK;
                c07470Ba.A01 = c42811uK;
            } else {
                c42811uK.resumeWith(C0Es.A00);
            }
            c0Es = C0Es.A00;
        }
        Object objA0F = c42811uK.A0F();
        return objA0F == C0AY.A02 ? objA0F : c0Es;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ C0AY A03(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17470kT interfaceC17470kT, C07370Ao c07370Ao) {
        C0BZ c0bz;
        C07470Ba c07470Ba;
        InterfaceC880948m interfaceC880948m;
        Object obj;
        if (interfaceC09350Kg instanceof C0BZ) {
            c0bz = (C0BZ) interfaceC09350Kg;
            int i = c0bz.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0bz.label = i - Integer.MIN_VALUE;
            } else {
                c0bz = new C0BZ(interfaceC09350Kg, c07370Ao);
            }
        }
        Object obj2 = c0bz.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c0bz.label;
        try {
            if (i2 == 0) {
                if (obj2 instanceof C0AK) {
                    C0AX.A01(obj2);
                }
                c07470Ba = (C07470Ba) c07370Ao.A0B();
                if (interfaceC17470kT instanceof C0BS) {
                    c0bz.L$0 = c07370Ao;
                    c0bz.L$1 = interfaceC17470kT;
                    c0bz.L$2 = c07470Ba;
                    c0bz.label = 1;
                    if (((C0BS) interfaceC17470kT).A00(c0bz) == c0ay) {
                        return c0ay;
                    }
                }
            } else if (i2 == 1) {
                c07470Ba = (C07470Ba) c0bz.L$2;
                interfaceC17470kT = (InterfaceC17470kT) c0bz.L$1;
                c07370Ao = (C07370Ao) c0bz.L$0;
                C0AX.A01(obj2);
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                interfaceC880948m = (InterfaceC880948m) c0bz.L$3;
                c07470Ba = (C07470Ba) c0bz.L$2;
                interfaceC17470kT = (InterfaceC17470kT) c0bz.L$1;
                c07370Ao = (C07370Ao) c0bz.L$0;
                if (obj2 instanceof C0AK) {
                    C0AX.A01(obj2);
                }
                while (true) {
                    InterfaceC09350Kg[] interfaceC09350KgArrA0F = C0Au.A00;
                    synchronized (c07370Ao) {
                        long jA00 = c07370Ao.A00(c07470Ba);
                        if (jA00 < 0) {
                            obj = C0Am.A00;
                        } else {
                            long j = c07470Ba.A00;
                            Object[] objArr = c07370Ao.A04;
                            if (objArr == null) {
                                C24750yX.A08();
                                throw C0RU.createAndThrow();
                            }
                            obj = objArr[(objArr.length - 1) & ((int) jA00)];
                            if (obj instanceof C07480Bb) {
                                obj = ((C07480Bb) obj).A01;
                            }
                            c07470Ba.A00 = jA00 + 1;
                            interfaceC09350KgArrA0F = c07370Ao.A0F(j);
                        }
                    }
                    for (InterfaceC09350Kg interfaceC09350Kg2 : interfaceC09350KgArrA0F) {
                        if (interfaceC09350Kg2 != null) {
                            interfaceC09350Kg2.resumeWith(C0Es.A00);
                        }
                    }
                    if (obj == C0Am.A00) {
                        c0bz.L$0 = c07370Ao;
                        c0bz.L$1 = interfaceC17470kT;
                        c0bz.L$2 = c07470Ba;
                        c0bz.L$3 = interfaceC880948m;
                        c0bz.label = 2;
                        if (c07370Ao.A02(c0bz, c07470Ba) == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (interfaceC880948m != null) {
                            AbstractC42861uR.A02(interfaceC880948m);
                        }
                        c0bz.L$0 = c07370Ao;
                        c0bz.L$1 = interfaceC17470kT;
                        c0bz.L$2 = c07470Ba;
                        c0bz.L$3 = interfaceC880948m;
                        c0bz.label = 3;
                        if (interfaceC17470kT.emit(obj, c0bz) == c0ay) {
                            return c0ay;
                        }
                    }
                }
            }
            interfaceC880948m = (InterfaceC880948m) c0bz.getContext().get(InterfaceC880948m.A00);
            while (true) {
                InterfaceC09350Kg[] interfaceC09350KgArrA0F2 = C0Au.A00;
                synchronized (c07370Ao) {
                }
            }
        } catch (Throwable th) {
            c07370Ao.A0C(c07470Ba);
            throw th;
        }
    }

    private final void A04() {
        if (this.A05 == 0 && this.A01 <= 1) {
            return;
        }
        Object[] objArr = this.A04;
        if (objArr == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        while (true) {
            int i = this.A01;
            if (i <= 0) {
                return;
            }
            long jMin = Math.min(this.A02, this.A03);
            int i2 = this.A00;
            int i3 = (int) ((jMin + (i2 + i)) - 1);
            int length = objArr.length - 1;
            if (objArr[length & i3] != C0Am.A00) {
                return;
            }
            this.A01 = i - 1;
            objArr[length & ((int) (jMin + i2 + r0))] = null;
        }
    }

    private final void A05() {
        AbstractC11820Vw[] abstractC11820VwArr;
        Object[] objArr = this.A04;
        C24750yX.A0F(objArr);
        long j = this.A02;
        long j2 = this.A03;
        long jMin = Math.min(j, j2);
        objArr[(objArr.length - 1) & ((int) jMin)] = null;
        this.A00--;
        long j3 = jMin + 1;
        if (j2 < j3) {
            this.A03 = j3;
        }
        if (j < j3) {
            if (super.A00 != 0 && (abstractC11820VwArr = super.A01) != null) {
                for (AbstractC11820Vw abstractC11820Vw : abstractC11820VwArr) {
                    if (abstractC11820Vw != null) {
                        C07470Ba c07470Ba = (C07470Ba) abstractC11820Vw;
                        if (c07470Ba.A00 >= 0 && c07470Ba.A00 < j3) {
                            c07470Ba.A00 = j3;
                        }
                    }
                }
            }
            this.A02 = j3;
        }
    }

    private final void A07(Object obj) {
        Object[] objArr;
        int i = this.A00 + this.A01;
        Object[] objArr2 = this.A04;
        if (objArr2 != null) {
            int length = objArr2.length;
            if (i >= length) {
                int i2 = length * 2;
                if (i2 <= 0) {
                    throw AnonymousClass001.A0P("Buffer size overflow");
                }
                objArr = new Object[i2];
                this.A04 = objArr;
                long jMin = Math.min(this.A02, this.A03);
                for (int i3 = 0; i3 < i; i3++) {
                    int i4 = (int) (i3 + jMin);
                    objArr[(i2 - 1) & i4] = objArr2[(objArr2.length - 1) & i4];
                }
            }
            objArr2[(objArr2.length - 1) & ((int) (Math.min(this.A02, this.A03) + i))] = obj;
        }
        objArr = new Object[2];
        this.A04 = objArr;
        objArr2 = objArr;
        objArr2[(objArr2.length - 1) & ((int) (Math.min(this.A02, this.A03) + i))] = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A09(Object obj) {
        int i;
        long j;
        long jMin;
        if (super.A00 == 0) {
            int i2 = this.A06;
            if (i2 != 0) {
                A07(obj);
                int i3 = this.A00 + 1;
                this.A00 = i3;
                if (i3 > i2) {
                    A05();
                }
                this.A02 = Math.min(this.A02, this.A03) + this.A00;
            }
            return true;
        }
        int i4 = this.A00;
        int i5 = this.A05;
        if (i4 < i5 || this.A02 > this.A03) {
            A07(obj);
            i = i4 + 1;
            this.A00 = i;
            if (i > i5) {
                A05();
            }
            long j2 = this.A02;
            j = this.A03;
            jMin = Math.min(j2, j) + this.A00;
            if (((int) (jMin - j)) > this.A06) {
                A06(j + 1, j2, jMin, jMin + this.A01);
            }
        } else {
            int iIntValue = this.A07.intValue();
            if (iIntValue == 0) {
                return false;
            }
            if (iIntValue != 2) {
                if (iIntValue != 1) {
                    throw new C0zg();
                }
                A07(obj);
                i = i4 + 1;
                this.A00 = i;
                if (i > i5) {
                }
                long j22 = this.A02;
                j = this.A03;
                jMin = Math.min(j22, j) + this.A00;
                if (((int) (jMin - j)) > this.A06) {
                }
            }
        }
        return true;
    }

    @Override // p000X.AbstractC11830Vx
    public /* bridge */ /* synthetic */ AbstractC11820Vw A0D() {
        return new C07470Ba();
    }

    public final InterfaceC09350Kg[] A0F(long j) {
        int iMin;
        int i;
        long j2;
        AbstractC11820Vw[] abstractC11820VwArr;
        long j3 = this.A02;
        if (j <= j3) {
            long j4 = this.A03;
            long jMin = Math.min(j3, j4);
            long j5 = this.A00 + jMin;
            long j6 = j5;
            int i2 = this.A05;
            if (i2 == 0 && this.A01 > 0) {
                j5++;
            }
            int i3 = super.A00;
            if (i3 != 0 && (abstractC11820VwArr = super.A01) != null) {
                for (AbstractC11820Vw abstractC11820Vw : abstractC11820VwArr) {
                    if (abstractC11820Vw != null) {
                        C07470Ba c07470Ba = (C07470Ba) abstractC11820Vw;
                        if (c07470Ba.A00 >= 0 && c07470Ba.A00 < j5) {
                            j5 = c07470Ba.A00;
                        }
                    }
                }
            }
            if (j5 > j3) {
                long j7 = j6;
                if (i3 > 0) {
                    i = this.A01;
                    iMin = Math.min(i, i2 - ((int) (j6 - j5)));
                } else {
                    iMin = this.A01;
                    i = iMin;
                }
                InterfaceC09350Kg[] interfaceC09350KgArr = C0Au.A00;
                long j8 = i + j6;
                if (iMin > 0) {
                    interfaceC09350KgArr = new InterfaceC09350Kg[iMin];
                    Object[] objArr = this.A04;
                    if (objArr == null) {
                        C24750yX.A08();
                    } else {
                        int i4 = 0;
                        while (j7 < j8) {
                            int length = objArr.length - 1;
                            Object obj = objArr[length & ((int) j7)];
                            C0AO c0ao = C0Am.A00;
                            if (obj == c0ao) {
                                j2 = 1;
                            } else if (obj != null) {
                                C07480Bb c07480Bb = (C07480Bb) obj;
                                int i5 = i4 + 1;
                                interfaceC09350KgArr[i4] = c07480Bb.A02;
                                objArr[length & ((int) j7)] = c0ao;
                                objArr[length & ((int) j6)] = c07480Bb.A01;
                                j2 = 1;
                                j6++;
                                if (i5 >= iMin) {
                                    break;
                                }
                                i4 = i5;
                            } else {
                                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            }
                            j7 += j2;
                        }
                        j7 = j6;
                    }
                    throw C0RU.createAndThrow();
                }
                int i6 = (int) (j6 - jMin);
                if (i3 == 0) {
                    j5 = j6;
                }
                long jMax = Math.max(j4, j6 - Math.min(this.A06, i6));
                if (i2 == 0 && jMax < j8) {
                    Object[] objArr2 = this.A04;
                    C24750yX.A0F(objArr2);
                    if (C24750yX.areEqual(objArr2[(objArr2.length - 1) & ((int) jMax)], C0Am.A00)) {
                        j7 = j6 + 1;
                        jMax++;
                    }
                }
                A06(jMax, j5, j7, j8);
                A04();
                return interfaceC09350KgArr.length == 0 ? interfaceC09350KgArr : A0A(interfaceC09350KgArr);
            }
        }
        return C0Au.A00;
    }

    @Override // p000X.InterfaceC17490kV
    public InterfaceC17500kW AVh(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        return ((i == 0 || i == -3) && num == C0RG.A00) ? this : new C0O7(num, interfaceC09530Lf, this, i);
    }

    @Override // p000X.InterfaceC12030Wt
    public boolean DG3(Object obj) {
        int i;
        boolean z;
        InterfaceC09350Kg[] interfaceC09350KgArrA0A = C0Au.A00;
        synchronized (this) {
            if (A09(obj)) {
                interfaceC09350KgArrA0A = A0A(interfaceC09350KgArrA0A);
                z = true;
            } else {
                z = false;
            }
        }
        for (InterfaceC09350Kg interfaceC09350Kg : interfaceC09350KgArrA0A) {
            if (interfaceC09350Kg != null) {
                interfaceC09350Kg.resumeWith(C0Es.A00);
            }
        }
        return z;
    }

    public C07370Ao(Integer num, int i, int i2) {
        this.A06 = i;
        this.A05 = i2;
        this.A07 = num;
    }

    private final void A06(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jMin2 = Math.min(this.A02, this.A03); jMin2 < jMin; jMin2++) {
            Object[] objArr = this.A04;
            if (objArr == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            objArr[(objArr.length - 1) & ((int) jMin2)] = null;
        }
        this.A03 = j;
        this.A02 = j2;
        this.A00 = (int) (j3 - jMin);
        this.A01 = (int) (j4 - j3);
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        return A03(interfaceC09350Kg, interfaceC17470kT, this);
    }

    @Override // p000X.InterfaceC12030Wt, p000X.InterfaceC17470kT
    public Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA01;
        return (DG3(obj) || (objA01 = A01(obj, interfaceC09350Kg)) != C0AY.A02) ? C0Es.A00 : objA01;
    }
}
