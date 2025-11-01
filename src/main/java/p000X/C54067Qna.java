package p000X;

import java.util.Arrays;

/* renamed from: X.Qna, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54067Qna {
    public static final C54067Qna A05 = new C54067Qna(new int[0], new Object[0], 0, false);
    public int A00;
    public int A01;
    public boolean A02;
    public int[] A03;
    public Object[] A04;

    public C54067Qna(int[] iArr, Object[] objArr, int i, boolean z) {
        this.A01 = -1;
        this.A00 = i;
        this.A03 = iArr;
        this.A04 = objArr;
        this.A02 = z;
    }

    public static C54067Qna A00() {
        return A05;
    }

    public static C54067Qna A01() {
        return new C54067Qna(new int[8], new Object[8], 0, true);
    }

    public static C54067Qna A02(C54067Qna c54067Qna, C54067Qna c54067Qna2) {
        int i = c54067Qna.A00 + c54067Qna2.A00;
        int[] iArrCopyOf = Arrays.copyOf(c54067Qna.A03, i);
        System.arraycopy(c54067Qna2.A03, 0, iArrCopyOf, c54067Qna.A00, c54067Qna2.A00);
        Object[] objArrCopyOf = Arrays.copyOf(c54067Qna.A04, i);
        System.arraycopy(c54067Qna2.A04, 0, objArrCopyOf, c54067Qna.A00, c54067Qna2.A00);
        return new C54067Qna(iArrCopyOf, objArrCopyOf, i, true);
    }

    private final void A03() {
        if (!this.A02) {
            throw AnonymousClass001.A0p();
        }
    }

    private final void A04(int i) {
        int[] iArr = this.A03;
        if (i > iArr.length) {
            int i2 = this.A00;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.A03 = Arrays.copyOf(iArr, i);
            this.A04 = Arrays.copyOf(this.A04, i);
        }
    }

    public final int A05() {
        int iA00;
        int iA01;
        int iA09;
        int i = this.A01;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.A00; i3++) {
            int i4 = this.A03[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    iA09 = QTW.A09(i5) + 8;
                } else if (i6 == 2) {
                    RKT rkt = (RKT) this.A04[i3];
                    iA00 = C51904PMl.A00(i5 << 3);
                    int iA05 = rkt.A05();
                    iA01 = C51904PMl.A00(iA05) + iA05;
                } else if (i6 == 3) {
                    int iA092 = QTW.A09(i5);
                    iA00 = iA092 + iA092;
                    iA01 = ((C54067Qna) this.A04[i3]).A05();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(Pd6.A00());
                    }
                    iA09 = QTW.A09(i5) + 4;
                }
                i2 += iA09;
            } else {
                long jA07 = AnonymousClass001.A07(this.A04[i3]);
                iA00 = C51904PMl.A00(i5 << 3);
                iA01 = C51904PMl.A01(jA07);
            }
            iA09 = iA00 + iA01;
            i2 += iA09;
        }
        this.A01 = i2;
        return i2;
    }

    public final int A06() {
        int i = this.A01;
        if (i != -1) {
            return i;
        }
        int iA00 = 0;
        for (int i2 = 0; i2 < this.A00; i2++) {
            int i3 = this.A03[i2] >>> 3;
            RKT rkt = (RKT) this.A04[i2];
            int iA002 = C51904PMl.A00(8);
            int iA003 = C51904PMl.A00(16) + C51904PMl.A00(i3);
            int iA004 = C51904PMl.A00(24);
            int iA05 = rkt.A05();
            iA00 += iA002 + iA002 + iA003 + iA004 + C51904PMl.A00(iA05) + iA05;
        }
        this.A01 = iA00;
        return iA00;
    }

    public final void A07() {
        if (this.A02) {
            this.A02 = false;
        }
    }

    public final void A08(int i, Object obj) {
        A03();
        A04(this.A00 + 1);
        int[] iArr = this.A03;
        int i2 = this.A00;
        iArr[i2] = i;
        this.A04[i2] = obj;
        this.A00 = i2 + 1;
    }

    public final void A09(C54067Qna c54067Qna) {
        if (c54067Qna.equals(A05)) {
            return;
        }
        A03();
        int i = this.A00 + c54067Qna.A00;
        A04(i);
        System.arraycopy(c54067Qna.A03, 0, this.A03, this.A00, c54067Qna.A00);
        System.arraycopy(c54067Qna.A04, 0, this.A04, this.A00, c54067Qna.A00);
        this.A00 = i;
    }

    public final void A0A(InterfaceC56031Rud interfaceC56031Rud) {
        if (this.A00 != 0) {
            for (int i = 0; i < this.A00; i++) {
                int i2 = this.A03[i];
                Object obj = this.A04[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    interfaceC56031Rud.DOr(i4, AnonymousClass001.A07(obj));
                } else if (i3 == 1) {
                    interfaceC56031Rud.DOj(i4, AnonymousClass001.A07(obj));
                } else if (i3 == 2) {
                    interfaceC56031Rud.DO5((RKT) obj, i4);
                } else if (i3 == 3) {
                    interfaceC56031Rud.DNK(i4);
                    ((C54067Qna) obj).A0A(interfaceC56031Rud);
                    interfaceC56031Rud.DOR(i4);
                } else {
                    if (i3 != 5) {
                        throw AnonymousClass001.A0U(Pd6.A00());
                    }
                    interfaceC56031Rud.DOd(i4, AnonymousClass001.A01(obj));
                }
            }
        }
    }

    public final void A0B(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.A00; i2++) {
            AbstractC54005Qld.A02(this.A04[i2], String.valueOf(this.A03[i2] >>> 3), sb, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C54067Qna)) {
                C54067Qna c54067Qna = (C54067Qna) obj;
                int i = this.A00;
                if (i == c54067Qna.A00) {
                    int[] iArr = this.A03;
                    int[] iArr2 = c54067Qna.A03;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= i) {
                            Object[] objArr = this.A04;
                            Object[] objArr2 = c54067Qna.A04;
                            for (int i3 = 0; i3 < i; i3++) {
                                if (objArr[i3].equals(objArr2[i3])) {
                                }
                            }
                        } else {
                            if (iArr[i2] != iArr2[i2]) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = this.A00;
        int i2 = i + 527;
        int[] iArr = this.A03;
        int iA07 = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.A04;
        for (int i6 = 0; i6 < i; i6++) {
            iA07 = C18N.A07(objArr[i6], iA07 * 31);
        }
        return i5 + iA07;
    }

    public C54067Qna() {
        this(new int[8], new Object[8], 0, true);
    }
}
