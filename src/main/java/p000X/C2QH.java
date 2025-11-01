package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2QH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2QH {
    public final int A00;
    public final int A01;
    public final C45T A02;
    public final List A03;
    public final boolean A04;
    public final int[] A05;
    public final int[] A06;

    public C2QH(C45T c45t, List list, int[] iArr, int[] iArr2, boolean z) {
        int i;
        C2QI c2qi;
        this.A03 = list;
        this.A06 = iArr;
        this.A05 = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.A02 = c45t;
        this.A01 = c45t.A03();
        this.A00 = c45t.A02();
        this.A04 = z;
        List list2 = this.A03;
        if (list2.isEmpty() || (c2qi = (C2QI) list2.get(0)) == null || c2qi.A01 != 0 || c2qi.A02 != 0) {
            list2.add(0, new C2QI(0, 0, 0));
        }
        list2.add(new C2QI(this.A01, this.A00, 0));
        List<C2QI> list3 = this.A03;
        for (C2QI c2qi2 : list3) {
            for (int i2 = 0; i2 < c2qi2.A00; i2++) {
                int i3 = c2qi2.A01 + i2;
                int i4 = c2qi2.A02 + i2;
                int i5 = 2;
                if (this.A02.A04(i3, i4)) {
                    i5 = 1;
                }
                this.A06[i3] = (i4 << 4) | i5;
                this.A05[i4] = (i3 << 4) | i5;
            }
        }
        if (this.A04) {
            int i6 = 0;
            for (C2QI c2qi3 : list3) {
                while (true) {
                    i = c2qi3.A01;
                    if (i6 < i) {
                        int[] iArr3 = this.A06;
                        if (iArr3[i6] == 0) {
                            int size = list3.size();
                            int i7 = 0;
                            int i8 = 0;
                            while (true) {
                                if (i7 < size) {
                                    C2QI c2qi4 = (C2QI) list3.get(i7);
                                    while (i8 < c2qi4.A02) {
                                        int[] iArr4 = this.A05;
                                        if (iArr4[i8] == 0) {
                                            C45T c45t2 = this.A02;
                                            if (c45t2.A05(i6, i8)) {
                                                int i9 = c45t2.A04(i6, i8) ? 8 : 4;
                                                iArr3[i6] = (i8 << 4) | i9;
                                                iArr4[i8] = (i6 << 4) | i9;
                                            }
                                        }
                                        i8++;
                                    }
                                    i8 = c2qi4.A02 + c2qi4.A00;
                                    i7++;
                                }
                            }
                        }
                        i6++;
                    }
                }
                i6 = i + c2qi3.A00;
            }
        }
    }

    public static C6Q1 A00(Collection collection, int i, boolean z) {
        C6Q1 c6q1;
        Iterator it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                c6q1 = null;
                break;
            }
            c6q1 = (C6Q1) it.next();
            if (c6q1.A01 == i && c6q1.A02 == z) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            C6Q1 c6q12 = (C6Q1) it.next();
            int i2 = c6q12.A00;
            int i3 = i2 + 1;
            if (z) {
                i3 = i2 - 1;
            }
            c6q12.A00 = i3;
        }
        return c6q1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01(final InterfaceC89544Fr interfaceC89544Fr) {
        int i;
        C2QK c2qk = interfaceC89544Fr instanceof C2QK ? (C2QK) interfaceC89544Fr : new InterfaceC89544Fr(interfaceC89544Fr) { // from class: X.2QK
            public final InterfaceC89544Fr A04;
            public int A02 = 0;
            public int A01 = -1;
            public int A00 = -1;
            public Object A03 = null;

            {
                this.A04 = interfaceC89544Fr;
            }

            public void A00() {
                int i2 = this.A02;
                if (i2 != 0) {
                    if (i2 == 1) {
                        this.A04.C9c(this.A01, this.A00);
                    } else if (i2 != 2) {
                        this.A04.Bu1(this.A01, this.A00, this.A03);
                    } else {
                        this.A04.CPA(this.A01, this.A00);
                    }
                    this.A03 = null;
                    this.A02 = 0;
                }
            }

            @Override // p000X.InterfaceC89544Fr
            public void Bu1(int i2, int i3, Object obj) {
                int i4;
                int i5;
                int i6;
                if (this.A02 == 3 && i2 <= (i5 = (i4 = this.A01) + this.A00) && (i6 = i2 + i3) >= i4 && this.A03 == obj) {
                    int iMin = Math.min(i2, i4);
                    this.A01 = iMin;
                    this.A00 = Math.max(i5, i6) - iMin;
                } else {
                    A00();
                    this.A01 = i2;
                    this.A00 = i3;
                    this.A03 = obj;
                    this.A02 = 3;
                }
            }

            @Override // p000X.InterfaceC89544Fr
            public void C9c(int i2, int i3) {
                int i4;
                if (this.A02 == 1 && i2 >= (i4 = this.A01)) {
                    int i5 = this.A00;
                    if (i2 <= i4 + i5) {
                        this.A00 = i5 + i3;
                        this.A01 = Math.min(i2, i4);
                        return;
                    }
                }
                A00();
                this.A01 = i2;
                this.A00 = i3;
                this.A02 = 1;
            }

            @Override // p000X.InterfaceC89544Fr
            @NeverInline
            public void CG3(int i2, int i3) {
                A00();
                this.A04.CG3(i2, i3);
            }

            @Override // p000X.InterfaceC89544Fr
            public void CPA(int i2, int i3) {
                int i4;
                if (this.A02 == 2 && (i4 = this.A01) >= i2 && i4 <= i2 + i3) {
                    this.A00 += i3;
                    this.A01 = i2;
                } else {
                    A00();
                    this.A01 = i2;
                    this.A00 = i3;
                    this.A02 = 2;
                }
            }
        };
        int i2 = this.A01;
        ArrayDeque arrayDeque = new ArrayDeque();
        int i3 = i2;
        int i4 = this.A00;
        List list = this.A03;
        for (int size = list.size() - 1; size >= 0; size--) {
            C2QI c2qi = (C2QI) list.get(size);
            int i5 = c2qi.A01;
            int i6 = c2qi.A00;
            int i7 = i5 + i6;
            int i8 = c2qi.A02 + i6;
            while (true) {
                if (i3 <= i7) {
                    break;
                }
                i3--;
                int i9 = this.A06[i3];
                if ((i9 & 12) != 0) {
                    int i10 = i9 >> 4;
                    C6Q1 c6q1A00 = A00(arrayDeque, i10, false);
                    if (c6q1A00 != null) {
                        int i11 = i2 - c6q1A00.A00;
                        c2qk.CG3(i3, i11 - 1);
                        if ((i9 & 4) != 0) {
                            c2qk.Bu1(i11 - 1, 1, this.A02.A01(i3, i10));
                        }
                    } else {
                        C6Q1 c6q1 = new C6Q1();
                        c6q1.A01 = i3;
                        c6q1.A00 = (i2 - i3) - 1;
                        c6q1.A02 = true;
                        arrayDeque.add(c6q1);
                    }
                } else {
                    c2qk.CPA(i3, 1);
                    i2--;
                }
            }
            while (i4 > i8) {
                i4--;
                int i12 = this.A05[i4];
                if ((i12 & 12) != 0) {
                    int i13 = i12 >> 4;
                    C6Q1 c6q1A002 = A00(arrayDeque, i13, true);
                    if (c6q1A002 == null) {
                        C6Q1 c6q12 = new C6Q1();
                        c6q12.A01 = i4;
                        c6q12.A00 = i2 - i3;
                        c6q12.A02 = false;
                        arrayDeque.add(c6q12);
                    } else {
                        c2qk.CG3((i2 - c6q1A002.A00) - 1, i3);
                        if ((i12 & 4) != 0) {
                            c2qk.Bu1(i3, 1, this.A02.A01(i13, i4));
                        }
                    }
                } else {
                    c2qk.C9c(i3, 1);
                    i2++;
                }
            }
            int i14 = c2qi.A01;
            int i15 = c2qi.A02;
            for (i = 0; i < c2qi.A00; i++) {
                if ((this.A06[i14] & 15) == 2) {
                    c2qk.Bu1(i14, 1, this.A02.A01(i14, i15));
                }
                i14++;
                i15++;
            }
            i3 = c2qi.A01;
            i4 = c2qi.A02;
        }
        c2qk.A00();
    }

    public void A02(C4K7 c4k7) {
        A01(new C64762wY(c4k7));
    }
}
