package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class THQ {
    public int A00;
    public final List A01;
    public final C0K4 A02;
    public final int A03;
    public final C56373S3s A04;
    public final List A05;

    public THQ(List list, int i) {
        this.A01 = list;
        this.A03 = i;
        if (i < 0) {
            throw AnonymousClass001.A0L("Invalid start index");
        }
        this.A05 = AnonymousClass001.A0t();
        C56373S3s c56373S3s = new C56373S3s(6);
        int size = this.A01.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TFp tFp = (TFp) this.A01.get(i3);
            int i4 = tFp.A01;
            int i5 = tFp.A02;
            Sg1 sg1 = new Sg1();
            sg1.A02 = i3;
            sg1.A01 = i2;
            sg1.A00 = i5;
            c56373S3s.A06(i4, sg1);
            i2 += i5;
        }
        this.A04 = c56373S3s;
        this.A02 = AnonymousClass016.A01(C59819TyB.A00(this, 28));
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A03;
    }

    public final int A02(TFp tFp) {
        Sg1 sg1 = (Sg1) this.A04.A02(tFp.A01);
        if (sg1 != null) {
            return sg1.A01;
        }
        return -1;
    }

    public final int A03(TFp tFp) {
        Sg1 sg1 = (Sg1) this.A04.A02(tFp.A01);
        if (sg1 != null) {
            return sg1.A02;
        }
        return -1;
    }

    public final int A04(TFp tFp) {
        Sg1 sg1 = (Sg1) this.A04.A02(tFp.A01);
        return sg1 != null ? sg1.A00 : tFp.A02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TFp A05(Object obj, int i) {
        Integer numValueOf;
        if (obj != null) {
            Integer numValueOf2 = Integer.valueOf(i);
            Sl0 sl0 = new Sl0();
            sl0.A00 = numValueOf2;
            sl0.A01 = obj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            numValueOf = sl0;
        } else {
            numValueOf = Integer.valueOf(i);
        }
        C42121sv c42121sv = ((TGD) this.A02.getValue()).A00;
        Object objA04 = c42121sv.A04(numValueOf);
        if (objA04 == null) {
            objA04 = null;
        } else if (objA04 instanceof C56376S3v) {
            C56376S3v c56376S3v = (C56376S3v) objA04;
            Object objA03 = c56376S3v.A03(0);
            if (c56376S3v.A00 == 0) {
                c42121sv.A0A(numValueOf);
            }
            if (c56376S3v.A00 == 1) {
                c42121sv.A0E(numValueOf, c56376S3v.A01[0]);
            }
            objA04 = objA03;
        } else {
            c42121sv.A0A(numValueOf);
        }
        return (TFp) objA04;
    }

    public final List A06() {
        return this.A01;
    }

    public final List A07() {
        return this.A05;
    }

    public final void A08(int i) {
        this.A00 = i;
    }

    public final void A09(int i, int i2) {
        long j = -9187201950435737472L;
        if (i > i2) {
            C56373S3s c56373S3s = this.A04;
            Object[] objArr = c56373S3s.A04;
            long[] jArr = c56373S3s.A03;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                long j2 = jArr[i3];
                if ((AbstractC56224RyX.A0N(j2, 7) & j) != j) {
                    int iA09 = AbstractC56224RyX.A09(i3, length);
                    for (int i4 = 0; i4 < iA09; i4++) {
                        if ((j2 & 255) < 128) {
                            Sg1 sg1 = (Sg1) AbstractC56224RyX.A0g(objArr, i3, i4);
                            int i5 = sg1.A02;
                            if (i5 == i) {
                                sg1.A02 = i2;
                            } else if (i2 <= i5 && i5 < i) {
                                sg1.A02 = i5 + 1;
                            }
                        }
                        j2 >>= 8;
                    }
                    if (iA09 != 8) {
                        return;
                    }
                }
                if (i3 == length) {
                    return;
                }
                i3++;
                j = -9187201950435737472L;
            }
        } else {
            if (i2 <= i) {
                return;
            }
            C56373S3s c56373S3s2 = this.A04;
            Object[] objArr2 = c56373S3s2.A04;
            long[] jArr2 = c56373S3s2.A03;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                long j3 = jArr2[i6];
                if ((((j3 ^ (-1)) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA092 = AbstractC56224RyX.A09(i6, length2);
                    for (int i7 = 0; i7 < iA092; i7++) {
                        if ((j3 & 255) < 128) {
                            Sg1 sg12 = (Sg1) AbstractC56224RyX.A0g(objArr2, i6, i7);
                            int i8 = sg12.A02;
                            if (i8 == i) {
                                sg12.A02 = i2;
                            } else if (i + 1 <= i8 && i8 < i2) {
                                sg12.A02 = i8 - 1;
                            }
                        }
                        j3 >>= 8;
                    }
                    if (iA092 != 8) {
                        return;
                    }
                }
                if (i6 == length2) {
                    return;
                } else {
                    i6++;
                }
            }
        }
    }

    public final void A0A(int i, int i2, int i3) {
        int i4;
        int i5;
        long j = -9187201950435737472L;
        if (i > i2) {
            C56373S3s c56373S3s = this.A04;
            Object[] objArr = c56373S3s.A04;
            long[] jArr = c56373S3s.A03;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                long j2 = jArr[i6];
                if ((AbstractC56224RyX.A0N(j2, 7) & j) != j) {
                    int iA09 = AbstractC56224RyX.A09(i6, length);
                    for (int i7 = 0; i7 < iA09; i7++) {
                        if ((j2 & 255) < 128) {
                            Sg1 sg1 = (Sg1) AbstractC56224RyX.A0g(objArr, i6, i7);
                            int i8 = sg1.A01;
                            if (i <= i8 && i8 < i + i3) {
                                i5 = (i8 - i) + i2;
                            } else if (i2 <= i8 && i8 < i) {
                                i5 = i8 + i3;
                            }
                            sg1.A01 = i5;
                        }
                        j2 >>= 8;
                    }
                    if (iA09 != 8) {
                        return;
                    }
                }
                if (i6 == length) {
                    return;
                }
                i6++;
                j = -9187201950435737472L;
            }
        } else {
            if (i2 <= i) {
                return;
            }
            C56373S3s c56373S3s2 = this.A04;
            Object[] objArr2 = c56373S3s2.A04;
            long[] jArr2 = c56373S3s2.A03;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i9 = 0;
            while (true) {
                long j3 = jArr2[i9];
                if ((((j3 ^ (-1)) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA092 = AbstractC56224RyX.A09(i9, length2);
                    for (int i10 = 0; i10 < iA092; i10++) {
                        if ((j3 & 255) < 128) {
                            Sg1 sg12 = (Sg1) AbstractC56224RyX.A0g(objArr2, i9, i10);
                            int i11 = sg12.A01;
                            if (i <= i11 && i11 < i + i3) {
                                i4 = (i11 - i) + i2;
                            } else if (i + 1 <= i11 && i11 < i2) {
                                i4 = i11 - i3;
                            }
                            sg12.A01 = i4;
                        }
                        j3 >>= 8;
                    }
                    if (iA092 != 8) {
                        return;
                    }
                }
                if (i9 == length2) {
                    return;
                } else {
                    i9++;
                }
            }
        }
    }

    public final void A0B(TFp tFp) {
        this.A05.add(tFp);
    }

    public final void A0C(TFp tFp, int i) {
        C56373S3s c56373S3s = this.A04;
        int i2 = tFp.A01;
        Sg1 sg1 = new Sg1();
        sg1.A02 = -1;
        sg1.A01 = i;
        sg1.A00 = 0;
        c56373S3s.A06(i2, sg1);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0D(int i, int i2) {
        int i3;
        C56373S3s c56373S3s = this.A04;
        Sg1 sg1 = (Sg1) c56373S3s.A02(i);
        if (sg1 == null) {
            return false;
        }
        int i4 = sg1.A01;
        int i5 = i2 - sg1.A00;
        sg1.A00 = i2;
        if (i5 != 0) {
            Object[] objArr = c56373S3s.A04;
            long[] jArr = c56373S3s.A03;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j = jArr[i6];
                    if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA06 = 8 - AbstractC56224RyX.A06(i6, length);
                        for (int i7 = 0; i7 < iA06; i7++) {
                            if ((255 & j) < 128) {
                                Sg1 sg12 = (Sg1) AbstractC56224RyX.A0g(objArr, i6, i7);
                                if (sg12.A01 >= i4 && !sg12.equals(sg1) && (i3 = sg12.A01 + i5) >= 0) {
                                    sg12.A01 = i3;
                                }
                            }
                            j >>= 8;
                        }
                        if (iA06 != 8) {
                            break;
                        }
                        if (i6 == length) {
                            break;
                        }
                        i6++;
                    }
                }
            }
        }
        return true;
    }
}
