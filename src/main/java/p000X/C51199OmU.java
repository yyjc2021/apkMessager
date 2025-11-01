package p000X;

import com.google.repack.protobuf.CodedOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: X.OmU, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51199OmU {
    public static final C51199OmU A05;
    public int A01 = -1;
    public int A00 = 0;
    public int[] A03 = new int[8];
    public Object[] A04 = new Object[8];
    public boolean A02 = true;

    static {
        C51199OmU c51199OmU = new C51199OmU();
        c51199OmU.A01 = -1;
        c51199OmU.A00 = 0;
        c51199OmU.A03 = new int[0];
        c51199OmU.A04 = new Object[0];
        c51199OmU.A02 = false;
        A05 = c51199OmU;
    }

    public static void A00(C51199OmU c51199OmU, int i) {
        int[] iArr = c51199OmU.A03;
        if (i > iArr.length) {
            int i2 = c51199OmU.A00;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            c51199OmU.A03 = Arrays.copyOf(iArr, i);
            c51199OmU.A04 = Arrays.copyOf(c51199OmU.A04, i);
        }
    }

    public int A01() {
        int iA03;
        int iA02;
        int iA032;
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
                    iA032 = AbstractC51206Omg.A03(i5) + 8;
                } else if (i6 == 2) {
                    AbstractC51192OmL abstractC51192OmL = (AbstractC51192OmL) this.A04[i3];
                    iA03 = AbstractC51206Omg.A03(i5);
                    iA02 = AbstractC51206Omg.A04(abstractC51192OmL);
                } else if (i6 == 3) {
                    iA03 = AbstractC51206Omg.A03(i5) * 2;
                    iA02 = ((C51199OmU) this.A04[i3]).A01();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(Pd4.A00());
                    }
                    iA032 = AbstractC51206Omg.A03(i5) + 4;
                }
                i2 += iA032;
            } else {
                long jA07 = AnonymousClass001.A07(this.A04[i3]);
                iA03 = AbstractC51206Omg.A03(i5);
                iA02 = CodedOutputStream.A02(jA07);
            }
            iA032 = iA03 + iA02;
            i2 += iA032;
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

    public void A03(C51205Omf writer) throws IOException {
        if (this.A00 != 0) {
            for (int i = 0; i < this.A00; i++) {
                int i2 = this.A03[i];
                Object obj = this.A04[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    writer.A00.A0C(i3, AnonymousClass001.A07(obj));
                } else if (i4 == 1) {
                    writer.A00.A0B(i3, AnonymousClass001.A07(obj));
                } else if (i4 == 2) {
                    CodedOutputStream codedOutputStream = writer.A00;
                    AbstractC51206Omg.A05(codedOutputStream, i3);
                    codedOutputStream.A0G((AbstractC51192OmL) obj);
                } else if (i4 == 3) {
                    CodedOutputStream codedOutputStream2 = writer.A00;
                    int i5 = i3 << 3;
                    codedOutputStream2.A05(i5 | 3);
                    ((C51199OmU) obj).A03(writer);
                    codedOutputStream2.A05(i5 | 4);
                } else {
                    if (i4 != 5) {
                        throw AnonymousClass001.A0U(Pd4.A00());
                    }
                    writer.A00.A08(i3, AnonymousClass001.A01(obj));
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C51199OmU)) {
                C51199OmU c51199OmU = (C51199OmU) obj;
                int i = this.A00;
                if (i == c51199OmU.A00) {
                    int[] iArr = this.A03;
                    int[] iArr2 = c51199OmU.A03;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= i) {
                            Object[] objArr = this.A04;
                            Object[] objArr2 = c51199OmU.A04;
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
