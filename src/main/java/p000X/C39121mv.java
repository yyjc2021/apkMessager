package p000X;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.TreeMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.1mv */
/* loaded from: classes2.dex */
public final class C39121mv extends C4MK {
    public static final int A0E;
    public int A00;
    public AbstractC91914Qt A02;
    public C38551lc A03;
    public C105464xI A05;
    public C105464xI A06;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public C47o A0B;
    public Object A0C;
    public Object A0D;
    public boolean A07 = false;
    public int A01 = A0E;
    public C83073tD A04 = new C83073tD(null, null, 0);

    static {
        int i = 0;
        for (EnumC38481lV enumC38481lV : EnumC38481lV.values()) {
            if (enumC38481lV._defaultState) {
                i |= enumC38481lV._mask;
            }
        }
        A0E = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C39121mv(AbstractC78133k5 abstractC78133k5) {
        boolean z;
        this.A03 = C38551lc.A00;
        this.A02 = abstractC78133k5.A1k();
        this.A03 = abstractC78133k5.A1A();
        this.A0B = abstractC78133k5.A1j();
        C105464xI c105464xI = new C105464xI();
        this.A06 = c105464xI;
        this.A05 = c105464xI;
        this.A00 = 0;
        boolean zA1Q = abstractC78133k5.A1Q();
        this.A09 = zA1Q;
        boolean zA1P = abstractC78133k5.A1P();
        this.A08 = zA1P;
        if (!zA1Q) {
            z = zA1P;
        }
        this.A0A = z;
    }

    public static C105484xK A00(AbstractC91914Qt abstractC91914Qt, C39121mv c39121mv) {
        return new C105484xK(c39121mv.A0B, abstractC91914Qt, c39121mv.A03, c39121mv.A05, c39121mv.A09, c39121mv.A08);
    }

    private final void A01(AbstractC78133k5 abstractC78133k5) {
        Object objA1E = abstractC78133k5.A1E();
        this.A0D = objA1E;
        if (objA1E != null) {
            this.A07 = true;
        }
        Object objA1D = abstractC78133k5.A1D();
        this.A0C = objA1D;
        if (objA1D != null) {
            this.A07 = true;
        }
    }

    private void A02(AbstractC78133k5 abstractC78133k5, EnumC39391nP enumC39391nP) throws IOException {
        Object objA1C;
        EnumC39391nP enumC39391nP2;
        EnumC39391nP enumC39391nP3;
        if (this.A0A) {
            A01(abstractC78133k5);
        }
        switch (enumC39391nP.ordinal()) {
            case 6:
                A0X(abstractC78133k5.A1o());
                return;
            case 7:
                if (abstractC78133k5.A1u()) {
                    A1F(abstractC78133k5.A2A(), abstractC78133k5.A1x(), abstractC78133k5.A1w());
                    return;
                } else {
                    A1A(abstractC78133k5.A24());
                    return;
                }
            case 8:
                int iOrdinal = abstractC78133k5.A1i().ordinal();
                if (iOrdinal == 0) {
                    A0q(abstractC78133k5.A1f());
                    return;
                } else {
                    if (iOrdinal != 2) {
                        A0u(abstractC78133k5.A1g());
                        return;
                    }
                    objA1C = abstractC78133k5.A1C();
                    enumC39391nP2 = EnumC39391nP.A0B;
                    A05(enumC39391nP2, objA1C);
                    return;
                }
            case 9:
                objA1C = abstractC78133k5.A1C();
                enumC39391nP2 = EnumC39391nP.A0A;
                A05(enumC39391nP2, objA1C);
                return;
            case 10:
                enumC39391nP3 = EnumC39391nP.A0D;
                A04(enumC39391nP3);
                return;
            case 11:
                enumC39391nP3 = EnumC39391nP.A08;
                A04(enumC39391nP3);
                return;
            case 12:
                A0k();
                return;
            default:
                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(enumC39391nP, "Internal error: unexpected token: ", AnonymousClass001.A0k()));
        }
    }

    private final void A03(EnumC39391nP enumC39391nP) {
        boolean z = this.A07;
        C105464xI c105464xI = this.A06;
        int i = this.A00;
        C105464xI c105464xIA03 = z ? c105464xI.A03(enumC39391nP, this.A0C, this.A0D, i) : c105464xI.A01(enumC39391nP, i);
        int i2 = 1;
        if (c105464xIA03 == null) {
            i2 = this.A00 + 1;
        } else {
            this.A06 = c105464xIA03;
        }
        this.A00 = i2;
    }

    private final void A04(EnumC39391nP enumC39391nP) {
        this.A04.A06();
        boolean z = this.A07;
        C105464xI c105464xI = this.A06;
        int i = this.A00;
        C105464xI c105464xIA03 = z ? c105464xI.A03(enumC39391nP, this.A0C, this.A0D, i) : c105464xI.A01(enumC39391nP, i);
        int i2 = 1;
        if (c105464xIA03 == null) {
            i2 = this.A00 + 1;
        } else {
            this.A06 = c105464xIA03;
        }
        this.A00 = i2;
    }

    private final void A05(EnumC39391nP enumC39391nP, Object obj) {
        C105464xI c105464xIA02;
        this.A04.A06();
        boolean z = this.A07;
        C105464xI c105464xI = this.A06;
        if (z) {
            c105464xIA02 = c105464xI.A04(enumC39391nP, obj, this.A0C, this.A0D, this.A00);
        } else {
            c105464xIA02 = c105464xI.A02(enumC39391nP, obj, this.A00);
        }
        int i = 1;
        if (c105464xIA02 == null) {
            i = this.A00 + 1;
        } else {
            this.A06 = c105464xIA02;
        }
        this.A00 = i;
    }

    private final void A06(Object obj) {
        C105464xI c105464xIA02;
        if (this.A07) {
            c105464xIA02 = this.A06.A04(EnumC39391nP.A03, obj, this.A0C, this.A0D, this.A00);
        } else {
            c105464xIA02 = this.A06.A02(EnumC39391nP.A03, obj, this.A00);
        }
        int i = 1;
        if (c105464xIA02 == null) {
            i = this.A00 + 1;
        } else {
            this.A06 = c105464xIA02;
        }
        this.A00 = i;
    }

    @Override // p000X.C4MK
    public AbstractC91914Qt A0S() {
        return this.A02;
    }

    @Override // p000X.C4MK
    public void A0T(EnumC38481lV enumC38481lV) {
        this.A01 = (enumC38481lV._mask ^ (-1)) & this.A01;
    }

    @Override // p000X.C4MK
    public void A0W(Object obj) {
        A05(EnumC39391nP.A07, obj);
    }

    @Override // p000X.C4MK
    public void A0X(Object obj) throws IOException {
        AbstractC91914Qt abstractC91914Qt;
        if (obj == null) {
            A0k();
        } else if (obj.getClass() == byte[].class || (obj instanceof C105474xJ) || (abstractC91914Qt = this.A02) == null) {
            A05(EnumC39391nP.A07, obj);
        } else {
            abstractC91914Qt.A0C(this, obj);
        }
    }

    @Override // p000X.C4MK
    public void A0Y(Object obj) {
        this.A0C = obj;
        this.A07 = true;
    }

    @Override // p000X.C4MK
    public void A0Z(Object obj) {
        this.A0D = obj;
        this.A07 = true;
    }

    @Override // p000X.C4MK
    public boolean A0b() {
        return this.A08;
    }

    @Override // p000X.C4MK
    public boolean A0c() {
        return this.A09;
    }

    @Override // p000X.C4MK
    public boolean A0d(EnumC38481lV enumC38481lV) {
        return (enumC38481lV._mask & this.A01) != 0;
    }

    @Override // p000X.C4MK
    public void A0e(AnonymousClass447 anonymousClass447) {
        throw AnonymousClass001.A0q("Called operation not supported for TokenBuffer");
    }

    @Override // p000X.C4MK
    public void A0g(short s) {
        A05(EnumC39391nP.A0B, Short.valueOf(s));
    }

    @Override // p000X.C4MK
    public /* bridge */ /* synthetic */ C47o A0h() {
        return this.A04;
    }

    @Override // p000X.C4MK
    public final void A0i() {
        EnumC39391nP enumC39391nP = EnumC39391nP.A01;
        C105464xI c105464xI = this.A06;
        int i = this.A00;
        C105464xI c105464xIA01 = c105464xI.A01(enumC39391nP, i);
        int i2 = 1;
        if (c105464xIA01 == null) {
            i2 = i + 1;
        } else {
            this.A06 = c105464xIA01;
        }
        this.A00 = i2;
        C83073tD c83073tD = this.A04.A05;
        if (c83073tD != null) {
            this.A04 = c83073tD;
        }
    }

    @Override // p000X.C4MK
    public final void A0j() {
        EnumC39391nP enumC39391nP = EnumC39391nP.A02;
        C105464xI c105464xI = this.A06;
        int i = this.A00;
        C105464xI c105464xIA01 = c105464xI.A01(enumC39391nP, i);
        int i2 = 1;
        if (c105464xIA01 == null) {
            i2 = i + 1;
        } else {
            this.A06 = c105464xIA01;
        }
        this.A00 = i2;
        C83073tD c83073tD = this.A04.A05;
        if (c83073tD != null) {
            this.A04 = c83073tD;
        }
    }

    @Override // p000X.C4MK
    public void A0k() {
        A04(EnumC39391nP.A09);
    }

    @Override // p000X.C4MK
    public final void A0l() {
        this.A04.A06();
        A03(EnumC39391nP.A05);
        this.A04 = this.A04.A08();
    }

    @Override // p000X.C4MK
    public final void A0m() {
        this.A04.A06();
        A03(EnumC39391nP.A06);
        this.A04 = this.A04.A09();
    }

    @Override // p000X.C4MK
    public void A0n(char c) {
        throw AnonymousClass001.A0q("Called operation not supported for TokenBuffer");
    }

    @Override // p000X.C4MK
    public void A0o(double d) {
        A05(EnumC39391nP.A0A, Double.valueOf(d));
    }

    @Override // p000X.C4MK
    public void A0p(float f) {
        A05(EnumC39391nP.A0A, Float.valueOf(f));
    }

    @Override // p000X.C4MK
    public void A0q(int i) {
        A05(EnumC39391nP.A0B, Integer.valueOf(i));
    }

    @Override // p000X.C4MK
    public void A0s(int i, int i2) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4MK
    public void A0u(long j) {
        A05(EnumC39391nP.A0B, Long.valueOf(j));
    }

    @Override // p000X.C4MK
    public void A0v(C38301lD c38301lD, InputStream inputStream, int i) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4MK
    public void A0w(C38301lD c38301lD, byte[] bArr, int i, int i2) throws IOException {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        A0X(bArr2);
    }

    @Override // p000X.C4MK
    public void A0y(AnonymousClass447 anonymousClass447) {
        this.A04.A07(((C38491lW) anonymousClass447)._value);
        A06(anonymousClass447);
    }

    @Override // p000X.C4MK
    public void A0z(AnonymousClass447 anonymousClass447) {
        if (anonymousClass447 == null) {
            A0k();
        } else {
            A05(EnumC39391nP.A0C, anonymousClass447);
        }
    }

    @Override // p000X.C4MK
    public void A12(Object obj) {
        this.A04.A06();
        A03(EnumC39391nP.A05);
        this.A04 = this.A04.A0A(obj);
    }

    @Override // p000X.C4MK
    public void A13(Object obj) {
        this.A04.A06();
        A03(EnumC39391nP.A06);
        this.A04 = this.A04.A0B(obj);
    }

    @Override // p000X.C4MK
    public void A14(Object obj, int i) {
        this.A04.A06();
        A03(EnumC39391nP.A05);
        this.A04 = this.A04.A0A(obj);
    }

    @Override // p000X.C4MK
    public void A15(Object obj, int i) {
        this.A04.A06();
        A03(EnumC39391nP.A06);
        this.A04 = this.A04.A0B(obj);
    }

    @Override // p000X.C4MK
    public final void A16(String str) {
        this.A04.A07(str);
        A06(str);
    }

    @Override // p000X.C4MK
    public void A17(String str) {
        A05(EnumC39391nP.A0A, str);
    }

    @Override // p000X.C4MK
    public void A18(String str) {
        throw AnonymousClass001.A0q("Called operation not supported for TokenBuffer");
    }

    @Override // p000X.C4MK
    public void A19(String str) {
        EnumC39391nP enumC39391nP = EnumC39391nP.A07;
        C105474xJ c105474xJ = new C105474xJ();
        c105474xJ.A00 = str;
        A05(enumC39391nP, c105474xJ);
    }

    @Override // p000X.C4MK
    public void A1A(String str) {
        if (str == null) {
            A0k();
        } else {
            A05(EnumC39391nP.A0C, str);
        }
    }

    @Override // p000X.C4MK
    public void A1B(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            A0k();
        } else {
            A05(EnumC39391nP.A0A, bigDecimal);
        }
    }

    @Override // p000X.C4MK
    public void A1C(BigInteger bigInteger) {
        if (bigInteger == null) {
            A0k();
        } else {
            A05(EnumC39391nP.A0B, bigInteger);
        }
    }

    @Override // p000X.C4MK
    public void A1D(boolean z) {
        A04(z ? EnumC39391nP.A0D : EnumC39391nP.A08);
    }

    @Override // p000X.C4MK
    public void A1E(char[] cArr, int i) {
        throw AnonymousClass001.A0q("Called operation not supported for TokenBuffer");
    }

    @Override // p000X.C4MK
    public void A1F(char[] cArr, int i, int i2) {
        A1A(new String(cArr, i, i2));
    }

    @Override // p000X.C4MK
    public boolean A1J() {
        return true;
    }

    public C105484xK A1K(AbstractC78133k5 abstractC78133k5) {
        BigDecimal bigDecimal = C4HR.A04;
        C105464xI c105464xI = this.A05;
        C105484xK c105484xK = new C105484xK(this.A0B, abstractC78133k5.A1k(), abstractC78133k5.A1A(), c105464xI, this.A09, this.A08);
        c105484xK.A01 = abstractC78133k5.A21();
        return c105484xK;
    }

    public C105484xK A1L(C38551lc c38551lc) {
        C105464xI c105464xI = this.A05;
        return new C105484xK(this.A0B, this.A02, c38551lc, c105464xI, this.A09, this.A08);
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1M(C4MK c4mk) throws IOException {
        boolean z;
        Object obj;
        Object obj2;
        C105464xI c105464xI = this.A05;
        boolean z2 = this.A0A;
        if (z2) {
            z = c105464xI.A02 != null;
        }
        int i = -1;
        while (true) {
            i++;
            if (i >= 16) {
                c105464xI = c105464xI.A01;
                if (c105464xI == null) {
                    return;
                }
                if (z2) {
                    z = c105464xI.A02 != null;
                    i = 0;
                }
            }
            long j = c105464xI.A00;
            if (i > 0) {
                j >>= i << 2;
            }
            EnumC39391nP enumC39391nP = C105464xI.A04[((int) j) & 15];
            if (enumC39391nP == null) {
                return;
            }
            if (z) {
                TreeMap treeMap = c105464xI.A02;
                if (treeMap != null && (obj2 = treeMap.get(Integer.valueOf(i + i + 1))) != null) {
                    c4mk.A0Y(obj2);
                }
                TreeMap treeMap2 = c105464xI.A02;
                if (treeMap2 != null && (obj = treeMap2.get(Integer.valueOf(i + i))) != null) {
                    c4mk.A0Z(obj);
                }
            }
            switch (enumC39391nP.ordinal()) {
                case 1:
                    c4mk.A0m();
                    continue;
                case 2:
                    c4mk.A0j();
                    continue;
                case 3:
                    c4mk.A0l();
                    continue;
                case 4:
                    c4mk.A0i();
                    continue;
                case 5:
                    Object obj3 = c105464xI.A03[i];
                    if (obj3 instanceof AnonymousClass447) {
                        c4mk.A0y((AnonymousClass447) obj3);
                    } else {
                        c4mk.A16((String) obj3);
                        continue;
                    }
                case 6:
                    Object obj4 = c105464xI.A03[i];
                    if (obj4 instanceof C105474xJ) {
                        obj4 = ((C105474xJ) obj4).A00;
                        if (obj4 instanceof C4L4) {
                            c4mk.A0X(obj4);
                        } else if (obj4 instanceof AnonymousClass447) {
                            c4mk.A0f((AnonymousClass447) obj4);
                        } else {
                            c4mk.A19(String.valueOf(obj4));
                        }
                    } else if (obj4 instanceof C4L4) {
                        c4mk.A0X(obj4);
                    } else {
                        c4mk.A0W(obj4);
                        continue;
                    }
                case 7:
                    Object obj5 = c105464xI.A03[i];
                    if (obj5 instanceof AnonymousClass447) {
                        c4mk.A0z((AnonymousClass447) obj5);
                    } else {
                        c4mk.A1A((String) obj5);
                        continue;
                    }
                case 8:
                    Object obj6 = c105464xI.A03[i];
                    if (!(obj6 instanceof Integer)) {
                        if (obj6 instanceof BigInteger) {
                            c4mk.A1C((BigInteger) obj6);
                        } else if (obj6 instanceof Long) {
                            c4mk.A0u(AnonymousClass001.A07(obj6));
                        } else if (obj6 instanceof Short) {
                            c4mk.A0g(((Number) obj6).shortValue());
                        }
                    }
                    c4mk.A0q(((Number) obj6).intValue());
                    continue;
                case 9:
                    Object obj7 = c105464xI.A03[i];
                    if (!(obj7 instanceof Double)) {
                        if (!(obj7 instanceof BigDecimal)) {
                            if (!(obj7 instanceof Float)) {
                                if (obj7 == null) {
                                    break;
                                } else {
                                    if (!(obj7 instanceof String)) {
                                        A0a(String.format("Unrecognized value type for VALUE_NUMBER_FLOAT: %s, cannot serialize", AnonymousClass001.A0Y(obj7)));
                                        throw C0RU.createAndThrow();
                                    }
                                    c4mk.A17((String) obj7);
                                }
                            } else {
                                c4mk.A0p(C18N.A00(obj7));
                            }
                        } else {
                            c4mk.A1B((BigDecimal) obj7);
                        }
                    } else {
                        c4mk.A0o(((Number) obj7).doubleValue());
                    }
                case 10:
                    c4mk.A1D(true);
                    continue;
                case 11:
                    c4mk.A1D(false);
                    continue;
                case 12:
                    break;
                default:
                    throw AnonymousClass001.A0T("Internal error: should never end up through this code path");
            }
            c4mk.A0k();
        }
    }

    public void A1N(AbstractC78133k5 abstractC78133k5) throws IOException {
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C == EnumC39391nP.A03) {
            if (this.A0A) {
                A01(abstractC78133k5);
            }
            A16(abstractC78133k5.A1p());
            enumC39391nPA2C = abstractC78133k5.A22();
        } else if (enumC39391nPA2C == null) {
            C91854Qn c91854Qn = new C91854Qn(abstractC78133k5, "Unexpected end-of-input");
            c91854Qn._token = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw c91854Qn;
        }
        int iOrdinal = enumC39391nPA2C.ordinal();
        if (iOrdinal == 1) {
            if (this.A0A) {
                A01(abstractC78133k5);
            }
            A0m();
        } else {
            if (iOrdinal == 2) {
                A0j();
                return;
            }
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    A02(abstractC78133k5, enumC39391nPA2C);
                    return;
                } else {
                    A0i();
                    return;
                }
            }
            if (this.A0A) {
                A01(abstractC78133k5);
            }
            A0l();
        }
        int i = 1;
        while (true) {
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            if (enumC39391nPA22 == null) {
                return;
            }
            int iOrdinal2 = enumC39391nPA22.ordinal();
            if (iOrdinal2 != 1) {
                if (iOrdinal2 == 2) {
                    A0j();
                } else if (iOrdinal2 == 3) {
                    if (this.A0A) {
                        A01(abstractC78133k5);
                    }
                    A0l();
                } else if (iOrdinal2 == 4) {
                    A0i();
                } else if (iOrdinal2 != 5) {
                    A02(abstractC78133k5, enumC39391nPA22);
                } else {
                    if (this.A0A) {
                        A01(abstractC78133k5);
                    }
                    A16(abstractC78133k5.A1p());
                }
                i--;
                if (i == 0) {
                    return;
                }
            } else {
                if (this.A0A) {
                    A01(abstractC78133k5);
                }
                A0m();
            }
            i++;
        }
    }

    public void A1O(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IOException {
        EnumC39391nP enumC39391nPA22;
        EnumC39391nP enumC39391nP = EnumC39391nP.A03;
        if (!abstractC78133k5.A1b(enumC39391nP)) {
            A1N(abstractC78133k5);
            return;
        }
        A0m();
        do {
            A1N(abstractC78133k5);
            enumC39391nPA22 = abstractC78133k5.A22();
        } while (enumC39391nPA22 == enumC39391nP);
        EnumC39391nP enumC39391nP2 = EnumC39391nP.A02;
        if (enumC39391nPA22 == enumC39391nP2) {
            A0j();
            return;
        }
        String strA0Z = AnonymousClass001.A0Z(enumC39391nPA22, "Expected END_OBJECT after copying contents of a JsonParser into TokenBuffer, got ", AnonymousClass001.A0k());
        AbstractC78133k5 abstractC78133k52 = c4mv.A00;
        String strA0k = String.format(AbstractC76793hO.A00(348), abstractC78133k52.A2C(), enumC39391nP2);
        if (strA0Z != null) {
            strA0k = AbstractC10760Rg.A0k(strA0k, ": ", strA0Z);
        }
        C4R4 c4r4 = new C4R4(abstractC78133k52, strA0k);
        c4r4._targetType = C39121mv.class;
        throw c4r4;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1P(C39121mv c39121mv) throws IOException {
        boolean z;
        boolean z2 = this.A09;
        if (!z2) {
            z2 = c39121mv.A09;
            this.A09 = z2;
        }
        boolean z3 = this.A08;
        if (!z3) {
            z3 = c39121mv.A08;
            this.A08 = z3;
        }
        if (!z2) {
            z = z3;
        }
        this.A0A = z;
        C105484xK c105484xKA00 = A00(c39121mv.A02, c39121mv);
        while (c105484xKA00.A22() != null) {
            A1N(c105484xKA00);
        }
    }

    @Override // p000X.C4MK, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p000X.C4MK, java.io.Flushable
    public void flush() {
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        Object obj;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[TokenBuffer: ");
        C105484xK c105484xKA00 = A00(this.A02, this);
        int i = 0;
        if (!this.A09) {
            z = this.A08;
        }
        while (true) {
            try {
                EnumC39391nP enumC39391nPA22 = c105484xKA00.A22();
                if (enumC39391nPA22 == null) {
                    break;
                }
                if (z) {
                    C105464xI c105464xI = this.A06;
                    int i2 = this.A00 - 1;
                    TreeMap treeMap = c105464xI.A02;
                    Object obj2 = treeMap == null ? null : treeMap.get(Integer.valueOf(i2 + i2 + 1));
                    if (obj2 != null) {
                        sbA0k.append("[objectId=");
                        sbA0k.append(String.valueOf(obj2));
                        sbA0k.append(']');
                    }
                    C105464xI c105464xI2 = this.A06;
                    int i3 = this.A00 - 1;
                    TreeMap treeMap2 = c105464xI2.A02;
                    if (treeMap2 != null && (obj = treeMap2.get(Integer.valueOf(i3 + i3))) != null) {
                        sbA0k.append("[typeId=");
                        sbA0k.append(String.valueOf(obj));
                        sbA0k.append(']');
                    }
                }
                if (i < 100) {
                    if (i > 0) {
                        AnonymousClass001.A1G(sbA0k);
                    }
                    AnonymousClass001.A1H(sbA0k, enumC39391nPA22);
                    if (enumC39391nPA22 == EnumC39391nP.A03) {
                        sbA0k.append('(');
                        sbA0k.append(c105484xKA00.A1p());
                        sbA0k.append(')');
                    }
                }
                i++;
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        if (i >= 100) {
            sbA0k.append(" ... (truncated ");
            sbA0k.append(i - 100);
            sbA0k.append(" entries)");
        }
        return C18P.A0p(sbA0k);
    }
}
