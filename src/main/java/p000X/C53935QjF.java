package p000X;

import java.util.Arrays;

/* renamed from: X.QjF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53935QjF {
    public static final C53935QjF A05;
    public int A01 = -1;
    public int A00 = 0;
    public int[] A03 = new int[8];
    public Object[] A04 = new Object[8];
    public boolean A02 = true;

    static {
        C53935QjF c53935QjF = new C53935QjF();
        c53935QjF.A01 = -1;
        c53935QjF.A00 = 0;
        c53935QjF.A03 = new int[0];
        c53935QjF.A04 = new Object[0];
        c53935QjF.A02 = false;
        A05 = c53935QjF;
    }

    public static void A00(C53935QjF c53935QjF, int i) {
        int[] iArr = c53935QjF.A03;
        if (i > iArr.length) {
            int i2 = c53935QjF.A00;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            c53935QjF.A03 = Arrays.copyOf(iArr, i);
            c53935QjF.A04 = Arrays.copyOf(c53935QjF.A04, i);
        }
    }

    public int A01() {
        int iA02;
        int iA01;
        int iA022;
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
                    iA022 = AbstractC54024QmR.A02(i5) + 8;
                } else if (i6 == 2) {
                    RKS rks = (RKS) this.A04[i3];
                    iA02 = AbstractC54024QmR.A02(i5);
                    iA01 = AbstractC54024QmR.A03(rks);
                } else if (i6 == 3) {
                    iA02 = AbstractC54024QmR.A02(i5) * 2;
                    iA01 = ((C53935QjF) this.A04[i3]).A01();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(Pd3.A00());
                    }
                    iA022 = AbstractC54024QmR.A02(i5) + 4;
                }
                i2 += iA022;
            } else {
                long jA07 = AnonymousClass001.A07(this.A04[i3]);
                iA02 = AbstractC54024QmR.A02(i5);
                iA01 = C51995PRk.A01(jA07);
            }
            iA022 = iA02 + iA01;
            i2 += iA022;
        }
        this.A01 = i2;
        return i2;
    }

    public void A02(int tag, Object value) {
        if (!this.A02) {
            throw AnonymousClass001.A0p();
        }
        A00(this, this.A00 + 1);
        int[] iArr = this.A03;
        int i = this.A00;
        iArr[i] = tag;
        this.A04[i] = value;
        this.A00 = i + 1;
    }

    public void A03(C52745Psf writer) throws C52145Pcv {
        if (this.A00 != 0) {
            for (int i = 0; i < this.A00; i++) {
                int i2 = this.A03[i];
                Object obj = this.A04[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    AbstractC54024QmR.A07(writer.A00, i3, AnonymousClass001.A07(obj));
                } else if (i4 == 1) {
                    AbstractC54024QmR.A06(writer.A00, i3, AnonymousClass001.A07(obj));
                } else if (i4 == 2) {
                    writer.A00.A09((RKS) obj, i3);
                } else if (i4 == 3) {
                    int i5 = i3 << 3;
                    writer.A00.A04(i5 | 3);
                    ((C53935QjF) obj).A03(writer);
                    writer.A00.A04(i5 | 4);
                } else {
                    if (i4 != 5) {
                        throw AnonymousClass001.A0U(Pd3.A00());
                    }
                    AbstractC54024QmR.A05(writer.A00, i3, AnonymousClass001.A01(obj));
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C53935QjF)) {
                C53935QjF c53935QjF = (C53935QjF) obj;
                int i = this.A00;
                if (i == c53935QjF.A00) {
                    int[] iArr = this.A03;
                    int[] iArr2 = c53935QjF.A03;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= i) {
                            Object[] objArr = this.A04;
                            Object[] objArr2 = c53935QjF.A04;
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

    public int hashCode() {
        int i = this.A00;
        int i2 = (527 + i) * 31;
        int[] iArr = this.A03;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.A04;
        int iA07 = 17;
        for (int i6 = 0; i6 < i; i6++) {
            iA07 = C18N.A07(objArr[i6], iA07 * 31);
        }
        return i5 + iA07;
    }
}
