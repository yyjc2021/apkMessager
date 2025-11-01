package p000X;

import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rdk */
/* loaded from: classes10.dex */
public final class C55246Rdk extends C0V6 implements Function2 {

    /* renamed from: $t */
    public final int f3240$t;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public final Object A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55246Rdk(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f3240$t = i;
        this.A09 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f3240$t;
        Object obj2 = this.A09;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            default:
                i = 3;
                break;
        }
        C55246Rdk c55246Rdk = new C55246Rdk(obj2, interfaceC09350Kg, i);
        c55246Rdk.A06 = obj;
        return c55246Rdk;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C55246Rdk) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x007c -> B:104:0x008a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x007e -> B:91:0x002c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x00be -> B:109:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x00db -> B:109:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x0104 -> B:123:0x0112). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x0106 -> B:110:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x0146 -> B:128:0x0139). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x0163 -> B:128:0x0139). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:139:0x018c -> B:142:0x019a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x018e -> B:129:0x013c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x01cc -> B:147:0x01be). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:152:0x01fe -> B:147:0x01be). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:158:0x0225 -> B:162:0x0235). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:159:0x0227 -> B:148:0x01c3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x0036 -> B:90:0x0029). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0053 -> B:90:0x0029). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0PY c0py;
        C55022RXj c55022RXj;
        long[] jArr;
        int length;
        int i;
        long j;
        C0PY c0py2;
        Object[] objArr;
        long[] jArr2;
        int length2;
        int i2;
        long j2;
        C0PY c0py3;
        Object[] objArr2;
        long[] jArr3;
        int length3;
        int i3;
        long j3;
        C0PY c0py4;
        Object[] objArr3;
        long[] jArr4;
        int length4;
        int i4;
        long j4;
        switch (this.f3240$t) {
            case 0:
                C0AY c0ay = C0AY.A02;
                if (this.A04 != 0) {
                    int i5 = this.A03;
                    int i6 = this.A02;
                    j = this.A05;
                    i = this.A01;
                    length = this.A00;
                    jArr = (long[]) this.A08;
                    c55022RXj = (C55022RXj) this.A07;
                    c0py = (C0PY) this.A06;
                    C0AX.A01(obj);
                    j >>= 8;
                    i5++;
                    if (i5 < i6) {
                        if (i6 == 8) {
                            if (i != length) {
                                i++;
                                j = jArr[i];
                                if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    i6 = 8 - (((i - length) ^ (-1)) >>> 31);
                                    i5 = 0;
                                    if (i5 < i6) {
                                        if ((255 & j) < 128) {
                                            int i7 = (i << 3) + i5;
                                            AbstractC56237Ryl abstractC56237Ryl = c55022RXj.A00;
                                            Object obj2 = abstractC56237Ryl.A03[i7];
                                            Object obj3 = abstractC56237Ryl.A04[i7];
                                            C55018RXf c55018RXf = new C55018RXf();
                                            c55018RXf.A00 = obj2;
                                            c55018RXf.A01 = obj3;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A06 = c0py;
                                            this.A07 = c55022RXj;
                                            this.A08 = jArr;
                                            this.A00 = length;
                                            this.A01 = i;
                                            this.A05 = j;
                                            this.A02 = i6;
                                            this.A03 = i5;
                                            this.A04 = 1;
                                            if (c0py.A00(c55018RXf, this) == c0ay) {
                                                return c0ay;
                                            }
                                        }
                                        j >>= 8;
                                        i5++;
                                        if (i5 < i6) {
                                        }
                                    }
                                }
                                if (i != length) {
                                }
                            }
                        }
                    }
                } else {
                    C0AX.A01(obj);
                    c0py = (C0PY) this.A06;
                    c55022RXj = (C55022RXj) this.A09;
                    jArr = c55022RXj.A00.A02;
                    length = jArr.length - 2;
                    if (length >= 0) {
                        i = 0;
                        j = jArr[i];
                        if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        }
                        if (i != length) {
                        }
                    }
                }
                break;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                if (this.A04 != 0) {
                    int i8 = this.A03;
                    int i9 = this.A02;
                    j2 = this.A05;
                    i2 = this.A01;
                    length2 = this.A00;
                    jArr2 = (long[]) this.A08;
                    objArr = (Object[]) this.A07;
                    c0py2 = (C0PY) this.A06;
                    C0AX.A01(obj);
                    j2 >>= 8;
                    i8++;
                    if (i8 < i9) {
                        if (i9 == 8) {
                            if (i2 != length2) {
                                i2++;
                                j2 = jArr2[i2];
                                if ((C18P.A0C(j2) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    i9 = 8 - (((i2 - length2) ^ (-1)) >>> 31);
                                    i8 = 0;
                                    if (i8 < i9) {
                                        if ((255 & j2) < 128) {
                                            Object obj4 = objArr[(i2 << 3) + i8];
                                            this.A06 = c0py2;
                                            this.A07 = objArr;
                                            this.A08 = jArr2;
                                            this.A00 = length2;
                                            this.A01 = i2;
                                            this.A05 = j2;
                                            this.A02 = i9;
                                            this.A03 = i8;
                                            this.A04 = 1;
                                            if (c0py2.A00(obj4, this) == c0ay2) {
                                                return c0ay2;
                                            }
                                        }
                                        j2 >>= 8;
                                        i8++;
                                        if (i8 < i9) {
                                        }
                                    }
                                }
                                if (i2 != length2) {
                                }
                            }
                        }
                    }
                } else {
                    C0AX.A01(obj);
                    c0py2 = (C0PY) this.A06;
                    AbstractC56237Ryl abstractC56237Ryl2 = ((C55023RXk) this.A09).A00;
                    objArr = abstractC56237Ryl2.A03;
                    jArr2 = abstractC56237Ryl2.A02;
                    length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        i2 = 0;
                        j2 = jArr2[i2];
                        if ((C18P.A0C(j2) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        }
                        if (i2 != length2) {
                        }
                    }
                }
                break;
            case 2:
                C0AY c0ay3 = C0AY.A02;
                if (this.A04 != 0) {
                    int i10 = this.A03;
                    int i11 = this.A02;
                    j3 = this.A05;
                    i3 = this.A01;
                    length3 = this.A00;
                    jArr3 = (long[]) this.A08;
                    objArr2 = (Object[]) this.A07;
                    c0py3 = (C0PY) this.A06;
                    C0AX.A01(obj);
                    j3 >>= 8;
                    i10++;
                    if (i10 < i11) {
                        if (i11 == 8) {
                            if (i3 != length3) {
                                i3++;
                                j3 = jArr3[i3];
                                if ((C18P.A0C(j3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    i11 = 8 - (((i3 - length3) ^ (-1)) >>> 31);
                                    i10 = 0;
                                    if (i10 < i11) {
                                        if ((255 & j3) < 128) {
                                            Object obj5 = objArr2[(i3 << 3) + i10];
                                            this.A06 = c0py3;
                                            this.A07 = objArr2;
                                            this.A08 = jArr3;
                                            this.A00 = length3;
                                            this.A01 = i3;
                                            this.A05 = j3;
                                            this.A02 = i11;
                                            this.A03 = i10;
                                            this.A04 = 1;
                                            if (c0py3.A00(obj5, this) == c0ay3) {
                                                return c0ay3;
                                            }
                                        }
                                        j3 >>= 8;
                                        i10++;
                                        if (i10 < i11) {
                                        }
                                    }
                                }
                                if (i3 != length3) {
                                }
                            }
                        }
                    }
                } else {
                    C0AX.A01(obj);
                    c0py3 = (C0PY) this.A06;
                    AbstractC56237Ryl abstractC56237Ryl3 = ((C55006RWp) this.A09).A00;
                    objArr2 = abstractC56237Ryl3.A04;
                    jArr3 = abstractC56237Ryl3.A02;
                    length3 = jArr3.length - 2;
                    if (length3 >= 0) {
                        i3 = 0;
                        j3 = jArr3[i3];
                        if ((C18P.A0C(j3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        }
                        if (i3 != length3) {
                        }
                    }
                }
                break;
            default:
                C0AY c0ay4 = C0AY.A02;
                if (this.A04 != 0) {
                    int i12 = this.A03;
                    int i13 = this.A02;
                    j4 = this.A05;
                    i4 = this.A01;
                    length4 = this.A00;
                    jArr4 = (long[]) this.A08;
                    objArr3 = (Object[]) this.A07;
                    c0py4 = (C0PY) this.A06;
                    C0AX.A01(obj);
                    j4 >>= 8;
                    i12++;
                    if (i12 < i13) {
                        if (i13 == 8) {
                            if (i4 != length4) {
                                i4++;
                                j4 = jArr4[i4];
                                if ((C18P.A0C(j4) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    i13 = 8 - (((i4 - length4) ^ (-1)) >>> 31);
                                    i12 = 0;
                                    if (i12 < i13) {
                                        if ((255 & j4) < 128) {
                                            Object obj6 = objArr3[(i4 << 3) + i12];
                                            this.A06 = c0py4;
                                            this.A07 = objArr3;
                                            this.A08 = jArr4;
                                            this.A00 = length4;
                                            this.A01 = i4;
                                            this.A05 = j4;
                                            this.A02 = i13;
                                            this.A03 = i12;
                                            this.A04 = 1;
                                            if (c0py4.A00(obj6, this) == c0ay4) {
                                                return c0ay4;
                                            }
                                        }
                                        j4 >>= 8;
                                        i12++;
                                        if (i12 < i13) {
                                        }
                                    }
                                }
                                if (i4 != length4) {
                                }
                            }
                        }
                    }
                } else {
                    C0AX.A01(obj);
                    c0py4 = (C0PY) this.A06;
                    AbstractC56240Ryp abstractC56240Ryp = ((C59780TxX) this.A09).A00;
                    objArr3 = abstractC56240Ryp.A03;
                    jArr4 = abstractC56240Ryp.A02;
                    length4 = jArr4.length - 2;
                    if (length4 >= 0) {
                        i4 = 0;
                        j4 = jArr4[i4];
                        if ((C18P.A0C(j4) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        }
                        if (i4 != length4) {
                        }
                    }
                }
                break;
        }
        return C0Es.A00;
    }
}
