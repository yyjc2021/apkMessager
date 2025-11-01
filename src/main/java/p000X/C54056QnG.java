package p000X;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.QnG */
/* loaded from: classes10.dex */
public final class C54056QnG {
    public static final char[] A09 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public List A08;

    public static int A00(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A01(String str, int i, int i2, boolean z) {
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                C5MX c5mx = new C5MX();
                c5mx.A0G(str, i, iCharCount);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37) {
                        if (iCharCount + 2 < i2) {
                            int iA00 = AbstractC54088QoN.A00(str.charAt(iCharCount + 1));
                            int iA002 = AbstractC54088QoN.A00(str.charAt(iCharCount + 2));
                            if (iA00 == -1 || iA002 == -1) {
                                c5mx.A0E(iCodePointAt);
                            } else {
                                c5mx.DME((iA00 << 4) + iA002);
                                iCharCount += 2;
                            }
                        }
                    } else if (iCodePointAt == 43 && z) {
                        c5mx.DME(32);
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                return c5mx.A06();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static String A02(String str, String str2, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1)) {
                if (iCodePointAt == 37) {
                    if (z && (!z2 || A05(str, iCharCount, i2))) {
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                } else if (iCodePointAt != 43 || !z3) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            C5MX c5mx = new C5MX();
            c5mx.A0G(str, i, iCharCount);
            C5MX c5mx2 = null;
            while (iCharCount < i2) {
                int iCodePointAt2 = str.codePointAt(iCharCount);
                if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                    if (iCodePointAt2 == 43 && z3) {
                        String str3 = z ? "+" : "%2B";
                        c5mx.A0G(str3, 0, str3.length());
                    } else if (iCodePointAt2 < 32 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && z4) || str2.indexOf(iCodePointAt2) != -1 || (iCodePointAt2 == 37 && (!z || (z2 && !A05(str, iCharCount, i2)))))) {
                        if (c5mx2 == null) {
                            c5mx2 = new C5MX();
                        }
                        c5mx2.A0E(iCodePointAt2);
                        while (!c5mx2.ASh()) {
                            int i3 = c5mx2.readByte() & 255;
                            c5mx.DME(37);
                            char[] cArr = A09;
                            c5mx.DME(cArr[(i3 >> 4) & 15]);
                            c5mx.DME(cArr[i3 & 15]);
                        }
                    } else {
                        c5mx.A0E(iCodePointAt2);
                    }
                }
                iCharCount += Character.charCount(iCodePointAt2);
            }
            return c5mx.A06();
        }
        return str.substring(i, i2);
    }

    public static ArrayList A03(String str) {
        String strSubstring;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        while (true) {
            int length = str.length();
            if (i > length) {
                return arrayListA0t;
            }
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayListA0t.add(str.substring(i, iIndexOf));
                strSubstring = null;
            } else {
                arrayListA0t.add(str.substring(i, iIndexOf2));
                strSubstring = str.substring(iIndexOf2 + 1, iIndexOf);
            }
            arrayListA0t.add(strSubstring);
            i = iIndexOf + 1;
        }
    }

    public static List A04(List list, boolean z) {
        int size = list.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        for (int i = 0; i < size; i++) {
            String strA0w = C18N.A0w(list, i);
            arrayListA0u.add(strA0w != null ? A01(strA0w, 0, strA0w.length(), z) : null);
        }
        return Collections.unmodifiableList(arrayListA0u);
    }

    public static boolean A05(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && AbstractC54088QoN.A00(str.charAt(i + 1)) != -1 && AbstractC54088QoN.A00(str.charAt(i3)) != -1;
    }

    public String A06() {
        if (this.A03.isEmpty()) {
            return "";
        }
        String str = this.A05;
        return str.substring(str.indexOf(58, this.A04.length() + 3) + 1, str.indexOf(64));
    }

    public String A07() {
        String str = this.A05;
        int iIndexOf = str.indexOf(47, this.A04.length() + 3);
        return str.substring(iIndexOf, AbstractC54088QoN.A01(str, "?#", iIndexOf, str.length()));
    }

    public String A08() {
        if (this.A08 == null) {
            return null;
        }
        String str = this.A05;
        int iIndexOf = str.indexOf(63) + 1;
        int length = str.length();
        int i = iIndexOf;
        byte[] bArr = AbstractC54088QoN.A07;
        while (true) {
            if (i >= length) {
                i = length;
                break;
            }
            if (str.charAt(i) == '#') {
                break;
            }
            i++;
        }
        return str.substring(iIndexOf, i);
    }

    public String A09() {
        if (this.A06.isEmpty()) {
            return "";
        }
        int length = this.A04.length() + 3;
        String str = this.A05;
        return str.substring(length, AbstractC54088QoN.A01(str, ":@", length, str.length()));
    }

    public String A0A() {
        C53604QRe c53604QRe;
        try {
            c53604QRe = new C53604QRe();
            c53604QRe.A02("/...", this);
        } catch (IllegalArgumentException unused) {
            c53604QRe = null;
        }
        int length = "".length();
        c53604QRe.A03 = A02("", " \"':;<=>@[]^`{}|/\\?#", 0, length, false, false, false, true);
        c53604QRe.A02 = A02("", " \"':;<=>@[]^`{}|/\\?#", 0, length, false, false, false, true);
        return c53604QRe.A00().toString();
    }

    public URI A0B() {
        String strA0W;
        C53604QRe c53604QRe = new C53604QRe();
        String str = this.A04;
        c53604QRe.A05 = str;
        c53604QRe.A03 = A09();
        c53604QRe.A02 = A06();
        c53604QRe.A04 = this.A02;
        int i = this.A00;
        if (i == A00(str)) {
            i = -1;
        }
        c53604QRe.A00 = i;
        List list = c53604QRe.A07;
        list.clear();
        list.addAll(A0C());
        c53604QRe.A01(A08());
        if (this.A01 == null) {
            strA0W = null;
        } else {
            String str2 = this.A05;
            strA0W = AnonymousClass001.A0W(str2.indexOf(35), str2);
        }
        c53604QRe.A01 = strA0W;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strA0i = AbstractC44811L6q.A0i(list, i2);
            list.set(i2, A02(strA0i, "[]", 0, strA0i.length(), true, true, false, true));
        }
        List list2 = c53604QRe.A06;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String strA0i2 = AbstractC44811L6q.A0i(c53604QRe.A06, i3);
                if (strA0i2 != null) {
                    c53604QRe.A06.set(i3, A02(strA0i2, "\\^`{|}", 0, strA0i2.length(), true, true, true, true));
                }
            }
        }
        String str3 = c53604QRe.A01;
        if (str3 != null) {
            c53604QRe.A01 = A02(str3, " \"#<>\\^`{|}", 0, str3.length(), true, true, false, false);
        }
        String string = c53604QRe.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw AnonymousClass001.A0U(e);
            }
        }
    }

    public ArrayList A0C() {
        String str = this.A05;
        int iIndexOf = str.indexOf(47, this.A04.length() + 3);
        int iA01 = AbstractC54088QoN.A01(str, "?#", iIndexOf, str.length());
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (iIndexOf < iA01) {
            int i = iIndexOf + 1;
            iIndexOf = i;
            while (true) {
                if (iIndexOf >= iA01) {
                    iIndexOf = iA01;
                    break;
                }
                if (str.charAt(iIndexOf) != '/') {
                    iIndexOf++;
                }
            }
            arrayListA0t.add(str.substring(i, iIndexOf));
        }
        return arrayListA0t;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C54056QnG) && ((C54056QnG) obj).A05.equals(this.A05);
    }

    public int hashCode() {
        return this.A05.hashCode();
    }

    public String toString() {
        return this.A05;
    }
}
