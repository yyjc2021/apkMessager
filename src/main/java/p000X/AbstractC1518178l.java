package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.78l */
/* loaded from: classes4.dex */
public abstract class AbstractC1518178l {
    public int A00;
    public String A01;
    public final C5IF A03 = new C5IF();
    public StringBuilder A02 = new StringBuilder();

    private final int A00(CharSequence charSequence, int i) {
        char c;
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt) {
            if (cCharAt < ':') {
                return cCharAt - '0';
            }
            char c2 = 'a';
            if ('a' > cCharAt) {
                c2 = 'A';
                c = 'A' <= cCharAt ? 'G' : 'g';
            }
            if (cCharAt < c) {
                return (cCharAt - c2) + 10;
            }
        }
        A02(AbstractC10760Rg.A0b("Invalid toHexChar char '", "' in unicode escape", cCharAt), this);
        throw C0RU.createAndThrow();
    }

    public static final int A01(CharSequence charSequence, AbstractC1518178l abstractC1518178l, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            abstractC1518178l.A02.append((char) ((abstractC1518178l.A00(charSequence, i) << 12) + (abstractC1518178l.A00(charSequence, i + 1) << 8) + (abstractC1518178l.A00(charSequence, i + 2) << 4) + abstractC1518178l.A00(charSequence, i + 3)));
            return i2;
        }
        abstractC1518178l.A00 = i;
        if (i2 < charSequence.length()) {
            return A01(charSequence, abstractC1518178l, abstractC1518178l.A00);
        }
        A02("Unexpected EOF during unicode escape", abstractC1518178l);
        throw C0RU.createAndThrow();
    }

    public static void A02(String str, AbstractC1518178l abstractC1518178l) {
        abstractC1518178l.A0G(str, "", abstractC1518178l.A00);
        throw C0RU.createAndThrow();
    }

    public static final void A03(String str, AbstractC1518178l abstractC1518178l, int i) {
        String strA0a;
        String str2 = ((C5IE) abstractC1518178l).A00;
        int length = str2.length() - i;
        int length2 = str.length();
        if (length >= length2) {
            for (int i2 = 0; i2 < length2; i2++) {
                if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                    strA0a = AbstractC10760Rg.A0a("Expected valid boolean literal prefix, but had '", abstractC1518178l.A0B(), '\'');
                }
            }
            abstractC1518178l.A00 = i + length2;
            return;
        }
        strA0a = "Unexpected end of boolean literal";
        A02(strA0a, abstractC1518178l);
        throw C0RU.createAndThrow();
    }

    private final void A0E(byte b, boolean z) {
        String strA00 = QB1.A00(b);
        int i = this.A00;
        if (z) {
            i--;
        }
        String str = ((C5IE) this).A00;
        A0G(AbstractC10760Rg.A12("Expected ", strA00, ", but had '", (i == str.length() || i < 0) ? "EOF" : String.valueOf(str.charAt(i)), "' instead"), "", i);
        throw C0RU.createAndThrow();
    }

    public byte A04() {
        char cCharAt;
        C5IE c5ie = (C5IE) this;
        if (!(c5ie instanceof C5IP)) {
            String str = c5ie.A00;
            int i = ((AbstractC1518178l) c5ie).A00;
            while (i != -1 && i < str.length()) {
                int i2 = i + 1;
                cCharAt = str.charAt(i);
                if (cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t') {
                    i = i2;
                } else {
                    ((AbstractC1518178l) c5ie).A00 = i2;
                }
            }
            ((AbstractC1518178l) c5ie).A00 = str.length();
            return (byte) 10;
        }
        String str2 = c5ie.A00;
        int iA07 = c5ie.A07();
        if (iA07 >= str2.length() || iA07 == -1) {
            return (byte) 10;
        }
        ((AbstractC1518178l) c5ie).A00 = iA07 + 1;
        cCharAt = str2.charAt(iA07);
        if (cCharAt < '~') {
            return C5IQ.A00[cCharAt];
        }
        return (byte) 0;
    }

    public byte A05() {
        if (this instanceof C5IP) {
            C5IE c5ie = (C5IE) this;
            String str = c5ie.A00;
            int iA07 = c5ie.A07();
            if (iA07 >= str.length() || iA07 == -1) {
                return (byte) 10;
            }
            ((AbstractC1518178l) c5ie).A00 = iA07;
            char cCharAt = str.charAt(iA07);
            if (cCharAt < '~') {
                return C5IQ.A00[cCharAt];
            }
            return (byte) 0;
        }
        String str2 = ((C5IE) this).A00;
        int i = this.A00;
        while (true) {
            if (i >= str2.length()) {
                i = -1;
            }
            if (i == -1) {
                this.A00 = i;
                return (byte) 10;
            }
            char cCharAt2 = str2.charAt(i);
            if (cCharAt2 != '\t' && cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ') {
                this.A00 = i;
                if (cCharAt2 < '~') {
                    return C5IQ.A00[cCharAt2];
                }
                return (byte) 0;
            }
            i++;
        }
    }

    public final byte A06(byte b) {
        byte bA04 = A04();
        if (bA04 == b) {
            return bA04;
        }
        A0E(b, true);
        throw C0RU.createAndThrow();
    }

    public int A07() {
        char cCharAt;
        int i;
        C5IE c5ie = (C5IE) this;
        boolean z = c5ie instanceof C5IP;
        int iA04 = ((AbstractC1518178l) c5ie).A00;
        if (z) {
            if (iA04 != -1) {
                String str = c5ie.A00;
                while (true) {
                    int length = str.length();
                    if (iA04 >= length) {
                        break;
                    }
                    char cCharAt2 = str.charAt(iA04);
                    if (cCharAt2 != ' ' && cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != '\t') {
                        if (cCharAt2 != '/' || (i = iA04 + 1) >= length) {
                            break;
                        }
                        char cCharAt3 = str.charAt(i);
                        if (cCharAt3 == '*') {
                            int iA08 = AbstractC18130li.A08(str, "*/", iA04 + 2, false);
                            if (iA08 == -1) {
                                ((AbstractC1518178l) c5ie).A00 = length;
                                c5ie.A0G("Expected end of the block comment: \"*/\", but had EOF instead", "", length);
                                throw C0RU.createAndThrow();
                            }
                            iA04 = iA08 + 2;
                        } else {
                            if (cCharAt3 != '/') {
                                break;
                            }
                            iA04 = AbstractC18130li.A04(str, '\n', iA04 + 2);
                            if (iA04 == -1) {
                                iA04 = length;
                            }
                        }
                    }
                    iA04++;
                }
            }
            return iA04;
        }
        if (iA04 == -1) {
            return -1;
        }
        String str2 = c5ie.A00;
        while (iA04 < str2.length() && ((cCharAt = str2.charAt(iA04)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            iA04++;
        }
        ((AbstractC1518178l) c5ie).A00 = iA04;
        return iA04;
    }

    /* JADX WARN: Code restructure failed: missing block: B:176:0x008f, code lost:
    
        r1 = p000X.AnonymousClass001.A0k();
        r1.append("Unexpected symbol '");
        r1.append(r12);
        r0 = "' in numeric literal";
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x00a1, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x00a2, code lost:
    
        if (r2 == r4) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x00a4, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x00a5, code lost:
    
        if (r4 == r2) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x00a7, code lost:
    
        if (r14 == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x00ab, code lost:
    
        if (r4 == (r2 - 1)) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x00ad, code lost:
    
        if (r18 == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x00af, code lost:
    
        if (r1 == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x00b7, code lost:
    
        if (r3.charAt(r2) != '\"') goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x00b9, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x00bb, code lost:
    
        r19.A00 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x00bd, code lost:
    
        if (r15 == false) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x00bf, code lost:
    
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x00c2, code lost:
    
        if (r13 != false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x00c4, code lost:
    
        r0 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x00c6, code lost:
    
        r3 = r3 * java.lang.Math.pow(10.0d, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x00cf, code lost:
    
        if (r3 > 9.223372036854776E18d) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x00d5, code lost:
    
        if (r3 < (-9.223372036854776E18d)) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x00dd, code lost:
    
        if (java.lang.Math.floor(r3) != r3) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x00df, code lost:
    
        r6 = (long) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x00e0, code lost:
    
        if (r14 == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x00e2, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x00e3, code lost:
    
        r0 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x00e9, code lost:
    
        if (r6 == Long.MIN_VALUE) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x00ec, code lost:
    
        return -r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x00ed, code lost:
    
        r1 = p000X.AnonymousClass001.A0k();
        r1.append("Can't convert ");
        r1.append(r3);
        r0 = p000X.AnonymousClass001.A0e(" to Long", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0100, code lost:
    
        r0 = "Numeric value overflow";
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0103, code lost:
    
        r0 = "Expected closing quotation mark";
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0106, code lost:
    
        r0 = "Expected numeric literal";
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x011a, code lost:
    
        r0 = p000X.AnonymousClass001.A0e(r0, r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:164:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00a1 A[EDGE_INSN: B:222:0x00a1->B:178:0x00a1 BREAK  A[LOOP:0: B:137:0x002e->B:147:0x0045, LOOP_LABEL: LOOP:0: B:137:0x002e->B:147:0x0045], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x008f A[ADDED_TO_REGION, EDGE_INSN: B:223:0x008f->B:176:0x008f BREAK  A[LOOP:0: B:137:0x002e->B:147:0x0045, LOOP_LABEL: LOOP:0: B:137:0x002e->B:147:0x0045], REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long A08() {
        String strA0e;
        int i;
        int iA07 = A07();
        String str = ((C5IE) this).A00;
        int length = str.length();
        if (iA07 >= length) {
            iA07 = -1;
        }
        if (iA07 >= length || iA07 == -1) {
            strA0e = "EOF";
        } else {
            if (str.charAt(iA07) == '\"') {
                iA07++;
                boolean z = iA07 != length;
                strA0e = "EOF";
            }
            int i2 = iA07;
            long j = 0;
            long j2 = 0;
            boolean z2 = false;
            boolean z3 = false;
            loop0: while (true) {
                boolean z4 = false;
                while (i2 != length) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt != 'e' && cCharAt != 'E') {
                        if (cCharAt != '-') {
                            if (cCharAt == '+') {
                                if (z2) {
                                    if (i2 == iA07) {
                                        strA0e = "Unexpected symbol '+' in numeric literal";
                                        break loop0;
                                    }
                                    i2++;
                                    z4 = true;
                                }
                            } else if (cCharAt != '-') {
                                if (cCharAt < '~') {
                                }
                                i2++;
                                i = cCharAt - '0';
                                if (i < 0) {
                                    break loop0;
                                }
                                break loop0;
                                break loop0;
                            }
                            if (C5IQ.A00[cCharAt] != 0) {
                            }
                            i2++;
                            i = cCharAt - '0';
                            if (i < 0) {
                            }
                        } else if (z2) {
                            if (i2 == iA07) {
                                break;
                            }
                            i2++;
                        }
                        if (i2 != iA07) {
                            break loop0;
                        }
                        i2++;
                        z3 = true;
                    } else if (!z2) {
                        if (i2 == iA07) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Unexpected symbol ");
                            sbA0k.append(cCharAt);
                            String str2 = " in numeric literal";
                            break loop0;
                        }
                        i2++;
                        z2 = true;
                        z4 = true;
                    } else {
                        if (C5IQ.A00[cCharAt] != 0) {
                            break loop0;
                        }
                        i2++;
                        i = cCharAt - '0';
                        if (i < 0 && i < 10) {
                            if (!z2) {
                                j = (j * 10) - i;
                                if (j > 0) {
                                    break loop0;
                                }
                            } else {
                                j2 = (j2 * 10) + i;
                            }
                        } else {
                            break loop0;
                        }
                    }
                }
                break loop0;
            }
            strA0e = "Unexpected symbol '-' in numeric literal";
        }
        A02(strA0e, this);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0049 A[PHI: r3
      0x0049: PHI (r3v5 int) = (r3v3 int), (r3v7 int) binds: [B:85:0x006c, B:74:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A09() {
        String strA03;
        String strA0g;
        char c;
        C5IE c5ie = (C5IE) this;
        c5ie.A0F('\"');
        int i = ((AbstractC1518178l) c5ie).A00;
        String str = c5ie.A00;
        int iA04 = AbstractC18130li.A04(str, '\"', i);
        if (iA04 != -1) {
            int i2 = i;
            while (i2 < iA04) {
                if (str.charAt(i2) == '\\') {
                    int iA01 = ((AbstractC1518178l) c5ie).A00;
                    char cCharAt = str.charAt(i2);
                    boolean z = false;
                    while (cCharAt != '\"') {
                        if (cCharAt == '\\') {
                            StringBuilder sb = c5ie.A02;
                            sb.append((CharSequence) str, iA01, i2);
                            int i3 = i2 + 1;
                            int length = str.length();
                            if (i3 >= length || i3 == -1) {
                                strA0g = "Expected escape sequence to continue, got EOF";
                                A02(strA0g, c5ie);
                            } else {
                                iA01 = i3 + 1;
                                char cCharAt2 = str.charAt(i3);
                                if (cCharAt2 == 'u') {
                                    iA01 = A01(str, c5ie, iA01);
                                } else if (cCharAt2 >= 'u' || (c = C5IQ.A01[cCharAt2]) == 0) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("Invalid escaped char '");
                                    sbA0k.append(cCharAt2);
                                    strA0g = AnonymousClass001.A0g(sbA0k, '\'');
                                    A02(strA0g, c5ie);
                                } else {
                                    sb.append(c);
                                }
                                if (iA01 < length) {
                                    if (iA01 != -1) {
                                        i2 = iA01;
                                        z = true;
                                        cCharAt = str.charAt(i2);
                                    }
                                }
                                c5ie.A0G("Unexpected EOF", "", -1);
                            }
                        } else {
                            i2++;
                            int length2 = str.length();
                            if (i2 >= length2) {
                                c5ie.A02.append((CharSequence) str, iA01, i2);
                                iA01 = i2;
                                if (i2 < length2) {
                                }
                                c5ie.A0G("Unexpected EOF", "", -1);
                            } else {
                                continue;
                                cCharAt = str.charAt(i2);
                            }
                        }
                    }
                    if (z) {
                        StringBuilder sb2 = c5ie.A02;
                        sb2.append((CharSequence) str, iA01, i2);
                        strA03 = C24750yX.A03(sb2);
                        sb2.setLength(0);
                    } else {
                        strA03 = str.subSequence(iA01, i2).toString();
                    }
                    ((AbstractC1518178l) c5ie).A00 = i2 + 1;
                    return strA03;
                }
                i2++;
            }
            ((AbstractC1518178l) c5ie).A00 = iA04 + 1;
            return C24750yX.A05(str, i, iA04);
        }
        c5ie.A0B();
        c5ie.A0E((byte) 1, false);
        throw C0RU.createAndThrow();
    }

    public final String A0A() {
        String str = this.A01;
        if (str == null) {
            return A09();
        }
        this.A01 = null;
        return str;
    }

    public final String A0B() {
        String strA03;
        String str = this.A01;
        if (str != null) {
            this.A01 = null;
            return str;
        }
        int iA07 = A07();
        String str2 = ((C5IE) this).A00;
        int length = str2.length();
        if (iA07 < length && iA07 != -1) {
            char cCharAt = str2.charAt(iA07);
            if (cCharAt < '~') {
                byte b = C5IQ.A00[cCharAt];
                if (b == 1) {
                    return A0A();
                }
                if (b != 0) {
                    A02(AbstractC10760Rg.A0M("Expected beginning of the string, but got ", str2.charAt(iA07)), this);
                }
            }
            boolean z = false;
            while (true) {
                char cCharAt2 = str2.charAt(iA07);
                if (cCharAt2 < '~' && C5IQ.A00[cCharAt2] != 0) {
                    int i = this.A00;
                    if (z) {
                        StringBuilder sb = this.A02;
                        sb.append((CharSequence) str2, i, iA07);
                        strA03 = C24750yX.A03(sb);
                        sb.setLength(0);
                    } else {
                        strA03 = str2.subSequence(i, iA07).toString();
                    }
                    this.A00 = iA07;
                    return strA03;
                }
                iA07++;
                if (iA07 >= length) {
                    this.A02.append((CharSequence) str2, this.A00, iA07);
                    if (iA07 >= length || iA07 == -1) {
                        break;
                    }
                    z = true;
                }
            }
            this.A00 = iA07;
            StringBuilder sb2 = this.A02;
            sb2.append((CharSequence) str2, 0, 0);
            String strA032 = C24750yX.A03(sb2);
            sb2.setLength(0);
            return strA032;
        }
        A0G("EOF", "", iA07);
        throw C0RU.createAndThrow();
    }

    public final String A0C() {
        String strA0B = A0B();
        if (!C24750yX.areEqual(strA0B, StrictModeDI.empty) || ((C5IE) this).A00.charAt(this.A00 - 1) == '\"') {
            return strA0B;
        }
        A02("Unexpected 'null' value instead of string literal", this);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public final String A0D(boolean z) {
        String strA0A;
        byte bA05 = A05();
        if (!z) {
            if (bA05 == 1) {
                strA0A = A0A();
                this.A01 = strA0A;
                return strA0A;
            }
            return null;
        }
        if (bA05 == 1 || bA05 == 0) {
            strA0A = A0B();
            this.A01 = strA0A;
            return strA0A;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0021 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0F(char c) {
        int i;
        int i2;
        int i3;
        char cCharAt;
        byte b;
        C5IE c5ie = (C5IE) this;
        if (c5ie instanceof C5IP) {
            String str = c5ie.A00;
            int iA07 = c5ie.A07();
            i2 = -1;
            if (iA07 < str.length() && iA07 != -1) {
                cCharAt = str.charAt(iA07);
                i3 = iA07 + 1;
                ((AbstractC1518178l) c5ie).A00 = i3;
                i = i3;
                if (cCharAt == c) {
                    return;
                }
            }
            ((AbstractC1518178l) c5ie).A00 = i2;
            i = i2;
        } else {
            i = ((AbstractC1518178l) c5ie).A00;
            i2 = -1;
            if (i != -1) {
                String str2 = c5ie.A00;
                while (i < str2.length()) {
                    i3 = i + 1;
                    cCharAt = str2.charAt(i);
                    if (cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t') {
                        i = i3;
                    } else {
                        ((AbstractC1518178l) c5ie).A00 = i3;
                        i = i3;
                        if (cCharAt == c) {
                        }
                    }
                }
                ((AbstractC1518178l) c5ie).A00 = i2;
                i = i2;
            }
        }
        if (i <= 0 || c != '\"') {
            if (c >= '~') {
                b = 0;
            }
            c5ie.A0E(b, true);
            throw C0RU.createAndThrow();
        }
        try {
            ((AbstractC1518178l) c5ie).A00 = i - 1;
            String strA0B = c5ie.A0B();
            ((AbstractC1518178l) c5ie).A00 = i;
            if (C24750yX.areEqual(strA0B, StrictModeDI.empty)) {
                c5ie.A0G("Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.", ((AbstractC1518178l) c5ie).A00 - 1);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            ((AbstractC1518178l) c5ie).A00 = i;
            throw th;
        }
        b = C5IQ.A00[c];
        c5ie.A0E(b, true);
        throw C0RU.createAndThrow();
    }

    public final void A0G(String str, String str2, int i) {
        C24750yX.A0G(str, 0);
        throw AbstractC53957Qjq.A01(((C5IE) this).A00, AbstractC10760Rg.A0x(str, " at path: ", this.A03.A00(), str2.length() == 0 ? "" : AbstractC10760Rg.A0N(str2, '\n')), i);
    }

    public boolean A0H() {
        char cCharAt;
        C5IE c5ie = (C5IE) this;
        if (c5ie instanceof C5IP) {
            int iA07 = c5ie.A07();
            String str = c5ie.A00;
            if (iA07 < str.length() && iA07 != -1 && (cCharAt = str.charAt(iA07)) != ',' && cCharAt != ':' && cCharAt != ']' && cCharAt != '}') {
                return true;
            }
        } else {
            int i = ((AbstractC1518178l) c5ie).A00;
            if (i != -1) {
                String str2 = c5ie.A00;
                while (true) {
                    if (i >= str2.length()) {
                        ((AbstractC1518178l) c5ie).A00 = i;
                        break;
                    }
                    char cCharAt2 = str2.charAt(i);
                    if (cCharAt2 != ' ' && cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != '\t') {
                        ((AbstractC1518178l) c5ie).A00 = i;
                        if (cCharAt2 == ',' || cCharAt2 == ':' || cCharAt2 == ']' || cCharAt2 == '}') {
                            break;
                        }
                        return true;
                    }
                    i++;
                }
            }
        }
        return false;
    }

    public final boolean A0I() {
        int iA07 = A07();
        String str = ((C5IE) this).A00;
        if (iA07 >= str.length() || iA07 == -1 || str.charAt(iA07) != ',') {
            return false;
        }
        this.A00++;
        return true;
    }

    public final boolean A0J(boolean z) {
        char cCharAt;
        int iA07 = A07();
        String str = ((C5IE) this).A00;
        int length = str.length();
        if (iA07 >= length) {
            iA07 = -1;
        }
        int i = length - iA07;
        if (i >= 4 && iA07 != -1) {
            int i2 = 0;
            while (true) {
                if (StrictModeDI.empty.charAt(i2) != str.charAt(iA07 + i2)) {
                    break;
                }
                i2++;
                if (i2 >= 4) {
                    if (i <= 4 || ((cCharAt = str.charAt(iA07 + 4)) < '~' && C5IQ.A00[cCharAt] != 0)) {
                        if (!z) {
                            return true;
                        }
                        this.A00 = iA07 + 4;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("JsonReader(source='");
        sbA0k.append((Object) ((C5IE) this).A00);
        sbA0k.append("', currentPosition=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
