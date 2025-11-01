package p000X;

import android.text.TextUtils;
import java.nio.CharBuffer;
import java.text.BreakIterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12110Xb {
    public C0YC A00;
    public final C0YC A01;
    public final C0YC A02;
    public final C0YC A03;
    public final C0XV A04;
    public final String A05;

    public C12110Xb(C0YC c0yc, C0YC c0yc2, C0YC c0yc3, C0YC c0yc4, C0XV c0xv, String str) {
        this.A05 = str;
        this.A04 = c0xv;
        this.A02 = c0yc2;
        this.A03 = c0yc3;
        this.A01 = c0yc;
        this.A00 = c0yc4;
    }

    public static int A00(int[] iArr, int i) {
        int iMin = Integer.MAX_VALUE;
        for (int i2 : iArr) {
            if (i2 >= 0) {
                iMin = Math.min(iMin, i2);
            }
        }
        return iMin == Integer.MAX_VALUE ? i : iMin;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0305, code lost:
    
        if (r22 == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0309, code lost:
    
        if (r13 == 2) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x030b, code lost:
    
        if (r1 > 0) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0313, code lost:
    
        throw p000X.AnonymousClass001.A0L("IPV6 address with zero elision must have at least one non-zero piece");
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0316, code lost:
    
        if (r1 == 8) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0318, code lost:
    
        if (r13 == 1) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x031c, code lost:
    
        if (r11 == 4) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0326, code lost:
    
        throw p000X.AbstractC10760Rg.A05("IPV6 address with IPV4 ending must specify exactly 4 IPV4 octets, found ", " octets", r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x032f, code lost:
    
        throw p000X.AbstractC10760Rg.A05("IPV6 without zero elision must have have exactly 8 pieces, found ", " pieces", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0336, code lost:
    
        throw p000X.AnonymousClass001.A0L("IPV6 must not end with a single colon");
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x033f, code lost:
    
        if (r26 < (r29.length() - 1)) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0341, code lost:
    
        r1 = new p000X.C0XV();
        r1.A02 = r9;
        r1.A00 = r10;
        r1.A01 = null;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ec, code lost:
    
        r35 = r2 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x00cd A[EDGE_INSN: B:425:0x00cd->B:49:0x00cd BREAK  A[LOOP:0: B:27:0x0099->B:431:0x0099], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C12110Xb A01(String str) throws C0FZ, NumberFormatException, C0XO {
        C12110Xb c12110Xb;
        C0FZ c0fz;
        int i;
        int iA00;
        String strSubstring;
        boolean z;
        String strSubstring2;
        int i2;
        String strSubstring3;
        int next;
        int iCodePointAt;
        int i3;
        int i4;
        C0XV c0xv = null;
        C0YC c0yc = null;
        String strSubstring4 = null;
        boolean z2 = false;
        C0YC c0yc2 = new C0YC("", false);
        if (!TextUtils.isEmpty(str)) {
            BreakIterator characterInstance = BreakIterator.getCharacterInstance();
            int iIndexOf = str.indexOf(58);
            int length = str.length();
            int iA002 = A00(new int[]{str.indexOf(47, 0), str.indexOf(63, 0), str.indexOf(35, 0)}, length);
            if (iIndexOf < 0 || iIndexOf > iA002) {
                i = 0;
            } else {
                strSubstring4 = str.substring(0, iIndexOf);
                if (strSubstring4 != null && length != (i4 = iIndexOf + 1)) {
                    str.codePointAt(i4);
                }
                try {
                    if (TextUtils.isEmpty(strSubstring4)) {
                        throw AnonymousClass001.A0L("Scheme cannot be empty");
                    }
                    characterInstance.setText(strSubstring4);
                    int length2 = strSubstring4.length();
                    int iCurrent = characterInstance.current();
                    int iCodePointAt2 = strSubstring4.codePointAt(iCurrent);
                    if (!(iCodePointAt2 >= 65 && (iCodePointAt2 <= 90 || (iCodePointAt2 >= 97 && iCodePointAt2 <= 122)))) {
                        throw A02("Scheme contains illegal character ", new int[]{iCodePointAt2}, iCurrent);
                    }
                    while (true) {
                        next = characterInstance.next();
                        if (next == -1 || next >= length2) {
                            break;
                        }
                        iCodePointAt = strSubstring4.codePointAt(next);
                        if (iCodePointAt < 65) {
                            if (iCodePointAt >= 48) {
                                i3 = 57;
                                if (iCodePointAt <= i3) {
                                }
                            } else if (iCodePointAt != 43 && iCodePointAt != 45 && iCodePointAt != 46) {
                                break;
                            }
                        } else if (iCodePointAt > 90) {
                            if (iCodePointAt < 97) {
                                break;
                            }
                            i3 = 122;
                            if (iCodePointAt <= i3) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0H(next - 1, "Scheme contains illegal character ", new String(new int[]{iCodePointAt}, 0, 1), " at code point offset "));
                } catch (IllegalArgumentException e) {
                    c12110Xb = new C12110Xb(null, c0yc2, null, null, null, strSubstring4);
                    c0fz = new C0FZ("Uri contained an invalid scheme", e);
                }
            }
            int i5 = i;
            int iIndexOf2 = str.indexOf("//", i5);
            String strSubstring5 = str.substring(i5);
            C0YC c0yc3 = TextUtils.isEmpty(strSubstring5) ? null : new C0YC(strSubstring5, Boolean.valueOf(strSubstring5.indexOf(37) != -1));
            int i6 = i;
            if (iIndexOf2 == i6) {
                int i7 = iIndexOf2 + 2;
                iA00 = A00(new int[]{str.indexOf(47, i7), str.indexOf(63, i7), str.indexOf(35, i7)}, length);
                if (i7 < length && iA00 - i7 > 0) {
                    try {
                        String strSubstring6 = str.substring(i7, iA00);
                        int iIndexOf3 = strSubstring6.indexOf(64);
                        String strA0W = null;
                        if (iIndexOf3 > 0) {
                            strSubstring2 = strSubstring6.substring(0, iIndexOf3);
                            i2 = iIndexOf3 + 1;
                        } else {
                            strSubstring2 = null;
                            i2 = 0;
                        }
                        try {
                            if (!TextUtils.isEmpty(strSubstring2)) {
                                characterInstance.setText(strSubstring2);
                                int length3 = strSubstring2.length();
                                strSubstring2.codePointAt(characterInstance.current());
                                for (int next2 = characterInstance.next(); next2 < length3 && next2 != -1; next2 = characterInstance.next()) {
                                    int iCodePointAt3 = strSubstring2.codePointAt(next2);
                                    if (!AbstractC12470a7.A03(iCodePointAt3) && !AbstractC12470a7.A02(iCodePointAt3)) {
                                        if (iCodePointAt3 == 37) {
                                            try {
                                                characterInstance.next();
                                                AbstractC12470a7.A00(strSubstring2, characterInstance);
                                            } catch (IllegalArgumentException e2) {
                                                throw new IllegalArgumentException(AbstractC10760Rg.A0V("UserInfo contains invalid percent encoded character at string index ", next2), e2);
                                            }
                                        } else if (iCodePointAt3 != 58 && iCodePointAt3 != 63) {
                                            throw A02("UserInfo contains illegal character ", new int[]{iCodePointAt3}, next2);
                                        }
                                    }
                                }
                            }
                            if (i2 >= strSubstring6.length()) {
                                C0XV c0xv2 = new C0XV(strSubstring2, null, null);
                                C0XO c0xo = new C0XO("No host string was present");
                                c0xo.mAuthority = c0xv2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                throw c0xo;
                            }
                            String strSubstring7 = strSubstring6.substring(i2);
                            int iLastIndexOf = strSubstring7.lastIndexOf(58);
                            if (iLastIndexOf == 0) {
                                C0XV c0xv3 = new C0XV(strSubstring2, null, null);
                                C0XO c0xo2 = new C0XO("Host string started with colon (':')");
                                c0xo2.mAuthority = c0xv3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                throw c0xo2;
                            }
                            if (strSubstring7.startsWith("[")) {
                                int iLastIndexOf2 = strSubstring7.lastIndexOf(93);
                                if (iLastIndexOf2 < 0) {
                                    C0XV c0xv4 = new C0XV(strSubstring2, null, null);
                                    C0XO c0xo3 = new C0XO("IPFutureV6 / IPFutureAddress missing closing bracket");
                                    c0xo3.mAuthority = c0xv4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    throw c0xo3;
                                }
                                int i8 = iLastIndexOf2 + 1;
                                strSubstring3 = strSubstring7.substring(0, i8);
                                if (TextUtils.isEmpty(strSubstring3)) {
                                    throw AnonymousClass001.A0L("IP literal cannot be empty");
                                }
                                characterInstance.setText(strSubstring3);
                                int length4 = strSubstring3.length();
                                int iCurrent2 = characterInstance.current();
                                if (iCurrent2 >= length4 || iCurrent2 == -1) {
                                    throw AnonymousClass001.A0L("BreakIterator#current is past the end of string");
                                }
                                int iCodePointAt4 = strSubstring3.codePointAt(iCurrent2);
                                if (iCodePointAt4 != 91) {
                                    throw AbstractC10760Rg.A04("Illegal character at start of literal ", new String(new int[]{iCodePointAt4}, 0, 1));
                                }
                                int next3 = characterInstance.next();
                                if (next3 >= length4 || next3 == -1) {
                                    throw AnonymousClass001.A0L("No characters after opening bracket '['");
                                }
                                int iCodePointAt5 = strSubstring3.codePointAt(next3);
                                if (iCodePointAt5 == 86 || iCodePointAt5 == 118) {
                                    throw AnonymousClass001.A0L("IPFuture address types not supported");
                                }
                                CharBuffer charBufferAllocate = CharBuffer.allocate(4);
                                if (charBufferAllocate.position(0) != null) {
                                    charBufferAllocate.position(0).limit(0);
                                }
                                int i9 = 0;
                                int i10 = 0;
                                int i11 = 0;
                                int i12 = 0;
                                boolean z3 = false;
                                boolean z4 = true;
                                while (true) {
                                    if (next3 >= length4 || next3 == -1) {
                                        break;
                                    }
                                    int iCodePointAt6 = strSubstring3.codePointAt(next3);
                                    if (AbstractC12470a7.A01(iCodePointAt6)) {
                                        if (i9 == 0) {
                                            i12++;
                                        }
                                        i9++;
                                        if (i9 > 4) {
                                            throw AbstractC10760Rg.A03("Illegal length hex run >4 characters starting at string index ", next3 - i9);
                                        }
                                        charBufferAllocate.limit(i9);
                                        charBufferAllocate.put(i9 - 1, (char) iCodePointAt6);
                                        i10 = 0;
                                    } else {
                                        if (iCodePointAt6 == 46) {
                                            C0XV.A00(charBufferAllocate);
                                            if (charBufferAllocate.position(0) != null) {
                                                charBufferAllocate.position(0).limit(0);
                                            }
                                            if (i9 > 0) {
                                                i12--;
                                            }
                                            i11++;
                                        } else if (iCodePointAt6 == 58) {
                                            i10++;
                                            if (i10 == 2) {
                                                if (z3) {
                                                    throw AbstractC10760Rg.A03("Second double colon run detected at string index ", next3 - 2);
                                                }
                                                z3 = true;
                                            } else {
                                                if (i10 > 2) {
                                                    throw AbstractC10760Rg.A03("Illegal length colon run starting at string index ", next3 - i10);
                                                }
                                                if (!z4 && i9 == 0) {
                                                    throw AbstractC10760Rg.A03("Missing hex digit before colon at string index ", next3);
                                                }
                                            }
                                            if (i11 > 0) {
                                                throw AnonymousClass001.A0L("IPV4 address is only valid at the end of an IPV6 address string");
                                            }
                                        } else {
                                            if (iCodePointAt6 != 93) {
                                                throw A02("Illegal character ", new int[]{iCodePointAt6}, next3);
                                            }
                                            if (i11 > 0) {
                                                C0XV.A00(charBufferAllocate);
                                                if (i9 > 0) {
                                                    i12--;
                                                }
                                                i11++;
                                                if (i11 == 4) {
                                                    i12 += 2;
                                                }
                                            }
                                        }
                                        i9 = 0;
                                    }
                                    if (i12 > (z3 ? 7 : 8)) {
                                        throw AnonymousClass001.A0L("IPV6 must have 8 or fewer pieces");
                                    }
                                    if (i11 > 4) {
                                        throw AnonymousClass001.A0L("IPV4 address at the end of IPV6 address must have at most 4 octets");
                                    }
                                    next3 = characterInstance.next();
                                    z4 = false;
                                }
                            } else {
                                strSubstring3 = iLastIndexOf < 0 ? strSubstring7 : strSubstring7.substring(0, iLastIndexOf);
                                try {
                                    if (TextUtils.isEmpty(strSubstring3)) {
                                        throw AnonymousClass001.A0L("Host cannot be empty");
                                    }
                                    characterInstance.setText(strSubstring3);
                                    int length5 = strSubstring3.length();
                                    for (int iCurrent3 = characterInstance.current(); iCurrent3 != -1 && iCurrent3 < length5; iCurrent3 = characterInstance.next()) {
                                        int iCodePointAt7 = strSubstring3.codePointAt(iCurrent3);
                                        if (!AbstractC12470a7.A03(iCodePointAt7) && !AbstractC12470a7.A02(iCodePointAt7)) {
                                            if (iCodePointAt7 != 37) {
                                                throw A02("Host contains illegal character ", new int[]{iCodePointAt7}, iCurrent3);
                                            }
                                            try {
                                                characterInstance.next();
                                                AbstractC12470a7.A00(strSubstring3, characterInstance);
                                            } catch (IllegalArgumentException e3) {
                                                throw new IllegalArgumentException(AbstractC10760Rg.A0V("Host contains invalid percent encoded character at string index ", iCurrent3), e3);
                                            }
                                        }
                                    }
                                } catch (IllegalArgumentException e4) {
                                    C0XV c0xv5 = new C0XV(strSubstring2, strSubstring3, null);
                                    C0XO c0xo4 = new C0XO("Invalid host name", e4);
                                    c0xo4.mAuthority = c0xv5;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    throw c0xo4;
                                }
                            }
                            if (iLastIndexOf > 0) {
                                strA0W = AnonymousClass001.A0W(iLastIndexOf, strSubstring7);
                                try {
                                    long j = Long.parseLong(strA0W, 10);
                                    if (j < 0) {
                                        throw new NumberFormatException(AbstractC10760Rg.A0W("Port cannot be negative ", j));
                                    }
                                } catch (IllegalArgumentException e5) {
                                    C0XV c0xv6 = new C0XV(strSubstring2, strSubstring3, strA0W);
                                    C0XO c0xo5 = new C0XO("Invalid port number", e5);
                                    c0xo5.mAuthority = c0xv6;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    throw c0xo5;
                                }
                            }
                            C0XV c0xv7 = new C0XV(strSubstring2, strSubstring3, strA0W);
                            c0xv = c0xv7;
                        } catch (IllegalArgumentException e6) {
                            C0XV c0xv8 = new C0XV();
                            c0xv8.A02 = strSubstring2;
                            c0xv8.A00 = null;
                            c0xv8.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C0XO c0xo6 = new C0XO("Invalid userinfo", e6);
                            c0xo6.mAuthority = c0xv8;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            throw c0xo6;
                        }
                    } catch (C0XO e7) {
                        C12110Xb c12110Xb2 = new C12110Xb(null, c0yc2, null, c0yc3, e7.mAuthority, strSubstring4);
                        C0FZ c0fz2 = new C0FZ("Unable to parse authority");
                        c0fz2.mParsedUri = c12110Xb2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        throw c0fz2;
                    }
                }
            } else {
                iA00 = i6;
            }
            int i13 = iA00;
            if (i13 < length) {
                int iA003 = A00(new int[]{str.indexOf(63, i13), str.indexOf(35, iA00)}, length);
                String strSubstring8 = str.substring(iA00, iA003);
                try {
                    boolean z5 = false;
                    if (!TextUtils.isEmpty(strSubstring8)) {
                        characterInstance.setText(strSubstring8);
                        int length6 = strSubstring8.length();
                        int iCurrent4 = characterInstance.current();
                        if (strSubstring8.codePointAt(iCurrent4) == 47) {
                            iCurrent4 = characterInstance.next();
                            if (iCurrent4 < length6 && iCurrent4 != -1) {
                                if (strSubstring8.codePointAt(iCurrent4) == 47) {
                                    throw AnonymousClass001.A0L("Path cannot start with two slashes '//' when Uri contains an authority");
                                }
                            }
                        }
                        while (iCurrent4 < length6 && iCurrent4 != -1) {
                            int iCodePointAt8 = strSubstring8.codePointAt(iCurrent4);
                            if (!AbstractC12470a7.A03(iCodePointAt8) && !AbstractC12470a7.A02(iCodePointAt8)) {
                                if (iCodePointAt8 == 37) {
                                    z5 = true;
                                    try {
                                        characterInstance.next();
                                        AbstractC12470a7.A00(strSubstring8, characterInstance);
                                    } catch (IllegalArgumentException e8) {
                                        throw new IllegalArgumentException(AbstractC10760Rg.A0V("Path contains invalid percent encoded character at string index ", iCurrent4), e8);
                                    }
                                } else if (iCodePointAt8 != 47 && iCodePointAt8 != 58 && iCodePointAt8 != 64) {
                                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0H(iCurrent4, "Path contains illegal character ", new String(new int[]{iCodePointAt8}, 0, 1), " at string index "));
                                }
                            }
                            iCurrent4 = characterInstance.next();
                        }
                    }
                    c0yc2 = new C0YC(strSubstring8, z5);
                    if (iA003 < length) {
                        int iCodePointAt9 = str.codePointAt(iA003);
                        if (iCodePointAt9 == 63) {
                            int iIndexOf4 = str.indexOf(35, iA003);
                            if (iIndexOf4 < 0) {
                                iIndexOf4 = length;
                            }
                            String strSubstring9 = str.substring(iA003, iIndexOf4);
                            try {
                                z = false;
                            } catch (IllegalArgumentException e9) {
                                C12110Xb c12110Xb3 = new C12110Xb(null, c0yc2, null, c0yc3, c0xv, strSubstring4);
                                C0FZ c0fz3 = new C0FZ("Uri contained invalid query string", e9);
                                c0fz3.mParsedUri = c12110Xb3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                throw c0fz3;
                            }
                            if (!TextUtils.isEmpty(strSubstring9)) {
                                characterInstance.setText(strSubstring9);
                                int length7 = strSubstring9.length();
                                if (strSubstring9.codePointAt(characterInstance.current()) != 63) {
                                    throw AnonymousClass001.A0L("Query must start with ASCII question mark '?'");
                                }
                                while (true) {
                                    int next4 = characterInstance.next();
                                    if (next4 >= length7 || next4 == -1) {
                                        break;
                                    }
                                    int iCodePointAt10 = strSubstring9.codePointAt(next4);
                                    if (!AbstractC12470a7.A03(iCodePointAt10) && !AbstractC12470a7.A02(iCodePointAt10)) {
                                        if (iCodePointAt10 == 37) {
                                            z = true;
                                            try {
                                                characterInstance.next();
                                                AbstractC12470a7.A00(strSubstring9, characterInstance);
                                            } catch (IllegalArgumentException e10) {
                                                throw new IllegalArgumentException(AbstractC10760Rg.A0V("Query contains invalid percent encoded character at string index ", next4), e10);
                                            }
                                        } else if (iCodePointAt10 != 47 && iCodePointAt10 != 58 && iCodePointAt10 != 63 && iCodePointAt10 != 64) {
                                            throw A02("Query contains illegal character ", new int[]{iCodePointAt10}, next4);
                                        }
                                    }
                                }
                                C12110Xb c12110Xb32 = new C12110Xb(null, c0yc2, null, c0yc3, c0xv, strSubstring4);
                                C0FZ c0fz32 = new C0FZ("Uri contained invalid query string", e9);
                                c0fz32.mParsedUri = c12110Xb32;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                throw c0fz32;
                            }
                            c0yc = strSubstring9.substring(1) != null ? new C0YC(strSubstring9.substring(1), z) : null;
                            if (iIndexOf4 < length) {
                                iCodePointAt9 = str.codePointAt(iIndexOf4);
                                iA003 = iIndexOf4;
                            }
                        }
                        if (iCodePointAt9 == 35) {
                            strSubstring = str.substring(iA003);
                            String strSubstring10 = str.substring(i, iA003);
                            if (!TextUtils.isEmpty(strSubstring10)) {
                                c0yc3 = new C0YC(strSubstring10, Boolean.valueOf(strSubstring10.indexOf(37) != -1));
                            }
                        } else {
                            strSubstring = null;
                        }
                        try {
                        } catch (IllegalArgumentException e11) {
                            c12110Xb = new C12110Xb(null, c0yc2, c0yc, c0yc3, c0xv, strSubstring4);
                            c0fz = new C0FZ("Uri contained invalid fragment", e11);
                        }
                        if (!TextUtils.isEmpty(strSubstring)) {
                            characterInstance.setText(strSubstring);
                            int length8 = strSubstring.length();
                            if (strSubstring.codePointAt(characterInstance.current()) != 35) {
                                throw AnonymousClass001.A0L("Fragment must start with ASCII number sign '#'");
                            }
                            while (true) {
                                int next5 = characterInstance.next();
                                if (next5 >= length8 || next5 == -1) {
                                    break;
                                }
                                int iCodePointAt11 = strSubstring.codePointAt(next5);
                                if (!AbstractC12470a7.A03(iCodePointAt11) && !AbstractC12470a7.A02(iCodePointAt11)) {
                                    if (iCodePointAt11 == 37) {
                                        z2 = true;
                                        try {
                                            characterInstance.next();
                                            AbstractC12470a7.A00(strSubstring, characterInstance);
                                        } catch (IllegalArgumentException e12) {
                                            throw new IllegalArgumentException(AbstractC10760Rg.A0V("Fragment contains invalid percent encoded character at string index ", next5), e12);
                                        }
                                    } else if (iCodePointAt11 != 47 && iCodePointAt11 != 58 && iCodePointAt11 != 63 && iCodePointAt11 != 64) {
                                        throw A02("Fragment contains illegal character ", new int[]{iCodePointAt11}, next5);
                                    }
                                }
                            }
                            c12110Xb = new C12110Xb(null, c0yc2, c0yc, c0yc3, c0xv, strSubstring4);
                            c0fz = new C0FZ("Uri contained invalid fragment", e11);
                        } else if (strSubstring != null) {
                        }
                        if (strSubstring.substring(1) != null) {
                            c0yc = new C0YC(strSubstring.substring(1), z2);
                        }
                    }
                } catch (IllegalArgumentException e13) {
                    C12110Xb c12110Xb4 = new C12110Xb(null, c0yc2, null, c0yc3, c0xv, strSubstring4);
                    C0FZ c0fz4 = new C0FZ("Uri contained an invalid path", e13);
                    c0fz4.mParsedUri = c12110Xb4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw c0fz4;
                }
            }
            return new C12110Xb(c0yc, c0yc2, c0yc, c0yc3, c0xv, strSubstring4);
        }
        c12110Xb = new C12110Xb(null, c0yc2, null, null, null, null);
        c0fz = new C0FZ("Empty uriString");
        c0fz.mParsedUri = c12110Xb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        throw c0fz;
    }

    public static IllegalArgumentException A02(String str, int[] iArr, int i) {
        return new IllegalArgumentException(AbstractC10760Rg.A0H(i, str, new String(iArr, 0, 1), " at string index "));
    }

    public String A03() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String str = this.A05;
        if (!TextUtils.isEmpty(str)) {
            sbA0k.append(str);
            sbA0k.append(":");
        }
        C0XV c0xv = this.A04;
        if (c0xv != null) {
            sbA0k.append("//");
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            if (!TextUtils.isEmpty(c0xv.A02)) {
                sbA0k2.append("<REDACTED>");
                sbA0k2.append("@");
            }
            String str2 = c0xv.A00;
            if (!TextUtils.isEmpty(str2)) {
                sbA0k2.append(str2);
            }
            String str3 = c0xv.A01;
            if (!TextUtils.isEmpty(str3)) {
                sbA0k2.append(":");
                sbA0k2.append(str3);
            }
            AnonymousClass001.A1H(sbA0k, sbA0k2);
        }
        String str4 = this.A02.A00;
        if (!TextUtils.isEmpty(str4)) {
            sbA0k.append(str4);
        }
        C0YC c0yc = this.A03;
        if (c0yc != null && !TextUtils.isEmpty(c0yc.A00)) {
            sbA0k.append('?');
            sbA0k.append("<REDACTED>");
        }
        C0YC c0yc2 = this.A01;
        if (c0yc2 != null && !TextUtils.isEmpty(c0yc2.A00)) {
            sbA0k.append('#');
            sbA0k.append("<REDACTED>");
        }
        return sbA0k.toString();
    }

    public String toString() {
        return A03();
    }
}
