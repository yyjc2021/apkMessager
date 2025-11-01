package p000X;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.4MK */
/* loaded from: classes3.dex */
public abstract class C4MK implements Closeable, Flushable {
    public static final C39351nL A01;
    public static final C39351nL A02;
    public static final C39351nL A03;
    public C4MU A00;

    static {
        C39351nL c39351nL;
        C39351nL c39351nLA00 = C39351nL.A00(EnumC83063tC.values());
        A03 = c39351nLA00;
        EnumC83063tC enumC83063tC = EnumC83063tC.CAN_WRITE_FORMATTED_NUMBERS;
        int i = c39351nLA00._enabled;
        int i2 = enumC83063tC._mask | i;
        if (i2 == i) {
            c39351nL = c39351nLA00;
        } else {
            c39351nL = new C39351nL();
            c39351nL._enabled = i2;
        }
        A02 = c39351nL;
        EnumC83063tC enumC83063tC2 = EnumC83063tC.CAN_WRITE_BINARY_NATIVELY;
        int i3 = c39351nLA00._enabled;
        int i4 = enumC83063tC2._mask | i3;
        if (i4 != i3) {
            c39351nLA00 = new C39351nL();
            c39351nLA00._enabled = i4;
        }
        A01 = c39351nLA00;
    }

    public static char A0A(C83053tB c83053tB) {
        char[] cArr = c83053tB.A04;
        int i = c83053tB.A03;
        c83053tB.A03 = i + 1;
        char c = c83053tB.A00;
        cArr[i] = c;
        return c;
    }

    public static int A0B(C38301lD c38301lD, C83053tB c83053tB, int i, int i2) {
        char[] cArr = c83053tB.A04;
        int iA03 = c38301lD.A03(i, cArr, c83053tB.A03);
        c83053tB.A03 = iA03;
        int i3 = i2 - 1;
        if (i3 > 0) {
            return i3;
        }
        int i4 = iA03 + 1;
        c83053tB.A03 = i4;
        cArr[iA03] = '\\';
        c83053tB.A03 = i4 + 1;
        cArr[i4] = 'n';
        return c38301lD._maxLineLength >> 2;
    }

    public static final void A0C(int i, int i2) {
        if (i2 > i) {
            throw C18O.A0T("invalid argument(s) (offset=%d, length=%d) for input array of %d element", C18O.A1a(0, Integer.valueOf(i2), i));
        }
    }

    public static void A0D(C83053tB c83053tB, char c) {
        char[] cArr = c83053tB.A04;
        int i = c83053tB.A03;
        c83053tB.A03 = i + 1;
        cArr[i] = c;
    }

    public static void A0E(C83053tB c83053tB, int i) {
        if (i >= c83053tB.A01) {
            C83053tB.A03(c83053tB);
        }
    }

    public static void A0F(C83053tB c83053tB, Object obj, int i, int i2) {
        System.arraycopy(obj, i, c83053tB.A04, c83053tB.A03, i2);
        c83053tB.A03 += i2;
    }

    public static char[] A0G(C38491lW c38491lW) {
        char[] cArr = c38491lW._quotedChars;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrA03 = C38491lW.A01.A03(c38491lW._value);
        c38491lW._quotedChars = cArrA03;
        return cArrA03;
    }

    public AbstractC91914Qt A0S() {
        return ((C4N7) this).A01;
    }

    public abstract void A0T(EnumC38481lV enumC38481lV);

    public void A0U(C4UL c4ul) throws C91924Qw {
        Object obj = c4ul.A04;
        EnumC39391nP enumC39391nP = c4ul.A00;
        if (A0c()) {
            c4ul.A06 = false;
            A0Z(obj);
        } else {
            String strValueOf = obj instanceof String ? (String) obj : String.valueOf(obj);
            c4ul.A06 = true;
            Integer num = c4ul.A02;
            if (enumC39391nP != EnumC39391nP.A06 && (num == C0RG.A0C || num == C0RG.A0N)) {
                num = C0RG.A00;
                c4ul.A02 = num;
            }
            int iIntValue = num.intValue();
            if (iIntValue != 4 && iIntValue != 3) {
                if (iIntValue == 2) {
                    A13(c4ul.A03);
                    A16(c4ul.A05);
                    A1A(strValueOf);
                    return;
                } else if (iIntValue != 1) {
                    A0l();
                    A1A(strValueOf);
                } else {
                    A0m();
                    A16(strValueOf);
                }
            }
        }
        if (enumC39391nP == EnumC39391nP.A06) {
            A13(c4ul.A03);
        } else if (enumC39391nP == EnumC39391nP.A05) {
            A0l();
        }
    }

    public void A0V(C4UL c4ul) {
        EnumC39391nP enumC39391nP = c4ul.A00;
        if (enumC39391nP == EnumC39391nP.A06) {
            A0j();
        } else if (enumC39391nP == EnumC39391nP.A05) {
            A0i();
        }
        if (c4ul.A06) {
            int iIntValue = c4ul.A02.intValue();
            if (iIntValue == 4) {
                Object obj = c4ul.A04;
                String strValueOf = obj instanceof String ? (String) obj : String.valueOf(obj);
                A16(c4ul.A05);
                A1A(strValueOf);
                return;
            }
            if (iIntValue == 3 || iIntValue == 2) {
                return;
            }
            if (iIntValue != 0) {
                A0j();
            } else {
                A0i();
            }
        }
    }

    public void A0W(Object obj) throws C91924Qw {
        if (obj == null) {
            A0k();
        } else {
            if (!(obj instanceof byte[])) {
                throw new C91924Qw(this, AbstractC10760Rg.A0Z("No native support for writing embedded objects of type ", AnonymousClass001.A0Y(obj)));
            }
            byte[] bArr = (byte[]) obj;
            A0w(C38291lC.A01, bArr, 0, bArr.length);
        }
    }

    public void A0X(Object obj) throws IOException {
        boolean zA1U;
        long jLongValue;
        int iIntValue;
        short sByteValue;
        C4N7 c4n7 = (C4N7) this;
        if (obj == null) {
            c4n7.A0k();
            return;
        }
        AbstractC91914Qt abstractC91914Qt = c4n7.A01;
        if (abstractC91914Qt != null) {
            abstractC91914Qt.A0C(c4n7, obj);
            return;
        }
        if (obj instanceof String) {
            c4n7.A1A((String) obj);
            return;
        }
        if (!(obj instanceof Number)) {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                c4n7.A0w(C38291lC.A01, bArr, 0, bArr.length);
                return;
            }
            if (obj instanceof Boolean) {
                zA1U = AnonymousClass001.A1U(obj);
            } else if (obj instanceof AtomicBoolean) {
                zA1U = ((AtomicBoolean) obj).get();
            }
            c4n7.A1D(zA1U);
            return;
        }
        Number number = (Number) obj;
        if (!(number instanceof Integer)) {
            if (!(number instanceof Long)) {
                if (number instanceof Double) {
                    c4n7.A0o(number.doubleValue());
                    return;
                }
                if (number instanceof Float) {
                    c4n7.A0p(number.floatValue());
                    return;
                }
                if (number instanceof Short) {
                    sByteValue = number.shortValue();
                } else if (number instanceof Byte) {
                    sByteValue = number.byteValue();
                } else if (number instanceof BigInteger) {
                    c4n7.A1C((BigInteger) number);
                    return;
                } else if (number instanceof BigDecimal) {
                    c4n7.A1B((BigDecimal) number);
                    return;
                } else if (number instanceof AtomicInteger) {
                    iIntValue = ((AtomicInteger) number).get();
                } else if (number instanceof AtomicLong) {
                    jLongValue = ((AtomicLong) number).get();
                }
                c4n7.A0g(sByteValue);
                return;
            }
            jLongValue = number.longValue();
            c4n7.A0u(jLongValue);
            return;
        }
        iIntValue = number.intValue();
        c4n7.A0q(iIntValue);
        return;
        throw C18O.A0X("No ObjectCodec defined for the generator, can only serialize simple wrapper types (type passed ", AnonymousClass001.A0Y(obj), ")");
    }

    public void A0Y(Object obj) throws C91924Qw {
        throw new C91924Qw(this, "No native support for writing Object Ids");
    }

    public void A0Z(Object obj) throws C91924Qw {
        throw new C91924Qw(this, "No native support for writing Type Ids");
    }

    public void A0a(String str) throws C91924Qw {
        throw new C91924Qw(this, str);
    }

    public boolean A0b() {
        return false;
    }

    public boolean A0c() {
        return false;
    }

    public boolean A0d(EnumC38481lV enumC38481lV) {
        return AnonymousClass001.A1N(enumC38481lV._mask & ((C4N7) this).A00);
    }

    public void A0e(AnonymousClass447 anonymousClass447) {
        if (!(this instanceof C83053tB)) {
            A18(((C38491lW) anonymousClass447)._value);
            return;
        }
        C83053tB c83053tB = (C83053tB) this;
        char[] cArr = c83053tB.A04;
        int i = c83053tB.A03;
        C38491lW c38491lW = (C38491lW) anonymousClass447;
        String str = c38491lW._value;
        int length = str.length();
        if (i + length <= cArr.length) {
            str.getChars(0, length, cArr, i);
            if (length >= 0) {
                c83053tB.A03 += length;
                return;
            }
        }
        c83053tB.A18(c38491lW._value);
    }

    public void A0f(AnonymousClass447 anonymousClass447) {
        if (!(this instanceof C4N7)) {
            A19(((C38491lW) anonymousClass447)._value);
            return;
        }
        C4N7 c4n7 = (C4N7) this;
        c4n7.A1M("write raw value");
        c4n7.A0e(anonymousClass447);
    }

    public void A0g(short s) {
        if (!(this instanceof C83053tB)) {
            A0q(s);
            return;
        }
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a number");
        if (!((C4N7) c83053tB).A03) {
            A0E(c83053tB, c83053tB.A03 + 6);
            c83053tB.A03 = C83193tS.A01(s, c83053tB.A04, c83053tB.A03);
            return;
        }
        A0E(c83053tB, c83053tB.A03 + 8);
        char[] cArr = c83053tB.A04;
        int i = c83053tB.A03;
        int i2 = i + 1;
        c83053tB.A03 = i2;
        char c = c83053tB.A00;
        cArr[i] = c;
        int iA01 = C83193tS.A01(s, cArr, i2);
        char[] cArr2 = c83053tB.A04;
        c83053tB.A03 = iA01 + 1;
        cArr2[iA01] = c;
    }

    public C47o A0h() {
        return ((C4N7) this).A02;
    }

    public void A0i() {
        C83053tB c83053tB = (C83053tB) this;
        C83073tD c83073tD = ((C4N7) c83053tB).A02;
        if (((C47o) c83073tD).A02 != 1) {
            c83053tB.A0a(AbstractC10760Rg.A0Z("Current context not Array but ", c83073tD.A04()));
            throw C0RU.createAndThrow();
        }
        C4MU c4mu = ((C4MK) c83053tB).A00;
        if (c4mu != null) {
            c4mu.DMG(c83053tB, ((C47o) c83073tD).A00 + 1);
        } else {
            A0E(c83053tB, c83053tB.A03);
            char[] cArr = c83053tB.A04;
            int i = c83053tB.A03;
            c83053tB.A03 = i + 1;
            cArr[i] = ']';
        }
        C83073tD c83073tD2 = ((C4N7) c83053tB).A02;
        c83073tD2.A01 = null;
        ((C4N7) c83053tB).A02 = c83073tD2.A05;
    }

    public void A0j() {
        C83053tB c83053tB = (C83053tB) this;
        C83073tD c83073tD = ((C4N7) c83053tB).A02;
        if (((C47o) c83073tD).A02 != 2) {
            c83053tB.A0a(AbstractC10760Rg.A0Z("Current context not Object but ", c83073tD.A04()));
            throw C0RU.createAndThrow();
        }
        C4MU c4mu = ((C4MK) c83053tB).A00;
        if (c4mu != null) {
            c4mu.DMH(c83053tB, ((C47o) c83073tD).A00 + 1);
        } else {
            A0E(c83053tB, c83053tB.A03);
            char[] cArr = c83053tB.A04;
            int i = c83053tB.A03;
            c83053tB.A03 = i + 1;
            cArr[i] = '}';
        }
        C83073tD c83073tD2 = ((C4N7) c83053tB).A02;
        c83073tD2.A01 = null;
        ((C4N7) c83053tB).A02 = c83073tD2.A05;
    }

    public void A0k() {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a null");
        C83053tB.A04(c83053tB);
    }

    public void A0l() {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("start an array");
        C83073tD c83073tDA08 = ((C4N7) c83053tB).A02.A08();
        ((C4N7) c83053tB).A02 = c83073tDA08;
        ((C4N6) c83053tB).A05.A00(((C47o) c83073tDA08).A01);
        C4MU c4mu = ((C4MK) c83053tB).A00;
        if (c4mu != null) {
            c4mu.DMZ(c83053tB);
            return;
        }
        A0E(c83053tB, c83053tB.A03);
        char[] cArr = c83053tB.A04;
        int i = c83053tB.A03;
        c83053tB.A03 = i + 1;
        cArr[i] = '[';
    }

    public void A0m() {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("start an object");
        C83073tD c83073tDA09 = ((C4N7) c83053tB).A02.A09();
        ((C4N7) c83053tB).A02 = c83073tDA09;
        ((C4N6) c83053tB).A05.A00(((C47o) c83073tDA09).A01);
        C4MU c4mu = ((C4MK) c83053tB).A00;
        if (c4mu != null) {
            c4mu.DMa(c83053tB);
            return;
        }
        A0E(c83053tB, c83053tB.A03);
        char[] cArr = c83053tB.A04;
        int i = c83053tB.A03;
        c83053tB.A03 = i + 1;
        cArr[i] = '{';
    }

    public void A0n(char c) {
        C83053tB c83053tB = (C83053tB) this;
        A0E(c83053tB, c83053tB.A03);
        A0D(c83053tB, c);
    }

    public void A0o(double d) {
        C4N7 c4n7 = (C4N7) this;
        if (!c4n7.A03) {
            String[] strArr = C83193tS.A04;
            if (!(!AbstractC114125Xe.A00(d)) || !c4n7.A0d(EnumC38481lV.QUOTE_NON_NUMERIC_NUMBERS)) {
                c4n7.A1M("write a number");
                c4n7.A18(C83193tS.A0A(d, c4n7.A0d(EnumC38481lV.USE_FAST_DOUBLE_WRITER)));
                return;
            }
        }
        c4n7.A1A(C83193tS.A0A(d, c4n7.A0d(EnumC38481lV.USE_FAST_DOUBLE_WRITER)));
    }

    public void A0p(float f) {
        C4N7 c4n7 = (C4N7) this;
        if (!c4n7.A03) {
            String[] strArr = C83193tS.A04;
            if ((!Float.isInfinite(f) && !Float.isNaN(f)) || !c4n7.A0d(EnumC38481lV.QUOTE_NON_NUMERIC_NUMBERS)) {
                c4n7.A1M("write a number");
                c4n7.A18(C83193tS.A0B(f, c4n7.A0d(EnumC38481lV.USE_FAST_DOUBLE_WRITER)));
                return;
            }
        }
        c4n7.A1A(C83193tS.A0B(f, c4n7.A0d(EnumC38481lV.USE_FAST_DOUBLE_WRITER)));
    }

    public void A0q(int i) {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a number");
        if (!((C4N7) c83053tB).A03) {
            A0E(c83053tB, c83053tB.A03 + 11);
            c83053tB.A03 = C83193tS.A01(i, c83053tB.A04, c83053tB.A03);
            return;
        }
        A0E(c83053tB, c83053tB.A03 + 13);
        char[] cArr = c83053tB.A04;
        int i2 = c83053tB.A03;
        int i3 = i2 + 1;
        c83053tB.A03 = i3;
        char c = c83053tB.A00;
        cArr[i2] = c;
        int iA01 = C83193tS.A01(i, cArr, i3);
        char[] cArr2 = c83053tB.A04;
        c83053tB.A03 = iA01 + 1;
        cArr2[iA01] = c;
    }

    public void A0r(int i, int i2) {
    }

    public void A0s(int i, int i2) {
        C4N7 c4n7 = (C4N7) this;
        int i3 = c4n7.A00;
        int i4 = (i & i2) | ((i2 ^ (-1)) & i3);
        int i5 = i3 ^ i4;
        if (i5 != 0) {
            c4n7.A00 = i4;
            c4n7.A1L(i4, i5);
        }
    }

    public void A0t(long j) {
        A16(Long.toString(j));
    }

    public void A0u(long j) {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a number");
        if (!((C4N7) c83053tB).A03) {
            A0E(c83053tB, c83053tB.A03 + 21);
            c83053tB.A03 = C83193tS.A09(c83053tB.A04, c83053tB.A03, j);
            return;
        }
        A0E(c83053tB, c83053tB.A03 + 23);
        char[] cArr = c83053tB.A04;
        int i = c83053tB.A03;
        int i2 = i + 1;
        c83053tB.A03 = i2;
        char c = c83053tB.A00;
        cArr[i] = c;
        int iA09 = C83193tS.A09(cArr, i2, j);
        char[] cArr2 = c83053tB.A04;
        c83053tB.A03 = iA09 + 1;
        cArr2[iA09] = c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x00ed, code lost:
    
        if (r8 > 0) goto L118;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0v(C38301lD c38301lD, InputStream inputStream, int i) {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a binary value");
        int i2 = c83053tB.A03;
        int i3 = c83053tB.A01;
        if (i2 >= i3) {
            C83053tB.A03(c83053tB);
        }
        char cA0A = A0A(c83053tB);
        C39321nI c39321nI = ((C4N7) c83053tB).A05;
        byte[] bArrA05 = c39321nI.A05();
        try {
            if (i >= 0) {
                int i4 = i;
                int i5 = i3 - 6;
                int i6 = 2;
                int iA0B = c38301lD._maxLineLength >> 2;
                int i7 = -3;
                int i8 = 0;
                int iA00 = 0;
                while (true) {
                    if (i4 <= 2) {
                        if (i4 > 0) {
                            break;
                        }
                    } else {
                        if (i8 > i7) {
                            iA00 = C83053tB.A00(inputStream, bArrA05, i8, iA00, i4);
                            i8 = 0;
                            if (iA00 < 3) {
                                break;
                            } else {
                                i7 = iA00 - 3;
                            }
                        }
                        if (c83053tB.A03 > i5) {
                            C83053tB.A03(c83053tB);
                        }
                        int i9 = i8 + 1;
                        int i10 = bArrA05[i8] << 8;
                        int i11 = i9 + 1;
                        i8 = i11 + 1;
                        i4 -= 3;
                        iA0B = A0B(c38301lD, c83053tB, (((bArrA05[i9] & 255) | i10) << 8) | (bArrA05[i11] & 255), iA0B);
                    }
                }
                int iA002 = C83053tB.A00(inputStream, bArrA05, i8, iA00, i4);
                if (iA002 > 0) {
                    if (c83053tB.A03 > i5) {
                        C83053tB.A03(c83053tB);
                    }
                    int i12 = bArrA05[0] << 16;
                    if (1 < iA002) {
                        i12 |= (bArrA05[1] & 255) << 8;
                    } else {
                        i6 = 1;
                    }
                    c83053tB.A03 = c38301lD.A05(c83053tB.A04, i12, i6, c83053tB.A03);
                    i4 -= i6;
                }
                c83053tB.A0a(AbstractC10760Rg.A0q("Too few bytes available: missing ", " bytes (out of ", ")", i4, i));
                throw C0RU.createAndThrow();
            }
            int i13 = i3 - 6;
            int i14 = 2;
            int iA0B2 = c38301lD._maxLineLength >> 2;
            int i15 = 0;
            int iA003 = 0;
            while (true) {
                iA003 = C83053tB.A00(inputStream, bArrA05, i15, iA003, bArrA05.length);
                if (iA003 < 3) {
                    break;
                }
                int i16 = iA003 - 3;
                i15 = 0;
                do {
                    if (c83053tB.A03 > i13) {
                        C83053tB.A03(c83053tB);
                    }
                    int i17 = i15 + 1;
                    int i18 = bArrA05[i15] << 8;
                    int i19 = i17 + 1;
                    i15 = i19 + 1;
                    iA0B2 = A0B(c38301lD, c83053tB, (((bArrA05[i17] & 255) | i18) << 8) | (bArrA05[i19] & 255), iA0B2);
                } while (i15 <= i16);
            }
            if (iA003 > 0) {
                if (c83053tB.A03 > i13) {
                    C83053tB.A03(c83053tB);
                }
                int i20 = bArrA05[0] << 16;
                if (1 < iA003) {
                    i20 |= (bArrA05[1] & 255) << 8;
                } else {
                    i14 = 1;
                }
                c83053tB.A03 = c38301lD.A05(c83053tB.A04, i20, i14, c83053tB.A03);
            }
            c39321nI.A01(bArrA05);
            if (c83053tB.A03 >= i3) {
                C83053tB.A03(c83053tB);
            }
            A0D(c83053tB, cA0A);
        } catch (Throwable th) {
            c39321nI.A01(bArrA05);
            throw th;
        }
    }

    public void A0w(C38301lD c38301lD, byte[] bArr, int i, int i2) {
        char[] cArr;
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1N(bArr, i, i2);
        c83053tB.A1M("write a binary value");
        int i3 = c83053tB.A03;
        int i4 = c83053tB.A01;
        if (i3 >= i4) {
            C83053tB.A03(c83053tB);
        }
        char[] cArr2 = c83053tB.A04;
        int i5 = c83053tB.A03;
        int iA05 = i5 + 1;
        c83053tB.A03 = iA05;
        char c = c83053tB.A00;
        cArr2[i5] = c;
        int i6 = i2 + i;
        int i7 = i6 - 3;
        int i8 = i4 - 6;
        int i9 = c38301lD._maxLineLength;
        loop0: while (true) {
            int i10 = i9 >> 2;
            while (i <= i7) {
                if (iA05 > i8) {
                    C83053tB.A03(c83053tB);
                }
                int i11 = i + 1;
                int i12 = i11 + 1;
                int i13 = ((bArr[i] << 8) | (bArr[i11] & 255)) << 8;
                i = i12 + 1;
                int i14 = i13 | (bArr[i12] & 255);
                cArr = c83053tB.A04;
                iA05 = c38301lD.A03(i14, cArr, c83053tB.A03);
                c83053tB.A03 = iA05;
                i10--;
                if (i10 <= 0) {
                    break;
                }
            }
            int i15 = iA05 + 1;
            c83053tB.A03 = i15;
            cArr[iA05] = '\\';
            iA05 = i15 + 1;
            c83053tB.A03 = iA05;
            cArr[i15] = 'n';
            i9 = c38301lD._maxLineLength;
        }
        int i16 = i6 - i;
        if (i16 > 0) {
            if (iA05 > i8) {
                C83053tB.A03(c83053tB);
            }
            int i17 = i + 1;
            int i18 = bArr[i] << 16;
            if (i16 == 2) {
                i18 |= (bArr[i17] & 255) << 8;
            }
            iA05 = c38301lD.A05(c83053tB.A04, i18, i16, c83053tB.A03);
            c83053tB.A03 = iA05;
        }
        if (iA05 >= i4) {
            C83053tB.A03(c83053tB);
        }
        A0D(c83053tB, c);
    }

    public void A0x(C4MU c4mu) {
        this.A00 = c4mu;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0y(AnonymousClass447 anonymousClass447) throws IOException {
        int i;
        char cA0A;
        int i2;
        char[] cArrA0G;
        C83053tB c83053tB = (C83053tB) this;
        C38491lW c38491lW = (C38491lW) anonymousClass447;
        int iA07 = ((C4N7) c83053tB).A02.A07(c38491lW._value);
        if (iA07 == 4) {
            c83053tB.A0a("Can not write a field name, expecting a value");
            throw C0RU.createAndThrow();
        }
        boolean z = iA07 == 1;
        C4MU c4mu = ((C4MK) c83053tB).A00;
        if (c4mu != null) {
            if (z) {
                c4mu.DMT(c83053tB);
            } else {
                c4mu.ABE(c83053tB);
            }
            cArrA0G = A0G(c38491lW);
            if (!((C4N6) c83053tB).A02) {
                int i3 = c83053tB.A03;
                i = c83053tB.A01;
                if (i3 >= i) {
                    C83053tB.A03(c83053tB);
                }
                cA0A = A0A(c83053tB);
                c83053tB.A1E(cArrA0G, cArrA0G.length);
                i2 = c83053tB.A03;
                if (i2 >= i) {
                    C83053tB.A03(c83053tB);
                }
                A0D(c83053tB, cA0A);
            }
            c83053tB.A1E(cArrA0G, cArrA0G.length);
            return;
        }
        int i4 = c83053tB.A03 + 1;
        i = c83053tB.A01;
        if (i4 >= i) {
            C83053tB.A03(c83053tB);
        }
        if (z) {
            char[] cArr = c83053tB.A04;
            int i5 = c83053tB.A03;
            c83053tB.A03 = i5 + 1;
            cArr[i5] = ',';
        }
        if (((C4N6) c83053tB).A02) {
            cArrA0G = A0G(c38491lW);
            c83053tB.A1E(cArrA0G, cArrA0G.length);
            return;
        }
        char[] cArr2 = c83053tB.A04;
        int i6 = c83053tB.A03;
        int i7 = i6 + 1;
        c83053tB.A03 = i7;
        cA0A = c83053tB.A00;
        cArr2[i6] = cA0A;
        char[] cArrA0G2 = A0G(c38491lW);
        int length = cArrA0G2.length;
        if (i7 + length > cArr2.length) {
            char[] cArrA0G3 = A0G(c38491lW);
            c83053tB.A1E(cArrA0G3, cArrA0G3.length);
            if (c83053tB.A03 >= i) {
                C83053tB.A03(c83053tB);
            }
            A0D(c83053tB, cA0A);
            return;
        }
        System.arraycopy(cArrA0G2, 0, cArr2, i7, length);
        i2 = c83053tB.A03 + length;
        c83053tB.A03 = i2;
        if (i2 >= i) {
        }
        A0D(c83053tB, cA0A);
    }

    public void A0z(AnonymousClass447 anonymousClass447) throws IOException {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a string");
        int i = c83053tB.A03;
        int i2 = c83053tB.A01;
        if (i >= i2) {
            C83053tB.A03(c83053tB);
        }
        char[] cArr = c83053tB.A04;
        int i3 = c83053tB.A03;
        int i4 = i3 + 1;
        c83053tB.A03 = i4;
        char c = c83053tB.A00;
        cArr[i3] = c;
        C38491lW c38491lW = (C38491lW) anonymousClass447;
        char[] cArrA0G = A0G(c38491lW);
        int length = cArrA0G.length;
        if (i4 + length <= cArr.length) {
            System.arraycopy(cArrA0G, 0, cArr, i4, length);
            int i5 = c83053tB.A03 + length;
            c83053tB.A03 = i5;
            if (i5 >= i2) {
                C83053tB.A03(c83053tB);
            }
            A0D(c83053tB, c);
            return;
        }
        char[] cArrA0G2 = A0G(c38491lW);
        int length2 = cArrA0G2.length;
        if (length2 < 32) {
            if (length2 > i2 - c83053tB.A03) {
                C83053tB.A03(c83053tB);
            }
            A0F(c83053tB, cArrA0G2, 0, length2);
        } else {
            C83053tB.A03(c83053tB);
            c83053tB.A06.write(cArrA0G2, 0, length2);
        }
        if (c83053tB.A03 >= i2) {
            C83053tB.A03(c83053tB);
        }
        A0D(c83053tB, c);
    }

    public void A10(InputStream inputStream, int i) {
        A0v(C38291lC.A01, inputStream, i);
    }

    public void A11(Object obj) {
        if (this instanceof C4N7) {
            C83073tD c83073tD = ((C4N7) this).A02;
            if (c83073tD != null) {
                c83073tD.A01 = obj;
                return;
            }
            return;
        }
        C47o c47oA0h = A0h();
        if (c47oA0h != null) {
            c47oA0h.A05(obj);
        }
    }

    public void A12(Object obj) {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("start an array");
        C83073tD c83073tDA0A = ((C4N7) c83053tB).A02.A0A(obj);
        ((C4N7) c83053tB).A02 = c83073tDA0A;
        ((C4N6) c83053tB).A05.A00(((C47o) c83073tDA0A).A01);
        C4MU c4mu = ((C4MK) c83053tB).A00;
        if (c4mu != null) {
            c4mu.DMZ(c83053tB);
            return;
        }
        A0E(c83053tB, c83053tB.A03);
        char[] cArr = c83053tB.A04;
        int i = c83053tB.A03;
        c83053tB.A03 = i + 1;
        cArr[i] = '[';
    }

    public void A13(Object obj) {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("start an object");
        C83073tD c83073tD = ((C4N7) c83053tB).A02;
        C83073tD c83073tDA0B = c83073tD.A0B(obj);
        ((C4N6) c83053tB).A05.A00(((C47o) c83073tD).A01);
        ((C4N7) c83053tB).A02 = c83073tDA0B;
        C4MU c4mu = ((C4MK) c83053tB).A00;
        if (c4mu != null) {
            c4mu.DMa(c83053tB);
            return;
        }
        A0E(c83053tB, c83053tB.A03);
        char[] cArr = c83053tB.A04;
        int i = c83053tB.A03;
        c83053tB.A03 = i + 1;
        cArr[i] = '{';
    }

    public void A14(Object obj, int i) {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("start an array");
        C83073tD c83073tDA0A = ((C4N7) c83053tB).A02.A0A(obj);
        ((C4N7) c83053tB).A02 = c83073tDA0A;
        ((C4N6) c83053tB).A05.A00(((C47o) c83073tDA0A).A01);
        C4MU c4mu = ((C4MK) c83053tB).A00;
        if (c4mu != null) {
            c4mu.DMZ(c83053tB);
            return;
        }
        A0E(c83053tB, c83053tB.A03);
        char[] cArr = c83053tB.A04;
        int i2 = c83053tB.A03;
        c83053tB.A03 = i2 + 1;
        cArr[i2] = '[';
    }

    public void A15(Object obj, int i) {
        A13(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0061, code lost:
    
        if (((p000X.C4N6) r4).A02 != false) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A16(String str) {
        int i;
        C83053tB c83053tB = (C83053tB) this;
        int iA07 = ((C4N7) c83053tB).A02.A07(str);
        if (iA07 == 4) {
            c83053tB.A0a("Can not write a field name, expecting a value");
            throw C0RU.createAndThrow();
        }
        boolean z = iA07 == 1;
        C4MU c4mu = ((C4MK) c83053tB).A00;
        if (c4mu != null) {
            if (z) {
                c4mu.DMT(c83053tB);
            } else {
                c4mu.ABE(c83053tB);
            }
            if (!((C4N6) c83053tB).A02) {
                int i2 = c83053tB.A03;
                i = c83053tB.A01;
                if (i2 >= i) {
                    C83053tB.A03(c83053tB);
                }
                char cA0A = A0A(c83053tB);
                C83053tB.A07(c83053tB, str);
                if (c83053tB.A03 >= i) {
                    C83053tB.A03(c83053tB);
                }
                A0D(c83053tB, cA0A);
                return;
            }
            C83053tB.A07(c83053tB, str);
            return;
        }
        int i3 = c83053tB.A03 + 1;
        i = c83053tB.A01;
        if (i3 >= i) {
            C83053tB.A03(c83053tB);
        }
        if (z) {
            char[] cArr = c83053tB.A04;
            int i4 = c83053tB.A03;
            c83053tB.A03 = i4 + 1;
            cArr[i4] = ',';
        }
    }

    public void A17(String str) {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a number");
        if (str == null) {
            C83053tB.A04(c83053tB);
        } else if (((C4N7) c83053tB).A03) {
            C83053tB.A06(c83053tB, str);
        } else {
            c83053tB.A18(str);
        }
    }

    public void A18(String str) {
        int i;
        C83053tB c83053tB = (C83053tB) this;
        int length = str.length();
        int i2 = c83053tB.A01;
        int i3 = c83053tB.A03;
        int i4 = i2 - i3;
        if (i4 == 0) {
            C83053tB.A03(c83053tB);
            i3 = c83053tB.A03;
            i4 = i2 - i3;
        }
        if (i4 >= length) {
            str.getChars(0, length, c83053tB.A04, i3);
            i = c83053tB.A03 + length;
        } else {
            str.getChars(0, i4, c83053tB.A04, i3);
            c83053tB.A03 += i4;
            C83053tB.A03(c83053tB);
            i = length - i4;
            while (i > i2) {
                int i5 = i4 + i2;
                str.getChars(i4, i5, c83053tB.A04, 0);
                c83053tB.A02 = 0;
                c83053tB.A03 = i2;
                C83053tB.A03(c83053tB);
                i4 = i5;
                i -= i2;
            }
            str.getChars(i4, i4 + i, c83053tB.A04, 0);
            c83053tB.A02 = 0;
        }
        c83053tB.A03 = i;
    }

    public void A19(String str) {
        C4N7 c4n7 = (C4N7) this;
        c4n7.A1M("write raw value");
        c4n7.A18(str);
    }

    public void A1A(String str) {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a string");
        if (str == null) {
            C83053tB.A04(c83053tB);
            return;
        }
        int i = c83053tB.A03;
        int i2 = c83053tB.A01;
        if (i >= i2) {
            C83053tB.A03(c83053tB);
        }
        char cA0A = A0A(c83053tB);
        C83053tB.A07(c83053tB, str);
        if (c83053tB.A03 >= i2) {
            C83053tB.A03(c83053tB);
        }
        A0D(c83053tB, cA0A);
    }

    public void A1B(BigDecimal bigDecimal) {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a number");
        if (bigDecimal == null) {
            C83053tB.A04(c83053tB);
            return;
        }
        boolean z = ((C4N7) c83053tB).A03;
        String strA1K = c83053tB.A1K(bigDecimal);
        if (z) {
            C83053tB.A06(c83053tB, strA1K);
        } else {
            c83053tB.A18(strA1K);
        }
    }

    public void A1C(BigInteger bigInteger) {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a number");
        if (bigInteger == null) {
            C83053tB.A04(c83053tB);
            return;
        }
        boolean z = ((C4N7) c83053tB).A03;
        String string = bigInteger.toString();
        if (z) {
            C83053tB.A06(c83053tB, string);
        } else {
            c83053tB.A18(string);
        }
    }

    public void A1D(boolean z) {
        int i;
        char c;
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a boolean value");
        A0E(c83053tB, c83053tB.A03 + 5);
        int i2 = c83053tB.A03;
        char[] cArr = c83053tB.A04;
        if (z) {
            cArr[i2] = 't';
            int i3 = i2 + 1;
            cArr[i3] = 'r';
            i = i3 + 1;
            c = 'u';
        } else {
            cArr[i2] = 'f';
            int i4 = i2 + 1;
            cArr[i4] = 'a';
            int i5 = i4 + 1;
            cArr[i5] = 'l';
            i = i5 + 1;
            c = 's';
        }
        cArr[i] = c;
        int i6 = i + 1;
        cArr[i6] = 'e';
        c83053tB.A03 = i6 + 1;
    }

    public void A1E(char[] cArr, int i) throws IOException {
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1O(cArr, i);
        if (i >= 32) {
            C83053tB.A03(c83053tB);
            c83053tB.A06.write(cArr, 0, i);
        } else {
            if (i > c83053tB.A01 - c83053tB.A03) {
                C83053tB.A03(c83053tB);
            }
            A0F(c83053tB, cArr, 0, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0057 A[PHI: r7
      0x0057: PHI (r7v9 int) = (r7v6 int), (r7v10 int) binds: [B:89:0x0053, B:78:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1F(char[] cArr, int i, int i2) throws IOException {
        char c;
        C83053tB c83053tB = (C83053tB) this;
        c83053tB.A1M("write a string");
        int i3 = c83053tB.A03;
        int i4 = c83053tB.A01;
        if (i3 >= i4) {
            C83053tB.A03(c83053tB);
        }
        char cA0A = A0A(c83053tB);
        int i5 = ((C4N6) c83053tB).A00;
        int i6 = i2 + i;
        if (i5 == 0) {
            int[] iArr = ((C4N6) c83053tB).A04;
            int length = iArr.length;
            while (i < i6) {
                int i7 = i;
                do {
                    char c2 = cArr[i7];
                    if (c2 < length && iArr[c2] != 0) {
                        break;
                    } else {
                        i7++;
                    }
                } while (i7 < i6);
                int i8 = i7 - i;
                if (i8 < 32) {
                    if (c83053tB.A03 + i8 > i4) {
                        C83053tB.A03(c83053tB);
                    }
                    if (i8 > 0) {
                        A0F(c83053tB, cArr, i, i8);
                    }
                } else {
                    C83053tB.A03(c83053tB);
                    c83053tB.A06.write(cArr, i, i8);
                }
                if (i7 >= i6) {
                    break;
                }
                i = i7 + 1;
                char c3 = cArr[i7];
                C83053tB.A05(c83053tB, c3, iArr[c3]);
            }
        } else {
            int[] iArr2 = ((C4N6) c83053tB).A04;
            int iMin = Math.min(iArr2.length, i5 + 1);
            int i9 = 0;
            while (i < i6) {
                int i10 = i;
                while (true) {
                    c = cArr[i10];
                    if (c < iMin) {
                        i9 = iArr2[c];
                        if (i9 != 0) {
                            break;
                        }
                        i10++;
                        if (i10 >= i6) {
                            break;
                        }
                    } else if (c > i5) {
                        i9 = -1;
                        break;
                    }
                }
                int i11 = i10 - i;
                if (i11 < 32) {
                    if (c83053tB.A03 + i11 > i4) {
                        C83053tB.A03(c83053tB);
                    }
                    if (i11 > 0) {
                        A0F(c83053tB, cArr, i, i11);
                    }
                } else {
                    C83053tB.A03(c83053tB);
                    c83053tB.A06.write(cArr, i, i11);
                }
                if (i10 >= i6) {
                    break;
                }
                i = i10 + 1;
                C83053tB.A05(c83053tB, c, i9);
            }
        }
        if (c83053tB.A03 >= i4) {
            C83053tB.A03(c83053tB);
        }
        A0D(c83053tB, cA0A);
    }

    public void A1G(double[] dArr, int i) {
        A0C(dArr.length, i);
        A14(dArr, i);
        for (int i2 = 0; i2 < i; i2++) {
            A0o(dArr[i2]);
        }
        A0i();
    }

    public void A1H(int[] iArr, int i) {
        A0C(iArr.length, i);
        A14(iArr, i);
        for (int i2 = 0; i2 < i; i2++) {
            A0q(iArr[i2]);
        }
        A0i();
    }

    public void A1I(long[] jArr, int i) {
        A0C(jArr.length, i);
        A14(jArr, i);
        for (int i2 = 0; i2 < i; i2++) {
            A0u(jArr[i2]);
        }
        A0i();
    }

    public boolean A1J() {
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract void flush();
}
