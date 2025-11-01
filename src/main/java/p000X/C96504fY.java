package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.4fY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C96504fY {
    public static final char[] A0B = new char[0];
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public String A04;
    public ArrayList A05;
    public boolean A06;
    public char[] A07;
    public char[] A08;
    public char[] A09;
    public final C39311nH A0A;

    public C96504fY(C39311nH c39311nH) {
        this.A0A = c39311nH;
    }

    public static void A00(int i, int i2) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextBuffer overrun: size reached (");
        sbA0k.append(i + i2);
        sbA0k.append(") exceeds maximum of ");
        throw AnonymousClass001.A0P(AbstractC93734aB.A1A(sbA0k, Integer.MAX_VALUE));
    }

    @NeverInline
    public static void A01(C96504fY c96504fY) {
        c96504fY.A06 = false;
        c96504fY.A05.clear();
        c96504fY.A03 = 0;
        c96504fY.A00 = 0;
    }

    public static void A02(C96504fY c96504fY) {
        ArrayList arrayList = c96504fY.A05;
        if (arrayList == null) {
            arrayList = new ArrayList();
            c96504fY.A05 = arrayList;
        }
        char[] cArr = c96504fY.A07;
        c96504fY.A06 = true;
        arrayList.add(cArr);
        int i = c96504fY.A03;
        int length = cArr.length;
        int i2 = i + length;
        c96504fY.A03 = i2;
        if (i2 < 0) {
            A00(i2 - length, length);
            throw C0RU.createAndThrow();
        }
        c96504fY.A00 = 0;
        int i3 = length + (length >> 1);
        if (i3 < 500) {
            i3 = 500;
        } else if (i3 > 65536) {
            i3 = 65536;
        }
        c96504fY.A07 = new char[i3];
    }

    public static void A03(C96504fY c96504fY, int i) {
        int i2 = c96504fY.A01;
        c96504fY.A01 = 0;
        char[] cArr = c96504fY.A08;
        c96504fY.A08 = null;
        int i3 = c96504fY.A02;
        c96504fY.A02 = -1;
        int i4 = i + i2;
        char[] cArrA04 = c96504fY.A07;
        if (cArrA04 == null || i4 > cArrA04.length) {
            cArrA04 = A04(c96504fY, i4);
            c96504fY.A07 = cArrA04;
        }
        if (i2 > 0) {
            System.arraycopy(cArr, i3, cArrA04, 0, i2);
        }
        c96504fY.A03 = 0;
        c96504fY.A00 = i2;
    }

    public static char[] A04(C96504fY c96504fY, int i) {
        C39311nH c39311nH = c96504fY.A0A;
        return c39311nH != null ? c39311nH.A03(2, i) : new char[Math.max(i, 500)];
    }

    public int A05() {
        if (this.A02 >= 0) {
            return this.A01;
        }
        char[] cArr = this.A09;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.A04;
        return str != null ? str.length() : this.A03 + this.A00;
    }

    public int A06(boolean z) {
        char[] cArr;
        int i;
        int iA05;
        int i2 = this.A02;
        if (i2 >= 0 && (cArr = this.A08) != null) {
            if (z) {
                iA05 = C83213tU.A05(cArr, i2 + 1, this.A01 - 1);
                return -iA05;
            }
            i = this.A01;
            return C83213tU.A05(cArr, i2, i);
        }
        cArr = this.A07;
        if (z) {
            iA05 = C83213tU.A05(cArr, 1, this.A00 - 1);
            return -iA05;
        }
        i2 = 0;
        i = this.A00;
        return C83213tU.A05(cArr, i2, i);
    }

    public String A07() {
        String string;
        String str = this.A04;
        if (str != null) {
            return str;
        }
        char[] cArr = this.A09;
        if (cArr != null) {
            string = new String(cArr);
        } else {
            int i = this.A02;
            string = "";
            if (i >= 0) {
                int i2 = this.A01;
                if (i2 >= 1) {
                    A0A(i2);
                    string = new String(this.A08, i, i2);
                }
            } else {
                int i3 = this.A03;
                int i4 = this.A00;
                if (i3 != 0) {
                    int i5 = i3 + i4;
                    if (i5 < 0) {
                        A00(i3, i4);
                        throw C0RU.createAndThrow();
                    }
                    A0A(i5);
                    StringBuilder sb = new StringBuilder(i5);
                    ArrayList arrayList = this.A05;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            char[] cArr2 = (char[]) this.A05.get(i6);
                            sb.append(cArr2, 0, cArr2.length);
                        }
                    }
                    sb.append(this.A07, 0, this.A00);
                    string = sb.toString();
                } else if (i4 != 0) {
                    A0A(i4);
                    string = new String(this.A07, 0, i4);
                }
            }
        }
        this.A04 = string;
        return string;
    }

    public String A08(int i) {
        this.A00 = i;
        if (this.A03 > 0) {
            return A07();
        }
        A0A(i);
        String str = i == 0 ? "" : new String(this.A07, 0, i);
        this.A04 = str;
        return str;
    }

    public void A09() {
        char[] cArr;
        this.A02 = -1;
        this.A00 = 0;
        this.A01 = 0;
        this.A08 = null;
        this.A09 = null;
        if (this.A06) {
            A01(this);
        }
        C39311nH c39311nH = this.A0A;
        if (c39311nH == null || (cArr = this.A07) == null) {
            return;
        }
        this.A07 = null;
        c39311nH.A01(cArr, 2);
    }

    public void A0A(int i) {
    }

    public void A0B(String str, int i, int i2) {
        if (this.A02 >= 0) {
            A03(this, i2);
        }
        this.A04 = null;
        this.A09 = null;
        char[] cArr = this.A07;
        int length = cArr.length;
        int i3 = this.A00;
        int i4 = length - i3;
        if (i4 >= i2) {
            str.getChars(i, i + i2, cArr, i3);
            this.A00 += i2;
            return;
        }
        int i5 = this.A03 + i3 + i2;
        if (i5 < 0) {
            i5 = Integer.MAX_VALUE;
        }
        A0A(i5);
        if (i4 > 0) {
            int i6 = i + i4;
            str.getChars(i, i6, cArr, i3);
            i2 -= i4;
            i = i6;
        }
        do {
            A02(this);
            char[] cArr2 = this.A07;
            int iMin = Math.min(cArr2.length, i2);
            str.getChars(i, i + iMin, cArr2, 0);
            this.A00 += iMin;
            i += iMin;
            i2 -= iMin;
        } while (i2 > 0);
    }

    public void A0C(char[] cArr, int i, int i2) {
        if (this.A02 >= 0) {
            A03(this, i2);
        }
        this.A04 = null;
        this.A09 = null;
        char[] cArr2 = this.A07;
        int length = cArr2.length;
        int i3 = this.A00;
        int i4 = length - i3;
        if (i4 >= i2) {
            System.arraycopy(cArr, i, cArr2, i3, i2);
            this.A00 += i2;
            return;
        }
        int i5 = this.A03 + i3 + i2;
        if (i5 < 0) {
            i5 = Integer.MAX_VALUE;
        }
        A0A(i5);
        if (i4 > 0) {
            System.arraycopy(cArr, i, cArr2, i3, i4);
            i += i4;
            i2 -= i4;
        }
        do {
            A02(this);
            char[] cArr3 = this.A07;
            int iMin = Math.min(cArr3.length, i2);
            System.arraycopy(cArr, i, cArr3, 0, iMin);
            this.A00 += iMin;
            i += iMin;
            i2 -= iMin;
        } while (i2 > 0);
    }

    public void A0D(char[] cArr, int i, int i2) {
        this.A04 = null;
        this.A09 = null;
        this.A08 = cArr;
        this.A02 = i;
        this.A01 = i2;
        if (this.A06) {
            A01(this);
        }
    }

    public char[] A0E() {
        char[] cArrCopyOf;
        int i;
        char[] cArr = this.A09;
        if (cArr != null) {
            return cArr;
        }
        String str = this.A04;
        if (str != null) {
            cArrCopyOf = str.toCharArray();
        } else {
            int i2 = this.A02;
            if (i2 >= 0) {
                int i3 = this.A01;
                if (i3 >= 1) {
                    A0A(i3);
                    char[] cArr2 = this.A08;
                    cArrCopyOf = i2 == 0 ? Arrays.copyOf(cArr2, i3) : Arrays.copyOfRange(cArr2, i2, i3 + i2);
                } else {
                    cArrCopyOf = A0B;
                }
            } else {
                int iA05 = A05();
                if (iA05 < 1) {
                    if (iA05 < 0) {
                        A00(this.A03, this.A00);
                        throw C0RU.createAndThrow();
                    }
                    cArrCopyOf = A0B;
                } else {
                    A0A(iA05);
                    cArrCopyOf = new char[iA05];
                    ArrayList arrayList = this.A05;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        i = 0;
                        for (int i4 = 0; i4 < size; i4++) {
                            char[] cArr3 = (char[]) this.A05.get(i4);
                            int length = cArr3.length;
                            System.arraycopy(cArr3, 0, cArrCopyOf, i, length);
                            i += length;
                        }
                    } else {
                        i = 0;
                    }
                    System.arraycopy(this.A07, 0, cArrCopyOf, i, this.A00);
                }
            }
        }
        this.A09 = cArrCopyOf;
        return cArrCopyOf;
    }

    public char[] A0F() {
        this.A02 = -1;
        this.A00 = 0;
        this.A01 = 0;
        this.A08 = null;
        this.A04 = null;
        this.A09 = null;
        if (this.A06) {
            A01(this);
        }
        char[] cArr = this.A07;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrA04 = A04(this, 0);
        this.A07 = cArrA04;
        return cArrA04;
    }

    public char[] A0G() {
        ArrayList arrayList = this.A05;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A05 = arrayList;
        }
        this.A06 = true;
        char[] cArr = this.A07;
        arrayList.add(cArr);
        int length = cArr.length;
        int i = this.A03 + length;
        this.A03 = i;
        if (i < 0) {
            A00(i - length, length);
            throw C0RU.createAndThrow();
        }
        this.A00 = 0;
        A0A(i);
        int i2 = length + (length >> 1);
        if (i2 < 500) {
            i2 = 500;
        } else if (i2 > 65536) {
            i2 = 65536;
        }
        char[] cArr2 = new char[i2];
        this.A07 = cArr2;
        return cArr2;
    }

    public char[] A0H() {
        if (this.A02 >= 0) {
            A03(this, 1);
        } else {
            char[] cArr = this.A07;
            if (cArr == null) {
                this.A07 = A04(this, 0);
            } else if (this.A00 >= cArr.length) {
                A02(this);
            }
        }
        return this.A07;
    }

    public char[] A0I() {
        if (this.A02 >= 0) {
            return this.A08;
        }
        char[] cArr = this.A09;
        if (cArr != null) {
            return cArr;
        }
        String str = this.A04;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.A09 = charArray;
            return charArray;
        }
        if (this.A06) {
            return A0E();
        }
        char[] cArr2 = this.A07;
        return cArr2 == null ? A0B : cArr2;
    }

    public String toString() {
        try {
            return A07();
        } catch (IOException unused) {
            return "TextBuffer: Exception when reading contents";
        }
    }
}
