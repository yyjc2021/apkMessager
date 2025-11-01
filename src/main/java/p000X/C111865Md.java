package p000X;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Md */
/* loaded from: classes4.dex */
public class C111865Md implements Comparable, Serializable {
    public static final long serialVersionUID = 1;
    public transient int A00;
    public transient String A01;
    public final byte[] data;
    public static final char[] A03 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final C111865Md A02 = A04(new byte[0]);

    public C111865Md(byte[] bArr) {
        this.data = bArr;
    }

    public static int A00(char c) {
        char c2;
        if (c >= '0') {
            if (c <= '9') {
                return c - '0';
            }
            char c3 = 'a';
            if (c < 'a') {
                c3 = 'A';
                c2 = c >= 'A' ? 'F' : 'f';
            }
            if (c <= c2) {
                return (c - c3) + 10;
            }
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0M("Unexpected hex digit: ", c));
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x005e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C111865Md A01(String str) {
        int i;
        char cCharAt;
        if (str == null) {
            throw AnonymousClass001.A0L("base64 == null");
        }
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((length * 6) / 8);
        byte[] bArr = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 >= 'A') {
                if (cCharAt2 <= 'Z') {
                    i = cCharAt2 - 'A';
                } else if (cCharAt2 < 'a') {
                    if (cCharAt2 != '_') {
                        return null;
                    }
                    i = 63;
                } else {
                    if (cCharAt2 > 'z') {
                        return null;
                    }
                    i = cCharAt2 - 'G';
                }
                i4 = (i4 << 6) | ((byte) i);
                i3++;
                if (i3 % 4 != 0) {
                    int i7 = i5 + 1;
                    bArr[i5] = (byte) (i4 >> 16);
                    int i8 = i7 + 1;
                    bArr[i7] = (byte) (i4 >> 8);
                    i5 = i8 + 1;
                    bArr[i8] = (byte) i4;
                }
            } else {
                if (cCharAt2 >= '0') {
                    if (cCharAt2 > '9') {
                        return null;
                    }
                    i = cCharAt2 + 4;
                } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                    i = 62;
                } else {
                    if (cCharAt2 != '/') {
                        if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                            return null;
                        }
                    }
                    i = 63;
                }
                i4 = (i4 << 6) | ((byte) i);
                i3++;
                if (i3 % 4 != 0) {
                }
            }
        }
        int i9 = i3 % 4;
        if (i9 == 1) {
            return null;
        }
        if (i9 == 2) {
            bArr[i5] = (byte) ((i4 << 12) >> 16);
            i5++;
        } else if (i9 == 3) {
            int i10 = i4 << 6;
            int i11 = i5 + 1;
            bArr[i5] = (byte) (i10 >> 16);
            i5 = i11 + 1;
            bArr[i11] = (byte) (i10 >> 8);
        }
        if (i5 != i2) {
            byte[] bArr2 = new byte[i5];
            System.arraycopy(bArr, 0, bArr2, 0, i5);
            bArr = bArr2;
        }
        return new C111865Md(bArr);
    }

    public static C111865Md A02(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw AbstractC10760Rg.A04("Unexpected hex string: ", str);
        }
        int i = length / 2;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) ((A00(str.charAt(i3)) << 4) + A00(str.charAt(i3 + 1)));
        }
        return A04(bArr);
    }

    public static C111865Md A03(String str) {
        if (str == null) {
            throw AnonymousClass001.A0L("s == null");
        }
        C111865Md c111865Md = new C111865Md(str.getBytes(AbstractC111845Mb.A00));
        c111865Md.A01 = str;
        return c111865Md;
    }

    public static C111865Md A04(byte... bArr) {
        if (bArr != null) {
            return new C111865Md((byte[]) bArr.clone());
        }
        throw AnonymousClass001.A0L("data == null");
    }

    private C111865Md A0A() {
        if (this instanceof C111925Mj) {
            return new C111865Md(A0F()).A0A();
        }
        byte[] bArr = this.data;
        int length = bArr.length;
        if (64 > length) {
            throw AbstractC10760Rg.A05("endIndex > length(", ")", length);
        }
        if (64 == length) {
            return this;
        }
        byte[] bArr2 = new byte[64];
        System.arraycopy(bArr, 0, bArr2, 0, 64);
        return new C111865Md(bArr2);
    }

    private boolean A0E(byte[] bArr, int i, int i2, int i3) {
        if (!(this instanceof C111925Mj)) {
            if (i >= 0) {
                byte[] bArr2 = this.data;
                if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (bArr2[i4 + i] == bArr[i4 + i2]) {
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        C111925Mj c111925Mj = (C111925Mj) this;
        if (i < 0 || i > c111925Mj.A06() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iBinarySearch = Arrays.binarySearch(c111925Mj.A00, 0, c111925Mj.A01.length, i + 1);
        if (iBinarySearch < 0) {
            iBinarySearch ^= -1;
        }
        while (i3 > 0) {
            int i5 = iBinarySearch == 0 ? 0 : c111925Mj.A00[iBinarySearch - 1];
            int[] iArr = c111925Mj.A00;
            int iMin = Math.min(i3, ((iArr[iBinarySearch] - i5) + i5) - i);
            byte[][] bArr3 = c111925Mj.A01;
            int i6 = (i - i5) + iArr[bArr3.length + iBinarySearch];
            byte[] bArr4 = bArr3[iBinarySearch];
            for (int i7 = 0; i7 < iMin; i7++) {
                if (bArr4[i7 + i6] != bArr[i7 + i2]) {
                    return false;
                }
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iBinarySearch++;
        }
        return true;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, IOException, IllegalArgumentException {
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw AbstractC10760Rg.A03("byteCount < 0: ", i);
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = objectInputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        try {
            AnonymousClass001.A0s(C111865Md.class, "data").set(this, bArr);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    public byte A05(int i) {
        byte[] bArr;
        if (this instanceof C111925Mj) {
            C111925Mj c111925Mj = (C111925Mj) this;
            int[] iArr = c111925Mj.A00;
            byte[][] bArr2 = c111925Mj.A01;
            int length = bArr2.length;
            AbstractC111845Mb.A00(iArr[length - 1], i, 1L);
            int iBinarySearch = Arrays.binarySearch(c111925Mj.A00, 0, c111925Mj.A01.length, i + 1);
            if (iBinarySearch < 0) {
                iBinarySearch ^= -1;
            }
            int i2 = iBinarySearch == 0 ? 0 : iArr[iBinarySearch - 1];
            int i3 = iArr[length + iBinarySearch];
            bArr = bArr2[iBinarySearch];
            i = (i - i2) + i3;
        } else {
            bArr = this.data;
        }
        return bArr[i];
    }

    public int A06() {
        if (!(this instanceof C111925Mj)) {
            return this.data.length;
        }
        return ((C111925Mj) this).A00[r0.A01.length - 1];
    }

    public String A07() {
        return QV1.A00(this.data);
    }

    public String A08() {
        if (this instanceof C111925Mj) {
            return new C111865Md(A0F()).A08();
        }
        byte[] bArr = this.data;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = A03;
            cArr[i] = cArr2[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public String A09() {
        if (this instanceof C111925Mj) {
            return new String(A0F(), AbstractC111845Mb.A00);
        }
        String str = this.A01;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.data, AbstractC111845Mb.A00);
        this.A01 = str2;
        return str2;
    }

    public C111865Md A0B() {
        if (this instanceof C111925Mj) {
            return new C111865Md(A0F()).A0B();
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.data;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new C111865Md(bArr2);
            }
            i++;
        }
    }

    public void A0C(C5MX c5mx) {
        if (!(this instanceof C111925Mj)) {
            byte[] bArr = this.data;
            c5mx.A0I(bArr, bArr.length);
            return;
        }
        C111925Mj c111925Mj = (C111925Mj) this;
        byte[][] bArr2 = c111925Mj.A01;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = c111925Mj.A00;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            byte[] bArr3 = bArr2[i];
            C111835Ma c111835Ma = new C111835Ma();
            c111835Ma.A06 = bArr3;
            c111835Ma.A01 = i3;
            c111835Ma.A00 = (i3 + i4) - i2;
            c111835Ma.A05 = true;
            c111835Ma.A04 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C111835Ma c111835Ma2 = c5mx.A01;
            if (c111835Ma2 == null) {
                c111835Ma.A03 = c111835Ma;
                c111835Ma.A02 = c111835Ma;
                c5mx.A01 = c111835Ma;
            } else {
                c111835Ma2.A03.A02(c111835Ma);
            }
            i++;
            i2 = i4;
        }
        c5mx.A00 += i2;
    }

    public boolean A0D(C111865Md c111865Md, int i) {
        if (!(this instanceof C111925Mj)) {
            return c111865Md.A0E(this.data, 0, 0, i);
        }
        C111925Mj c111925Mj = (C111925Mj) this;
        int i2 = 0;
        int i3 = 0;
        if (0 <= c111925Mj.A06() - i) {
            int iBinarySearch = Arrays.binarySearch(c111925Mj.A00, 0, c111925Mj.A01.length, 1);
            if (iBinarySearch < 0) {
                iBinarySearch ^= -1;
            }
            while (i > 0) {
                int i4 = iBinarySearch == 0 ? 0 : c111925Mj.A00[iBinarySearch - 1];
                int[] iArr = c111925Mj.A00;
                int iMin = Math.min(i, ((iArr[iBinarySearch] - i4) + i4) - i2);
                byte[][] bArr = c111925Mj.A01;
                if (c111865Md.A0E(bArr[iBinarySearch], i3, (i2 - i4) + iArr[bArr.length + iBinarySearch], iMin)) {
                    i2 += iMin;
                    i3 += iMin;
                    i -= iMin;
                    iBinarySearch++;
                }
            }
            return true;
        }
        return false;
    }

    public byte[] A0F() {
        if (!(this instanceof C111925Mj)) {
            return (byte[]) this.data.clone();
        }
        C111925Mj c111925Mj = (C111925Mj) this;
        int[] iArr = c111925Mj.A00;
        byte[][] bArr = c111925Mj.A01;
        int length = bArr.length;
        byte[] bArr2 = new byte[iArr[length - 1]];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            System.arraycopy(bArr[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C111865Md c111865Md = (C111865Md) obj;
        int iA06 = A06();
        int iA062 = c111865Md.A06();
        int iMin = Math.min(iA06, iA062);
        for (int i = 0; i < iMin; i++) {
            int iA05 = A05(i) & 255;
            int iA052 = c111865Md.A05(i) & 255;
            if (iA05 != iA052) {
                return iA05 < iA052 ? -1 : 1;
            }
        }
        if (iA06 == iA062) {
            return 0;
        }
        return iA06 < iA062 ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C111865Md) {
                C111865Md c111865Md = (C111865Md) obj;
                int iA06 = c111865Md.A06();
                byte[] bArr = this.data;
                int length = bArr.length;
                if (iA06 != length || !c111865Md.A0E(bArr, 0, 0, length)) {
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
        int iHashCode = Arrays.hashCode(this.data);
        this.A00 = iHashCode;
        return iHashCode;
    }

    public String toString() {
        String strReplace;
        StringBuilder sbA0k;
        if (this.data.length == 0) {
            return "[size=0]";
        }
        String strA09 = A09();
        int length = strA09.length();
        int iCharCount = 0;
        int i = 0;
        while (iCharCount < length) {
            if (i == 64) {
                break;
            }
            int iCodePointAt = strA09.codePointAt(iCharCount);
            if (Character.isISOControl(iCodePointAt)) {
                if (iCodePointAt != 10 && iCodePointAt != 13) {
                    length = -1;
                    break;
                }
                i++;
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                if (iCodePointAt == 65533) {
                    length = -1;
                    break;
                }
                i++;
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
        iCharCount = length;
        if (iCharCount == -1) {
            int length2 = this.data.length;
            if (length2 <= 64) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("[hex=");
                strReplace = A08();
                sbA0k.append(strReplace);
                sbA0k.append("]");
            } else {
                sbA0k = AnonymousClass001.A0n("[size=");
                sbA0k.append(length2);
                sbA0k.append(" hex=");
                strReplace = A0A().A08();
                sbA0k.append(strReplace);
                sbA0k.append("\u2026]");
            }
        } else {
            strReplace = strA09.substring(0, iCharCount).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (iCharCount < length) {
                sbA0k = AnonymousClass001.A0n("[size=");
                sbA0k.append(this.data.length);
                sbA0k.append(" text=");
                sbA0k.append(strReplace);
                sbA0k.append("\u2026]");
            } else {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("[text=");
                sbA0k.append(strReplace);
                sbA0k.append("]");
            }
        }
        return sbA0k.toString();
    }
}
