package com.google.gson.stream;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53806Qbd;
import p000X.AbstractC76803hP;
import p000X.AbstractC83773um;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C179858ct;
import p000X.C51991PRg;
import p000X.C52131Pcf;

/* loaded from: classes10.dex */
public class JsonReader implements Closeable {
    public int A04;
    public long A07;
    public int[] A09;
    public String A0A;
    public int[] A0B;
    public String[] A0C;
    public final Reader A0E;
    public boolean A08 = false;
    public final char[] A0D = new char[1024];
    public int A05 = 0;
    public int A00 = 0;
    public int A01 = 0;
    public int A02 = 0;
    public int A03 = 0;
    public int A06 = 1;

    public JsonReader(Reader reader) {
        int[] iArr = new int[32];
        this.A0B = iArr;
        iArr[0] = 6;
        this.A0C = new String[32];
        this.A09 = new int[32];
        AbstractC83773um.A00(reader, "in == null");
        this.A0E = reader;
    }

    private char A04() throws C52131Pcf {
        int i;
        int i2;
        if (this.A05 != this.A00 || A0F(1)) {
            char[] cArr = this.A0D;
            int i3 = this.A05;
            int i4 = i3 + 1;
            this.A05 = i4;
            char c = cArr[i3];
            if (c == '\n') {
                this.A01++;
                this.A02 = i4;
                return c;
            }
            if (c == '\"' || c == '\'' || c == '/' || c == '\\') {
                return c;
            }
            if (c == 'b') {
                return '\b';
            }
            if (c == 'f') {
                return '\f';
            }
            if (c == 'n') {
                return '\n';
            }
            if (c == 'r') {
                return '\r';
            }
            if (c == 't') {
                return '\t';
            }
            if (c == 'u') {
                if (i4 + 4 <= this.A00 || A0F(4)) {
                    int i5 = this.A05;
                    int i6 = i5 + 4;
                    char c2 = 0;
                    while (i5 < i6) {
                        char c3 = cArr[i5];
                        char c4 = (char) (c2 << 4);
                        if (c3 >= '0') {
                            if (c3 <= '9') {
                                i2 = c3 - '0';
                            } else if (c3 >= 'a') {
                                if (c3 <= 'f') {
                                    i = c3 - 'a';
                                    i2 = i + 10;
                                }
                            } else if (c3 >= 'A' && c3 <= 'F') {
                                i = c3 - 'A';
                                i2 = i + 10;
                            }
                            c2 = (char) (c4 + i2);
                            i5++;
                        }
                        throw AbstractC50863Ofy.A0k(AbstractC10760Rg.A0Z("\\u", AbstractC76803hP.A0J(cArr, i5, 4)));
                    }
                    this.A05 = i6;
                    return c2;
                }
                A0D("Unterminated escape sequence");
            } else {
                A0D("Invalid escape sequence");
            }
        } else {
            A0D("Unterminated escape sequence");
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:204:0x0039, code lost:
    
        if (r5 != '/') goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x003b, code lost:
    
        r7.A05 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x003e, code lost:
    
        if (r4 != r6) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0040, code lost:
    
        r7.A05 = r4 - 1;
        r1 = A0F(2);
        r4 = r7.A05 + 1;
        r7.A05 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x004e, code lost:
    
        if (r1 != false) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0050, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0051, code lost:
    
        A09();
        r1 = r3[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0058, code lost:
    
        if (r1 == '*') goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x005a, code lost:
    
        if (r1 != '/') goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x005c, code lost:
    
        r7.A05 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0061, code lost:
    
        r1 = r4 + 1;
        r7.A05 = r1;
        r4 = "*\/".length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x006b, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x006f, code lost:
    
        if ((r1 + r4) <= r7.A00) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0075, code lost:
    
        if (A0F(r4) != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0077, code lost:
    
        A0D("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0080, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0081, code lost:
    
        r2 = r7.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0087, code lost:
    
        if (r3[r2] != '\n') goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0089, code lost:
    
        r7.A01++;
        r7.A02 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0093, code lost:
    
        r1 = r7.A05 + 1;
        r7.A05 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x009a, code lost:
    
        r0 = r7.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x009c, code lost:
    
        if (r6 >= r4) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x00a5, code lost:
    
        if (r3[r0 + r6] != "*\/".charAt(r6)) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x00a7, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x00ae, code lost:
    
        r7.A05 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x00b2, code lost:
    
        if (r5 != '#') goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00b4, code lost:
    
        A09();
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x00bc, code lost:
    
        if (r7.A05 < r7.A00) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x00c2, code lost:
    
        if (A0F(1) == false) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x00c4, code lost:
    
        r0 = r7.A05;
        r2 = r0 + 1;
        r7.A05 = r2;
        r1 = r3[r0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x00ce, code lost:
    
        if (r1 != '\n') goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x00d0, code lost:
    
        r7.A01++;
        r7.A02 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x00dc, code lost:
    
        if (r1 != '\r') goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:?, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A05(boolean z) throws IOException {
        int i;
        char[] cArr = this.A0D;
        while (true) {
            int i2 = this.A05;
            while (true) {
                int i3 = this.A00;
                while (true) {
                    if (i2 == i3) {
                        this.A05 = i2;
                        if (!A0F(1)) {
                            if (z) {
                                throw new EOFException(AbstractC10760Rg.A0Z("End of input", A0N()));
                            }
                            return -1;
                        }
                        i2 = this.A05;
                        i3 = this.A00;
                    }
                    int i4 = i2 + 1;
                    char c = cArr[i2];
                    if (c != '\n') {
                        if (c != ' ' && c != '\r' && c != '\t') {
                            break;
                        }
                    } else {
                        this.A01++;
                        this.A02 = i4;
                    }
                    i2 = i4;
                }
                i2 = i + 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x0059, code lost:
    
        A09();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:180:0x0044. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String A06() throws C52131Pcf {
        char[] cArr;
        String string;
        StringBuilder sbA0l = null;
        int i = 0;
        do {
            int i2 = 0;
            while (true) {
                int i3 = this.A05;
                if (i3 + i2 < this.A00) {
                    cArr = this.A0D;
                    char c = cArr[i3 + i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    cArr = this.A0D;
                    if (i2 >= 1024) {
                        if (sbA0l == null) {
                            sbA0l = AnonymousClass001.A0l(Math.max(i2, 16));
                        }
                        sbA0l.append(cArr, i3, i2);
                        this.A05 += i2;
                    } else if (A0F(i2 + 1)) {
                    }
                }
                this.A05 += i;
                return string;
            }
            i = i2;
            if (sbA0l == null) {
                string = AbstractC76803hP.A0J(cArr, this.A05, i2);
            } else {
                sbA0l.append(cArr, this.A05, i);
                string = sbA0l.toString();
            }
            this.A05 += i;
            return string;
        } while (A0F(1));
        sbA0l.append(cArr, this.A05, i);
        string = sbA0l.toString();
        this.A05 += i;
        return string;
    }

    private String A07(char c) throws C52131Pcf {
        char[] cArr = this.A0D;
        StringBuilder sbA0l = null;
        while (true) {
            int i = this.A05;
            int i2 = this.A00;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c2 = cArr[i];
                    if (c2 == c) {
                        this.A05 = i3;
                        int i4 = (i3 - i) - 1;
                        if (sbA0l == null) {
                            return AbstractC76803hP.A0J(cArr, i, i4);
                        }
                        sbA0l.append(cArr, i, i4);
                        return sbA0l.toString();
                    }
                    if (c2 == '\\') {
                        this.A05 = i3;
                        int i5 = (i3 - i) - 1;
                        if (sbA0l == null) {
                            sbA0l = AnonymousClass001.A0l(Math.max((i5 + 1) * 2, 16));
                        }
                        sbA0l.append(cArr, i, i5);
                        sbA0l.append(A04());
                    } else {
                        if (c2 == '\n') {
                            this.A01++;
                            this.A02 = i3;
                        }
                        i = i3;
                    }
                } else {
                    if (sbA0l == null) {
                        sbA0l = AnonymousClass001.A0l(Math.max((i - i) * 2, 16));
                    }
                    sbA0l.append(cArr, i, i - i);
                    this.A05 = i;
                    if (!A0F(1)) {
                        A0D("Unterminated string");
                        throw C0RU.createAndThrow();
                    }
                }
            }
        }
    }

    private String A08(boolean z) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('$');
        int i = 0;
        while (true) {
            int i2 = this.A06;
            if (i >= i2) {
                return sbA0k.toString();
            }
            int i3 = this.A0B[i];
            if (i3 == 1 || i3 == 2) {
                int i4 = this.A09[i];
                if (z && i4 > 0 && i == i2 - 1) {
                    i4--;
                }
                sbA0k.append('[');
                sbA0k.append(i4);
                sbA0k.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sbA0k.append('.');
                String str = this.A0C[i];
                if (str != null) {
                    sbA0k.append(str);
                }
            }
            i++;
        }
    }

    private void A09() throws C52131Pcf {
        if (this.A08) {
            return;
        }
        A0D(AbstractC93724aA.A00(906));
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x0053, code lost:
    
        A09();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0A() throws C52131Pcf {
        int i;
        do {
            int i2 = 0;
            while (true) {
                i = this.A05;
                int i3 = i + i2;
                if (i3 < this.A00) {
                    char c = this.A0D[i + i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    this.A05 = i3;
                }
            }
            this.A05 = i + i2;
            return;
        } while (A0F(1));
    }

    private void A0B(char c) throws C52131Pcf {
        char[] cArr = this.A0D;
        while (true) {
            int i = this.A05;
            int i2 = this.A00;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c2 = cArr[i];
                    if (c2 == c) {
                        this.A05 = i3;
                        return;
                    }
                    if (c2 == '\\') {
                        this.A05 = i3;
                        A04();
                        break;
                    } else {
                        if (c2 == '\n') {
                            this.A01++;
                            this.A02 = i3;
                        }
                        i = i3;
                    }
                } else {
                    this.A05 = i;
                    if (!A0F(1)) {
                        A0D("Unterminated string");
                        throw C0RU.createAndThrow();
                    }
                }
            }
        }
    }

    private void A0C(int i) {
        int i2 = this.A06;
        int[] iArr = this.A0B;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.A0B = Arrays.copyOf(iArr, i3);
            this.A09 = Arrays.copyOf(this.A09, i3);
            this.A0C = (String[]) Arrays.copyOf(this.A0C, i3);
        }
        int[] iArr2 = this.A0B;
        int i4 = this.A06;
        this.A06 = i4 + 1;
        iArr2[i4] = i;
    }

    private void A0D(String str) throws C52131Pcf {
        throw new C52131Pcf(AbstractC10760Rg.A0Z(str, A0N()));
    }

    private boolean A0E(char c) throws C52131Pcf {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        A09();
        return false;
    }

    private boolean A0F(int i) throws IOException {
        int i2;
        char[] cArr = this.A0D;
        int i3 = this.A02;
        int i4 = this.A05;
        this.A02 = i3 - i4;
        int i5 = this.A00;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.A00 = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.A00 = 0;
        }
        this.A05 = 0;
        do {
            Reader reader = this.A0E;
            int i7 = this.A00;
            int i8 = reader.read(cArr, i7, 1024 - i7);
            if (i8 == -1) {
                return false;
            }
            i2 = this.A00 + i8;
            this.A00 = i2;
            if (this.A01 == 0 && this.A02 == 0 && i2 > 0 && cArr[0] == '\ufeff') {
                this.A05++;
                this.A02 = 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public double A0G() throws C52131Pcf, NumberFormatException {
        char c;
        String strA07;
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            Integer numA0K = c51991PRg.A0K();
            Integer num = C0RG.A0u;
            if (numA0K != num && numA0K != C0RG.A0j) {
                throw AbstractC53806Qbd.A00(c51991PRg, numA0K, AbstractC53806Qbd.A02(num));
            }
            double asDouble = ((JsonElement) AbstractC50863Ofy.A0m(c51991PRg)).getAsDouble();
            if (c51991PRg.A08 || !(Double.isNaN(asDouble) || Double.isInfinite(asDouble))) {
                C51991PRg.A00(c51991PRg);
                AbstractC50865Og0.A1Q(c51991PRg);
                return asDouble;
            }
            StringBuilder sbA0n = AnonymousClass001.A0n(AbstractC165597oP.A00(64));
            sbA0n.append(asDouble);
            throw new C52131Pcf(sbA0n.toString());
        }
        int iA0A = AbstractC50864Ofz.A0A(this);
        if (iA0A == 15) {
            AbstractC50865Og0.A1R(this);
            return this.A07;
        }
        if (iA0A == 16) {
            this.A0A = AbstractC76803hP.A0J(this.A0D, this.A05, this.A04);
            this.A05 += this.A04;
        } else {
            if (iA0A == 8) {
                c = '\'';
            } else if (iA0A == 9) {
                c = '\"';
            } else if (iA0A == 10) {
                strA07 = A06();
                this.A0A = strA07;
            } else if (iA0A != 11) {
                throw AbstractC53806Qbd.A01(this, "Expected a double but was ");
            }
            strA07 = A07(c);
            this.A0A = strA07;
        }
        this.A03 = 11;
        double d = Double.parseDouble(this.A0A);
        if (this.A08 || !(Double.isNaN(d) || Double.isInfinite(d))) {
            this.A0A = null;
            AbstractC50865Og0.A1R(this);
            return d;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC165597oP.A00(64));
        sbA0k.append(d);
        throw new C52131Pcf(AnonymousClass001.A0e(A0N(), sbA0k));
    }

    /* JADX WARN: Code restructure failed: missing block: B:641:0x021b, code lost:
    
        if (r12 == 1) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:649:0x0235, code lost:
    
        if (A0E(r0) != false) goto L689;
     */
    /* JADX WARN: Code restructure failed: missing block: B:650:0x0237, code lost:
    
        if (r10 != 2) goto L664;
     */
    /* JADX WARN: Code restructure failed: missing block: B:651:0x0239, code lost:
    
        if (r20 == false) goto L666;
     */
    /* JADX WARN: Code restructure failed: missing block: B:653:0x023f, code lost:
    
        if (r2 != Long.MIN_VALUE) goto L655;
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:0x0241, code lost:
    
        if (r19 == false) goto L666;
     */
    /* JADX WARN: Code restructure failed: missing block: B:656:0x0247, code lost:
    
        if (r2 != 0) goto L662;
     */
    /* JADX WARN: Code restructure failed: missing block: B:657:0x0249, code lost:
    
        if (r19 != false) goto L666;
     */
    /* JADX WARN: Code restructure failed: missing block: B:658:0x024b, code lost:
    
        r2 = -r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:659:0x024c, code lost:
    
        r21.A07 = r2;
        r21.A05 += r11;
        r7 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:662:0x0258, code lost:
    
        if (r19 == false) goto L658;
     */
    /* JADX WARN: Code restructure failed: missing block: B:664:0x025b, code lost:
    
        if (r10 == 4) goto L666;
     */
    /* JADX WARN: Code restructure failed: missing block: B:665:0x025d, code lost:
    
        if (r10 != 7) goto L689;
     */
    /* JADX WARN: Code restructure failed: missing block: B:666:0x025f, code lost:
    
        r21.A04 = r11;
        r7 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:684:0x02a2, code lost:
    
        if (r12 != 5) goto L685;
     */
    /* JADX WARN: Removed duplicated region for block: B:525:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A0H() throws IOException {
        String strA00;
        int iA05;
        int i;
        String str;
        String str2;
        int i2;
        char c;
        char c2;
        int[] iArr = this.A0B;
        int i3 = this.A06;
        int i4 = iArr[i3 - 1];
        int i5 = 8;
        int i6 = 7;
        if (i4 != 1) {
            if (i4 == 2) {
                int iA052 = A05(true);
                if (iA052 != 44) {
                    if (iA052 != 59) {
                        if (iA052 != 93) {
                            i = 903;
                            strA00 = AbstractC93724aA.A00(i);
                        }
                        this.A03 = 4;
                        return 4;
                    }
                    A09();
                }
            } else {
                if (i4 == 3 || i4 == 5) {
                    iArr[i3 - 1] = 4;
                    if (i4 == 5 && (iA05 = A05(true)) != 44) {
                        if (iA05 != 59) {
                            if (iA05 != 125) {
                                i = 904;
                                strA00 = AbstractC93724aA.A00(i);
                            }
                            this.A03 = 2;
                            return 2;
                        }
                        A09();
                    }
                    int iA053 = A05(true);
                    if (iA053 == 34) {
                        i5 = 13;
                    } else if (iA053 != 39) {
                        strA00 = AbstractC93724aA.A00(672);
                        if (iA053 != 125) {
                            A09();
                            this.A05--;
                            if (A0E((char) iA053)) {
                                i5 = 14;
                            }
                        }
                    } else {
                        A09();
                        i5 = 12;
                    }
                    this.A03 = i5;
                    return i5;
                }
                if (i4 == 4) {
                    iArr[i3 - 1] = 5;
                    int iA054 = A05(true);
                    if (iA054 != 58) {
                        if (iA054 == 61) {
                            A09();
                            if (this.A05 < this.A00 || A0F(1)) {
                                char[] cArr = this.A0D;
                                int i7 = this.A05;
                                if (cArr[i7] == '>') {
                                    this.A05 = i7 + 1;
                                }
                            }
                        } else {
                            i = 666;
                            strA00 = AbstractC93724aA.A00(i);
                        }
                    }
                } else if (i4 == 6) {
                    if (this.A08) {
                        A05(true);
                        int i8 = this.A05 - 1;
                        this.A05 = i8;
                        if (i8 + 5 <= this.A00 || A0F(5)) {
                            int i9 = this.A05;
                            char[] cArr2 = this.A0D;
                            if (cArr2[i9] == ')' && cArr2[i9 + 1] == ']' && cArr2[i9 + 2] == '}' && cArr2[i9 + 3] == '\'' && cArr2[i9 + 4] == '\n') {
                                this.A05 = i9 + 5;
                            }
                        }
                    }
                    this.A0B[this.A06 - 1] = 7;
                } else if (i4 == 7) {
                    if (A05(false) == -1) {
                        i5 = 17;
                        this.A03 = i5;
                        return i5;
                    }
                    A09();
                    this.A05--;
                } else if (i4 == 8) {
                    throw AnonymousClass001.A0P("JsonReader is closed");
                }
            }
            A0D(strA00);
            throw C0RU.createAndThrow();
        }
        iArr[i3 - 1] = 2;
        int iA055 = A05(true);
        if (iA055 == 34) {
            i5 = 9;
        } else {
            if (iA055 != 39) {
                if (iA055 == 44 || iA055 == 59) {
                    if (i4 == 1 || i4 == 2) {
                        A09();
                        this.A05--;
                        this.A03 = i6;
                        return i6;
                    }
                    i = 887;
                    strA00 = AbstractC93724aA.A00(i);
                } else {
                    if (iA055 == 91) {
                        this.A03 = 3;
                        return 3;
                    }
                    if (iA055 != 93) {
                        if (iA055 == 123) {
                            this.A03 = 1;
                            return 1;
                        }
                        int i10 = this.A05 - 1;
                        this.A05 = i10;
                        char[] cArr3 = this.A0D;
                        char c3 = cArr3[i10];
                        if (c3 == 't' || c3 == 'T') {
                            str = "true";
                            str2 = "TRUE";
                            i2 = 5;
                        } else if (c3 == 'f' || c3 == 'F') {
                            str = "false";
                            str2 = "FALSE";
                            i2 = 6;
                        } else {
                            if (c3 == 'n' || c3 == 'N') {
                                str = StrictModeDI.empty;
                                str2 = "NULL";
                                i2 = 7;
                            }
                            int i11 = this.A05;
                            int i12 = this.A00;
                            int i13 = 0;
                            char c4 = 0;
                            boolean z = true;
                            long j = 0;
                            boolean z2 = false;
                            while (true) {
                                if (i11 + i13 == i12) {
                                    if (i13 != 1024) {
                                        if (!A0F(i13 + 1)) {
                                            break;
                                        }
                                        i11 = this.A05;
                                        i12 = this.A00;
                                        c2 = cArr3[i11 + i13];
                                        if (c2 == '+') {
                                        }
                                    } else {
                                        break;
                                    }
                                } else {
                                    c2 = cArr3[i11 + i13];
                                    if (c2 == '+') {
                                        if (c4 != 5) {
                                            break;
                                        }
                                        c4 = 6;
                                        i13++;
                                    } else if (c2 != 'E' && c2 != 'e') {
                                        if (c2 != '-') {
                                            if (c2 == '.') {
                                                if (c4 != 2) {
                                                    break;
                                                }
                                                c4 = 3;
                                            } else {
                                                if (c2 < '0' || c2 > '9') {
                                                    break;
                                                }
                                                if (c4 == 1 || c4 == 0) {
                                                    j = -(c2 - '0');
                                                    c4 = 2;
                                                } else if (c4 == 2) {
                                                    if (j == 0) {
                                                        break;
                                                    }
                                                    long j2 = (10 * j) - (c2 - '0');
                                                    z &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                                    j = j2;
                                                } else if (c4 == 3) {
                                                    c4 = 4;
                                                } else if (c4 == 5 || c4 == 6) {
                                                    c4 = 7;
                                                }
                                            }
                                        } else if (c4 == 0) {
                                            c4 = 1;
                                            z2 = true;
                                        }
                                        i13++;
                                    } else {
                                        if (c4 != 2 && c4 != 4) {
                                            break;
                                        }
                                        c4 = 5;
                                        i13++;
                                    }
                                }
                            }
                            if (A0E(cArr3[this.A05])) {
                                A09();
                                i5 = 10;
                            } else {
                                i = 673;
                                strA00 = AbstractC93724aA.A00(i);
                            }
                        }
                        int length = str.length();
                        int i14 = 1;
                        while (true) {
                            int i15 = this.A05;
                            if (i14 < length) {
                                if ((i15 + i14 >= this.A00 && !A0F(i14 + 1)) || ((c = cArr3[this.A05 + i14]) != str.charAt(i14) && c != str2.charAt(i14))) {
                                    break;
                                }
                                i14++;
                            } else if ((i15 + length >= this.A00 && !A0F(length + 1)) || !A0E(cArr3[this.A05 + length])) {
                                this.A05 += length;
                                this.A03 = i2;
                                return i2;
                            }
                        }
                    }
                }
                A0D(strA00);
                throw C0RU.createAndThrow();
            }
            A09();
        }
        this.A03 = i5;
        return i5;
    }

    public int A0I() throws C52131Pcf, NumberFormatException {
        char c;
        String strA07;
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            Integer numA0K = c51991PRg.A0K();
            Integer num = C0RG.A0u;
            if (numA0K != num && numA0K != C0RG.A0j) {
                throw AbstractC53806Qbd.A00(c51991PRg, numA0K, AbstractC53806Qbd.A02(num));
            }
            int asInt = ((JsonElement) AbstractC50863Ofy.A0m(c51991PRg)).getAsInt();
            C51991PRg.A00(c51991PRg);
            AbstractC50865Og0.A1Q(c51991PRg);
            return asInt;
        }
        int iA0A = AbstractC50864Ofz.A0A(this);
        if (iA0A == 15) {
            long j = this.A07;
            int i = (int) j;
            if (j != i) {
                throw AbstractC50863Ofy.A0k(AbstractC10760Rg.A0X("Expected an int but was ", j, A0N()));
            }
            AbstractC50865Og0.A1R(this);
            return i;
        }
        if (iA0A == 16) {
            strA07 = AbstractC76803hP.A0J(this.A0D, this.A05, this.A04);
            this.A0A = strA07;
            this.A05 += this.A04;
        } else {
            try {
                if (iA0A == 8) {
                    c = '\'';
                } else {
                    if (iA0A != 9) {
                        if (iA0A != 10) {
                            throw AbstractC53806Qbd.A01(this, "Expected an int but was ");
                        }
                        strA07 = A06();
                        this.A0A = strA07;
                        int i2 = Integer.parseInt(strA07);
                        AbstractC50865Og0.A1R(this);
                        return i2;
                    }
                    c = '\"';
                }
                int i22 = Integer.parseInt(strA07);
                AbstractC50865Og0.A1R(this);
                return i22;
            } catch (NumberFormatException unused) {
            }
            strA07 = A07(c);
            this.A0A = strA07;
        }
        this.A03 = 11;
        double d = Double.parseDouble(strA07);
        int i3 = (int) d;
        if (i3 != d) {
            throw AbstractC50863Ofy.A0k(AbstractC10760Rg.A0k("Expected an int but was ", strA07, A0N()));
        }
        this.A0A = null;
        AbstractC50865Og0.A1R(this);
        return i3;
    }

    public long A0J() throws C52131Pcf, NumberFormatException {
        char c;
        String strA07;
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            Integer numA0K = c51991PRg.A0K();
            Integer num = C0RG.A0u;
            if (numA0K != num && numA0K != C0RG.A0j) {
                throw AbstractC53806Qbd.A00(c51991PRg, numA0K, AbstractC53806Qbd.A02(num));
            }
            long asLong = ((JsonElement) AbstractC50863Ofy.A0m(c51991PRg)).getAsLong();
            C51991PRg.A00(c51991PRg);
            AbstractC50865Og0.A1Q(c51991PRg);
            return asLong;
        }
        int iA0A = AbstractC50864Ofz.A0A(this);
        if (iA0A == 15) {
            AbstractC50865Og0.A1R(this);
            return this.A07;
        }
        if (iA0A == 16) {
            strA07 = AbstractC76803hP.A0J(this.A0D, this.A05, this.A04);
            this.A0A = strA07;
            this.A05 += this.A04;
        } else {
            try {
                if (iA0A == 8) {
                    c = '\'';
                } else {
                    if (iA0A != 9) {
                        if (iA0A != 10) {
                            throw AbstractC53806Qbd.A01(this, "Expected a long but was ");
                        }
                        strA07 = A06();
                        this.A0A = strA07;
                        long j = Long.parseLong(strA07);
                        AbstractC50865Og0.A1R(this);
                        return j;
                    }
                    c = '\"';
                }
                long j2 = Long.parseLong(strA07);
                AbstractC50865Og0.A1R(this);
                return j2;
            } catch (NumberFormatException unused) {
            }
            strA07 = A07(c);
            this.A0A = strA07;
        }
        this.A03 = 11;
        double d = Double.parseDouble(strA07);
        long j3 = (long) d;
        if (j3 != d) {
            throw AbstractC50863Ofy.A0k(AbstractC10760Rg.A0k("Expected a long but was ", strA07, A0N()));
        }
        this.A0A = null;
        AbstractC50865Og0.A1R(this);
        return j3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0088, code lost:
    
        if (r1 != false) goto L160;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer A0K() throws C52131Pcf {
        if (!(this instanceof C51991PRg)) {
            switch (AbstractC50864Ofz.A0A(this)) {
                case 1:
                    return C0RG.A0C;
                case 2:
                    return C0RG.A0N;
                case 3:
                    return C0RG.A00;
                case 4:
                    return C0RG.A01;
                case 5:
                case 6:
                    return C0RG.A15;
                case 7:
                    return C0RG.A1G;
                case 8:
                case 9:
                case 10:
                case 11:
                default:
                    return C0RG.A0j;
                case 12:
                case 13:
                case 14:
                    return C0RG.A0Y;
                case 15:
                case 16:
                    return C0RG.A0u;
                case 17:
                    return C0RG.A1O;
            }
        }
        C51991PRg c51991PRg = (C51991PRg) this;
        int i = c51991PRg.A00;
        if (i != 0) {
            Object[] objArr = c51991PRg.A02;
            Object obj = objArr[i - 1];
            if (!(obj instanceof Iterator)) {
                if (!(obj instanceof JsonObject)) {
                    if (!(obj instanceof JsonArray)) {
                        if (!(obj instanceof JsonPrimitive)) {
                            if (!(obj instanceof C179858ct)) {
                                if (obj == C51991PRg.A04) {
                                    throw AnonymousClass001.A0P("JsonReader is closed");
                                }
                                throw new C52131Pcf(AbstractC10760Rg.A0k("Custom JsonElement subclass ", AnonymousClass001.A0Y(obj), AnonymousClass000.A00(22)));
                            }
                            return C0RG.A1G;
                        }
                        Object obj2 = ((JsonPrimitive) obj).value;
                        if (!(obj2 instanceof String)) {
                            if (!(obj2 instanceof Boolean)) {
                                if (!(obj2 instanceof Number)) {
                                    throw new AssertionError();
                                }
                                return C0RG.A0u;
                            }
                            return C0RG.A15;
                        }
                        return C0RG.A0j;
                    }
                    return C0RG.A00;
                }
                return C0RG.A0C;
            }
            boolean z = objArr[i - 2] instanceof JsonObject;
            Iterator it = (Iterator) obj;
            if (it.hasNext()) {
                if (!z) {
                    C51991PRg.A03(c51991PRg, it.next());
                    return c51991PRg.A0K();
                }
                return C0RG.A0Y;
            }
        }
        return C0RG.A1O;
    }

    public String A0L() {
        return this instanceof C51991PRg ? C51991PRg.A01((C51991PRg) this, false) : A08(false);
    }

    public String A0M() {
        return this instanceof C51991PRg ? C51991PRg.A01((C51991PRg) this, true) : A08(true);
    }

    public String A0N() {
        int i = this.A01 + 1;
        int i2 = (this.A05 - this.A02) + 1;
        String strA0L = A0L();
        StringBuilder sbA0n = AnonymousClass001.A0n(" at line ");
        sbA0n.append(i);
        sbA0n.append(" column ");
        sbA0n.append(i2);
        sbA0n.append(" path ");
        return AnonymousClass001.A0e(strA0L, sbA0n);
    }

    public String A0O() throws C52131Pcf {
        char c;
        String strA07;
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            C51991PRg.A02(c51991PRg, C0RG.A0Y);
            Map.Entry entryA13 = AnonymousClass001.A13((Iterator) AbstractC50863Ofy.A0m(c51991PRg));
            String strA0j = AnonymousClass001.A0j(entryA13);
            c51991PRg.A03[c51991PRg.A00 - 1] = strA0j;
            C51991PRg.A03(c51991PRg, entryA13.getValue());
            return strA0j;
        }
        int iA0A = AbstractC50864Ofz.A0A(this);
        if (iA0A == 14) {
            strA07 = A06();
        } else {
            if (iA0A == 12) {
                c = '\'';
            } else {
                if (iA0A != 13) {
                    throw AbstractC53806Qbd.A01(this, AbstractC93724aA.A00(246));
                }
                c = '\"';
            }
            strA07 = A07(c);
        }
        this.A03 = 0;
        this.A0C[this.A06 - 1] = strA07;
        return strA07;
    }

    public String A0P() throws C52131Pcf {
        String strA0J;
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            Integer numA0K = c51991PRg.A0K();
            Integer num = C0RG.A0j;
            if (numA0K != num && numA0K != C0RG.A0u) {
                throw AbstractC53806Qbd.A00(c51991PRg, numA0K, AbstractC53806Qbd.A02(num));
            }
            String asString = ((JsonElement) C51991PRg.A00(c51991PRg)).getAsString();
            AbstractC50865Og0.A1Q(c51991PRg);
            return asString;
        }
        int iA0A = AbstractC50864Ofz.A0A(this);
        if (iA0A == 10) {
            strA0J = A06();
        } else if (iA0A == 8) {
            strA0J = A07('\'');
        } else if (iA0A == 9) {
            strA0J = A07('\"');
        } else if (iA0A == 11) {
            strA0J = this.A0A;
            this.A0A = null;
        } else if (iA0A == 15) {
            strA0J = Long.toString(this.A07);
        } else {
            if (iA0A != 16) {
                throw AbstractC53806Qbd.A01(this, "Expected a string but was ");
            }
            strA0J = AbstractC76803hP.A0J(this.A0D, this.A05, this.A04);
            this.A05 += this.A04;
        }
        AbstractC50865Og0.A1R(this);
        return strA0J;
    }

    public void A0Q() {
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            C51991PRg.A02(c51991PRg, C0RG.A00);
            C51991PRg.A03(c51991PRg, ((JsonArray) AbstractC50863Ofy.A0m(c51991PRg)).iterator());
            c51991PRg.A01[c51991PRg.A00 - 1] = 0;
            return;
        }
        if (AbstractC50864Ofz.A0A(this) != 3) {
            throw AbstractC53806Qbd.A01(this, AbstractC93724aA.A00(667));
        }
        A0C(1);
        this.A09[this.A06 - 1] = 0;
        this.A03 = 0;
    }

    public void A0R() {
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            C51991PRg.A02(c51991PRg, C0RG.A0C);
            C51991PRg.A03(c51991PRg, ((JsonObject) AbstractC50863Ofy.A0m(c51991PRg)).entrySet().iterator());
        } else {
            if (AbstractC50864Ofz.A0A(this) != 1) {
                throw AbstractC53806Qbd.A01(this, AbstractC93724aA.A00(668));
            }
            A0C(3);
            this.A03 = 0;
        }
    }

    public void A0S() {
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            C51991PRg.A02(c51991PRg, C0RG.A01);
            C51991PRg.A00(c51991PRg);
            C51991PRg.A00(c51991PRg);
            AbstractC50865Og0.A1Q(c51991PRg);
            return;
        }
        if (AbstractC50864Ofz.A0A(this) != 4) {
            throw AbstractC53806Qbd.A01(this, AbstractC93724aA.A00(669));
        }
        int i = this.A06 - 1;
        this.A06 = i;
        int[] iArr = this.A09;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.A03 = 0;
    }

    public void A0T() {
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            C51991PRg.A02(c51991PRg, C0RG.A0N);
            c51991PRg.A03[c51991PRg.A00 - 1] = null;
            C51991PRg.A00(c51991PRg);
            C51991PRg.A00(c51991PRg);
            AbstractC50865Og0.A1Q(c51991PRg);
            return;
        }
        if (AbstractC50864Ofz.A0A(this) != 2) {
            throw AbstractC53806Qbd.A01(this, AbstractC93724aA.A00(670));
        }
        int i = this.A06 - 1;
        this.A06 = i;
        this.A0C[i] = null;
        int[] iArr = this.A09;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.A03 = 0;
    }

    public void A0U() {
        if (!(this instanceof C51991PRg)) {
            if (AbstractC50864Ofz.A0A(this) != 7) {
                throw AbstractC53806Qbd.A01(this, "Expected null but was ");
            }
            AbstractC50865Og0.A1R(this);
        } else {
            C51991PRg c51991PRg = (C51991PRg) this;
            C51991PRg.A02(c51991PRg, C0RG.A1G);
            C51991PRg.A00(c51991PRg);
            AbstractC50865Og0.A1Q(c51991PRg);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:133:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0V() throws C52131Pcf {
        int i;
        int[] iArr;
        int i2;
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            int iIntValue = c51991PRg.A0K().intValue();
            i = 1;
            if (iIntValue == 4) {
                C51991PRg.A02(c51991PRg, C0RG.A0Y);
                Map.Entry entryA13 = AnonymousClass001.A13((Iterator) AbstractC50863Ofy.A0m(c51991PRg));
                entryA13.getKey();
                c51991PRg.A03[c51991PRg.A00 - 1] = "<skipped>";
                C51991PRg.A03(c51991PRg, entryA13.getValue());
                return;
            }
            if (iIntValue == 1) {
                c51991PRg.A0S();
                return;
            }
            if (iIntValue == 3) {
                c51991PRg.A0T();
                return;
            } else {
                if (iIntValue == 9) {
                    return;
                }
                C51991PRg.A00(c51991PRg);
                i2 = c51991PRg.A00;
                if (i2 <= 0) {
                    return;
                } else {
                    iArr = c51991PRg.A01;
                }
            }
        } else {
            int i3 = 0;
            do {
                i = 1;
                switch (AbstractC50864Ofz.A0A(this)) {
                    case 1:
                        A0C(3);
                        i3++;
                        this.A03 = 0;
                        break;
                    case 2:
                        if (i3 == 0) {
                            this.A0C[this.A06 - 1] = null;
                        }
                        this.A06--;
                        i3--;
                        this.A03 = 0;
                        break;
                    case 3:
                        A0C(1);
                        i3++;
                        this.A03 = 0;
                        break;
                    case 4:
                        this.A06--;
                        i3--;
                        this.A03 = 0;
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 11:
                    case 15:
                    default:
                        this.A03 = 0;
                        break;
                    case 8:
                        A0B('\'');
                        this.A03 = 0;
                        break;
                    case 9:
                        A0B('\"');
                        this.A03 = 0;
                        break;
                    case 10:
                        A0A();
                        this.A03 = 0;
                        break;
                    case 12:
                        A0B('\'');
                        if (i3 == 0) {
                            this.A0C[this.A06 - 1] = "<skipped>";
                        }
                        this.A03 = 0;
                        break;
                    case 13:
                        A0B('\"');
                        if (i3 == 0) {
                        }
                        this.A03 = 0;
                        break;
                    case 14:
                        A0A();
                        if (i3 == 0) {
                        }
                        this.A03 = 0;
                        break;
                    case 16:
                        this.A05 += this.A04;
                        this.A03 = 0;
                        break;
                    case 17:
                        break;
                }
            } while (i3 > 0);
            iArr = this.A09;
            i2 = this.A06;
        }
        int i4 = i2 - i;
        iArr[i4] = iArr[i4] + 1;
    }

    public boolean A0W() throws C52131Pcf {
        if (this instanceof C51991PRg) {
            Integer numA0K = A0K();
            if (numA0K != C0RG.A0N && numA0K != C0RG.A01 && numA0K != C0RG.A1O) {
                return true;
            }
        } else {
            int iA0A = AbstractC50864Ofz.A0A(this);
            if (iA0A != 2 && iA0A != 4 && iA0A != 17) {
                return true;
            }
        }
        return false;
    }

    public boolean A0X() {
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            C51991PRg.A02(c51991PRg, C0RG.A15);
            boolean asBoolean = ((JsonElement) C51991PRg.A00(c51991PRg)).getAsBoolean();
            AbstractC50865Og0.A1Q(c51991PRg);
            return asBoolean;
        }
        int iA0A = AbstractC50864Ofz.A0A(this);
        if (iA0A == 5) {
            this.A03 = 0;
            int[] iArr = this.A09;
            int i = this.A06 - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iA0A != 6) {
            throw AbstractC53806Qbd.A01(this, "Expected a boolean but was ");
        }
        this.A03 = 0;
        int[] iArr2 = this.A09;
        int i2 = this.A06 - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this instanceof C51991PRg) {
            C51991PRg c51991PRg = (C51991PRg) this;
            c51991PRg.A02 = new Object[]{C51991PRg.A04};
            c51991PRg.A00 = 1;
        } else {
            this.A03 = 0;
            this.A0B[0] = 8;
            this.A06 = 1;
            this.A0E.close();
        }
    }

    public String toString() {
        return AbstractC10760Rg.A0Z(AnonymousClass001.A0X(this), A0N());
    }
}
