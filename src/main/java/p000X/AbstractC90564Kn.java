package p000X;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.regex.Pattern;

/* renamed from: X.4Kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC90564Kn extends C4HR {
    public static final C39351nL A0S = AbstractC78133k5.A01;
    public double A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public long A0A;
    public C39381nO A0B;
    public String A0C;
    public BigDecimal A0D;
    public BigInteger A0E;
    public boolean A0F;
    public boolean A0G;
    public int A0H;
    public long A0I;
    public long A0J;
    public EnumC39391nP A0K;
    public C8R0 A0L;
    public boolean A0M;
    public boolean A0N;
    public byte[] A0O;
    public char[] A0P;
    public final C96504fY A0Q;
    public final C39321nI A0R;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC90564Kn(C39321nI c39321nI, int i) {
        C38551lc c38551lc = c39321nI.A0A;
        super(c38551lc, i);
        this.A02 = 1;
        this.A09 = 1;
        this.A06 = 0;
        this.A0R = c39321nI;
        this.A0Q = new C39371nN(c38551lc, c39321nI.A0D);
        this.A0B = new C39381nO((i & EnumC38461lT.STRICT_DUPLICATE_DETECTION._mask) != 0 ? new C111185Jg(this) : null, null, 0, 0, 1, 0);
    }

    public static double A0t(AbstractC90564Kn abstractC90564Kn) {
        String str = abstractC90564Kn.A0C;
        if (str != null) {
            try {
                abstractC90564Kn.A00 = C83213tU.A00(str, abstractC90564Kn.A1c(EnumC64502w5.A03));
                abstractC90564Kn.A0C = null;
            } catch (NumberFormatException e) {
                A10(abstractC90564Kn, e);
                throw C0RU.createAndThrow();
            }
        }
        return abstractC90564Kn.A00;
    }

    public static float A0u(AbstractC90564Kn abstractC90564Kn) {
        String str = abstractC90564Kn.A0C;
        if (str != null) {
            try {
                abstractC90564Kn.A01 = C83213tU.A02(str, abstractC90564Kn.A1c(EnumC64502w5.A03));
                abstractC90564Kn.A0C = null;
            } catch (NumberFormatException e) {
                A10(abstractC90564Kn, e);
                throw C0RU.createAndThrow();
            }
        }
        return abstractC90564Kn.A01;
    }

    public static IllegalArgumentException A0v(C38301lD c38301lD, String str, int i, int i2) {
        String strA00;
        StringBuilder sbA0k;
        String strA002;
        String strA0e;
        if (i <= 32) {
            strA0e = String.format("Illegal white space character (code 0x%s) as character #%d of 4-char base64 unit: can only used between units", AnonymousClass001.A1a(Integer.toHexString(i), i2 + 1));
        } else {
            char c = c38301lD._paddingChar;
            if (i == c) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(C18M.A00(872));
                sbA0k.append(c);
                sbA0k.append(C18M.A00(632));
                sbA0k.append(i2 + 1);
                strA00 = C18M.A00(624);
            } else {
                boolean zIsDefined = Character.isDefined(i);
                strA00 = C18M.A00(638);
                if (!zIsDefined || Character.isISOControl(i)) {
                    sbA0k = AnonymousClass001.A0k();
                    strA002 = C18M.A00(757);
                } else {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(C18M.A00(756));
                    sbA0k.append((char) i);
                    strA002 = "' (code 0x";
                }
                sbA0k.append(strA002);
                C18N.A1Q(sbA0k, i);
            }
            strA0e = AnonymousClass001.A0e(strA00, sbA0k);
        }
        if (str != null) {
            strA0e = AbstractC10760Rg.A0k(strA0e, ": ", str);
        }
        return AnonymousClass001.A0L(strA0e);
    }

    public static BigDecimal A0w(AbstractC90564Kn abstractC90564Kn) {
        BigDecimal bigDecimal = abstractC90564Kn.A0D;
        if (bigDecimal != null) {
            return bigDecimal;
        }
        String str = abstractC90564Kn.A0C;
        if (str == null) {
            throw AnonymousClass001.A0P("cannot get BigDecimal from current parser state");
        }
        try {
            BigDecimal bigDecimalA09 = C83213tU.A09(str, abstractC90564Kn.A1c(EnumC64502w5.A02));
            abstractC90564Kn.A0D = bigDecimalA09;
            abstractC90564Kn.A0C = null;
            return bigDecimalA09;
        } catch (NumberFormatException e) {
            A10(abstractC90564Kn, e);
            throw C0RU.createAndThrow();
        }
    }

    public static BigInteger A0x(AbstractC90564Kn abstractC90564Kn) {
        BigInteger bigInteger = abstractC90564Kn.A0E;
        if (bigInteger != null) {
            return bigInteger;
        }
        String str = abstractC90564Kn.A0C;
        if (str == null) {
            throw AnonymousClass001.A0P("cannot get BigInteger from current parser state");
        }
        try {
            BigInteger bigIntegerA0A = C83213tU.A0A(str, abstractC90564Kn.A1c(EnumC64502w5.A02));
            abstractC90564Kn.A0E = bigIntegerA0A;
            abstractC90564Kn.A0C = null;
            return bigIntegerA0A;
        } catch (NumberFormatException e) {
            A10(abstractC90564Kn, e);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a0, code lost:
    
        if (r1 < 0) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0y(AbstractC90564Kn abstractC90564Kn, int i) {
        int i2;
        char[] cArr;
        float fA02;
        int length;
        int i3;
        String strA0J;
        long jA00;
        double dA00;
        BigDecimal bigDecimalA01;
        String str;
        char[] cArr2;
        int i4;
        long jA08;
        long jA082;
        int iA06;
        if (abstractC90564Kn.A0M) {
            throw abstractC90564Kn.A18("Internal error: _parseNumericValue called when parser instance closed");
        }
        EnumC39391nP enumC39391nP = ((C4HR) abstractC90564Kn).A01;
        if (enumC39391nP == EnumC39391nP.A0B) {
            int i5 = abstractC90564Kn.A0H;
            if (i5 > 9) {
                if (i5 > 18) {
                    if (i5 == 19) {
                        C96504fY c96504fY = abstractC90564Kn.A0Q;
                        char[] cArrA0I = c96504fY.A02 >= 0 ? c96504fY.A08 : c96504fY.A0I();
                        int i6 = c96504fY.A02;
                        if (i6 < 0) {
                            i6 = 0;
                        }
                        if (abstractC90564Kn.A0N) {
                            i6++;
                            str = C83213tU.A01;
                        } else {
                            str = C83213tU.A00;
                        }
                        int length2 = str.length();
                        if (19 >= length2) {
                            if (19 <= length2) {
                                int i7 = 0;
                                while (true) {
                                    int iCharAt = cArrA0I[i6 + i7] - str.charAt(i7);
                                    if (iCharAt == 0) {
                                        i7++;
                                        if (i7 >= length2) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        boolean z = abstractC90564Kn.A0N;
                        long j = 0;
                        int i8 = 0;
                        do {
                            j = (j * 10) + (cArrA0I[i6 + i8] - '0');
                            i8++;
                        } while (i8 < 19);
                        if (z) {
                            j = -j;
                        }
                        abstractC90564Kn.A0A = j;
                    }
                    String strA07 = abstractC90564Kn.A0Q.A07();
                    if (i == 1) {
                        abstractC90564Kn.A2N(((C4HR) abstractC90564Kn).A01, strA07);
                    } else if (i == 2) {
                        abstractC90564Kn.A2O(strA07);
                    } else {
                        i2 = 8;
                        if (i == 8 || i == 32) {
                            abstractC90564Kn.A0C = strA07;
                        } else {
                            abstractC90564Kn.A0E = null;
                            abstractC90564Kn.A0C = strA07;
                            i2 = 4;
                        }
                    }
                    throw C0RU.createAndThrow();
                }
                C96504fY c96504fY2 = abstractC90564Kn.A0Q;
                boolean z2 = abstractC90564Kn.A0N;
                int i9 = c96504fY2.A02;
                if (i9 < 0 || (cArr2 = c96504fY2.A08) == null) {
                    cArr2 = c96504fY2.A07;
                    if (z2) {
                        jA08 = C83213tU.A08(cArr2, 1, c96504fY2.A00 - 1);
                        jA082 = -jA08;
                    } else {
                        i9 = 0;
                        i4 = c96504fY2.A00;
                        jA082 = C83213tU.A08(cArr2, i9, i4);
                    }
                } else if (z2) {
                    jA08 = C83213tU.A08(cArr2, i9 + 1, c96504fY2.A01 - 1);
                    jA082 = -jA08;
                } else {
                    i4 = c96504fY2.A01;
                    jA082 = C83213tU.A08(cArr2, i9, i4);
                }
                if (i5 != 10 || (!z2 ? jA082 <= 2147483647L : jA082 >= -2147483648L)) {
                    abstractC90564Kn.A0A = jA082;
                } else {
                    iA06 = (int) jA082;
                }
                abstractC90564Kn.A06 = 2;
                return;
            }
            iA06 = abstractC90564Kn.A0Q.A06(abstractC90564Kn.A0N);
            abstractC90564Kn.A07 = iA06;
            abstractC90564Kn.A06 = 1;
            return;
        }
        if (enumC39391nP != EnumC39391nP.A0A) {
            throw abstractC90564Kn.A17(enumC39391nP, "Current token (%s) not numeric, can not use numeric value accessors");
        }
        i2 = 16;
        if (i == 16) {
            C96504fY c96504fY3 = abstractC90564Kn.A0Q;
            boolean zA1c = abstractC90564Kn.A1c(EnumC64502w5.A02);
            String str2 = c96504fY3.A04;
            if (str2 != null) {
                bigDecimalA01 = C83213tU.A09(str2, zA1c);
            } else {
                int i10 = c96504fY3.A02;
                if (i10 >= 0) {
                    char[] cArr3 = c96504fY3.A08;
                    int i11 = c96504fY3.A01;
                    Pattern pattern = C83213tU.A03;
                    if (zA1c) {
                        try {
                            bigDecimalA01 = C53953Qjl.A01(cArr3, i10, i11);
                        } catch (ArithmeticException | NumberFormatException e) {
                            throw C4VU.A00(e, cArr3, i10, i11);
                        }
                    } else {
                        bigDecimalA01 = C4VU.A01(cArr3, i10, i11);
                    }
                } else if (c96504fY3.A06) {
                    char[] cArr4 = c96504fY3.A09;
                    if (cArr4 != null) {
                        Pattern pattern2 = C83213tU.A03;
                        if (zA1c) {
                            int length3 = cArr4.length;
                            try {
                                bigDecimalA01 = C53953Qjl.A01(cArr4, 0, length3);
                            } catch (ArithmeticException | NumberFormatException e2) {
                                throw C4VU.A00(e2, cArr4, 0, length3);
                            }
                        } else {
                            bigDecimalA01 = C4VU.A01(cArr4, 0, cArr4.length);
                        }
                    } else {
                        try {
                            char[] cArrA0E = c96504fY3.A0E();
                            Pattern pattern3 = C83213tU.A03;
                            if (zA1c) {
                                int length4 = cArrA0E.length;
                                try {
                                    bigDecimalA01 = C53953Qjl.A01(cArrA0E, 0, length4);
                                } catch (ArithmeticException | NumberFormatException e3) {
                                    throw C4VU.A00(e3, cArrA0E, 0, length4);
                                }
                            } else {
                                bigDecimalA01 = C4VU.A01(cArrA0E, 0, cArrA0E.length);
                            }
                        } catch (IOException e4) {
                            throw new NumberFormatException(e4.getMessage());
                        }
                    }
                } else {
                    char[] cArr5 = c96504fY3.A07;
                    int i12 = c96504fY3.A00;
                    Pattern pattern4 = C83213tU.A03;
                    if (zA1c) {
                        try {
                            bigDecimalA01 = C53953Qjl.A01(cArr5, 0, i12);
                        } catch (ArithmeticException | NumberFormatException e5) {
                            throw C4VU.A00(e5, cArr5, 0, i12);
                        }
                    } else {
                        bigDecimalA01 = C4VU.A01(cArr5, 0, i12);
                    }
                }
            }
            abstractC90564Kn.A0D = bigDecimalA01;
        } else {
            i2 = 8;
            if (i == 8) {
                C96504fY c96504fY4 = abstractC90564Kn.A0Q;
                boolean zA1c2 = abstractC90564Kn.A1c(EnumC64502w5.A03);
                String str3 = c96504fY4.A04;
                if (str3 != null) {
                    dA00 = C83213tU.A00(str3, zA1c2);
                } else {
                    int i13 = c96504fY4.A02;
                    if (i13 >= 0) {
                        dA00 = C83213tU.A01(c96504fY4.A08, i13, c96504fY4.A01, zA1c2);
                    } else if (c96504fY4.A06) {
                        char[] cArr6 = c96504fY4.A09;
                        if (cArr6 != null) {
                            dA00 = C83213tU.A01(cArr6, 0, cArr6.length, zA1c2);
                        } else {
                            try {
                                dA00 = C83213tU.A00(c96504fY4.A07(), zA1c2);
                            } catch (IOException e6) {
                                throw new NumberFormatException(e6.getMessage());
                            }
                        }
                    } else {
                        dA00 = C83213tU.A01(c96504fY4.A07, 0, c96504fY4.A00, zA1c2);
                    }
                }
                abstractC90564Kn.A00 = dA00;
            } else {
                if (i == 32) {
                    C96504fY c96504fY5 = abstractC90564Kn.A0Q;
                    boolean zA1c3 = abstractC90564Kn.A1c(EnumC64502w5.A03);
                    String str4 = c96504fY5.A04;
                    if (str4 != null) {
                        fA02 = C83213tU.A02(str4, zA1c3);
                    } else {
                        int i14 = c96504fY5.A02;
                        if (i14 >= 0) {
                            char[] cArr7 = c96504fY5.A08;
                            int i15 = c96504fY5.A01;
                            Pattern pattern5 = C83213tU.A03;
                            if (zA1c3) {
                                jA00 = C4VB.A00.A00(cArr7, i14, i15);
                                fA02 = Float.intBitsToFloat((int) jA00);
                            } else {
                                strA0J = AbstractC76803hP.A0J(cArr7, i14, i15);
                                fA02 = Float.parseFloat(strA0J);
                            }
                        } else if (c96504fY5.A06) {
                            cArr = c96504fY5.A09;
                            if (cArr != null) {
                                length = cArr.length;
                                i3 = 0;
                                Pattern pattern6 = C83213tU.A03;
                                if (!zA1c3) {
                                    strA0J = AbstractC76803hP.A0J(cArr, 0, length);
                                    fA02 = Float.parseFloat(strA0J);
                                }
                                jA00 = C4VB.A00.A00(cArr, i3, length);
                                fA02 = Float.intBitsToFloat((int) jA00);
                            } else {
                                try {
                                    fA02 = C83213tU.A02(c96504fY5.A07(), zA1c3);
                                } catch (IOException e7) {
                                    throw new NumberFormatException(e7.getMessage());
                                }
                            }
                        } else {
                            cArr = c96504fY5.A07;
                            length = c96504fY5.A00;
                            i3 = 0;
                            Pattern pattern7 = C83213tU.A03;
                            if (!zA1c3) {
                                strA0J = AbstractC76803hP.A0J(cArr, 0, length);
                                fA02 = Float.parseFloat(strA0J);
                            }
                            jA00 = C4VB.A00.A00(cArr, i3, length);
                            fA02 = Float.intBitsToFloat((int) jA00);
                        }
                    }
                    abstractC90564Kn.A01 = fA02;
                    abstractC90564Kn.A06 = 32;
                    return;
                }
                abstractC90564Kn.A00 = 0.0d;
                abstractC90564Kn.A0C = abstractC90564Kn.A0Q.A07();
            }
        }
        abstractC90564Kn.A06 = i2;
    }

    public static void A0z(AbstractC90564Kn abstractC90564Kn, int i, int i2) {
        int i3 = EnumC38461lT.STRICT_DUPLICATE_DETECTION._mask;
        if ((i2 & i3) == 0 || (i & i3) == 0) {
            return;
        }
        C39381nO c39381nO = abstractC90564Kn.A0B;
        c39381nO.A02 = c39381nO.A02 == null ? new C111185Jg(abstractC90564Kn) : null;
        abstractC90564Kn.A0B = c39381nO;
    }

    public static void A10(AbstractC90564Kn abstractC90564Kn, Throwable th) throws C79393mV {
        String strA0k = AbstractC10760Rg.A0k("Malformed numeric value (", C4HR.A0r(abstractC90564Kn.A0C), ")");
        C83703uc c83703ucA20 = abstractC90564Kn.A20();
        C79393mV c79393mV = new C79393mV(strA0k, th);
        c79393mV._location = c83703ucA20;
        c79393mV.A00 = abstractC90564Kn;
        throw c79393mV;
    }

    public abstract char A2Q();

    public int A2R() throws C79393mV {
        if (this.A0M) {
            throw A18("Internal error: _parseNumericValue called when parser instance closed");
        }
        if (super.A01 != EnumC39391nP.A0B || this.A0H > 9) {
            A0y(this, 1);
            if ((this.A06 & 1) == 0) {
                A2a();
            }
            return this.A07;
        }
        int iA06 = this.A0Q.A06(this.A0N);
        this.A07 = iA06;
        this.A06 = 1;
        return iA06;
    }

    public final int A2S(C38301lD c38301lD, char c, int i) {
        if (c == '\\') {
            c = A2Q();
            if (c <= ' ' && i == 0) {
                return -1;
            }
            int iA01 = c38301lD.A01(c);
            if (iA01 >= 0) {
                return iA01;
            }
            if (iA01 == -2 && i >= 2) {
                return iA01;
            }
        }
        throw A0v(c38301lD, null, c, i);
    }

    public final int A2T(C38301lD c38301lD, int i, int i2) {
        if (i == 92) {
            i = A2Q();
            if (i <= 32) {
                if (i2 == 0) {
                    return -1;
                }
            } else if (i <= 127) {
            }
            int i3 = c38301lD.A01[i];
            if (i3 >= 0 || i3 == -2) {
                return i3;
            }
        }
        throw A0v(c38301lD, null, i, i2);
    }

    public final EnumC39391nP A2U(int i, int i2, int i3, boolean z) {
        C38551lc c38551lc = super.A02;
        int i4 = i + i2 + i3;
        if (i4 > c38551lc._maxNumLen) {
            c38551lc.A02(i4);
        }
        this.A0N = z;
        this.A0G = false;
        this.A0H = i;
        this.A06 = 0;
        return EnumC39391nP.A0A;
    }

    public final EnumC39391nP A2V(int i, boolean z) {
        C38551lc c38551lc = super.A02;
        if (i > c38551lc._maxNumLen) {
            c38551lc.A03(i);
        }
        this.A0N = z;
        this.A0G = false;
        this.A0H = i;
        this.A06 = 0;
        return EnumC39391nP.A0B;
    }

    public final EnumC39391nP A2W(String str, double d) {
        C96504fY c96504fY = this.A0Q;
        c96504fY.A08 = null;
        c96504fY.A02 = -1;
        c96504fY.A01 = 0;
        c96504fY.A0A(str.length());
        c96504fY.A04 = str;
        c96504fY.A09 = null;
        if (c96504fY.A06) {
            C96504fY.A01(c96504fY);
        }
        c96504fY.A00 = 0;
        this.A00 = d;
        this.A06 = 8;
        this.A0G = true;
        return EnumC39391nP.A0A;
    }

    public C39281nE A2X() {
        return (((AbstractC78133k5) this).A00 & EnumC38461lT.INCLUDE_SOURCE_IN_LOCATION._mask) != 0 ? this.A0R.A0C : C39281nE.A01;
    }

    public C8R0 A2Y() {
        C8R0 c8r0 = this.A0L;
        if (c8r0 == null) {
            this.A0L = new C8R0((C39311nH) null);
        } else {
            c8r0.A01();
        }
        return this.A0L;
    }

    public String A2Z() {
        return A1a(EnumC38461lT.ALLOW_NON_NUMERIC_NUMBERS) ? "(JSON String, Number (or 'NaN'/'+INF'/'-INF'), Array, Object or token 'null', 'true' or 'false')" : "(JSON String, Number, Array, Object or token 'null', 'true' or 'false')";
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        if (r5 != r3) goto L6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A2a() {
        int iCompareTo;
        int iIntValue;
        BigDecimal bigDecimal;
        int i = this.A06;
        if ((i & 2) != 0) {
            long j = this.A0A;
            iIntValue = (int) j;
        } else if ((i & 4) != 0) {
            BigInteger bigIntegerA0x = A0x(this);
            if (C4HR.A0A.compareTo(bigIntegerA0x) <= 0) {
                iCompareTo = C4HR.A08.compareTo(bigIntegerA0x);
                bigDecimal = bigIntegerA0x;
                if (iCompareTo >= 0) {
                    iIntValue = bigDecimal.intValue();
                    this.A07 = iIntValue;
                    this.A06 |= 1;
                    return;
                }
            }
            A2N(super.A01, A24());
        } else {
            if ((i & 8) != 0) {
                double dA0t = A0t(this);
                if (dA0t >= -2.147483648E9d && dA0t <= 2.147483647E9d) {
                    iIntValue = (int) dA0t;
                    this.A07 = iIntValue;
                    this.A06 |= 1;
                    return;
                }
            } else if ((i & 16) != 0) {
                BigDecimal bigDecimalA0w = A0w(this);
                if (C4HR.A06.compareTo(bigDecimalA0w) <= 0) {
                    iCompareTo = C4HR.A04.compareTo(bigDecimalA0w);
                    bigDecimal = bigDecimalA0w;
                    if (iCompareTo >= 0) {
                    }
                }
            } else {
                C4HR.A0s();
            }
            A2N(super.A01, A24());
        }
        throw C0RU.createAndThrow();
    }

    public void A2b() {
        this.A0Q.A09();
        char[] cArr = this.A0P;
        if (cArr != null) {
            this.A0P = null;
            C39321nI c39321nI = this.A0R;
            char[] cArr2 = c39321nI.A04;
            if (cArr != cArr2 && cArr.length < cArr2.length) {
                throw AnonymousClass001.A0L(C18M.A00(858));
            }
            c39321nI.A04 = null;
            c39321nI.A0D.A01(cArr, 3);
        }
    }

    public abstract void A2c();

    public void A2d(char c) throws C79393mV {
        if (A1a(EnumC38461lT.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER)) {
            return;
        }
        if (c != '\'' || !A1a(EnumC38461lT.ALLOW_SINGLE_QUOTES)) {
            throw AbstractC78133k5.A0W(this, AbstractC10760Rg.A0Z("Unrecognized character escape ", C4HR.A0q(c)));
        }
    }

    public void A2e(int i, char c) throws C79393mV {
        C39381nO c39381nO = this.A0B;
        throw AbstractC78133k5.A0W(this, String.format("Unexpected close marker '%s': expected '%c' (for %s starting at %s)", Character.valueOf((char) i), Character.valueOf(c), c39381nO.A04(), new C83703uc(A2X(), c39381nO.A01, c39381nO.A00, -1L, -1L)));
    }

    public void A2f(int i, int i2) throws C79403mW {
        C39381nO c39381nO = this.A0B;
        C39381nO c39381nO2 = c39381nO.A03;
        if (c39381nO2 == null) {
            int i3 = ((C47o) c39381nO).A01 + 1;
            C111185Jg c111185Jg = c39381nO.A02;
            c39381nO2 = new C39381nO(c111185Jg == null ? null : new C111185Jg(c111185Jg.A03), c39381nO, i3, 1, i, i2);
            c39381nO.A03 = c39381nO2;
        } else {
            ((C47o) c39381nO2).A02 = 1;
            ((C47o) c39381nO2).A00 = -1;
            c39381nO2.A01 = i;
            c39381nO2.A00 = i2;
            c39381nO2.A05 = null;
            c39381nO2.A04 = null;
            C111185Jg c111185Jg2 = c39381nO2.A02;
            if (c111185Jg2 != null) {
                c111185Jg2.A00 = null;
                c111185Jg2.A01 = null;
                c111185Jg2.A02 = null;
            }
        }
        this.A0B = c39381nO2;
        C38551lc c38551lc = super.A02;
        int i4 = ((C47o) c39381nO2).A01;
        if (i4 > c38551lc._maxNestingDepth) {
            c38551lc.A05(i4);
        }
    }

    public void A2g(int i, int i2) throws C79403mW {
        C39381nO c39381nO = this.A0B;
        C39381nO c39381nO2 = c39381nO.A03;
        if (c39381nO2 == null) {
            int i3 = ((C47o) c39381nO).A01 + 1;
            C111185Jg c111185Jg = c39381nO.A02;
            c39381nO2 = new C39381nO(c111185Jg == null ? null : new C111185Jg(c111185Jg.A03), c39381nO, i3, 2, i, i2);
            c39381nO.A03 = c39381nO2;
        } else {
            ((C47o) c39381nO2).A02 = 2;
            ((C47o) c39381nO2).A00 = -1;
            c39381nO2.A01 = i;
            c39381nO2.A00 = i2;
            c39381nO2.A05 = null;
            c39381nO2.A04 = null;
            C111185Jg c111185Jg2 = c39381nO2.A02;
            if (c111185Jg2 != null) {
                c111185Jg2.A00 = null;
                c111185Jg2.A01 = null;
                c111185Jg2.A02 = null;
            }
        }
        this.A0B = c39381nO2;
        C38551lc c38551lc = super.A02;
        int i4 = ((C47o) c39381nO2).A01;
        if (i4 > c38551lc._maxNestingDepth) {
            c38551lc.A05(i4);
        }
    }

    public void A2h(int i, String str) throws C79393mV {
        if (!A1a(EnumC38461lT.ALLOW_UNQUOTED_CONTROL_CHARS) || i > 32) {
            throw AbstractC78133k5.A0W(this, AbstractC10760Rg.A0x("Illegal unquoted character (", C4HR.A0q((char) i), "): has to be escaped using backslash to be included in ", str));
        }
    }

    public void A2i(C38301lD c38301lD) throws C79393mV {
        throw A18(String.format(C18M.A00(868), c38301lD._name, Character.valueOf(c38301lD._paddingChar)));
    }

    public int[] A2j(int[] iArr, int i) throws C79403mW {
        C38551lc c38551lc = super.A02;
        int length = iArr.length;
        c38551lc.A04(length << 2);
        int i2 = length + i;
        if (i2 >= 0) {
            return Arrays.copyOf(iArr, i2);
        }
        throw AnonymousClass001.A0L("Unable to grow array to longer than `Integer.MAX_VALUE`");
    }

    @Override // p000X.C4HR, p000X.AbstractC78133k5, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.A0M) {
            return;
        }
        this.A05 = Math.max(this.A05, this.A04);
        this.A0M = true;
        try {
            A2c();
        } finally {
            A2b();
            this.A0R.close();
        }
    }
}
