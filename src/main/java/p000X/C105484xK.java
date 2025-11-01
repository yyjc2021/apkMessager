package p000X;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.TreeMap;

/* renamed from: X.4xK */
/* loaded from: classes4.dex */
public final class C105484xK extends C4HR {
    public int A00;
    public C83703uc A01;
    public C105464xI A02;
    public AbstractC91914Qt A03;
    public C105494xL A04;
    public boolean A05;
    public final boolean A06;
    public final boolean A07;
    public transient C8R0 A08;

    public C105484xK(C47o c47o, AbstractC91914Qt abstractC91914Qt, C38551lc c38551lc, C105464xI c105464xI, boolean z, boolean z2) {
        super(c38551lc);
        this.A01 = null;
        this.A02 = c105464xI;
        this.A00 = -1;
        this.A03 = abstractC91914Qt;
        this.A04 = c47o == null ? new C105494xL() : new C105494xL(c47o, C39281nE.A02);
        this.A07 = z;
        this.A06 = z2;
    }

    private Number A00(boolean z) throws C79393mV {
        A01();
        Object obj = this.A02.A03[this.A00];
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (!(obj instanceof String)) {
            throw C18O.A0W("Internal error: entry should be a Number, but is of type ", C38991mN.A07(obj));
        }
        String str = (String) obj;
        int length = str.length();
        if (super.A01 == EnumC39391nP.A0B) {
            return (z || length >= 19) ? C83213tU.A0A(str, A1c(EnumC64502w5.A02)) : length >= 10 ? Long.valueOf(C83213tU.A06(str)) : Integer.valueOf(C83213tU.A03(str));
        }
        if (!z) {
            return Double.valueOf(C83213tU.A00(str, A1c(EnumC64502w5.A03)));
        }
        BigDecimal bigDecimalA09 = C83213tU.A09(str, A1c(EnumC64502w5.A02));
        if (bigDecimalA09 == null) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0k("Internal error: failed to parse number '", str, "'"));
        }
        return bigDecimalA09;
    }

    private final void A01() throws C79393mV {
        EnumC39391nP enumC39391nP = super.A01;
        if (enumC39391nP == null || !enumC39391nP._isNumber) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Current token (");
            sbA0k.append(enumC39391nP);
            throw A18(AnonymousClass001.A0e(AbstractC76793hO.A00(243), sbA0k));
        }
    }

    @Override // p000X.AbstractC78133k5
    public Object A1C() throws C79393mV {
        A01();
        C105464xI c105464xI = this.A02;
        return c105464xI.A03[this.A00];
    }

    @Override // p000X.AbstractC78133k5
    public Object A1D() {
        C105464xI c105464xI = this.A02;
        int i = this.A00;
        TreeMap treeMap = c105464xI.A02;
        if (treeMap == null) {
            return null;
        }
        return treeMap.get(Integer.valueOf(i + i + 1));
    }

    @Override // p000X.AbstractC78133k5
    public Object A1E() {
        C105464xI c105464xI = this.A02;
        int i = this.A00;
        TreeMap treeMap = c105464xI.A02;
        if (treeMap == null) {
            return null;
        }
        return treeMap.get(Integer.valueOf(i + i));
    }

    @Override // p000X.AbstractC78133k5
    public boolean A1P() {
        return this.A06;
    }

    @Override // p000X.AbstractC78133k5
    public boolean A1Q() {
        return this.A07;
    }

    @Override // p000X.AbstractC78133k5
    public double A1d() {
        return A00(false).doubleValue();
    }

    @Override // p000X.AbstractC78133k5
    public float A1e() {
        return A00(false).floatValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0042, code lost:
    
        if (r0 >= 0) goto L79;
     */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A1f() throws C79393mV {
        int iCompareTo;
        Number numberA00 = A00(false);
        if (!(numberA00 instanceof Integer) && !(numberA00 instanceof Short) && !(numberA00 instanceof Byte)) {
            if (!(numberA00 instanceof Long)) {
                if (numberA00 instanceof BigInteger) {
                    BigInteger bigInteger = (BigInteger) numberA00;
                    if (C4HR.A0A.compareTo(bigInteger) <= 0) {
                        iCompareTo = C4HR.A08.compareTo(bigInteger);
                    }
                } else if ((numberA00 instanceof Double) || (numberA00 instanceof Float)) {
                    double dDoubleValue = numberA00.doubleValue();
                    if (dDoubleValue >= -2.147483648E9d && dDoubleValue <= 2.147483647E9d) {
                        return (int) dDoubleValue;
                    }
                } else if (numberA00 instanceof BigDecimal) {
                    BigDecimal bigDecimal = (BigDecimal) numberA00;
                    if (C4HR.A06.compareTo(bigDecimal) <= 0) {
                        iCompareTo = C4HR.A04.compareTo(bigDecimal);
                    }
                } else {
                    C4HR.A0s();
                }
                throw C0RU.createAndThrow();
            }
            long jLongValue = numberA00.longValue();
            int i = (int) jLongValue;
            if (i == jLongValue) {
                return i;
            }
            A2N(super.A01, A24());
            throw C0RU.createAndThrow();
        }
        return numberA00.intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x002a, code lost:
    
        if (r0 >= 0) goto L72;
     */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A1g() throws C79393mV {
        int iCompareTo;
        Number numberA00 = A00(false);
        if (!(numberA00 instanceof Long) && !(numberA00 instanceof Integer) && !(numberA00 instanceof Short) && !(numberA00 instanceof Byte)) {
            if (numberA00 instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) numberA00;
                if (C4HR.A0B.compareTo(bigInteger) <= 0) {
                    iCompareTo = C4HR.A09.compareTo(bigInteger);
                }
                A2O(A24());
            } else {
                if ((numberA00 instanceof Double) || (numberA00 instanceof Float)) {
                    double dDoubleValue = numberA00.doubleValue();
                    if (dDoubleValue >= -9.223372036854776E18d && dDoubleValue <= 9.223372036854776E18d) {
                        return (long) dDoubleValue;
                    }
                } else if (numberA00 instanceof BigDecimal) {
                    BigDecimal bigDecimal = (BigDecimal) numberA00;
                    if (C4HR.A07.compareTo(bigDecimal) <= 0) {
                        iCompareTo = C4HR.A05.compareTo(bigDecimal);
                    }
                } else {
                    C4HR.A0s();
                }
                A2O(A24());
            }
            throw C0RU.createAndThrow();
        }
        return numberA00.longValue();
    }

    @Override // p000X.AbstractC78133k5
    @Deprecated
    public C83703uc A1h() {
        C83703uc c83703uc = this.A01;
        return c83703uc == null ? C83703uc.A01 : c83703uc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0031, code lost:
    
        if (r2.A01 == p000X.EnumC39391nP.A0A) goto L60;
     */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC39101mb A1i() {
        Object objA1C = A1C();
        if (!(objA1C instanceof Integer)) {
            if (objA1C instanceof Long) {
                return EnumC39101mb.LONG;
            }
            if (objA1C instanceof Double) {
                return EnumC39101mb.DOUBLE;
            }
            if (!(objA1C instanceof BigDecimal)) {
                if (!(objA1C instanceof BigInteger)) {
                    if (objA1C instanceof Float) {
                        return EnumC39101mb.FLOAT;
                    }
                    if (!(objA1C instanceof Short)) {
                        if (!(objA1C instanceof String)) {
                            return null;
                        }
                    }
                }
                return EnumC39101mb.BIG_INTEGER;
            }
            return EnumC39101mb.BIG_DECIMAL;
        }
        return EnumC39101mb.INT;
    }

    @Override // p000X.AbstractC78133k5
    public C47o A1j() {
        return this.A04;
    }

    @Override // p000X.AbstractC78133k5
    public AbstractC91914Qt A1k() {
        return this.A03;
    }

    @Override // p000X.AbstractC78133k5
    public C39351nL A1l() {
        return AbstractC78133k5.A01;
    }

    @Override // p000X.AbstractC78133k5
    public Integer A1m() {
        if (super.A01 == EnumC39391nP.A0A) {
            C105464xI c105464xI = this.A02;
            Object obj = c105464xI.A03[this.A00];
            if (obj instanceof Double) {
                return C0RG.A0C;
            }
            if (obj instanceof BigDecimal) {
                return C0RG.A0N;
            }
            if (obj instanceof Float) {
                return C0RG.A01;
            }
        }
        return C0RG.A0Y;
    }

    @Override // p000X.AbstractC78133k5
    public final Number A1n() {
        return A00(false);
    }

    @Override // p000X.AbstractC78133k5
    public Object A1o() {
        if (super.A01 != EnumC39391nP.A07) {
            return null;
        }
        C105464xI c105464xI = this.A02;
        return c105464xI.A03[this.A00];
    }

    @Override // p000X.AbstractC78133k5
    public String A1p() {
        EnumC39391nP enumC39391nP = super.A01;
        return (enumC39391nP == EnumC39391nP.A06 || enumC39391nP == EnumC39391nP.A05) ? this.A04.A03.A03() : this.A04.A00;
    }

    @Override // p000X.AbstractC78133k5
    @Deprecated
    public String A1q() {
        return A1p();
    }

    @Override // p000X.AbstractC78133k5
    public BigDecimal A1r() throws C79393mV {
        long jLongValue;
        Number numberA00 = A00(true);
        if (numberA00 instanceof BigDecimal) {
            return (BigDecimal) numberA00;
        }
        if (numberA00 instanceof Integer) {
            jLongValue = numberA00.intValue();
        } else {
            if (!(numberA00 instanceof Long)) {
                return numberA00 instanceof BigInteger ? new BigDecimal((BigInteger) numberA00) : BigDecimal.valueOf(numberA00.doubleValue());
            }
            jLongValue = numberA00.longValue();
        }
        return BigDecimal.valueOf(jLongValue);
    }

    @Override // p000X.AbstractC78133k5
    public BigInteger A1s() throws C79393mV {
        Number numberA00 = A00(true);
        if (numberA00 instanceof BigInteger) {
            return (BigInteger) numberA00;
        }
        if (!(numberA00 instanceof BigDecimal)) {
            return BigInteger.valueOf(numberA00.longValue());
        }
        BigDecimal bigDecimal = (BigDecimal) numberA00;
        super.A02.A01(bigDecimal.scale());
        return bigDecimal.toBigInteger();
    }

    @Override // p000X.AbstractC78133k5
    public void A1t(AbstractC91914Qt abstractC91914Qt) {
        this.A03 = abstractC91914Qt;
    }

    @Override // p000X.AbstractC78133k5
    public boolean A1u() {
        return false;
    }

    @Override // p000X.AbstractC78133k5
    public boolean A1v() {
        double dA00;
        if (super.A01 != EnumC39391nP.A0A) {
            return false;
        }
        Object obj = this.A02.A03[this.A00];
        if (obj instanceof Double) {
            dA00 = ((Number) obj).doubleValue();
        } else {
            if (!(obj instanceof Float)) {
                return false;
            }
            dA00 = C18N.A00(obj);
        }
        return !AbstractC114125Xe.A00(dA00);
    }

    @Override // p000X.AbstractC78133k5
    public int A1w() {
        String strA24 = A24();
        if (strA24 == null) {
            return 0;
        }
        return strA24.length();
    }

    @Override // p000X.AbstractC78133k5
    public int A1x() {
        return 0;
    }

    @Override // p000X.AbstractC78133k5
    public int A1z(C38301lD c38301lD, OutputStream outputStream) throws IOException {
        byte[] bArrA29 = A29(c38301lD);
        if (bArrA29 == null) {
            return 0;
        }
        int length = bArrA29.length;
        outputStream.write(bArrA29, 0, length);
        return length;
    }

    @Override // p000X.AbstractC78133k5
    public C83703uc A20() {
        C83703uc c83703uc = this.A01;
        return c83703uc == null ? C83703uc.A01 : c83703uc;
    }

    @Override // p000X.AbstractC78133k5
    public C83703uc A21() {
        C83703uc c83703uc = this.A01;
        return c83703uc == null ? C83703uc.A01 : c83703uc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x001a, code lost:
    
        if (r0 == null) goto L52;
     */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC39391nP A22() {
        C105464xI c105464xI;
        C105494xL c105494xL;
        C105494xL c105494xL2;
        int i;
        if (!this.A05 && (c105464xI = this.A02) != null) {
            int i2 = this.A00 + 1;
            this.A00 = i2;
            if (i2 >= 16) {
                i2 = 0;
                this.A00 = 0;
                c105464xI = c105464xI.A01;
                this.A02 = c105464xI;
            }
            long j = c105464xI.A00;
            if (i2 > 0) {
                j >>= i2 << 2;
            }
            A2L(C105464xI.A04[((int) j) & 15]);
            EnumC39391nP enumC39391nP = super.A01;
            if (enumC39391nP == EnumC39391nP.A03) {
                String str = this.A02.A03[this.A00];
                this.A04.A00 = str instanceof String ? str : str.toString();
            } else {
                if (enumC39391nP == EnumC39391nP.A06) {
                    c105494xL2 = this.A04;
                    ((C47o) c105494xL2).A00++;
                    i = 2;
                } else if (enumC39391nP == EnumC39391nP.A05) {
                    c105494xL2 = this.A04;
                    i = 1;
                    ((C47o) c105494xL2).A00++;
                } else if (enumC39391nP == EnumC39391nP.A02 || enumC39391nP == EnumC39391nP.A01) {
                    C105494xL c105494xL3 = this.A04;
                    C47o c47o = c105494xL3.A03;
                    c105494xL = c47o instanceof C105494xL ? (C105494xL) c47o : c47o == null ? new C105494xL() : new C105494xL(c105494xL3.A02, c47o);
                    this.A04 = c105494xL;
                } else {
                    ((C47o) this.A04).A00++;
                }
                c105494xL = new C105494xL(c105494xL2, i);
                this.A04 = c105494xL;
            }
            return super.A01;
        }
        return null;
    }

    @Override // p000X.AbstractC78133k5
    public String A24() {
        Object obj;
        EnumC39391nP enumC39391nP = super.A01;
        if (enumC39391nP == EnumC39391nP.A0C || enumC39391nP == EnumC39391nP.A03) {
            C105464xI c105464xI = this.A02;
            obj = c105464xI.A03[this.A00];
            if (obj instanceof String) {
                return (String) obj;
            }
        } else {
            if (enumC39391nP == null) {
                return null;
            }
            int iOrdinal = enumC39391nP.ordinal();
            if (iOrdinal != 8 && iOrdinal != 9) {
                return enumC39391nP._serialized;
            }
            C105464xI c105464xI2 = this.A02;
            obj = c105464xI2.A03[this.A00];
        }
        C39001mO[] c39001mOArr = C38991mN.A01;
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x003c  */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A26() {
        C105464xI c105464xI;
        String string = null;
        if (!this.A05 && (c105464xI = this.A02) != null) {
            int i = this.A00 + 1;
            if (i < 16) {
                long j = c105464xI.A00;
                if (i > 0) {
                    j >>= i << 2;
                }
                EnumC39391nP enumC39391nP = C105464xI.A04[((int) j) & 15];
                EnumC39391nP enumC39391nP2 = EnumC39391nP.A03;
                if (enumC39391nP == enumC39391nP2) {
                    this.A00 = i;
                    A2L(enumC39391nP2);
                    Object obj = c105464xI.A03[i];
                    string = obj instanceof String ? (String) obj : obj.toString();
                    this.A04.A00 = string;
                } else if (A22() == EnumC39391nP.A03) {
                    return A1p();
                }
            }
        }
        return string;
    }

    @Override // p000X.AbstractC78133k5
    public byte[] A29(C38301lD c38301lD) throws C79393mV {
        EnumC39391nP enumC39391nP = super.A01;
        if (enumC39391nP == EnumC39391nP.A07) {
            C105464xI c105464xI = this.A02;
            Object obj = c105464xI.A03[this.A00];
            if (obj instanceof byte[]) {
                return (byte[]) obj;
            }
        }
        if (enumC39391nP != EnumC39391nP.A0C) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Current token (");
            sbA0k.append(enumC39391nP);
            throw A18(AnonymousClass001.A0e(") not VALUE_STRING (or VALUE_EMBEDDED_OBJECT with byte[]), cannot access as binary", sbA0k));
        }
        String strA24 = A24();
        if (strA24 == null) {
            return null;
        }
        C8R0 c8r0 = this.A08;
        if (c8r0 == null) {
            c8r0 = new C8R0(100);
            this.A08 = c8r0;
        } else {
            c8r0.A01();
        }
        A2K(c38301lD, c8r0, strA24);
        return c8r0.A05();
    }

    @Override // p000X.AbstractC78133k5
    public char[] A2A() {
        String strA24 = A24();
        if (strA24 == null) {
            return null;
        }
        return strA24.toCharArray();
    }

    @Override // p000X.C4HR
    public void A2G() {
        C4HR.A0s();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4HR, p000X.AbstractC78133k5, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.A05) {
            return;
        }
        this.A05 = true;
    }
}
