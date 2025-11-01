package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

/* renamed from: X.58D, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C58D extends C4HR {
    public static final BigDecimal A0a;
    public static final BigDecimal A0b;
    public static final BigDecimal A0c;
    public static final BigDecimal A0d;
    public static final BigInteger A0e;
    public static final BigInteger A0f;
    public static final BigInteger A0g;
    public static final BigInteger A0h;
    public static final BigInteger A0i;
    public static final C39351nL A0l;
    public double A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public long A09;
    public C8R0 A0A;
    public C48384N1w A0B;
    public C58435TFh A0C;
    public C91884Qq A0D;
    public String A0E;
    public BigDecimal A0F;
    public BigInteger A0G;
    public boolean A0H;
    public byte[] A0I;
    public int[] A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public long A0N;
    public long A0O;
    public AbstractC91914Qt A0P;
    public InputStream A0Q;
    public boolean A0R;
    public boolean A0S;
    public byte[] A0T;
    public final C39321nI A0U;
    public final C38521lZ A0V;
    public final C96504fY A0W;
    public final boolean A0X;
    public static final Charset A0j = StandardCharsets.UTF_8;
    public static final int[] A0k = C157997b2.A00;
    public static final double A0Y = Math.pow(2.0d, 10.0d);
    public static final double A0Z = Math.pow(2.0d, -14.0d);

    static {
        C39351nL c39351nL = AbstractC78133k5.A01;
        EnumC39341nK enumC39341nK = EnumC39341nK.EXACT_FLOATS;
        int i = c39351nL._enabled;
        int iAxv = enumC39341nK.Axv() | i;
        if (iAxv != i) {
            c39351nL = new C39351nL();
            c39351nL._enabled = iAxv;
        }
        A0l = c39351nL;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(-2147483648L);
        A0h = bigIntegerValueOf;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(2147483647L);
        A0f = bigIntegerValueOf2;
        BigInteger bigIntegerValueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        A0i = bigIntegerValueOf3;
        BigInteger bigIntegerValueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        A0g = bigIntegerValueOf4;
        A0d = new BigDecimal(bigIntegerValueOf3);
        A0b = new BigDecimal(bigIntegerValueOf4);
        A0c = new BigDecimal(bigIntegerValueOf);
        A0a = new BigDecimal(bigIntegerValueOf2);
        A0e = BigInteger.ONE.shiftLeft(63);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C58D(AbstractC91914Qt abstractC91914Qt, C39321nI c39321nI, C38521lZ c38521lZ, InputStream inputStream, byte[] bArr, int i, int i2, boolean z) {
        C38551lc c38551lc = c39321nI.A0A;
        super(c38551lc, i);
        this.A05 = 0;
        this.A04 = 0;
        this.A0N = 0L;
        this.A0O = 0L;
        this.A0A = null;
        this.A0C = new C58435TFh();
        this.A0S = false;
        this.A0B = new C48384N1w();
        this.A0J = C4HR.A0D;
        this.A06 = 0;
        this.A0U = c39321nI;
        this.A0P = abstractC91914Qt;
        this.A0V = c38521lZ;
        this.A0X = AnonymousClass001.A1S(c38521lZ.A0B);
        this.A0Q = inputStream;
        this.A0I = bArr;
        this.A05 = 0;
        this.A04 = i2;
        this.A0H = z;
        this.A0W = new C39371nN(c38551lc, c39321nI.A0D);
        this.A0D = new C91884Qq((i & EnumC38461lT.STRICT_DUPLICATE_DETECTION._mask) != 0 ? new C111185Jg(this) : null, null, 0, -1);
    }

    public static byte A00(C58D c58d) {
        byte[] bArr = c58d.A0I;
        int i = c58d.A05;
        c58d.A05 = i + 1;
        return bArr[i];
    }

    private final int A01() throws C91854Qn {
        int i = this.A05;
        int i2 = i + 1;
        int i3 = this.A04;
        if (i2 < i3) {
            byte[] bArr = this.A0I;
            int i4 = ((bArr[i] & 255) << 8) + (bArr[i2] & 255);
            this.A05 = i + 2;
            return i4;
        }
        if (i >= i3) {
            A0P();
        }
        byte[] bArr2 = this.A0I;
        int i5 = this.A05;
        int i6 = i5 + 1;
        this.A05 = i6;
        int i7 = bArr2[i5] & 255;
        A0b(this, i6);
        return (i7 << 8) + (A00(this) & 255);
    }

    private final int A02() throws C91854Qn {
        int i = this.A05;
        int i2 = i + 3;
        int i3 = this.A04;
        if (i2 < i3) {
            return A08(this, this.A0I, i);
        }
        if (i >= i3) {
            A0P();
        }
        byte[] bArr = this.A0I;
        int i4 = this.A05;
        int i5 = i4 + 1;
        this.A05 = i5;
        byte b = bArr[i4];
        A0b(this, i5);
        int i6 = b << 8;
        byte[] bArr2 = this.A0I;
        int i7 = this.A05;
        int i8 = i7 + 1;
        this.A05 = i8;
        int i9 = i6 + (bArr2[i7] & 255);
        A0b(this, i8);
        byte[] bArr3 = this.A0I;
        int i10 = this.A05;
        int i11 = i10 + 1;
        this.A05 = i11;
        int i12 = (i9 << 8) + (bArr3[i10] & 255);
        A0b(this, i11);
        return (i12 << 8) + (A00(this) & 255);
    }

    private final int A03() throws C91854Qn {
        int i = this.A05;
        if (i >= this.A04) {
            A0P();
            return A00(this);
        }
        byte b = this.A0I[i];
        this.A05 = i + 1;
        return b;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A04() throws C79393mV {
        int iA05;
        int i = this.A05;
        if (i < this.A02) {
            byte b = this.A0I[i];
            this.A05 = i + 1;
            return b;
        }
        if (i >= this.A04) {
            A0P();
            iA05 = this.A03;
            if (iA05 <= 0) {
                iA05 = A05(3);
                if (iA05 <= 0) {
                    A2M(EnumC39391nP.A0C, ": chunked Text ends with partial UTF-8 character");
                    throw C0RU.createAndThrow();
                }
                A0b(this, this.A05);
            }
        }
        int i2 = this.A05;
        int i3 = iA05 + i2;
        int i4 = this.A04;
        if (i3 <= i4) {
            this.A03 = 0;
            this.A02 = i3;
        } else {
            this.A03 = i3 - i4;
            this.A02 = i4;
        }
        byte[] bArr = this.A0I;
        this.A05 = i2 + 1;
        return bArr[i2];
    }

    private int A05(int i) throws C79393mV {
        A0b(this, this.A05);
        int iA00 = A00(this) & 255;
        if (iA00 == 255) {
            return -1;
        }
        int i2 = iA00 >> 5;
        if (i2 != i) {
            throw A18(String.format("Mismatched chunk in chunked content: expected major type %d but encountered %d (byte 0x%02X)", C18O.A1a(Integer.valueOf(i), Integer.valueOf(i2), iA00)));
        }
        int iA06 = A06(iA00 & 31);
        if (iA06 < 0) {
            throw A17(Integer.valueOf(i), "Illegal chunked-length indicator within chunked-length value (major type %d)");
        }
        return iA06;
    }

    private final int A06(int i) throws C79393mV {
        String string;
        if (i == 31) {
            return -1;
        }
        if (i <= 23) {
            return i;
        }
        int i2 = i - 24;
        if (i2 == 0) {
            A0b(this, this.A05);
            return A00(this) & 255;
        }
        if (i2 == 1) {
            return A01();
        }
        if (i2 == 2) {
            return A02();
        }
        if (i2 == 3) {
            long jA09 = A09();
            if (jA09 >= 0 && jA09 <= 2147483647L) {
                return (int) jA09;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Illegal length for ");
            sbA0k.append(super.A01);
            sbA0k.append(": ");
            sbA0k.append(jA09);
            string = sbA0k.toString();
        } else {
            string = String.format("Invalid 5-bit length indicator for `JsonToken.%s`: 0x%02X; only 0x00-0x17, 0x1F allowed", AnonymousClass001.A1a(super.A01, i));
        }
        throw A18(string);
    }

    private final int A07(int i) throws C79393mV {
        String str;
        Object hexString;
        if (i <= 23) {
            return i;
        }
        int i2 = i - 24;
        if (i2 == 0) {
            A0b(this, this.A05);
            return A00(this) & 255;
        }
        if (i2 == 1) {
            return A01();
        }
        if (i2 == 2) {
            return A02();
        }
        if (i2 == 3) {
            long jA09 = A09();
            if (jA09 >= -2147483648L && jA09 <= 2147483647L) {
                return (int) jA09;
            }
            str = "Illegal Tag value: %d";
            hexString = Long.valueOf(jA09);
        } else {
            str = "Invalid low bits for Tag token: 0x%s";
            hexString = Integer.toHexString(i);
        }
        throw A17(hexString, str);
    }

    public static int A08(C58D c58d, byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = i2 + 1;
        int i4 = (bArr[i] << 24) + ((bArr[i2] & 255) << 16);
        int i5 = i3 + 1;
        int i6 = i4 + ((bArr[i3] & 255) << 8) + (bArr[i5] & 255);
        c58d.A05 = i5 + 1;
        return i6;
    }

    private final long A09() throws C91854Qn {
        int iA02;
        int iA08;
        int i = this.A05;
        if (i + 7 >= this.A04) {
            iA02 = A02();
            iA08 = A02();
        } else {
            byte[] bArr = this.A0I;
            int i2 = i + 1;
            int i3 = i2 + 1;
            int i4 = (bArr[i] << 24) + ((bArr[i2] & 255) << 16);
            int i5 = i3 + 1;
            iA02 = i4 + ((bArr[i3] & 255) << 8) + (bArr[i5] & 255);
            iA08 = A08(this, bArr, i5 + 1);
        }
        return (iA02 << 32) + ((iA08 << 32) >>> 32);
    }

    private EnumC39391nP A0A() throws C91854Qn {
        this.A0C.A00 = 0;
        close();
        A2G();
        super.A01 = null;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private EnumC39391nP A0B(C58435TFh c58435TFh) throws C79393mV {
        int length;
        BigInteger bigInteger;
        EnumC39391nP enumC39391nP;
        boolean z = false;
        if (c58435TFh.A01(2)) {
            if (this.A0S) {
                A0M();
            }
            byte[] bArr = this.A0T;
            length = bArr.length;
            if (length != 0) {
                bigInteger = BigInteger.ZERO;
            } else {
                super.A02.A03(length);
                bigInteger = new BigInteger(bArr);
                if (z) {
                    bigInteger = bigInteger.negate();
                }
            }
            this.A0G = bigInteger;
            this.A06 = 4;
            this.A0C.A00 = 0;
            enumC39391nP = EnumC39391nP.A0B;
        } else if (c58435TFh.A01(3)) {
            z = true;
            if (this.A0S) {
            }
            byte[] bArr2 = this.A0T;
            length = bArr2.length;
            if (length != 0) {
            }
            this.A0G = bigInteger;
            this.A06 = 4;
            this.A0C.A00 = 0;
            enumC39391nP = EnumC39391nP.A0B;
        } else {
            this.A06 = 0;
            enumC39391nP = EnumC39391nP.A07;
        }
        A2L(enumC39391nP);
        return enumC39391nP;
    }

    private EnumC39391nP A0C(C58435TFh c58435TFh) throws C79393mV {
        String strA0i;
        EnumC39391nP enumC39391nP;
        if (c58435TFh.A01(25)) {
            Stack stack = this.A0B.A00;
            if (stack.empty()) {
                strA0i = "String reference outside of a namespace";
            } else if (this.A06 != 1) {
                strA0i = "String reference index too large";
            } else {
                MRX mrx = (MRX) stack.peek();
                int i = this.A07;
                if (i >= 0) {
                    ArrayList arrayList = mrx.A01;
                    if (i < arrayList.size()) {
                        Object obj = arrayList.get(i);
                        if (!(obj instanceof String)) {
                            this.A0T = (byte[]) obj;
                            return A0B(c58435TFh);
                        }
                        this.A0E = (String) obj;
                        enumC39391nP = EnumC39391nP.A0C;
                    }
                }
                strA0i = AbstractC10760Rg.A0i("String reference (", ") out of range", i);
            }
            throw A18(strA0i);
        }
        enumC39391nP = EnumC39391nP.A0B;
        A2L(enumC39391nP);
        return enumC39391nP;
    }

    private String A0D(int i) throws C79393mV {
        this.A0S = false;
        this.A0E = null;
        int i2 = i & 31;
        if (((i >> 5) & 7) != 3) {
            C4HR.A0s();
            throw C0RU.createAndThrow();
        }
        int iA06 = A06(i2);
        if (iA06 > 0) {
            return (this.A04 - this.A05 >= iA06 || (this.A0I.length >= iA06 && A0f(iA06))) ? A0I(iA06) : A0H(iA06);
        }
        if (iA06 != 0) {
            A0Q();
            return this.A0W.A07();
        }
        C96504fY c96504fY = this.A0W;
        c96504fY.A02 = -1;
        c96504fY.A00 = 0;
        c96504fY.A01 = 0;
        c96504fY.A08 = null;
        c96504fY.A04 = null;
        c96504fY.A09 = null;
        if (!c96504fY.A06) {
            return "";
        }
        C96504fY.A01(c96504fY);
        return "";
    }

    private final String A0E(int i) throws C79393mV {
        byte b;
        C96504fY c96504fY = this.A0W;
        char[] cArrA0F = c96504fY.A0F();
        if (cArrA0F.length < i) {
            cArrA0F = c96504fY.A07;
            if (cArrA0F.length < i) {
                cArrA0F = Arrays.copyOf(cArrA0F, i);
                c96504fY.A07 = cArrA0F;
            }
        }
        int i2 = this.A05;
        this.A05 = i2 + i;
        int[] iArr = A0k;
        byte[] bArr = this.A0I;
        int i3 = i2 + i;
        int i4 = 0;
        while (true) {
            int i5 = bArr[i2] & 255;
            if (iArr[i5] != 0) {
                while (i2 < i3) {
                    int i6 = i2 + 1;
                    int i7 = bArr[i2] & 255;
                    int i8 = iArr[i7];
                    if (i8 != 0) {
                        if (i6 + i8 > i3) {
                            throw A18(String.format("Truncated UTF-8 character in Map key (%d bytes): byte 0x%02X at offset #%d indicated %d more bytes needed", AbstractC93764aE.A1L(i, i7, (i - (i3 - i6)) - 1, i8)));
                        }
                        if (i8 == 1) {
                            i2 = i6 + 1;
                            b = bArr[i6];
                            if ((b & 192) == 128) {
                                i7 = ((i7 & 31) << 6) | (b & 63);
                            } else {
                                A0X(b & 255, i2);
                            }
                        } else if (i8 == 2) {
                            i2 = i6 + 1;
                            b = bArr[i6];
                            if ((b & 192) == 128) {
                                int i9 = i2 + 1;
                                byte b2 = bArr[i2];
                                if ((b2 & 192) != 128) {
                                    A0X(b2 & 255, i9);
                                } else {
                                    i7 = ((i7 & 15) << 12) | ((b & 63) << 6) | (b2 & 63);
                                    i2 = i9;
                                }
                            } else {
                                A0X(b & 255, i2);
                            }
                        } else {
                            if (i8 != 3) {
                                throw A17(Integer.toHexString(i7), "Invalid UTF-8 byte 0x%s in Object property name");
                            }
                            int i10 = i6 + 1;
                            int i11 = i10 + 1;
                            i2 = i11 + 1;
                            int i12 = (((((i7 & 7) << 18) | ((bArr[i6] & 63) << 12)) | ((bArr[i10] & 63) << 6)) | (bArr[i11] & 63)) - 65536;
                            cArrA0F[i4] = (char) ((i12 >> 10) | 55296);
                            i7 = (i12 & 1023) | 56320;
                            i4++;
                        }
                        throw C0RU.createAndThrow();
                    }
                    i2 = i6;
                    cArrA0F[i4] = (char) i7;
                    i4++;
                }
                return c96504fY.A08(i4);
            }
            int i13 = i4 + 1;
            cArrA0F[i4] = (char) i5;
            i2++;
            if (i2 == i3) {
                return c96504fY.A08(i13);
            }
            i4 = i13;
        }
    }

    private final String A0F(int i) throws IOException {
        if (i == 0) {
            return "";
        }
        if (this.A04 - this.A05 < i) {
            if (i >= this.A0I.length) {
                return A0H(i);
            }
            A0U(i);
        }
        if (!this.A0X) {
            return A0E(i);
        }
        String strA0G = A0G(i);
        if (strA0G == null) {
            return A0J(i, A0E(i));
        }
        this.A05 += i;
        return strA0G;
    }

    private final String A0G(int i) {
        int i2;
        if (i < 5) {
            int i3 = this.A05;
            byte[] bArr = this.A0I;
            int i4 = (bArr[i3] & 255) | (-256);
            if (i > 1) {
                int i5 = i3 + 1;
                i4 = (i4 << 8) + (bArr[i5] & 255);
                if (i > 2) {
                    int i6 = i5 + 1;
                    i4 = (bArr[i6] & 255) + (i4 << 8);
                    if (i > 3) {
                        i4 = (i4 << 8) + (bArr[i6 + 1] & 255);
                    }
                }
            }
            this.A0K = i4;
            return this.A0V.A05(i4);
        }
        byte[] bArr2 = this.A0I;
        int i7 = this.A05;
        int i8 = i7 + 1;
        int i9 = i8 + 1;
        int i10 = (((bArr2[i7] & 255) << 8) | (bArr2[i8] & 255)) << 8;
        int i11 = i9 + 1;
        int i12 = (i10 | (bArr2[i9] & 255)) << 8;
        int i13 = i11 + 1;
        int i14 = i12 | (bArr2[i11] & 255);
        int i15 = i13 + 1;
        int i16 = bArr2[i13] & 255;
        if (i < 9) {
            int i17 = i16 | (-256);
            int i18 = i - 5;
            if (i18 > 0) {
                int i19 = i15 + 1;
                i17 = (i17 << 8) + (bArr2[i15] & 255);
                if (i18 > 1) {
                    int i20 = i19 + 1;
                    i17 = (i17 << 8) + (bArr2[i19] & 255);
                    if (i18 > 2) {
                        i17 = (i17 << 8) + (bArr2[i20] & 255);
                    }
                }
            }
            this.A0K = i14;
            this.A0L = i17;
            return this.A0V.A06(i14, i17);
        }
        int i21 = i15 + 1;
        int i22 = i21 + 1;
        int i23 = ((((bArr2[i15] & 255) | (i16 << 8)) << 8) | (bArr2[i21] & 255)) << 8;
        int i24 = i22 + 1;
        int i25 = i23 | (bArr2[i22] & 255);
        if (i < 13) {
            int i26 = i24 + 1;
            int i27 = (bArr2[i24] & 255) | (-256);
            int i28 = i - 9;
            if (i28 > 0) {
                int i29 = i26 + 1;
                i27 = (i27 << 8) + (bArr2[i26] & 255);
                if (i28 > 1) {
                    int i30 = i29 + 1;
                    i27 = (i27 << 8) + (bArr2[i29] & 255);
                    if (i28 > 2) {
                        i27 = (i27 << 8) + (bArr2[i30] & 255);
                    }
                }
            }
            this.A0K = i14;
            this.A0L = i25;
            this.A0M = i27;
            return this.A0V.A07(i14, i25, i27);
        }
        int i31 = (i + 3) >> 2;
        int[] iArrCopyOf = this.A0J;
        if (i31 > iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i31 + 4);
            this.A0J = iArrCopyOf;
        }
        iArrCopyOf[0] = i14;
        iArrCopyOf[1] = i25;
        int i32 = this.A05 + 8;
        int i33 = i - 8;
        byte[] bArr3 = this.A0I;
        int i34 = 2;
        while (true) {
            int i35 = i32 + 1;
            int i36 = i35 + 1;
            int i37 = (((bArr3[i32] & 255) << 8) | (bArr3[i35] & 255)) << 8;
            int i38 = i36 + 1;
            int i39 = (i37 | (bArr3[i36] & 255)) << 8;
            i32 = i38 + 1;
            int i40 = i39 | (bArr3[i38] & 255);
            i2 = i34 + 1;
            iArrCopyOf[i34] = i40;
            i33 -= 4;
            if (i33 <= 3) {
                break;
            }
            i34 = i2;
        }
        if (i33 > 0) {
            int i41 = (bArr3[i32] & 255) | (-256);
            if (i33 > 1) {
                int i42 = i32 + 1;
                i41 = (i41 << 8) + (bArr3[i42] & 255);
                if (i33 > 2) {
                    i41 = (i41 << 8) + (bArr3[i42 + 1] & 255);
                }
            }
            iArrCopyOf[i2] = i41;
            i2++;
        }
        return this.A0V.A09(iArrCopyOf, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        throw A18(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b2, code lost:
    
        r1 = r8 & 255;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A0H(int i) throws C79393mV {
        String strA0Z;
        int i2;
        int i3;
        int i4;
        int iA03;
        C96504fY c96504fY = this.A0W;
        char[] cArrA0F = c96504fY.A0F();
        int[] iArr = A0k;
        int length = cArrA0F.length;
        int i5 = 0;
        while (true) {
            i--;
            if (i < 0) {
                String strA08 = c96504fY.A08(i5);
                Stack stack = this.A0B.A00;
                if (!stack.empty() && A0g(stack, i)) {
                    ((MRX) stack.peek()).A01.add(strA08);
                    this.A0E = strA08;
                }
                return strA08;
            }
            int iA032 = A03() & 255;
            int i6 = iArr[iA032];
            if (i6 != 0 || i5 >= length) {
                i -= i6;
                if (i < 0) {
                    strA0Z = "Malformed UTF-8 character at the end of a (non-chunked) text segment";
                    break;
                }
                if (i6 != 0) {
                    if (i6 == 1) {
                        int iA033 = A03();
                        if ((iA033 & 192) != 128) {
                            i2 = iA033 & 255;
                            break;
                        }
                        i3 = (iA032 & 31) << 6;
                        i4 = iA033 & 63;
                        iA032 = i3 | i4;
                    } else if (i6 == 2) {
                        int i7 = iA032 & 15;
                        iA03 = A03();
                        if ((iA03 & 192) != 128) {
                            break;
                        }
                        int i8 = (i7 << 6) | (iA03 & 63);
                        iA03 = A03();
                        if ((iA03 & 192) != 128) {
                            break;
                        }
                        i3 = i8 << 6;
                        i4 = iA03 & 63;
                        iA032 = i3 | i4;
                    } else if (i6 == 3) {
                        iA03 = A03();
                        if ((iA03 & 192) != 128) {
                            break;
                        }
                        int i9 = ((iA032 & 7) << 6) | (iA03 & 63);
                        iA03 = A03();
                        if ((iA03 & 192) != 128) {
                            break;
                        }
                        int i10 = (i9 << 6) | (iA03 & 63);
                        iA03 = A03();
                        if ((iA03 & 192) != 128) {
                            break;
                        }
                        int i11 = ((i10 << 6) | (iA03 & 63)) - 65536;
                        if (i5 >= cArrA0F.length) {
                            cArrA0F = c96504fY.A0G();
                            length = cArrA0F.length;
                            i5 = 0;
                        }
                        cArrA0F[i5] = (char) ((i11 >> 10) | 55296);
                        iA032 = 56320 | (i11 & 1023);
                        i5++;
                    } else {
                        strA0Z = AbstractC10760Rg.A0Z("Invalid UTF-8 start byte 0x", Integer.toHexString(iA032));
                        break;
                    }
                }
                if (i5 >= length) {
                    cArrA0F = c96504fY.A0G();
                    length = cArrA0F.length;
                    i5 = 0;
                }
            }
            cArrA0F[i5] = (char) iA032;
            i5++;
        }
        A0X(i2, this.A05);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f7, code lost:
    
        A0X(r9 & 255, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0100, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0101, code lost:
    
        r1 = r8.A08(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0105, code lost:
    
        if (r6 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0107, code lost:
    
        r6.A01.add(r1);
        r14.A0E = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010e, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A0I(int i) throws C79393mV {
        String strA0Z;
        int i2;
        byte b;
        C96504fY c96504fY = this.A0W;
        char[] cArrA0F = c96504fY.A0F();
        if (cArrA0F.length <= i) {
            int i3 = i + 1;
            cArrA0F = c96504fY.A07;
            if (cArrA0F.length < i3) {
                cArrA0F = Arrays.copyOf(cArrA0F, i3);
                c96504fY.A07 = cArrA0F;
            }
        }
        Stack stack = this.A0B.A00;
        MRX mrx = (stack.empty() || !A0g(stack, i)) ? null : (MRX) stack.peek();
        int i4 = this.A05;
        int i5 = i4 + i;
        this.A05 = i5;
        byte[] bArr = this.A0I;
        int i6 = 0;
        while (true) {
            byte b2 = bArr[i4];
            if (b2 < 0) {
                int[] iArr = A0k;
                while (true) {
                    int i7 = i4 + 1;
                    int i8 = bArr[i4] & 255;
                    int i9 = iArr[i8];
                    if (i9 == 0) {
                        i4 = i7;
                    } else if (i7 + i9 <= i5) {
                        if (i9 == 1) {
                            i4 = i7 + 1;
                            b = bArr[i7];
                            if ((b & 192) != 128) {
                                break;
                            }
                            i8 = ((i8 & 31) << 6) | (b & 63);
                        } else if (i9 == 2) {
                            i4 = i7 + 1;
                            b = bArr[i7];
                            if ((b & 192) != 128) {
                                break;
                            }
                            int i10 = i4 + 1;
                            byte b3 = bArr[i4];
                            if ((b3 & 192) != 128) {
                                A0X(b3 & 255, i10);
                                break;
                            }
                            i8 = ((i8 & 15) << 12) | ((b & 63) << 6) | (b3 & 63);
                            i4 = i10;
                        } else {
                            if (i9 != 3) {
                                strA0Z = AbstractC10760Rg.A0Z("Invalid UTF-8 start byte 0x", Integer.toHexString(i8));
                                break;
                            }
                            int i11 = i7 + 1;
                            int i12 = ((i8 & 7) << 18) | ((bArr[i7] & 63) << 12);
                            int i13 = i11 + 1;
                            i4 = i13 + 1;
                            int i14 = ((i12 | ((bArr[i11] & 63) << 6)) | (bArr[i13] & 63)) - 65536;
                            cArrA0F[i6] = (char) ((i14 >> 10) | 55296);
                            i8 = (i14 & 1023) | 56320;
                            i6++;
                        }
                    } else {
                        strA0Z = String.format("Truncated UTF-8 character in Unicode String value (%d bytes): byte 0x%02X at offset #%d indicated %d more bytes needed", AbstractC93764aE.A1L(i, i8, (i - (i5 - i7)) - 1, i9));
                        break;
                    }
                    i2 = i6 + 1;
                    cArrA0F[i6] = (char) i8;
                    if (i4 < i5) {
                        i6 = i2;
                    } else if (i4 > i5) {
                        strA0Z = "Malformed UTF-8 character at the end of a (non-chunked) text segment";
                    }
                }
                throw A18(strA0Z);
            }
            i2 = i6 + 1;
            cArrA0F[i6] = (char) b2;
            i4++;
            if (i4 == i5) {
                break;
            }
            i6 = i2;
        }
    }

    private final String A0J(int i, String str) throws C79403mW {
        C38521lZ c38521lZ;
        int iA00;
        int[] iArr;
        int i2;
        int i3;
        if (i < 5) {
            c38521lZ = this.A0V;
            int i4 = this.A0K;
            C38521lZ.A02(c38521lZ);
            C39471nj c39471nj = c38521lZ.A0C;
            if (c39471nj != null) {
                str = c39471nj.A00(str);
            }
            int i5 = i4 ^ c38521lZ.A0A;
            int i6 = i5 + (i5 >>> 16);
            int i7 = i6 ^ (i6 << 3);
            iA00 = C38521lZ.A00(c38521lZ, i7 + (i7 >>> 12));
            iArr = c38521lZ.A08;
            iArr[iA00] = i4;
            i2 = iA00 + 3;
            i3 = 1;
        } else if (i < 9) {
            c38521lZ = this.A0V;
            int i8 = this.A0K;
            int i9 = this.A0L;
            C38521lZ.A02(c38521lZ);
            C39471nj c39471nj2 = c38521lZ.A0C;
            if (c39471nj2 != null) {
                str = c39471nj2.A00(str);
            }
            int i10 = i8 + (i8 >>> 15);
            int i11 = ((i10 ^ (i10 >>> 9)) + (i9 * 33)) ^ c38521lZ.A0A;
            int i12 = i11 + (i11 >>> 16);
            int i13 = i12 ^ (i12 >>> 4);
            iA00 = C38521lZ.A00(c38521lZ, i13 + (i13 << 3));
            iArr = c38521lZ.A08;
            iArr[iA00] = i8;
            iArr[iA00 + 1] = i9;
            i2 = iA00 + 3;
            i3 = 2;
        } else {
            if (i >= 13) {
                return this.A0V.A08(str, this.A0J, (i + 3) >> 2);
            }
            c38521lZ = this.A0V;
            int i14 = this.A0K;
            int i15 = this.A0L;
            int i16 = this.A0M;
            C38521lZ.A02(c38521lZ);
            C39471nj c39471nj3 = c38521lZ.A0C;
            if (c39471nj3 != null) {
                str = c39471nj3.A00(str);
            }
            int i17 = i14 ^ c38521lZ.A0A;
            int i18 = (((i17 + (i17 >>> 9)) * 31) + i15) * 33;
            int i19 = (i18 + (i18 >>> 15)) ^ i16;
            int i20 = i19 + (i19 >>> 4);
            int i21 = i20 + (i20 >>> 15);
            iA00 = C38521lZ.A00(c38521lZ, i21 ^ (i21 << 9));
            iArr = c38521lZ.A08;
            iArr[iA00] = i14;
            iArr[iA00 + 1] = i15;
            iArr[iA00 + 2] = i16;
            i2 = iA00 + 3;
            i3 = 3;
        }
        iArr[i2] = i3;
        c38521lZ.A09[iA00 >> 2] = str;
        c38521lZ.A00++;
        return str;
    }

    private void A0K() throws C79393mV {
        EnumC39391nP enumC39391nP = super.A01;
        if (enumC39391nP == EnumC39391nP.A0B || enumC39391nP == EnumC39391nP.A0A) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Current token (");
        sbA0k.append(enumC39391nP);
        throw A18(AnonymousClass001.A0e(") not numeric, can not use numeric value accessors", sbA0k));
    }

    private void A0L() throws IOException {
        InputStream inputStream = this.A0Q;
        if (inputStream != null) {
            if (this.A0U.A0E || A1c(EnumC64502w5.A01)) {
                inputStream.close();
            }
            this.A0Q = null;
        }
    }

    private void A0M() throws C79393mV {
        this.A0S = false;
        this.A0E = null;
        int i = this.A08;
        int i2 = (i >> 5) & 7;
        int i3 = i & 31;
        if (i2 != 3) {
            if (i2 == 2) {
                this.A0T = A0h(A06(i3));
                return;
            } else {
                C4HR.A0s();
                throw C0RU.createAndThrow();
            }
        }
        int iA06 = A06(i3);
        if (iA06 > 0) {
            if (this.A04 - this.A05 >= iA06 || (this.A0I.length >= iA06 && A0f(iA06))) {
                A0I(iA06);
                return;
            } else {
                A0H(iA06);
                return;
            }
        }
        if (iA06 < 0) {
            A0Q();
            return;
        }
        C96504fY c96504fY = this.A0W;
        c96504fY.A02 = -1;
        c96504fY.A00 = 0;
        c96504fY.A01 = 0;
        c96504fY.A08 = null;
        c96504fY.A04 = null;
        c96504fY.A09 = null;
        if (c96504fY.A06) {
            C96504fY.A01(c96504fY);
        }
    }

    private void A0N() throws C79393mV {
        String strA0F;
        C91884Qq c91884Qq = this.A0D;
        int i = ((C47o) c91884Qq).A02;
        if (i == 0) {
            strA0F = "Unexpected Break (0xFF) token in Root context";
        } else {
            strA0F = AbstractC10760Rg.A0F(c91884Qq.A00, "Unexpected Break (0xFF) token in definite length (", ") ", i == 2 ? "Object" : "Array");
        }
        throw A18(strA0F);
    }

    private void A0O() throws C79393mV {
        this.A0S = false;
        int i = this.A08;
        int i2 = (i >> 5) & 7;
        if (i2 == 3 || i2 == 2) {
            int iA00 = i & 31;
            if (iA00 > 23) {
                if (iA00 != 31) {
                    switch (iA00) {
                        case 24:
                            A0b(this, this.A05);
                            iA00 = A00(this) & 255;
                            break;
                        case 25:
                            iA00 = A01();
                            break;
                        case 26:
                            iA00 = A02();
                            break;
                        case 27:
                            A0Y(A09());
                            return;
                    }
                } else {
                    while (true) {
                        A0b(this, this.A05);
                        int iA002 = A00(this) & 255;
                        if (iA002 == 255) {
                            return;
                        }
                        int i3 = iA002 >> 5;
                        if (i3 != i2) {
                            throw A18(String.format("Mismatched chunk in chunked content: expected %d but encountered %s", Integer.valueOf(i2), Integer.valueOf(i3)));
                        }
                        int iA003 = iA002 & 31;
                        if (iA003 <= 23) {
                            if (iA003 > 0) {
                                A0S(iA003);
                            }
                        } else {
                            if (iA003 == 31) {
                                throw A17(Integer.valueOf(i2), "Invalid chunked-length indicator within chunked-length value (type %d)");
                            }
                            switch (iA003) {
                                case 24:
                                    A0b(this, this.A05);
                                    iA003 = A00(this) & 255;
                                    break;
                                case 25:
                                    iA003 = A01();
                                    break;
                                case 26:
                                    iA003 = A02();
                                    break;
                                case 27:
                                    A0Y(A09());
                                    continue;
                                default:
                                    i = this.A08;
                                    break;
                            }
                            A0S(iA003);
                        }
                    }
                }
                A0R(i);
            } else if (iA00 <= 0) {
                return;
            }
            A0S(iA00);
            return;
        }
        C4HR.A0s();
        throw C0RU.createAndThrow();
    }

    private void A0P() throws C91854Qn {
        if (A0d()) {
            return;
        }
        A2H();
        throw C0RU.createAndThrow();
    }

    private final void A0Q() throws C79393mV {
        int i;
        int i2;
        int i3;
        int iA04;
        C96504fY c96504fY = this.A0W;
        char[] cArrA0F = c96504fY.A0F();
        int[] iArr = A0k;
        int length = cArrA0F.length;
        byte[] bArr = this.A0I;
        this.A02 = this.A05;
        this.A03 = 0;
        int i4 = 0;
        while (true) {
            int i5 = this.A05;
            if (i5 >= this.A02) {
                if (this.A03 == 0) {
                    int iA05 = A05(3);
                    if (iA05 > 0) {
                        this.A03 = iA05;
                        i5 = this.A05;
                        int i6 = i5 + iA05;
                        int i7 = this.A04;
                        if (i6 <= i7) {
                            this.A03 = 0;
                            this.A02 = i6;
                        } else {
                            this.A03 = i6 - i7;
                            this.A02 = i7;
                        }
                    } else if (iA05 != 0) {
                        c96504fY.A00 = i4;
                        return;
                    }
                }
                if (i5 >= this.A04) {
                    A0P();
                    i5 = this.A05;
                    int i8 = i5 + this.A03;
                    int i9 = this.A04;
                    if (i8 <= i9) {
                        this.A03 = 0;
                        this.A02 = i8;
                    } else {
                        this.A03 = i8 - i9;
                        this.A02 = i9;
                    }
                }
            }
            this.A05 = i5 + 1;
            int i10 = bArr[i5] & 255;
            int i11 = iArr[i10];
            if (i11 == 0) {
                if (i4 >= length) {
                }
                cArrA0F[i4] = (char) i10;
                i4++;
            } else if (i11 == 1) {
                int iA042 = A04();
                if ((iA042 & 192) != 128) {
                    i = iA042 & 255;
                    break;
                } else {
                    i2 = (i10 & 31) << 6;
                    i3 = iA042 & 63;
                    i10 = i2 | i3;
                }
            } else if (i11 == 2) {
                int i12 = i10 & 15;
                iA04 = A04();
                if ((iA04 & 192) != 128) {
                    break;
                }
                int i13 = (i12 << 6) | (iA04 & 63);
                iA04 = A04();
                if ((iA04 & 192) != 128) {
                    break;
                }
                i2 = i13 << 6;
                i3 = iA04 & 63;
                i10 = i2 | i3;
            } else if (i11 == 3) {
                iA04 = A04();
                if ((iA04 & 192) != 128) {
                    break;
                }
                int i14 = ((i10 & 7) << 6) | (iA04 & 63);
                iA04 = A04();
                if ((iA04 & 192) != 128) {
                    break;
                }
                int i15 = (i14 << 6) | (iA04 & 63);
                iA04 = A04();
                if ((iA04 & 192) != 128) {
                    break;
                }
                int i16 = ((i15 << 6) | (iA04 & 63)) - 65536;
                if (i4 >= cArrA0F.length) {
                    cArrA0F = c96504fY.A0G();
                    length = cArrA0F.length;
                    i4 = 0;
                }
                cArrA0F[i4] = (char) ((i16 >> 10) | 55296);
                i10 = 56320 | (i16 & 1023);
                i4++;
            } else {
                throw A18(AbstractC10760Rg.A0Z("Invalid UTF-8 start byte 0x", Integer.toHexString(i10)));
            }
            if (i4 >= length) {
                cArrA0F = c96504fY.A0G();
                length = cArrA0F.length;
                i4 = 0;
            }
            cArrA0F[i4] = (char) i10;
            i4++;
        }
        i = iA04 & 255;
        A0X(i, this.A05);
        throw C0RU.createAndThrow();
    }

    private void A0R(int i) throws C79393mV {
        int i2 = i & 255;
        throw A18(i2 == 255 ? "Mismatched BREAK byte (0xFF): encountered where value expected" : AbstractC10760Rg.A0Z("Invalid CBOR value token (first byte): 0x", Integer.toHexString(i2)));
    }

    private void A0S(int i) throws C79393mV {
        if (i < 0) {
            throw A18(String.format("Corrupt content: invalid length indicator (%d) encountered during skipping, current token: %s", Integer.valueOf(i), super.A01));
        }
        while (true) {
            int i2 = this.A04;
            int i3 = this.A05;
            int iMin = Math.min(i, i2 - i3);
            this.A05 = i3 + iMin;
            i -= iMin;
            if (i <= 0) {
                return;
            } else {
                A0P();
            }
        }
    }

    private void A0T(int i) throws C79403mW {
        C91884Qq c91884Qq = this.A0D;
        C91884Qq c91884Qq2 = c91884Qq.A01;
        if (c91884Qq2 == null) {
            C111185Jg c111185Jg = c91884Qq.A04;
            c91884Qq2 = new C91884Qq(c111185Jg == null ? null : new C111185Jg(c111185Jg.A03), c91884Qq, 1, i);
            c91884Qq.A01 = c91884Qq2;
        } else {
            ((C47o) c91884Qq2).A02 = 1;
            c91884Qq2.A00 = i;
            ((C47o) c91884Qq2).A00 = -1;
            c91884Qq2.A03 = null;
            c91884Qq2.A02 = null;
            C111185Jg c111185Jg2 = c91884Qq2.A04;
            if (c111185Jg2 != null) {
                c111185Jg2.A00 = null;
                c111185Jg2.A01 = null;
                c111185Jg2.A02 = null;
            }
        }
        this.A0D = c91884Qq2;
        super.A02.A05(((C47o) c91884Qq2).A01);
    }

    private final void A0U(int i) throws IOException {
        StringBuilder sbA0n;
        String str;
        int i2;
        if (this.A0Q != null) {
            int i3 = this.A04;
            int i4 = this.A05;
            int i5 = i3 - i4;
            if (i5 <= 0 || i4 <= 0) {
                this.A04 = 0;
                i2 = 0;
            } else {
                byte[] bArr = this.A0I;
                System.arraycopy(bArr, i4, bArr, 0, i5);
                this.A04 = i5;
                i2 = i5;
            }
            long j = this.A0N + this.A05;
            this.A0N = j;
            super.A02.A06(j);
            this.A05 = 0;
            while (i2 < i) {
                InputStream inputStream = this.A0Q;
                byte[] bArr2 = this.A0I;
                int i6 = inputStream.read(bArr2, i2, bArr2.length - i2);
                if (i6 < 1) {
                    A0L();
                    if (i6 == 0) {
                        throw AnonymousClass001.A0H(AbstractC10760Rg.A0i("InputStream.read() returned 0 characters when trying to read ", " bytes", i5));
                    }
                    sbA0n = AnonymousClass001.A0n("Needed to read ");
                    sbA0n.append(i);
                    sbA0n.append(" bytes, missed ");
                    sbA0n.append(i);
                    str = " before end-of-input";
                } else {
                    i2 = this.A04 + i6;
                    this.A04 = i2;
                }
            }
            return;
        }
        sbA0n = AnonymousClass001.A0n("Needed to read ");
        sbA0n.append(i);
        str = " bytes, reached end-of-input";
        throw A18(AnonymousClass001.A0e(str, sbA0n));
    }

    private void A0V(int i, int i2) throws C91854Qn {
        A2M(super.A01, String.format(" for Binary value: expected %d bytes, only found %d", AnonymousClass001.A1a(Integer.valueOf(i), i2)));
        throw C0RU.createAndThrow();
    }

    private void A0X(int i, int i2) throws C79393mV {
        this.A05 = i2;
        throw A18(AbstractC10760Rg.A0Z(AbstractC76793hO.A00(303), Integer.toHexString(i)));
    }

    private void A0Y(long j) throws C79393mV {
        if (j < 0) {
            throw A18(String.format("Corrupt content: invalid length indicator (%d) encountered during skipping, current token: %s", Long.valueOf(j), super.A01));
        }
        while (j > 2147483647L) {
            A0S(Integer.MAX_VALUE);
            j -= 2147483647L;
        }
        A0S((int) j);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024 A[PHI: r6
      0x0024: PHI (r6v1 boolean) = (r6v0 boolean), (r6v2 boolean) binds: [B:3:0x0005, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0Z(C58435TFh c58435TFh, int i) throws C79393mV {
        String strValueOf;
        String strA0i;
        long jA09;
        int i2 = (i >> 5) & 7;
        boolean z = false;
        if (i2 != 0) {
            z = true;
            if (i2 == 1) {
                boolean zA01 = c58435TFh.A01(25);
                int iA00 = i & 31;
                if (iA00 > 23) {
                    switch (iA00) {
                        case 24:
                            A0b(this, this.A05);
                            iA00 = A00(this) & 255;
                            if (z) {
                                iA00 = (-iA00) - 1;
                            }
                            if (!zA01) {
                                Stack stack = this.A0B.A00;
                                if (stack.empty()) {
                                    strA0i = "String reference outside of a namespace";
                                } else {
                                    MRX mrx = (MRX) stack.peek();
                                    if (iA00 >= 0) {
                                        ArrayList arrayList = mrx.A01;
                                        if (iA00 < arrayList.size()) {
                                            Object obj = arrayList.get(iA00);
                                            if (!(obj instanceof String)) {
                                                strValueOf = new String((byte[]) obj, A0j);
                                                break;
                                            } else {
                                                strValueOf = (String) obj;
                                                break;
                                            }
                                        }
                                    }
                                    strA0i = AbstractC10760Rg.A0i("String reference (", ") out of range", iA00);
                                }
                                throw A18(strA0i);
                            }
                            strValueOf = String.valueOf(iA00);
                            break;
                        case 25:
                            iA00 = A01();
                            if (z) {
                            }
                            if (!zA01) {
                            }
                            break;
                        case 26:
                            iA00 = A02();
                            if (iA00 < 0) {
                                if (!zA01) {
                                    jA09 = iA00 & KeyPairVersion.UINT32MAX;
                                    if (z) {
                                        jA09 = (-jA09) - 1;
                                    }
                                    strValueOf = String.valueOf(jA09);
                                    break;
                                }
                                throw A18("String reference index too large");
                            }
                            if (z) {
                            }
                            if (!zA01) {
                            }
                            break;
                        case 27:
                            if (!zA01) {
                                jA09 = A09();
                                if (z) {
                                }
                                strValueOf = String.valueOf(jA09);
                                break;
                            }
                            throw A18("String reference index too large");
                        default:
                            throw A18(String.format("Invalid length indicator for ints (%d), token 0x%s", Integer.valueOf(iA00), Integer.toHexString(i)));
                    }
                } else {
                    if (z) {
                    }
                    if (!zA01) {
                    }
                }
            } else {
                if (i2 != 2) {
                    if ((i & 255) != 255) {
                        throw A17(Integer.valueOf(i2), "Unsupported major type (%d) for CBOR Objects, not (yet?) supported, only Strings");
                    }
                    A0N();
                    throw C0RU.createAndThrow();
                }
                strValueOf = new String(A0h(A06(i & 31)), A0j);
            }
        }
        this.A0D.A06(strValueOf);
    }

    public static void A0a(C58D c58d) {
        c58d.A0B.A00();
        c58d.A0D = c58d.A0D.A05;
    }

    public static void A0b(C58D c58d, int i) throws C91854Qn {
        if (i >= c58d.A04) {
            c58d.A0P();
        }
    }

    private void A0c(OutputStream outputStream, int i) throws IOException {
        int i2 = i;
        while (i2 > 0) {
            int i3 = this.A04;
            int i4 = this.A05;
            int i5 = i3 - i4;
            if (i4 >= i3) {
                if (!A0d()) {
                    A0V(i, i - i2);
                    throw C0RU.createAndThrow();
                }
                int i6 = this.A04;
                i4 = this.A05;
                i5 = i6 - i4;
            }
            int iMin = Math.min(i5, i2);
            outputStream.write(this.A0I, i4, iMin);
            this.A05 += iMin;
            i2 -= iMin;
        }
        this.A0S = false;
    }

    private boolean A0d() throws IOException {
        InputStream inputStream = this.A0Q;
        if (inputStream != null) {
            long j = this.A0N + this.A04;
            this.A0N = j;
            super.A02.A06(j);
            byte[] bArr = this.A0I;
            int i = inputStream.read(bArr, 0, bArr.length);
            if (i > 0) {
                this.A05 = 0;
                this.A04 = i;
                return true;
            }
            A0L();
            if (i == 0) {
                throw AnonymousClass001.A0H(AbstractC10760Rg.A0i("InputStream.read() returned 0 characters when trying to read ", " bytes", this.A0I.length));
            }
        }
        return false;
    }

    private final boolean A0e() throws C79393mV {
        int iA00;
        long jA09;
        int iA002;
        int i;
        long jA092;
        C91884Qq c91884Qq = this.A0D;
        int i2 = ((C47o) c91884Qq).A00 + 1;
        ((C47o) c91884Qq).A00 = i2;
        if (i2 != c91884Qq.A00) {
            if (this.A05 < this.A04 || A0d()) {
                byte[] bArr = this.A0I;
                int i3 = this.A05;
                int i4 = i3 + 1;
                this.A05 = i4;
                int i5 = bArr[i3] & 255;
                int i6 = i5 >> 5;
                int i7 = i5 & 31;
                C58435TFh c58435TFh = null;
                while (i6 == 6) {
                    if (c58435TFh == null) {
                        c58435TFh = new C58435TFh();
                    }
                    c58435TFh.A00(A07(i7));
                    if (this.A05 < this.A04 || A0d()) {
                        byte[] bArr2 = this.A0I;
                        int i8 = this.A05;
                        i4 = i8 + 1;
                        this.A05 = i4;
                        i5 = bArr2[i8] & 255;
                        i6 = i5 >> 5;
                        i7 = i5 & 31;
                    }
                }
                if (i6 == 0) {
                    this.A06 = 1;
                    if (i7 <= 23) {
                        this.A07 = i7;
                    } else {
                        int i9 = i7 - 24;
                        if (i9 == 0) {
                            A0b(this, i4);
                            iA00 = A00(this) & 255;
                        } else if (i9 != 1) {
                            if (i9 != 2) {
                                if (i9 == 3) {
                                    jA09 = A09();
                                    if (jA09 < 0) {
                                        this.A0G = BigInteger.valueOf((jA09 << 1) >>> 1).or(A0e);
                                        this.A06 = 4;
                                    }
                                }
                                A0R(i5);
                                throw C0RU.createAndThrow();
                            }
                            iA00 = A02();
                            if (iA00 < 0) {
                                jA09 = iA00 & KeyPairVersion.UINT32MAX;
                            }
                            this.A09 = jA09;
                            this.A06 = 2;
                        } else {
                            iA00 = A01();
                        }
                        this.A07 = iA00;
                    }
                    if (c58435TFh != null) {
                        A0C(c58435TFh);
                        return true;
                    }
                    A2L(EnumC39391nP.A0B);
                    return true;
                }
                if (i6 == 1) {
                    this.A06 = 1;
                    if (i7 <= 23) {
                        i = -i7;
                    } else {
                        int i10 = i7 - 24;
                        if (i10 == 0) {
                            A0b(this, i4);
                            iA002 = A00(this) & 255;
                        } else {
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    if (i10 == 3) {
                                        jA092 = A09();
                                        if (jA092 < 0) {
                                            this.A0G = BigInteger.valueOf((jA092 << 1) >>> 1).or(A0e).negate().subtract(BigInteger.ONE);
                                            this.A06 = 4;
                                        }
                                        A2L(EnumC39391nP.A0B);
                                        return true;
                                    }
                                    A0R(i5);
                                    throw C0RU.createAndThrow();
                                }
                                iA002 = A02();
                                if (iA002 < 0) {
                                    jA092 = iA002 & KeyPairVersion.UINT32MAX;
                                }
                                this.A09 = (-jA092) - 1;
                                this.A06 = 2;
                                A2L(EnumC39391nP.A0B);
                                return true;
                            }
                            iA002 = A01();
                        }
                        i = -iA002;
                    }
                    this.A07 = i - 1;
                    A2L(EnumC39391nP.A0B);
                    return true;
                }
                if (i6 != 2 || c58435TFh == null) {
                    this.A05 = i4 - 1;
                    A22();
                    return false;
                }
                this.A08 = i5;
                this.A0S = true;
                A2L(A0B(c58435TFh));
                if (super.A01 == EnumC39391nP.A0B) {
                    return true;
                }
            }
            A0A();
            return false;
        }
        this.A0C.A00 = 0;
        A0a(this);
        A2L(EnumC39391nP.A01);
        return false;
    }

    private final boolean A0f(int i) throws IOException {
        if (this.A0Q != null) {
            int i2 = this.A04;
            int i3 = this.A05;
            int i4 = i2 - i3;
            if (i4 <= 0 || i3 <= 0) {
                this.A04 = 0;
                i4 = 0;
            } else {
                byte[] bArr = this.A0I;
                System.arraycopy(bArr, i3, bArr, 0, i4);
                this.A04 = i4;
            }
            long j = this.A0N + this.A05;
            this.A0N = j;
            super.A02.A06(j);
            this.A05 = 0;
            while (i4 < i) {
                InputStream inputStream = this.A0Q;
                byte[] bArr2 = this.A0I;
                int i5 = inputStream.read(bArr2, i4, bArr2.length - i4);
                if (i5 < 1) {
                    A0L();
                } else {
                    i4 = this.A04 + i5;
                    this.A04 = i4;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean A0g(Stack stack, int i) {
        return C157997b2.A00(((MRX) stack.peek()).A01.size(), i);
    }

    private byte[] A0h(int i) throws IOException {
        byte[] bArrA05;
        if (i > 0) {
            Stack stack = this.A0B.A00;
            MRX mrx = (stack.empty() || !A0g(stack, i)) ? null : (MRX) stack.peek();
            if (i > 250000) {
                C8R0 c8r0 = new C8R0(125000);
                int i2 = i;
                while (i2 > 0) {
                    try {
                        int i3 = this.A04;
                        int i4 = this.A05;
                        int i5 = i3 - i4;
                        if (i5 <= 0) {
                            if (!A0d()) {
                                A0V(i, i - i2);
                                throw C0RU.createAndThrow();
                            }
                            int i6 = this.A04;
                            i4 = this.A05;
                            i5 = i6 - i4;
                        }
                        int iMin = Math.min(i5, i2);
                        c8r0.write(this.A0I, i4, iMin);
                        this.A05 += iMin;
                        i2 -= iMin;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                bArrA05 = c8r0.A05();
            } else {
                bArrA05 = new byte[i];
                int i7 = 0;
                if (this.A05 < this.A04 || A0d()) {
                    int i8 = i;
                    do {
                        int i9 = this.A04;
                        int i10 = this.A05;
                        int iMin2 = Math.min(i8, i9 - i10);
                        System.arraycopy(this.A0I, i10, bArrA05, i7, iMin2);
                        this.A05 += iMin2;
                        i7 += iMin2;
                        i8 -= iMin2;
                        if (i8 > 0) {
                        }
                    } while (A0d());
                }
                A0V(i, i7);
            }
            if (mrx == null) {
                return bArrA05;
            }
            mrx.A01.add(bArrA05);
            return bArrA05;
        }
        if (i == 0) {
            return C4HR.A0C;
        }
        C8R0 c8r02 = this.A0A;
        if (c8r02 == null) {
            this.A0A = new C8R0();
        } else {
            c8r02.A01();
        }
        C8R0 c8r03 = this.A0A;
        loop0: while (true) {
            A0b(this, this.A05);
            int iA00 = A00(this) & 255;
            if (iA00 == 255) {
                return c8r03.A05();
            }
            int i11 = iA00 >> 5;
            if (i11 != 2) {
                throw A18(String.format("Mismatched chunk in chunked content: expected %d but encountered %d", 2, Integer.valueOf(i11)));
            }
            int iA06 = A06(iA00 & 31);
            if (iA06 < 0) {
                throw A17(2, "Illegal chunked-length indicator within chunked-length value (type %d)");
            }
            int i12 = iA06;
            while (i12 > 0) {
                int i13 = this.A04;
                int i14 = this.A05;
                int i15 = i13 - i14;
                if (i14 >= i13) {
                    if (!A0d()) {
                        A0V(iA06, iA06 - i12);
                        break loop0;
                    }
                    int i16 = this.A04;
                    i14 = this.A05;
                    i15 = i16 - i14;
                }
                int iMin3 = Math.min(i15, i12);
                c8r03.write(this.A0I, i14, iMin3);
                this.A05 += iMin3;
                i12 -= iMin3;
            }
        }
        throw C0RU.createAndThrow();
    }

    private final byte[] A0i(C38301lD c38301lD) throws C79393mV {
        if (this.A0S) {
            A0M();
        }
        byte[] bArr = this.A0T;
        if (bArr != null) {
            return bArr;
        }
        C8R0 c8r0 = this.A0A;
        if (c8r0 == null) {
            this.A0A = new C8R0();
        } else {
            c8r0.A01();
        }
        C8R0 c8r02 = this.A0A;
        A2K(c38301lD, c8r02, A24());
        byte[] bArrA05 = c8r02.A05();
        this.A0T = bArrA05;
        return bArrA05;
    }

    @Override // p000X.AbstractC78133k5
    public double A1d() throws C79393mV {
        double dDoubleValue;
        Number number;
        int i = this.A06;
        if ((i & 8) == 0) {
            if (i == 0) {
                A0K();
            }
            int i2 = this.A06;
            if ((i2 & 8) == 0) {
                if ((i2 & 16) != 0) {
                    number = this.A0F;
                } else {
                    if ((i2 & 32) != 0) {
                        dDoubleValue = this.A01;
                    } else if ((i2 & 4) != 0) {
                        number = this.A0G;
                    } else if ((i2 & 2) != 0) {
                        dDoubleValue = this.A09;
                    } else {
                        if ((i2 & 1) == 0) {
                            C4HR.A0s();
                            throw C0RU.createAndThrow();
                        }
                        dDoubleValue = this.A07;
                    }
                    this.A00 = dDoubleValue;
                    this.A06 |= 8;
                }
                dDoubleValue = number.doubleValue();
                this.A00 = dDoubleValue;
                this.A06 |= 8;
            }
        }
        return this.A00;
    }

    @Override // p000X.AbstractC78133k5
    public float A1e() throws C79393mV {
        float fFloatValue;
        Number number;
        int i = this.A06;
        if ((i & 32) == 0) {
            if (i == 0) {
                A0K();
            }
            int i2 = this.A06;
            if ((i2 & 32) == 0) {
                if ((i2 & 16) != 0) {
                    number = this.A0F;
                } else if ((i2 & 4) != 0) {
                    number = this.A0G;
                } else {
                    if ((i2 & 8) != 0) {
                        fFloatValue = (float) this.A00;
                    } else if ((i2 & 2) != 0) {
                        fFloatValue = this.A09;
                    } else {
                        if ((i2 & 1) == 0) {
                            C4HR.A0s();
                            throw C0RU.createAndThrow();
                        }
                        fFloatValue = this.A07;
                    }
                    this.A01 = fFloatValue;
                    this.A06 |= 32;
                }
                fFloatValue = number.floatValue();
                this.A01 = fFloatValue;
                this.A06 |= 32;
            }
        }
        return this.A01;
    }

    @Override // p000X.AbstractC78133k5
    public int A1f() throws C79393mV {
        String strValueOf;
        Number number;
        int iIntValue;
        int i = this.A06;
        if ((i & 1) == 0) {
            if (i == 0) {
                A0K();
            }
            int i2 = this.A06;
            if ((i2 & 1) == 0) {
                if ((i2 & 2) != 0) {
                    long j = this.A09;
                    iIntValue = (int) j;
                    if (iIntValue != j) {
                        strValueOf = String.valueOf(j);
                        A2N(super.A01, strValueOf);
                        throw C0RU.createAndThrow();
                    }
                    this.A07 = iIntValue;
                    this.A06 |= 1;
                } else if ((i2 & 4) != 0) {
                    if (A0h.compareTo(this.A0G) > 0 || A0f.compareTo(this.A0G) < 0) {
                        strValueOf = String.valueOf(this.A0G);
                        A2N(super.A01, strValueOf);
                        throw C0RU.createAndThrow();
                    }
                    number = this.A0G;
                    iIntValue = number.intValue();
                    this.A07 = iIntValue;
                    this.A06 |= 1;
                } else {
                    if ((i2 & 8) == 0) {
                        if ((i2 & 32) != 0) {
                            float f = this.A01;
                            double d = f;
                            if (d < -2.147483648E9d || d > 2.147483647E9d) {
                                strValueOf = String.valueOf(f);
                            } else {
                                iIntValue = (int) f;
                                this.A07 = iIntValue;
                                this.A06 |= 1;
                            }
                        } else {
                            if ((i2 & 16) == 0) {
                                C4HR.A0s();
                                throw C0RU.createAndThrow();
                            }
                            if (A0c.compareTo(this.A0F) > 0 || A0a.compareTo(this.A0F) < 0) {
                                strValueOf = String.valueOf(this.A0F);
                            } else {
                                number = this.A0F;
                                iIntValue = number.intValue();
                                this.A07 = iIntValue;
                                this.A06 |= 1;
                            }
                        }
                        A2N(super.A01, strValueOf);
                        throw C0RU.createAndThrow();
                    }
                    double d2 = this.A00;
                    if (d2 < -2.147483648E9d || d2 > 2.147483647E9d) {
                        strValueOf = String.valueOf(d2);
                        A2N(super.A01, strValueOf);
                        throw C0RU.createAndThrow();
                    }
                    iIntValue = (int) d2;
                    this.A07 = iIntValue;
                    this.A06 |= 1;
                }
            }
        }
        return this.A07;
    }

    @Override // p000X.AbstractC78133k5
    public long A1g() throws C79393mV {
        Object obj;
        Number number;
        String strValueOf;
        long jLongValue;
        int i = this.A06;
        if ((i & 2) == 0) {
            if (i == 0) {
                A0K();
            }
            int i2 = this.A06;
            if ((i2 & 2) == 0) {
                if ((i2 & 1) != 0) {
                    jLongValue = this.A07;
                } else if ((i2 & 4) != 0) {
                    if (A0i.compareTo(this.A0G) > 0 || A0g.compareTo(this.A0G) < 0) {
                        obj = this.A0G;
                        strValueOf = String.valueOf(obj);
                        A2O(strValueOf);
                        throw C0RU.createAndThrow();
                    }
                    number = this.A0G;
                    jLongValue = number.longValue();
                } else if ((i2 & 8) != 0) {
                    double d = this.A00;
                    if (d < -9.223372036854776E18d || d > 9.223372036854776E18d) {
                        strValueOf = String.valueOf(d);
                        A2O(strValueOf);
                        throw C0RU.createAndThrow();
                    }
                    jLongValue = (long) d;
                } else if ((i2 & 32) != 0) {
                    float f = this.A01;
                    double d2 = f;
                    if (d2 < -9.223372036854776E18d || d2 > 9.223372036854776E18d) {
                        strValueOf = String.valueOf(f);
                        A2O(strValueOf);
                        throw C0RU.createAndThrow();
                    }
                    jLongValue = (long) f;
                } else {
                    if ((i2 & 16) == 0) {
                        C4HR.A0s();
                        throw C0RU.createAndThrow();
                    }
                    if (A0d.compareTo(this.A0F) > 0 || A0b.compareTo(this.A0F) < 0) {
                        obj = this.A0F;
                        strValueOf = String.valueOf(obj);
                        A2O(strValueOf);
                        throw C0RU.createAndThrow();
                    }
                    number = this.A0F;
                    jLongValue = number.longValue();
                }
                this.A09 = jLongValue;
                this.A06 |= 2;
            }
        }
        return this.A09;
    }

    @Override // p000X.AbstractC78133k5
    @Deprecated
    public C83703uc A1h() {
        return A20();
    }

    @Override // p000X.AbstractC78133k5
    public EnumC39101mb A1i() throws C79393mV {
        if (this.A06 == 0) {
            A0K();
        }
        EnumC39391nP enumC39391nP = super.A01;
        EnumC39391nP enumC39391nP2 = EnumC39391nP.A0B;
        int i = this.A06;
        return enumC39391nP == enumC39391nP2 ? (i & 1) != 0 ? EnumC39101mb.INT : (i & 2) != 0 ? EnumC39101mb.LONG : EnumC39101mb.BIG_INTEGER : (i & 16) != 0 ? EnumC39101mb.BIG_DECIMAL : (i & 8) != 0 ? EnumC39101mb.DOUBLE : EnumC39101mb.FLOAT;
    }

    @Override // p000X.AbstractC78133k5
    public /* bridge */ /* synthetic */ C47o A1j() {
        return this.A0D;
    }

    @Override // p000X.AbstractC78133k5
    public AbstractC91914Qt A1k() {
        return this.A0P;
    }

    @Override // p000X.AbstractC78133k5
    public C39351nL A1l() {
        return A0l;
    }

    @Override // p000X.AbstractC78133k5
    public Integer A1m() {
        if (super.A01 == EnumC39391nP.A0A) {
            int i = this.A06;
            if ((i & 16) != 0) {
                return C0RG.A0N;
            }
            if ((i & 8) != 0) {
                return C0RG.A0C;
            }
            if ((i & 32) != 0) {
                return C0RG.A01;
            }
        }
        return C0RG.A0Y;
    }

    @Override // p000X.AbstractC78133k5
    public Number A1n() throws C79393mV {
        if (this.A06 == 0) {
            A0K();
        }
        EnumC39391nP enumC39391nP = super.A01;
        EnumC39391nP enumC39391nP2 = EnumC39391nP.A0B;
        int i = this.A06;
        if (enumC39391nP == enumC39391nP2) {
            if ((i & 1) != 0) {
                return Integer.valueOf(this.A07);
            }
            if ((i & 2) != 0) {
                return Long.valueOf(this.A09);
            }
            if ((i & 4) != 0) {
                return this.A0G;
            }
        } else if ((i & 16) == 0) {
            if ((i & 8) != 0) {
                return Double.valueOf(this.A00);
            }
            if ((i & 32) != 0) {
                return Float.valueOf(this.A01);
            }
            C4HR.A0s();
            throw C0RU.createAndThrow();
        }
        return this.A0F;
    }

    @Override // p000X.AbstractC78133k5
    public Object A1o() throws C79393mV {
        if (this.A0S) {
            A0M();
        }
        if (super.A01 == EnumC39391nP.A07) {
            return this.A0T;
        }
        return null;
    }

    @Override // p000X.AbstractC78133k5
    public String A1p() {
        EnumC39391nP enumC39391nP = super.A01;
        return ((enumC39391nP == EnumC39391nP.A06 || enumC39391nP == EnumC39391nP.A05) ? this.A0D.A05 : this.A0D).A03;
    }

    @Override // p000X.AbstractC78133k5
    @Deprecated
    public String A1q() {
        return A1p();
    }

    @Override // p000X.AbstractC78133k5
    public BigDecimal A1r() throws C79393mV {
        long j;
        BigDecimal bigDecimalValueOf;
        int i = this.A06;
        if ((i & 16) == 0) {
            if (i == 0) {
                A0K();
            }
            int i2 = this.A06;
            if ((i2 & 16) == 0) {
                if ((i2 & 40) != 0) {
                    String strA24 = A24();
                    if (strA24 != null) {
                        super.A02.A02(strA24.length());
                        bigDecimalValueOf = C83213tU.A09(strA24, A1c(EnumC64502w5.A02));
                        this.A0F = bigDecimalValueOf;
                        this.A06 |= 16;
                    }
                    C4HR.A0s();
                    throw C0RU.createAndThrow();
                }
                if ((i2 & 4) != 0) {
                    bigDecimalValueOf = new BigDecimal(this.A0G);
                } else {
                    if ((i2 & 2) == 0) {
                        if ((i2 & 1) != 0) {
                            j = this.A07;
                        }
                        C4HR.A0s();
                        throw C0RU.createAndThrow();
                    }
                    j = this.A09;
                    bigDecimalValueOf = BigDecimal.valueOf(j);
                }
                this.A0F = bigDecimalValueOf;
                this.A06 |= 16;
            }
        }
        return this.A0F;
    }

    @Override // p000X.AbstractC78133k5
    public BigInteger A1s() throws C79393mV {
        double d;
        BigInteger bigInteger;
        int i = this.A06;
        if ((i & 4) == 0) {
            if (i == 0) {
                A0K();
            }
            int i2 = this.A06;
            if ((i2 & 4) == 0) {
                if ((i2 & 16) != 0) {
                    super.A02.A01(this.A0F.scale());
                    bigInteger = this.A0F.toBigInteger();
                } else if ((i2 & 2) != 0) {
                    bigInteger = BigInteger.valueOf(this.A09);
                } else if ((i2 & 1) != 0) {
                    bigInteger = BigInteger.valueOf(this.A07);
                } else {
                    if ((i2 & 8) != 0) {
                        d = this.A00;
                    } else {
                        if ((i2 & 32) == 0) {
                            C4HR.A0s();
                            throw C0RU.createAndThrow();
                        }
                        d = this.A01;
                    }
                    bigInteger = BigDecimal.valueOf(d).toBigInteger();
                }
                this.A0G = bigInteger;
                this.A06 |= 4;
            }
        }
        return this.A0G;
    }

    @Override // p000X.AbstractC78133k5
    public void A1t(AbstractC91914Qt abstractC91914Qt) {
        this.A0P = abstractC91914Qt;
    }

    @Override // p000X.AbstractC78133k5
    public boolean A1u() {
        if (super.A01 == EnumC39391nP.A0C) {
            if (this.A0E != null) {
                return true;
            }
            C96504fY c96504fY = this.A0W;
            if (c96504fY.A02 >= 0 || c96504fY.A09 != null || c96504fY.A04 == null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A1v() {
        boolean zA00;
        if (super.A01 != EnumC39391nP.A0A) {
            return false;
        }
        int i = this.A06;
        if ((i & 8) != 0) {
            zA00 = AbstractC114125Xe.A00(this.A00);
        } else {
            if ((i & 32) == 0) {
                return false;
            }
            float f = this.A01;
            if (!Float.isInfinite(f)) {
                zA00 = true;
                if (Float.isNaN(f)) {
                    zA00 = false;
                }
            }
        }
        return !zA00;
    }

    @Override // p000X.AbstractC78133k5
    public int A1w() throws C79393mV {
        String string;
        if (super.A01 == null) {
            return 0;
        }
        if (this.A0S) {
            A0M();
        }
        EnumC39391nP enumC39391nP = super.A01;
        if (enumC39391nP == EnumC39391nP.A0C) {
            string = this.A0E;
            if (string == null) {
                return this.A0W.A05();
            }
        } else if (enumC39391nP == EnumC39391nP.A03) {
            string = this.A0D.A03;
        } else {
            if (enumC39391nP != EnumC39391nP.A0B && enumC39391nP != EnumC39391nP.A0A) {
                char[] cArr = enumC39391nP._serializedChars;
                if (cArr != null) {
                    return cArr.length;
                }
                return 0;
            }
            string = A1n().toString();
        }
        return string.length();
    }

    @Override // p000X.AbstractC78133k5
    public int A1x() {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
    
        if (r0 == null) goto L13;
     */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A1z(C38301lD c38301lD, OutputStream outputStream) throws IOException {
        byte[] bArrA0i;
        EnumC39391nP enumC39391nP = super.A01;
        int i = 0;
        if (enumC39391nP == EnumC39391nP.A07) {
            if (this.A0S) {
                this.A0S = false;
                int iA06 = A06(this.A08 & 31);
                if (!this.A0B.A00.empty()) {
                    outputStream.write(A0h(iA06));
                    return iA06;
                }
                if (iA06 < 0) {
                    while (true) {
                        int iA05 = A05(2);
                        if (iA05 < 0) {
                            break;
                        }
                        A0c(outputStream, iA05);
                        i += iA05;
                    }
                } else {
                    A0c(outputStream, iA06);
                    return iA06;
                }
            } else {
                bArrA0i = this.A0T;
            }
            return i;
        }
        if (enumC39391nP != EnumC39391nP.A0C) {
            throw A17(enumC39391nP, "Current token (%s) not VALUE_EMBEDDED_OBJECT or VALUE_STRING, can not access as binary");
        }
        bArrA0i = A0i(c38301lD);
        int length = bArrA0i.length;
        outputStream.write(bArrA0i, 0, length);
        return length;
    }

    @Override // p000X.AbstractC78133k5
    public C83703uc A20() {
        long j = this.A0N + this.A05;
        return new C83703uc(this.A0U.A0C, -1, (int) j, j, -1L);
    }

    @Override // p000X.AbstractC78133k5
    public C83703uc A21() {
        C39281nE c39281nE = this.A0U.A0C;
        long j = this.A0O;
        return new C83703uc(c39281nE, -1, (int) j, j, -1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x028d, code lost:
    
        if (A22() == p000X.EnumC39391nP.A01) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x036a, code lost:
    
        if (r18.A0D.A00 >= 0) goto L175;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0112  */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC39391nP A22() throws IOException {
        EnumC39391nP enumC39391nP;
        int iA00;
        long jA09;
        int iA002;
        int i;
        long jA092;
        StringBuilder sbA0n;
        String str;
        double dPow;
        double d;
        float f;
        String strA0F;
        if (this.A0S) {
            A0O();
        }
        long j = this.A0N;
        int i2 = this.A05;
        this.A0O = j + i2;
        this.A06 = 0;
        this.A0T = null;
        C91884Qq c91884Qq = this.A0D;
        if (((C47o) c91884Qq).A02 != 2) {
            int i3 = ((C47o) c91884Qq).A00 + 1;
            ((C47o) c91884Qq).A00 = i3;
            if (i3 == c91884Qq.A00) {
                this.A0B.A00();
                this.A0C.A00 = 0;
                this.A0D = this.A0D.A05;
                enumC39391nP = EnumC39391nP.A01;
            }
            A2L(enumC39391nP);
            return enumC39391nP;
        }
        EnumC39391nP enumC39391nP2 = super.A01;
        enumC39391nP = EnumC39391nP.A03;
        if (enumC39391nP2 != enumC39391nP) {
            C58435TFh c58435TFh = this.A0C;
            c58435TFh.A00 = 0;
            int i4 = ((C47o) c91884Qq).A00 + 1;
            ((C47o) c91884Qq).A00 = i4;
            if (i4 == c91884Qq.A00) {
                A0a(this);
                enumC39391nP = EnumC39391nP.A02;
            } else {
                if (i2 >= this.A04 && !A0d()) {
                    A0A();
                }
                byte[] bArr = this.A0I;
                int i5 = this.A05;
                int i6 = i5 + 1;
                this.A05 = i6;
                byte b = bArr[i5];
                while (true) {
                    int i7 = b & 255;
                    int i8 = i7 >> 5;
                    int i9 = i7 & 31;
                    if (i8 == 6) {
                        c58435TFh.A00(A07(i9));
                        if (this.A05 >= this.A04 && !A0d()) {
                            A0A();
                            enumC39391nP = null;
                            break;
                        }
                        byte[] bArr2 = this.A0I;
                        int i10 = this.A05;
                        i6 = i10 + 1;
                        this.A05 = i6;
                        b = bArr2[i10];
                    } else if (i8 == 3) {
                        if (i9 > 23) {
                            int iA06 = A06(i9);
                            if (iA06 < 0) {
                                A0Q();
                                strA0F = this.A0W.A07();
                                this.A0D.A06(strA0F);
                            } else {
                                strA0F = A0F(iA06);
                            }
                        } else if (i9 == 0) {
                            strA0F = "";
                        } else {
                            if (this.A04 - i6 < i9) {
                                A0U(i9);
                            }
                            if (this.A0X) {
                                strA0F = A0G(i9);
                                if (strA0F != null) {
                                    this.A05 += i9;
                                } else {
                                    strA0F = A0J(i9, A0E(i9));
                                }
                            } else {
                                strA0F = A0E(i9);
                            }
                        }
                        Stack stack = this.A0B.A00;
                        if (!stack.empty() && A0g(stack, i9)) {
                            ((MRX) stack.peek()).A01.add(strA0F);
                            this.A0E = strA0F;
                        }
                        this.A0D.A06(strA0F);
                    } else if (i7 != 255) {
                        A0Z(c58435TFh, i7);
                    }
                }
            }
            A2L(enumC39391nP);
            return enumC39391nP;
        }
        if (i2 < this.A04 || A0d()) {
            byte[] bArr3 = this.A0I;
            int i11 = this.A05;
            int i12 = i11 + 1;
            this.A05 = i12;
            int i13 = bArr3[i11] & 255;
            int i14 = i13 >> 5;
            int i15 = i13 & 31;
            C58435TFh c58435TFh2 = this.A0C;
            c58435TFh2.A00 = 0;
            while (i14 == 6) {
                c58435TFh2.A00(A07(i15));
                if (this.A05 < this.A04 || A0d()) {
                    byte[] bArr4 = this.A0I;
                    int i16 = this.A05;
                    i12 = i16 + 1;
                    this.A05 = i12;
                    i13 = bArr4[i16] & 255;
                    i14 = i13 >> 5;
                    i15 = i13 & 31;
                }
            }
            boolean zA01 = c58435TFh2.A01(256);
            if (i14 == 0) {
                this.A06 = 1;
                if (i15 <= 23) {
                    this.A07 = i15;
                } else {
                    int i17 = i15 - 24;
                    if (i17 == 0) {
                        A0b(this, this.A05);
                        iA00 = A00(this) & 255;
                    } else if (i17 != 1) {
                        if (i17 != 2) {
                            if (i17 == 3) {
                                jA09 = A09();
                                if (jA09 < 0) {
                                    this.A0G = BigInteger.valueOf((jA09 << 1) >>> 1).or(A0e);
                                    this.A06 = 4;
                                }
                            }
                            A0R(i13);
                        } else {
                            iA00 = A02();
                            if (iA00 < 0) {
                                jA09 = iA00 & KeyPairVersion.UINT32MAX;
                            }
                        }
                        this.A09 = jA09;
                        this.A06 = 2;
                    } else {
                        iA00 = A01();
                    }
                    this.A07 = iA00;
                }
                if (c58435TFh2.A00 != 0) {
                    return A0C(c58435TFh2);
                }
                enumC39391nP = EnumC39391nP.A0B;
                A2L(enumC39391nP);
                return enumC39391nP;
            }
            if (i14 == 1) {
                this.A06 = 1;
                if (i15 <= 23) {
                    i = -i15;
                } else {
                    int i18 = i15 - 24;
                    if (i18 == 0) {
                        A0b(this, this.A05);
                        iA002 = A00(this) & 255;
                    } else {
                        if (i18 != 1) {
                            if (i18 == 2) {
                                iA002 = A02();
                                if (iA002 < 0) {
                                    jA092 = iA002 & KeyPairVersion.UINT32MAX;
                                }
                            } else if (i18 == 3) {
                                jA092 = A09();
                                if (jA092 < 0) {
                                    this.A0G = BigInteger.valueOf((jA092 << 1) >>> 1).or(A0e).negate().subtract(BigInteger.ONE);
                                    this.A06 = 4;
                                }
                                enumC39391nP = EnumC39391nP.A0B;
                                A2L(enumC39391nP);
                                return enumC39391nP;
                            }
                            this.A09 = (-jA092) - 1;
                            this.A06 = 2;
                            enumC39391nP = EnumC39391nP.A0B;
                            A2L(enumC39391nP);
                            return enumC39391nP;
                        }
                        iA002 = A01();
                    }
                    i = -iA002;
                }
                this.A07 = i - 1;
                enumC39391nP = EnumC39391nP.A0B;
                A2L(enumC39391nP);
                return enumC39391nP;
            }
            if (i14 == 2) {
                this.A08 = i13;
                this.A0S = true;
                if (c58435TFh2.A00 != 0) {
                    return A0B(c58435TFh2);
                }
                enumC39391nP = EnumC39391nP.A07;
            } else if (i14 == 3) {
                this.A08 = i13;
                this.A0S = true;
                enumC39391nP = EnumC39391nP.A0C;
            } else if (i14 == 4) {
                C48384N1w c48384N1w = this.A0B;
                c48384N1w.A01(zA01);
                int iA062 = A06(i15);
                if (c58435TFh2.A00 == 0) {
                    A0T(iA062);
                    enumC39391nP = EnumC39391nP.A05;
                } else {
                    A0T(iA062);
                    boolean zA012 = c58435TFh2.A01(4);
                    enumC39391nP = EnumC39391nP.A05;
                    if (zA012) {
                        A2L(enumC39391nP);
                        if (iA062 != 2) {
                            sbA0n = AnonymousClass001.A0k();
                            sbA0n.append("Unexpected array size (");
                            sbA0n.append(iA062);
                            str = ") for tagged 'bigfloat' value; should have exactly 2 number elements";
                        } else if (A0e()) {
                            int i19 = -A1f();
                            if (A0e()) {
                                BigDecimal bigDecimal = A1i() == EnumC39101mb.BIG_INTEGER ? new BigDecimal(A1s(), i19) : BigDecimal.valueOf(A1g(), i19);
                                C91884Qq c91884Qq2 = this.A0D;
                                int i20 = ((C47o) c91884Qq2).A00 + 1;
                                ((C47o) c91884Qq2).A00 = i20;
                                if (i20 == c91884Qq2.A00) {
                                    c58435TFh2.A00 = 0;
                                    c48384N1w.A00();
                                    this.A0D = this.A0D.A05;
                                    A2L(EnumC39391nP.A01);
                                } else {
                                    while (true) {
                                        byte[] bArr5 = this.A0I;
                                        int i21 = this.A05;
                                        int i22 = i21 + 1;
                                        this.A05 = i22;
                                        if (((bArr5[i21] >> 5) & 7) != 6) {
                                            this.A05 = i22 - 1;
                                        } else if (i22 >= this.A04 && !A0d()) {
                                            A0A();
                                            break;
                                        }
                                    }
                                    sbA0n = AnonymousClass001.A0n("Unexpected token (");
                                    sbA0n.append(super.A01);
                                    str = ") after 2 elements of 'bigfloat' value";
                                }
                                this.A0F = bigDecimal;
                                this.A06 = 16;
                                enumC39391nP = EnumC39391nP.A0A;
                            } else {
                                sbA0n = AnonymousClass001.A0n("Unexpected token (");
                                sbA0n.append(super.A01);
                                str = ") as the second part of 'bigfloat' value: should get VALUE_NUMBER_INT";
                            }
                        } else {
                            sbA0n = AnonymousClass001.A0n("Unexpected token (");
                            sbA0n.append(super.A01);
                            str = ") as the first part of 'bigfloat' value: should get VALUE_NUMBER_INT";
                        }
                        throw A18(AnonymousClass001.A0e(str, sbA0n));
                    }
                }
            } else {
                if (i14 == 5) {
                    this.A0B.A01(zA01);
                    A2L(EnumC39391nP.A06);
                    int iA063 = A06(i15);
                    C91884Qq c91884Qq3 = this.A0D;
                    C91884Qq c91884Qq4 = c91884Qq3.A01;
                    if (c91884Qq4 == null) {
                        C111185Jg c111185Jg = c91884Qq3.A04;
                        c91884Qq4 = new C91884Qq(c111185Jg == null ? null : new C111185Jg(c111185Jg.A03), c91884Qq3, 2, iA063);
                        c91884Qq3.A01 = c91884Qq4;
                    } else {
                        ((C47o) c91884Qq4).A02 = 2;
                        c91884Qq4.A00 = iA063;
                        ((C47o) c91884Qq4).A00 = -1;
                        c91884Qq4.A03 = null;
                        c91884Qq4.A02 = null;
                        C111185Jg c111185Jg2 = c91884Qq4.A04;
                        if (c111185Jg2 != null) {
                            c111185Jg2.A00 = null;
                            c111185Jg2.A01 = null;
                            c111185Jg2.A02 = null;
                        }
                    }
                    this.A0D = c91884Qq4;
                    super.A02.A05(((C47o) c91884Qq4).A01);
                    return super.A01;
                }
                switch (i15) {
                    case 20:
                        enumC39391nP = EnumC39391nP.A08;
                        break;
                    case 21:
                        enumC39391nP = EnumC39391nP.A0D;
                        break;
                    case 22:
                    case 23:
                        enumC39391nP = EnumC39391nP.A09;
                        break;
                    case 24:
                        A0b(this, i12);
                        int iA003 = A00(this) & 255;
                        this.A07 = iA003;
                        if (iA003 < 32) {
                            sbA0n = AnonymousClass001.A0k();
                            sbA0n.append("Invalid second byte for simple value: 0x");
                            sbA0n.append(Integer.toHexString(iA003));
                            str = " (only values 0x20 - 0xFF allowed)";
                            throw A18(AnonymousClass001.A0e(str, sbA0n));
                        }
                        this.A06 = 1;
                        enumC39391nP = EnumC39391nP.A0B;
                        break;
                    case 25:
                        int iA01 = A01() & 65535;
                        boolean zA1N = AnonymousClass001.A1N(iA01 >> 15);
                        int i23 = (iA01 >> 10) & 31;
                        int i24 = iA01 & 1023;
                        if (i23 == 0) {
                            dPow = A0Z;
                            d = i24 / A0Y;
                        } else if (i23 == 31) {
                            if (i24 != 0) {
                                f = Float.NaN;
                            } else {
                                f = Float.POSITIVE_INFINITY;
                                if (zA1N) {
                                    f = Float.NEGATIVE_INFINITY;
                                }
                            }
                            this.A01 = f;
                            this.A06 = 32;
                            enumC39391nP = EnumC39391nP.A0A;
                            break;
                        } else {
                            dPow = Math.pow(2.0d, i23 - 15);
                            d = (i24 / A0Y) + 1.0d;
                        }
                        f = (float) (dPow * d);
                        if (zA1N) {
                            f = -f;
                        }
                        this.A01 = f;
                        this.A06 = 32;
                        enumC39391nP = EnumC39391nP.A0A;
                    case 26:
                        this.A01 = Float.intBitsToFloat(A02());
                        this.A06 = 32;
                        enumC39391nP = EnumC39391nP.A0A;
                        break;
                    case 27:
                        this.A00 = Double.longBitsToDouble(A09());
                        this.A06 = 8;
                        enumC39391nP = EnumC39391nP.A0A;
                        break;
                    case 28:
                    case 29:
                    case 30:
                        break;
                    case 31:
                        C91884Qq c91884Qq5 = this.A0D;
                        if (((C47o) c91884Qq5).A02 == 1 && c91884Qq5.A00 < 0) {
                            A0a(this);
                            enumC39391nP = EnumC39391nP.A01;
                            break;
                        }
                        A0N();
                        break;
                    default:
                        if (i15 <= 24) {
                            if (i15 < 24) {
                                this.A07 = i15;
                            }
                            this.A06 = 1;
                            enumC39391nP = EnumC39391nP.A0B;
                            break;
                        }
                        break;
                }
            }
            A2L(enumC39391nP);
            return enumC39391nP;
            A0R(i13);
        }
        return A0A();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC78133k5
    public Object A23() {
        return this.A0Q;
    }

    @Override // p000X.AbstractC78133k5
    public String A24() {
        EnumC39391nP enumC39391nP = super.A01;
        if (this.A0S && enumC39391nP == EnumC39391nP.A0C) {
            return A0D(this.A08);
        }
        if (enumC39391nP == EnumC39391nP.A0C) {
            String str = this.A0E;
            return str == null ? this.A0W.A07() : str;
        }
        if (enumC39391nP == null) {
            return null;
        }
        return enumC39391nP == EnumC39391nP.A03 ? this.A0D.A03 : enumC39391nP._isNumber ? A1n().toString() : enumC39391nP._serialized;
    }

    @Override // p000X.AbstractC78133k5
    public String A25() {
        if (this.A0S && super.A01 == EnumC39391nP.A0C) {
            return A0D(this.A08);
        }
        EnumC39391nP enumC39391nP = super.A01;
        if (enumC39391nP == EnumC39391nP.A0C) {
            String str = this.A0E;
            return str == null ? this.A0W.A07() : str;
        }
        if (enumC39391nP == null || enumC39391nP == EnumC39391nP.A09 || !enumC39391nP._isScalar) {
            return null;
        }
        return A24();
    }

    @Override // p000X.AbstractC78133k5
    public String A26() throws IOException {
        String strA0F;
        if (AnonymousClass001.A1P(((C47o) this.A0D).A02, 2)) {
            EnumC39391nP enumC39391nP = super.A01;
            EnumC39391nP enumC39391nP2 = EnumC39391nP.A03;
            if (enumC39391nP != enumC39391nP2) {
                this.A06 = 0;
                if (this.A0S) {
                    A0O();
                }
                long j = this.A0N;
                int i = this.A05;
                this.A0O = j + i;
                this.A0T = null;
                C58435TFh c58435TFh = this.A0C;
                c58435TFh.A00 = 0;
                C91884Qq c91884Qq = this.A0D;
                int i2 = ((C47o) c91884Qq).A00 + 1;
                ((C47o) c91884Qq).A00 = i2;
                if (i2 == c91884Qq.A00) {
                    A0a(this);
                    A2L(EnumC39391nP.A02);
                    return null;
                }
                if (i >= this.A04 && !A0d()) {
                    A0A();
                }
                byte[] bArr = this.A0I;
                int i3 = this.A05;
                int i4 = i3 + 1;
                this.A05 = i4;
                byte b = bArr[i3];
                while (true) {
                    int i5 = b & 255;
                    int i6 = i5 >> 5;
                    int i7 = i5 & 31;
                    if (i6 != 6) {
                        if (i6 != 3) {
                            if (i5 != 255) {
                                A0Z(c58435TFh, i5);
                                A2L(enumC39391nP2);
                                return A24();
                            }
                            if (this.A0D.A00 >= 0) {
                                A0N();
                                throw C0RU.createAndThrow();
                            }
                            A0a(this);
                            A2L(EnumC39391nP.A02);
                            return null;
                        }
                        this.A0E = null;
                        if (i7 > 23) {
                            int iA06 = A06(i7);
                            if (iA06 < 0) {
                                A0Q();
                                strA0F = this.A0W.A07();
                                this.A0D.A06(strA0F);
                                A2L(enumC39391nP2);
                                return strA0F;
                            }
                            strA0F = A0F(iA06);
                        } else if (i7 == 0) {
                            strA0F = "";
                        } else {
                            if (this.A04 - i4 < i7) {
                                A0U(i7);
                            }
                            if (this.A0X) {
                                strA0F = A0G(i7);
                                if (strA0F != null) {
                                    this.A05 += i7;
                                } else {
                                    strA0F = A0J(i7, A0E(i7));
                                }
                            } else {
                                strA0F = A0E(i7);
                            }
                        }
                        Stack stack = this.A0B.A00;
                        if (!stack.empty() && A0g(stack, i7)) {
                            ((MRX) stack.peek()).A01.add(strA0F);
                            this.A0E = strA0F;
                        }
                        this.A0D.A06(strA0F);
                        A2L(enumC39391nP2);
                        return strA0F;
                    }
                    c58435TFh.A00(A07(i7));
                    if (this.A05 >= this.A04 && !A0d()) {
                        A0A();
                        return null;
                    }
                    byte[] bArr2 = this.A0I;
                    int i8 = this.A05;
                    i4 = i8 + 1;
                    this.A05 = i4;
                    b = bArr2[i8];
                }
            }
        }
        if (A22() == EnumC39391nP.A03) {
            return A1p();
        }
        return null;
    }

    @Override // p000X.AbstractC78133k5
    public void A28(OutputStream outputStream) throws IOException {
        int i = this.A04;
        int i2 = this.A05;
        int i3 = i - i2;
        if (i3 >= 1) {
            outputStream.write(this.A0I, i2, i3);
        }
    }

    @Override // p000X.AbstractC78133k5
    public byte[] A29(C38301lD c38301lD) throws C79393mV {
        EnumC39391nP enumC39391nP = super.A01;
        if (enumC39391nP == EnumC39391nP.A07) {
            if (this.A0S) {
                A0M();
            }
            return this.A0T;
        }
        if (enumC39391nP == EnumC39391nP.A0C) {
            return A0i(c38301lD);
        }
        throw A17(enumC39391nP, "Current token (%s) not VALUE_EMBEDDED_OBJECT or VALUE_STRING, can not access as binary");
    }

    @Override // p000X.AbstractC78133k5
    public char[] A2A() throws C79393mV {
        String string;
        if (super.A01 == null) {
            return null;
        }
        if (this.A0S) {
            A0M();
        }
        EnumC39391nP enumC39391nP = super.A01;
        if (enumC39391nP == EnumC39391nP.A0C) {
            string = this.A0E;
            if (string == null) {
                return this.A0W.A0I();
            }
        } else if (enumC39391nP == EnumC39391nP.A03) {
            string = this.A0D.A03;
        } else {
            if (enumC39391nP != EnumC39391nP.A0B && enumC39391nP != EnumC39391nP.A0A) {
                return enumC39391nP._serializedChars;
            }
            string = A1n().toString();
        }
        return string.toCharArray();
    }

    @Override // p000X.C4HR
    public String A2F() {
        EnumC39391nP enumC39391nP = super.A01;
        if (enumC39391nP == EnumC39391nP.A0C || !(enumC39391nP == null || enumC39391nP == EnumC39391nP.A09 || !enumC39391nP._isScalar)) {
            return A24();
        }
        return null;
    }

    @Override // p000X.C4HR
    public void A2G() throws C91854Qn {
        Object[] objArr;
        String str;
        if (((C47o) this.A0D).A02 == 0) {
            return;
        }
        String strA00 = new C83703uc(this.A0U.A0C, -1, -1, -1L, 1L).A00();
        C91884Qq c91884Qq = this.A0D;
        int i = c91884Qq.A00;
        if (C18O.A1S(i)) {
            int iMax = Math.max(0, i - ((C47o) c91884Qq).A00);
            boolean zA1T = AbstractC93754aD.A1T(((C47o) c91884Qq).A02, 1);
            objArr = new Object[]{Integer.valueOf(iMax), strA00};
            str = zA1T ? " in Array value: expected %d more elements (start token at %s)" : " in Object value: expected %d more properties (start token at %s)";
        } else {
            objArr = new Object[]{strA00};
            str = AbstractC93754aD.A1T(((C47o) c91884Qq).A02, 1) ? " in Array value: expected an element or close marker (0xFF) (start token at %s)" : " in Object value: expected a property or close marker (0xFF) (start token at %s)";
        }
        A2M(null, String.format(str, objArr));
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C4HR, p000X.AbstractC78133k5, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        byte[] bArr;
        byte[] bArr2;
        if (this.A0R) {
            return;
        }
        this.A0R = true;
        this.A0V.A0A();
        try {
            A0L();
            if (this.A0H && (bArr2 = this.A0I) != null) {
                this.A0I = null;
                this.A0U.A02(bArr2);
            }
            this.A0W.A09();
            this.A0U.close();
        } catch (Throwable th) {
            if (this.A0H && (bArr = this.A0I) != null) {
                this.A0I = null;
                this.A0U.A02(bArr);
            }
            this.A0W.A09();
            throw th;
        }
    }
}
