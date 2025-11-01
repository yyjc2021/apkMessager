package p000X;

import java.util.Arrays;

/* renamed from: X.6Oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133286Oe {
    public static final C133286Oe A07 = new C133286Oe(null, 1, 2, 3, -1, -1);
    public static final C133286Oe A08 = new C133286Oe(null, 1, 1, 2, -1, -1);
    public int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final byte[] A06;

    public C133286Oe(byte[] bArr, int i, int i2, int i3, int i4, int i5) {
        this.A03 = i;
        this.A02 = i2;
        this.A04 = i3;
        this.A06 = bArr;
        this.A05 = i4;
        this.A01 = i5;
    }

    public static int A00(int i) {
        if (i == 1) {
            return 8;
        }
        if (i == 2) {
            return 13;
        }
        if (i == 6) {
            return 16;
        }
        if (i != 7) {
            return i == 10 ? 4 : 1;
        }
        return 18;
    }

    public static int A01(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 9) {
            return (i == 4 || i == 5 || i == 6 || i == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int A02(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 4) {
            return 10;
        }
        if (i == 13) {
            return 2;
        }
        if (i == 16) {
            return 6;
        }
        if (i != 18) {
            return (i == 6 || i == 7) ? 3 : -1;
        }
        return 7;
    }

    public static String A03(int i) {
        return i != -1 ? i != 10 ? i != 1 ? i != 2 ? i != 3 ? i != 6 ? i != 7 ? AbstractC10760Rg.A0V("Undefined color transfer ", i) : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C133286Oe c133286Oe = (C133286Oe) obj;
                if (this.A03 != c133286Oe.A03 || this.A02 != c133286Oe.A02 || this.A04 != c133286Oe.A04 || !Arrays.equals(this.A06, c133286Oe.A06) || this.A05 != c133286Oe.A05 || this.A01 != c133286Oe.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((((((((527 + this.A03) * 31) + this.A02) * 31) + this.A04) * 31) + Arrays.hashCode(this.A06)) * 31) + this.A05) * 31) + this.A01;
        this.A00 = iHashCode;
        return iHashCode;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ColorInfo(");
        int i = this.A03;
        sbA0k.append(i != -1 ? i != 6 ? i != 1 ? i != 2 ? AbstractC10760Rg.A0V("Undefined color space ", i) : "BT601" : "BT709" : "BT2020" : "Unset color space");
        sbA0k.append(", ");
        int i2 = this.A02;
        sbA0k.append(i2 != -1 ? i2 != 1 ? i2 != 2 ? AbstractC10760Rg.A0V("Undefined color range ", i2) : "Limited range" : "Full range" : "Unset color range");
        sbA0k.append(", ");
        sbA0k.append(A03(this.A04));
        sbA0k.append(", ");
        sbA0k.append(AnonymousClass001.A1S(this.A06));
        sbA0k.append(", ");
        int i3 = this.A05;
        sbA0k.append(i3 != -1 ? AbstractC10760Rg.A0D(i3, "bit Luma") : "NA");
        sbA0k.append(", ");
        int i4 = this.A01;
        sbA0k.append(i4 != -1 ? AbstractC10760Rg.A0D(i4, "bit Chroma") : "NA");
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
