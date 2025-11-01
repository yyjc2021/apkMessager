package kotlinx.datetime;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18140lj;
import p000X.AbstractC48676NGn;
import p000X.AbstractC53294QAv;
import p000X.AbstractC53295QAw;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C50390OQa;
import p000X.C50391OQb;
import p000X.C52322Pkd;
import p000X.OIG;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class DateTimePeriod$Companion {
    public static final int A00(char c, int i, long j) {
        if (j >= -2147483648L && j <= 2147483647L) {
            return (int) j;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Value ");
        sbA0k.append(j);
        sbA0k.append(" does not fit into an Int, which is required for component '");
        sbA0k.append(c);
        A02(AnonymousClass001.A0g(sbA0k, '\''), i);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:358:0x0271, code lost:
    
        r0 = "Unexpected end of string; 'P' designator is required";
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0281, code lost:
    
        A02("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0287, code lost:
    
        A02(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x029e, code lost:
    
        r1 = p000X.AnonymousClass001.A0k();
        r1.append("A number expected after '");
        r1.append(r24.charAt(r6));
        r0 = '\'';
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x02b0, code lost:
    
        r14 = p000X.AnonymousClass001.A0g(r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x02b4, code lost:
    
        A02(r14, r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:270:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x02b4 A[EDGE_INSN: B:394:0x02b4->B:369:0x02b4 BREAK  A[LOOP:0: B:214:0x0019->B:411:0x0019], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC48676NGn A01(String str) {
        String strA0g;
        C50391OQb c50391OQb;
        int i;
        int i2;
        char cCharAt;
        int i3 = 0;
        C24750yX.A0G(str, 0);
        int i4 = 0;
        char c = 0;
        int i5 = 1;
        int iA00 = 0;
        int iA002 = 0;
        int iA003 = 0;
        int iA004 = 0;
        int iA005 = 0;
        int iA006 = 0;
        int iA007 = 0;
        while (true) {
            int length = str.length();
            if (i4 < length) {
                if (c != 0) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 != '+' && cCharAt2 != '-') {
                        if ('0' <= cCharAt2 && cCharAt2 >= ':' && cCharAt2 == 'T') {
                            if (c >= 6) {
                                strA0g = "Only one 'T' designator is allowed";
                                break;
                            }
                            i4++;
                            c = 6;
                        } else {
                            i2 = i4;
                            i = i5;
                            long jA00 = 0;
                            while (i2 < length) {
                            }
                            long j = jA00 * i;
                            String strA0g2 = "Expected a designator after the numerical value";
                            if (i2 != length) {
                            }
                        }
                    } else {
                        i = i5;
                        if (str.charAt(i4) == '-') {
                            i = -i5;
                        }
                        i2 = i4 + 1;
                        if (i2 >= length || '0' > (cCharAt = str.charAt(i2)) || cCharAt >= ':') {
                            break;
                        }
                        long jA002 = 0;
                        while (i2 < length) {
                            char cCharAt3 = str.charAt(i2);
                            if ('0' > cCharAt3 || cCharAt3 >= ':') {
                                break;
                            }
                            try {
                                jA002 = AbstractC53295QAw.A00(AbstractC53294QAv.A00(jA002, 10L), str.charAt(i2) - '0');
                                i2++;
                            } catch (ArithmeticException unused) {
                                A02("The number is too large", i4);
                                throw C0RU.createAndThrow();
                            }
                        }
                        long j2 = jA002 * i;
                        String strA0g22 = "Expected a designator after the numerical value";
                        if (i2 != length) {
                            break;
                        }
                        char upperCase = Character.toUpperCase(str.charAt(i2));
                        String str2 = "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'";
                        if (upperCase == 'Y') {
                            if (c >= 2) {
                                break;
                            }
                            iA003 = A00('Y', i4, j2);
                            c = 2;
                            i4 = i2 + 1;
                        } else if (upperCase == 'M') {
                            if (c < 6) {
                                if (c >= 3) {
                                    break;
                                }
                                iA004 = A00('M', i4, j2);
                                c = 3;
                                i4 = i2 + 1;
                            } else {
                                if (c >= '\b') {
                                    break;
                                }
                                iA006 = A00('M', i4, j2);
                                c = '\b';
                                i4 = i2 + 1;
                            }
                        } else if (upperCase == 'W') {
                            if (c >= 4) {
                                break;
                            }
                            iA002 = A00('W', i4, j2);
                            c = 4;
                            i4 = i2 + 1;
                        } else if (upperCase == 'D') {
                            if (c >= 5) {
                                break;
                            }
                            iA00 = A00('D', i4, j2);
                            c = 5;
                            i4 = i2 + 1;
                        } else if (upperCase != 'H') {
                            if (upperCase != 'S') {
                                if (upperCase != '.' && upperCase != ',') {
                                    break;
                                }
                                i2++;
                                if (i2 >= length) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("Expected designator 'S' after ");
                                    char cCharAt4 = str.charAt(i2 - 1);
                                    break;
                                }
                                int i6 = i2;
                                while (i6 < length) {
                                    char cCharAt5 = str.charAt(i6);
                                    if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                        break;
                                    }
                                    i6++;
                                }
                                int i7 = i6 - i2;
                                if (i7 > 9) {
                                    strA0g22 = "Only the nanosecond fractions of a second are supported";
                                    break;
                                }
                                i3 = Integer.parseInt(AbstractC10760Rg.A0Z(C24750yX.A05(str, i2, i6), AbstractC18140lj.A0X(ConstantsKt.CAMERA_ID_FRONT, 9 - i7)), 10) * i;
                                if (str.charAt(i6) != 'S') {
                                    str2 = "Expected the 'S' designator after a fraction";
                                    break;
                                }
                                if (c >= '\t' || c < 6) {
                                    break;
                                }
                                iA007 = A00('S', i4, j2);
                                i2 = i6;
                            } else {
                                if (c >= '\t' || c < 6) {
                                    break;
                                }
                                iA007 = A00('S', i4, j2);
                            }
                            c = '\t';
                            i4 = i2 + 1;
                        } else {
                            if (c >= 7 || c < 6) {
                                break;
                            }
                            iA005 = A00('H', i4, j2);
                            c = 7;
                            i4 = i2 + 1;
                        }
                    }
                } else {
                    if (i4 + 1 >= length && (str.charAt(i4) == '+' || str.charAt(i4) == '-')) {
                        break;
                    }
                    char cCharAt6 = str.charAt(i4);
                    if (cCharAt6 != '+' && cCharAt6 != '-') {
                        if (cCharAt6 != 'P') {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Expected '+', '-', 'P', got '");
                            sbA0k2.append(str.charAt(i4));
                            strA0g = AnonymousClass001.A0g(sbA0k2, '\'');
                            break;
                        }
                        i4++;
                    } else {
                        if (str.charAt(i4) == '-') {
                            i5 = -1;
                        }
                        int i8 = i4 + 1;
                        if (str.charAt(i8) != 'P') {
                            StringBuilder sbA0k3 = AnonymousClass001.A0k();
                            sbA0k3.append("Expected 'P', got '");
                            sbA0k3.append(str.charAt(i8));
                            A02(AnonymousClass001.A0g(sbA0k3, '\''), i8);
                            break;
                        }
                        i4 += 2;
                    }
                    c = 1;
                }
            } else if (c == 0) {
                strA0g = "Unexpected end of input; 'P' designator is required";
            } else if (c != 6) {
                long j3 = iA00 + (iA002 * 7);
                if (-2147483648L <= j3 && j3 <= 2147483647L) {
                    int i9 = (int) j3;
                    long jA003 = i3;
                    long j4 = (iA003 * 12) + iA004;
                    if (-2147483648L > j4 || j4 > 2147483647L) {
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A0q("The total number of months in ", " years and ", " months overflows an Int", iA003, iA004));
                    }
                    int i10 = (int) j4;
                    long j5 = (((iA005 * 60) + iA006) * 60) + (jA003 / 1000000000) + iA007;
                    try {
                        long j6 = jA003 % 1000000000;
                        if (j5 > 0 && j6 < 0) {
                            j5--;
                            j6 += 1000000000;
                        } else if (j5 < 0 && j6 > 0) {
                            j5++;
                            j6 -= 1000000000;
                        }
                        jA003 = AbstractC53295QAw.A00(AbstractC53294QAv.A00(j5, 1000000000L), j6);
                        if (jA003 != 0) {
                            C50390OQa c50390OQa = new C50390OQa();
                            c50390OQa.A01 = i10;
                            c50390OQa.A00 = i9;
                            c50390OQa.A02 = jA003;
                            c50391OQb = c50390OQa;
                        } else {
                            C50391OQb c50391OQb2 = new C50391OQb();
                            c50391OQb2.A01 = i10;
                            c50391OQb2.A00 = i9;
                            c50391OQb = c50391OQb2;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c50391OQb;
                    } catch (ArithmeticException unused2) {
                        StringBuilder sbA0k4 = AnonymousClass001.A0k();
                        sbA0k4.append("The total number of nanoseconds in ");
                        sbA0k4.append(iA005);
                        sbA0k4.append(" hours, ");
                        sbA0k4.append(iA006);
                        sbA0k4.append(" minutes, ");
                        sbA0k4.append(iA007);
                        sbA0k4.append(" seconds, and ");
                        sbA0k4.append(jA003);
                        throw AnonymousClass001.A0M(" nanoseconds overflows a Long", sbA0k4);
                    }
                }
                A02("The total number of days under 'D' and 'W' designators should fit into an Int", 0);
            } else {
                strA0g = "Unexpected end of input; at least one time component is required after 'T'";
            }
        }
        A02(strA0g, i4);
        throw C0RU.createAndThrow();
    }

    public static final void A02(String str, int i) {
        String strA0F = AbstractC10760Rg.A0F(i, "Parse error at char ", ": ", str);
        C24750yX.A0G(strA0F, 1);
        throw new C52322Pkd(strA0F);
    }

    public final C47R serializer() {
        return OIG.A00;
    }
}
