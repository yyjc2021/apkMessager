package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Op6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51272Op6 implements Closeable {
    public static final ThreadLocal A0C = new ThreadLocal();
    public int A05;
    public int A06;
    public Integer A07;
    public String A08;
    public final List A09;
    public final Reader A0B;
    public final char[] A0A = new char[1024];
    public int A04 = 0;
    public int A02 = 0;
    public int A01 = 1;
    public int A00 = 1;
    public int A03 = -1;

    public C51272Op6(Reader reader) {
        ArrayList arrayList = new ArrayList();
        this.A09 = arrayList;
        arrayList.add(EnumC51277OpB.EMPTY_DOCUMENT);
        this.A0B = reader;
    }

    private int A00() throws EOFException {
        while (true) {
            if (this.A04 >= this.A02 && !A07(1)) {
                throw new EOFException("End of input");
            }
            char[] cArr = this.A0A;
            int i = this.A04;
            this.A04 = i + 1;
            char c = cArr[i];
            if (c != '\t' && c != '\n' && c != '\r' && c != ' ' && c != ',') {
                return c;
            }
        }
    }

    public static C51274Op8 A01() {
        ThreadLocal threadLocal = A0C;
        C51274Op8 c51274Op8 = (C51274Op8) threadLocal.get();
        if (c51274Op8 != null) {
            return c51274Op8;
        }
        C51274Op8 c51274Op82 = new C51274Op8();
        threadLocal.set(c51274Op82);
        return c51274Op82;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Integer A02() throws IOException {
        String str;
        char[] cArr;
        char c;
        String string;
        Integer num;
        String str2;
        int iA00 = A00();
        if (iA00 != 34 && iA00 != 39) {
            if (iA00 != 40) {
                this.A04--;
                this.A08 = A03();
                int i = this.A05;
                if (i == 0) {
                    str = "Expected literal value";
                    A06(str);
                    throw C0RU.createAndThrow();
                }
                int i2 = this.A06;
                if (i2 == -1) {
                    num = C0RG.A0C;
                } else if (i == 4) {
                    char[] cArr2 = this.A0A;
                    if ('n' == cArr2[i2] && 'u' == cArr2[i2 + 1] && 'l' == cArr2[i2 + 2] && 'l' == cArr2[i2 + 3]) {
                        this.A08 = StrictModeDI.empty;
                        num = C0RG.A0j;
                    } else if (i == 4) {
                        char[] cArr3 = this.A0A;
                        if ('t' == cArr3[i2] && 'r' == cArr3[i2 + 1] && 'u' == cArr3[i2 + 2] && 'e' == cArr3[i2 + 3]) {
                            str2 = "true";
                            this.A08 = str2;
                            num = C0RG.A0Y;
                        }
                        this.A08 = A01().A00(this.A0A, this.A06, this.A05);
                        num = C0RG.A0N;
                    } else {
                        if (i == 5) {
                            char[] cArr4 = this.A0A;
                            if ('f' == cArr4[i2] && 'a' == cArr4[i2 + 1] && 'l' == cArr4[i2 + 2] && 's' == cArr4[i2 + 3] && 'e' == cArr4[i2 + 4]) {
                                str2 = "false";
                                this.A08 = str2;
                                num = C0RG.A0Y;
                            }
                        }
                        this.A08 = A01().A00(this.A0A, this.A06, this.A05);
                        num = C0RG.A0N;
                    }
                }
            } else {
                this.A09.add(EnumC51277OpB.EMPTY_LIST);
                num = C0RG.A00;
            }
            this.A07 = num;
            return num;
        }
        char c2 = (char) iA00;
        StringBuilder sb = null;
        while (true) {
            int i3 = this.A04;
            int i4 = i3;
            do {
                int i5 = i4;
                if (i4 < this.A02) {
                    cArr = this.A0A;
                    i4++;
                    this.A04 = i4;
                    c = cArr[i5];
                    if (c == c2) {
                        if (sb == null) {
                            string = A01().A00(cArr, i3, (this.A04 - i3) - 1);
                        } else {
                            sb.append(cArr, i3, (i4 - i3) - 1);
                            string = sb.toString();
                        }
                        this.A08 = string;
                        num = C0RG.A0C;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append(this.A0A, i3, i4 - i3);
                    if (!A07(1)) {
                        str = "Unterminated string";
                        break;
                    }
                }
            } while (c != '\\');
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(cArr, i3, (i4 - i3) - 1);
            str = "Unterminated escape sequence";
            if (this.A04 == this.A02 && !A07(1)) {
                break;
            }
            int i6 = this.A04;
            int i7 = i6 + 1;
            this.A04 = i7;
            char c3 = cArr[i6];
            if (c3 == 'b') {
                c3 = '\b';
            } else if (c3 == 'f') {
                c3 = '\f';
            } else if (c3 == 'n') {
                c3 = '\n';
            } else if (c3 == 'r') {
                c3 = '\r';
            } else if (c3 == 't') {
                c3 = '\t';
            } else if (c3 == 'u') {
                if (i7 + 4 > this.A02 && !A07(4)) {
                    break;
                }
                String strA00 = A01().A00(cArr, this.A04, 4);
                this.A04 += 4;
                c3 = (char) Integer.parseInt(strA00, 16);
            }
            sb.append(c3);
        }
        this.A07 = num;
        return num;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        if (r3 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005f, code lost:
    
        r3 = p000X.AnonymousClass001.A0k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
    
        r3.append(r2, r5, r4);
        r7.A05 += r4;
        r7.A04 += r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String A03() {
        char[] cArr;
        this.A06 = -1;
        int i = 0;
        this.A05 = 0;
        String string = null;
        StringBuilder sbA0k = null;
        loop0: do {
            int i2 = 0;
            while (true) {
                int i3 = this.A04;
                if (i3 + i2 >= this.A02) {
                    cArr = this.A0A;
                    if (i2 >= 1024) {
                        break;
                    }
                    if (!A07(i2 + 1)) {
                        cArr[this.A02] = 0;
                        break loop0;
                    }
                } else {
                    cArr = this.A0A;
                    char c = cArr[i3 + i2];
                    if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ' || c == ',' || c == '(' || c == ')') {
                        break loop0;
                    }
                    i2++;
                }
                this.A05 += i;
                this.A04 += i;
                return string;
            }
            i = i2;
            if (sbA0k == null) {
                this.A06 = this.A04;
            } else {
                sbA0k.append(cArr, this.A04, i);
                string = sbA0k.toString();
            }
            this.A05 += i;
            this.A04 += i;
            return string;
        } while (A07(1));
        sbA0k.append(cArr, this.A04, i);
        string = sbA0k.toString();
        this.A05 += i;
        this.A04 += i;
        return string;
    }

    public static void A04(C51272Op6 c51272Op6) {
        c51272Op6.A0B();
        c51272Op6.A07 = null;
        c51272Op6.A08 = null;
    }

    public static void A05(C51272Op6 c51272Op6, Integer num) {
        c51272Op6.A0B();
        if (c51272Op6.A07 != num) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0x("Expected ", QAR.A00(num), " but was ", QAR.A00(c51272Op6.A0B())));
        }
        A04(c51272Op6);
    }

    private void A06(String str) throws IOException {
        int i;
        int i2 = this.A01;
        int i3 = 0;
        while (true) {
            i = this.A04;
            if (i3 >= i) {
                break;
            }
            if (this.A0A[i3] == '\n') {
                i2++;
            }
            i3++;
        }
        int i4 = this.A00;
        for (int i5 = 0; i5 < i; i5++) {
            i4++;
            if (this.A0A[i5] == '\n') {
                i4 = 1;
            }
        }
        throw AnonymousClass001.A0H(AbstractC10760Rg.A0r(str, " at line ", " column ", i2, i4));
    }

    private boolean A07(int i) throws IOException {
        int i2;
        int i3;
        int i4 = 0;
        while (true) {
            i2 = this.A04;
            if (i4 >= i2) {
                break;
            }
            if (this.A0A[i4] == '\n') {
                this.A01++;
                this.A00 = 1;
            } else {
                this.A00++;
            }
            i4++;
        }
        int i5 = this.A02;
        if (i5 != i2) {
            int i6 = i5 - i2;
            this.A02 = i6;
            char[] cArr = this.A0A;
            System.arraycopy(cArr, i2, cArr, 0, i6);
        } else {
            this.A02 = 0;
        }
        this.A04 = 0;
        do {
            Reader reader = this.A0B;
            char[] cArr2 = this.A0A;
            int i7 = this.A02;
            int i8 = reader.read(cArr2, i7, 1024 - i7);
            if (i8 == -1) {
                return false;
            }
            i3 = this.A02 + i8;
            this.A02 = i3;
            if (this.A01 == 1 && this.A00 == 1 && i3 > 0 && cArr2[0] == '\ufeff') {
                this.A04++;
                this.A00 = 0;
            }
        } while (i3 < i);
        return true;
    }

    @NeverInline
    public double A08() throws NumberFormatException {
        A0B();
        Integer num = this.A07;
        if (num != C0RG.A0C && num != C0RG.A0N) {
            throw C18O.A0W("Expected a double but was ", QAR.A00(num));
        }
        this.A03++;
        double d = Double.parseDouble(this.A08);
        A04(this);
        return d;
    }

    public int A09() throws NumberFormatException {
        int i;
        A0B();
        Integer num = this.A07;
        if (num != C0RG.A0C && num != C0RG.A0N) {
            throw C18O.A0W("Expected an int but was ", QAR.A00(num));
        }
        try {
            i = Integer.parseInt(this.A08);
        } catch (NumberFormatException unused) {
            String str = this.A08;
            double d = Double.parseDouble(str);
            i = (int) d;
            if (i != d) {
                throw AbstractC50863Ofy.A0k(str);
            }
        }
        this.A03++;
        A04(this);
        return i;
    }

    public long A0A() throws NumberFormatException {
        long j;
        A0B();
        Integer num = this.A07;
        if (num != C0RG.A0C && num != C0RG.A0N) {
            throw C18O.A0W("Expected a long but was ", QAR.A00(num));
        }
        try {
            j = Long.parseLong(this.A08);
        } catch (NumberFormatException unused) {
            String str = this.A08;
            double d = Double.parseDouble(str);
            j = (long) d;
            if (j != d) {
                throw AbstractC50863Ofy.A0k(str);
            }
        }
        this.A03++;
        A04(this);
        return j;
    }

    public Integer A0B() {
        Integer num;
        Integer num2 = this.A07;
        if (num2 != null) {
            return num2;
        }
        List list = this.A09;
        int iOrdinal = ((EnumC51277OpB) list.get(list.size() - 1)).ordinal();
        if (iOrdinal != 2) {
            if (iOrdinal == 0) {
                list.set(list.size() - 1, EnumC51277OpB.NONEMPTY_LIST);
                if (A00() != 41) {
                    this.A04--;
                    this.A08 = A03();
                    if (this.A05 == 0) {
                        A06("Expected literal value");
                        throw C0RU.createAndThrow();
                    }
                    this.A08 = A01().A00(this.A0A, this.A06, this.A05);
                    num = C0RG.A0C;
                }
                this.A07 = num;
                return num;
            }
            if (iOrdinal != 1) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw new AssertionError();
                    }
                    throw AnonymousClass001.A0P("SExpReader is closed");
                }
                try {
                    return A02();
                } catch (EOFException unused) {
                    Integer num3 = C0RG.A0u;
                    this.A07 = num3;
                    return num3;
                }
            }
            if (A00() != 41) {
                this.A04--;
            }
            list.remove(list.size() - 1);
            num = C0RG.A01;
            this.A07 = num;
            return num;
        }
        list.set(list.size() - 1, EnumC51277OpB.NONEMPTY_DOCUMENT);
        return A02();
    }

    public String A0C() {
        A0B();
        Integer num = this.A07;
        if (num != C0RG.A0C && num != C0RG.A0N) {
            throw C18O.A0W("Expected a string but was ", QAR.A00(A0B()));
        }
        this.A03++;
        String str = this.A08;
        A04(this);
        return str;
    }

    public boolean A0D() {
        A0B();
        Integer num = this.A07;
        if (num != C0RG.A0Y) {
            throw C18O.A0W("Expected a boolean but was ", QAR.A00(num));
        }
        this.A03++;
        boolean z = this.A08 == "true";
        A04(this);
        return z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.A08 = null;
        this.A07 = null;
        List list = this.A09;
        list.clear();
        list.add(EnumC51277OpB.CLOSED);
        this.A0B.close();
    }

    public String toString() {
        StringBuilder sbA0p = AbstractC50866Og1.A0p(this);
        sbA0p.append(" near ");
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = this.A04;
        int iMin = Math.min(i, 20);
        char[] cArr = this.A0A;
        sbA0k.append(cArr, i - iMin, iMin);
        int i2 = this.A02;
        int i3 = this.A04;
        sbA0k.append(cArr, i3, Math.min(i2 - i3, 20));
        return AnonymousClass001.A0b(sbA0k, sbA0p);
    }
}
