package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer;
import java.math.BigDecimal;
import java.math.BigInteger;
import p000X.AbstractC38141kx;
import p000X.AbstractC78133k5;
import p000X.AbstractC88674Bj;
import p000X.AbstractC90344Jm;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C105474xJ;
import p000X.C105504xM;
import p000X.C110555Gj;
import p000X.C18N;
import p000X.C2L6;
import p000X.C2L9;
import p000X.C2R8;
import p000X.C2R9;
import p000X.C38781lz;
import p000X.C38921mD;
import p000X.C38941mF;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C4Rn;
import p000X.C77173i9;
import p000X.C77853jY;
import p000X.C77863jZ;
import p000X.C83183tR;
import p000X.C91974Ri;
import p000X.C91994Rk;
import p000X.C92004Rl;
import p000X.EnumC38771ly;
import p000X.EnumC38931mE;
import p000X.EnumC39101mb;
import p000X.EnumC39341nK;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public abstract class BaseNodeDeserializer extends StdDeserializer implements InterfaceC882849j {
    public final boolean _mergeArrays;
    public final boolean _mergeObjects;
    public final Boolean _supportsUpdates;

    public BaseNodeDeserializer(BaseNodeDeserializer baseNodeDeserializer, boolean z, boolean z2) {
        super(baseNodeDeserializer);
        this._supportsUpdates = baseNodeDeserializer._supportsUpdates;
        this._mergeArrays = z;
        this._mergeObjects = z2;
    }

    public static final AbstractC38141kx A01(AbstractC78133k5 abstractC78133k5) {
        Object objA1o = abstractC78133k5.A1o();
        if (objA1o == null) {
            return C105504xM.A00;
        }
        if (objA1o.getClass() != byte[].class) {
            return ((objA1o instanceof C105474xJ) || !(objA1o instanceof AbstractC38141kx)) ? new C83183tR(objA1o) : (AbstractC38141kx) objA1o;
        }
        byte[] bArr = (byte[]) objA1o;
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return C4Rn.A00;
        }
        C4Rn c4Rn = new C4Rn();
        c4Rn._data = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4Rn;
    }

    private final AbstractC38141kx A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 2) {
            return new C2L6(c4mv._config._nodeFactory);
        }
        if (iA14 == 8) {
            return A03(abstractC78133k5, c4mv, c4mv._config._nodeFactory);
        }
        if (iA14 == 12) {
            return A01(abstractC78133k5);
        }
        c4mv.A0Y(abstractC78133k5, A0Y());
        throw C0RU.createAndThrow();
    }

    private final AbstractC90344Jm A03(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C38941mF c38941mF) throws C91974Ri {
        Integer numA1m = abstractC78133k5.A1m();
        if (numA1m != C0RG.A0N) {
            if (c4mv.A0r(EnumC38931mE.A0N)) {
                if (abstractC78133k5.A1v()) {
                    if (c4mv._config._datatypeFeatures.A00(EnumC38771ly.FAIL_ON_NAN_TO_BIG_DECIMAL_COERCION)) {
                        c4mv.A0k(A0Y(), Double.valueOf(abstractC78133k5.A1d()), "Cannot convert NaN into BigDecimal", C18N.A1Z());
                        throw C0RU.createAndThrow();
                    }
                }
            } else if (numA1m == C0RG.A01) {
                return new C91994Rk(abstractC78133k5.A1e());
            }
            return new C110555Gj(abstractC78133k5.A1d());
        }
        return A06(c4mv, c38941mF, abstractC78133k5.A1r());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC90344Jm A04(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C38941mF c38941mF) {
        EnumC39101mb enumC39101mbA1i;
        int i = c4mv._featureFlags;
        if ((StdDeserializer.A00 & i) == 0) {
            enumC39101mbA1i = abstractC78133k5.A1i();
        } else if ((EnumC38931mE.A0O._mask & i) != 0) {
            enumC39101mbA1i = EnumC39101mb.BIG_INTEGER;
        } else if ((i & EnumC38931mE.A0Q._mask) != 0) {
            enumC39101mbA1i = EnumC39101mb.LONG;
        }
        return enumC39101mbA1i == EnumC39101mb.INT ? C2R8.A00(abstractC78133k5.A1f()) : enumC39101mbA1i == EnumC39101mb.LONG ? new C2L9(abstractC78133k5.A1g()) : c38941mF.A02(abstractC78133k5.A1s());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0007, code lost:
    
        if ((r4 & p000X.EnumC38931mE.A0O._mask) != 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0011, code lost:
    
        return r3.A02(r2.A1s());
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0025, code lost:
    
        if (r1 == p000X.EnumC39101mb.LONG) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0030, code lost:
    
        return new p000X.C2L9(r2.A1g());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC90344Jm A05(AbstractC78133k5 abstractC78133k5, C38941mF c38941mF, int i) {
        if (i == 0) {
            EnumC39101mb enumC39101mbA1i = abstractC78133k5.A1i();
            if (enumC39101mbA1i == EnumC39101mb.INT) {
                return C2R8.A00(abstractC78133k5.A1f());
            }
        }
    }

    public static final AbstractC90344Jm A06(C4MV c4mv, C38941mF c38941mF, BigDecimal bigDecimal) {
        C38781lz c38781lz = c4mv._config._datatypeFeatures;
        EnumC38771ly enumC38771ly = EnumC38771ly.STRIP_TRAILING_BIGDECIMAL_ZEROES;
        if (enumC38771ly.AQn(c38781lz._explicitFor2) ? c38781lz.A00(enumC38771ly) : !c38941mF._cfgBigDecimalExact) {
            try {
                bigDecimal = bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros();
            } catch (ArithmeticException unused) {
            }
        }
        if (bigDecimal == null) {
            return C105504xM.A00;
        }
        C92004Rl c92004Rl = new C92004Rl();
        c92004Rl._value = bigDecimal;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c92004Rl;
    }

    public static void A07(C4MV c4mv, AbstractC38141kx abstractC38141kx, AbstractC38141kx abstractC38141kx2, C38941mF c38941mF, C2L6 c2l6, String str) throws C4R4 {
        if (c4mv.A0r(EnumC38931mE.A0D)) {
            c4mv.A0n(AbstractC38141kx.class, "Duplicate field '%s' for `ObjectNode`: not allowed when `DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY` enabled", str);
            throw C0RU.createAndThrow();
        }
        if (c4mv.A0q(EnumC39341nK.DUPLICATE_PROPERTIES)) {
            if (abstractC38141kx.A0U()) {
                ((C77173i9) abstractC38141kx).A0h(abstractC38141kx2);
                c2l6._children.put(str, abstractC38141kx);
            } else {
                C77173i9 c77173i9 = new C77173i9(c38941mF);
                c77173i9.A0h(abstractC38141kx);
                c77173i9.A0h(abstractC38141kx2);
                c2l6._children.put(str, c77173i9);
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Untyped;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return this._supportsUpdates;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return true;
    }

    public JsonDeserializer A14(boolean z, boolean z2) {
        return new JsonNodeDeserializer.ObjectDeserializer(this, z, z2);
    }

    public final AbstractC38141kx A15(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        C38941mF c38941mF = c4mv._config._nodeFactory;
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 2) {
            return new C2L6(c38941mF);
        }
        switch (iA14) {
            case 6:
                return C2R9.A00(abstractC78133k5.A24());
            case 7:
                return A04(abstractC78133k5, c4mv, c38941mF);
            case 8:
                return A03(abstractC78133k5, c4mv, c38941mF);
            case 9:
                return C77863jZ.A01;
            case 10:
                return C77863jZ.A00;
            case 11:
                return C105504xM.A00;
            case 12:
                return A01(abstractC78133k5);
            default:
                c4mv.A0Y(abstractC78133k5, A0Y());
                throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC38141kx A16(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C77853jY c77853jY, C2L6 c2l6) throws C4R4 {
        String strA1p;
        int i;
        AbstractC38141kx abstractC38141kxA00;
        if (abstractC78133k5.A1X()) {
            strA1p = abstractC78133k5.A26();
        } else {
            if (!abstractC78133k5.A1b(EnumC39391nP.A03)) {
                return (AbstractC38141kx) A0P(abstractC78133k5, c4mv);
            }
            strA1p = abstractC78133k5.A1p();
        }
        C38941mF c38941mF = c4mv._config._nodeFactory;
        while (strA1p != null) {
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            AbstractC38141kx abstractC38141kxA0G = c2l6.A0G(strA1p);
            if (abstractC38141kxA0G == null) {
                if (enumC39391nPA22 == null) {
                    enumC39391nPA22 = EnumC39391nP.A04;
                }
                i = enumC39391nPA22._id;
                if (i == 1) {
                    C2L6 c2l62 = new C2L6(c38941mF);
                    A18(abstractC78133k5, c4mv, c77853jY, c2l62, c38941mF);
                    abstractC38141kxA00 = c2l62;
                } else if (i == 3) {
                    C77173i9 c77173i9 = new C77173i9(c38941mF);
                    A18(abstractC78133k5, c4mv, c77853jY, c77173i9, c38941mF);
                    abstractC38141kxA00 = c77173i9;
                } else if (i == 6) {
                    abstractC38141kxA00 = C2R9.A00(abstractC78133k5.A24());
                } else if (i != 7) {
                    switch (i) {
                        case 9:
                            abstractC38141kxA00 = C77863jZ.A01;
                            break;
                        case 10:
                            abstractC38141kxA00 = C77863jZ.A00;
                            break;
                        case 11:
                            if (!c4mv._config._datatypeFeatures.A00(EnumC38771ly.READ_NULL_PROPERTIES)) {
                                break;
                            } else {
                                abstractC38141kxA00 = C105504xM.A00;
                                break;
                            }
                        default:
                            abstractC38141kxA00 = A02(abstractC78133k5, c4mv);
                            break;
                    }
                } else {
                    abstractC38141kxA00 = A04(abstractC78133k5, c4mv, c38941mF);
                }
                if (abstractC38141kxA00 == null) {
                    abstractC38141kxA00 = C105504xM.A00;
                }
                c2l6._children.put(strA1p, abstractC38141kxA00);
            } else if (abstractC38141kxA0G instanceof C2L6) {
                if (enumC39391nPA22 == EnumC39391nP.A06) {
                    if (this._mergeObjects) {
                        AbstractC38141kx abstractC38141kxA16 = A16(abstractC78133k5, c4mv, c77853jY, (C2L6) abstractC38141kxA0G);
                        if (abstractC38141kxA16 != abstractC38141kxA0G) {
                            if (abstractC38141kxA16 == null) {
                                abstractC38141kxA16 = C105504xM.A00;
                            }
                            c2l6._children.put(strA1p, abstractC38141kxA16);
                        }
                    }
                }
                i = enumC39391nPA22._id;
                if (i == 1) {
                }
                if (abstractC38141kxA00 == null) {
                }
                c2l6._children.put(strA1p, abstractC38141kxA00);
            } else {
                if ((abstractC38141kxA0G instanceof C77173i9) && enumC39391nPA22 == EnumC39391nP.A05) {
                    if (this._mergeArrays) {
                        A18(abstractC78133k5, c4mv, c77853jY, (AbstractC88674Bj) abstractC38141kxA0G, c38941mF);
                    }
                }
                i = enumC39391nPA22._id;
                if (i == 1) {
                }
                if (abstractC38141kxA00 == null) {
                }
                c2l6._children.put(strA1p, abstractC38141kxA00);
            }
            strA1p = abstractC78133k5.A26();
        }
        return c2l6;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0037 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2L6 A17(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C77853jY c77853jY, C38941mF c38941mF) throws C4R4 {
        AbstractC38141kx c2l6;
        AbstractC38141kx abstractC38141kx;
        C2L6 c2l62 = new C2L6(c38941mF);
        String strA1p = abstractC78133k5.A1p();
        while (strA1p != null) {
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            if (enumC39391nPA22 == null) {
                enumC39391nPA22 = EnumC39391nP.A04;
            }
            int i = enumC39391nPA22._id;
            if (i == 1) {
                c2l6 = new C2L6(c38941mF);
            } else if (i != 3) {
                c2l6 = A15(abstractC78133k5, c4mv);
                AbstractC38141kx abstractC38141kx2 = c2l6;
                if (c2l6 == null) {
                    abstractC38141kx2 = C105504xM.A00;
                }
                abstractC38141kx = (AbstractC38141kx) c2l62._children.put(strA1p, abstractC38141kx2);
                if (abstractC38141kx == null) {
                    A07(c4mv, abstractC38141kx, c2l6, c38941mF, c2l62, strA1p);
                }
                strA1p = abstractC78133k5.A26();
            } else {
                c2l6 = new C77173i9(c38941mF);
            }
            A18(abstractC78133k5, c4mv, c77853jY, c2l6, c38941mF);
            AbstractC38141kx abstractC38141kx22 = c2l6;
            if (c2l6 == null) {
            }
            abstractC38141kx = (AbstractC38141kx) c2l62._children.put(strA1p, abstractC38141kx22);
            if (abstractC38141kx == null) {
            }
            strA1p = abstractC78133k5.A26();
        }
        return c2l62;
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x0104, code lost:
    
        r5.A0h(r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0048 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A18(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C77853jY c77853jY, AbstractC88674Bj abstractC88674Bj, C38941mF c38941mF) throws C4R4 {
        AbstractC38141kx abstractC38141kxA03;
        AbstractC38141kx abstractC38141kx;
        int i;
        AbstractC88674Bj c77173i9 = abstractC88674Bj;
        int i2 = c4mv._featureFlags & StdDeserializer.A00;
        while (true) {
            if (c77173i9 instanceof C2L6) {
                C2L6 c2l6 = (C2L6) c77173i9;
                String strA26 = abstractC78133k5.A26();
                AbstractC88674Bj abstractC88674Bj2 = c77173i9;
                while (strA26 != null) {
                    EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                    if (enumC39391nPA22 == null) {
                        enumC39391nPA22 = EnumC39391nP.A04;
                    }
                    int i3 = enumC39391nPA22._id;
                    if (i3 == 1) {
                        C2L6 c2l62 = c2l6;
                        c2l6 = new C2L6(c38941mF);
                        AbstractC38141kx abstractC38141kx2 = (AbstractC38141kx) c2l62._children.put(strA26, c2l6);
                        if (abstractC38141kx2 != null) {
                            A07(c4mv, abstractC38141kx2, c2l6, c38941mF, c2l62, strA26);
                        }
                        c77853jY.A00(abstractC88674Bj2);
                        abstractC88674Bj2 = c2l6;
                    } else if (i3 != 3) {
                        switch (i3) {
                            case 6:
                                abstractC38141kxA03 = C2R9.A00(abstractC78133k5.A24());
                                AbstractC38141kx abstractC38141kx3 = abstractC38141kxA03;
                                if (abstractC38141kxA03 == null) {
                                    abstractC38141kx3 = C105504xM.A00;
                                }
                                abstractC38141kx = (AbstractC38141kx) c2l6._children.put(strA26, abstractC38141kx3);
                                if (abstractC38141kx == null) {
                                    break;
                                } else {
                                    A07(c4mv, abstractC38141kx, abstractC38141kxA03, c38941mF, c2l6, strA26);
                                    break;
                                }
                            case 7:
                                abstractC38141kxA03 = A05(abstractC78133k5, c38941mF, i2);
                                AbstractC38141kx abstractC38141kx32 = abstractC38141kxA03;
                                if (abstractC38141kxA03 == null) {
                                }
                                abstractC38141kx = (AbstractC38141kx) c2l6._children.put(strA26, abstractC38141kx32);
                                if (abstractC38141kx == null) {
                                }
                                break;
                            case 8:
                                abstractC38141kxA03 = A03(abstractC78133k5, c4mv, c38941mF);
                                AbstractC38141kx abstractC38141kx322 = abstractC38141kxA03;
                                if (abstractC38141kxA03 == null) {
                                }
                                abstractC38141kx = (AbstractC38141kx) c2l6._children.put(strA26, abstractC38141kx322);
                                if (abstractC38141kx == null) {
                                }
                                break;
                            case 9:
                                abstractC38141kxA03 = C77863jZ.A01;
                                AbstractC38141kx abstractC38141kx3222 = abstractC38141kxA03;
                                if (abstractC38141kxA03 == null) {
                                }
                                abstractC38141kx = (AbstractC38141kx) c2l6._children.put(strA26, abstractC38141kx3222);
                                if (abstractC38141kx == null) {
                                }
                                break;
                            case 10:
                                abstractC38141kxA03 = C77863jZ.A00;
                                AbstractC38141kx abstractC38141kx32222 = abstractC38141kxA03;
                                if (abstractC38141kxA03 == null) {
                                }
                                abstractC38141kx = (AbstractC38141kx) c2l6._children.put(strA26, abstractC38141kx32222);
                                if (abstractC38141kx == null) {
                                }
                                break;
                            case 11:
                                if (!c4mv._config._datatypeFeatures.A00(EnumC38771ly.READ_NULL_PROPERTIES)) {
                                    break;
                                } else {
                                    abstractC38141kxA03 = C105504xM.A00;
                                    AbstractC38141kx abstractC38141kx322222 = abstractC38141kxA03;
                                    if (abstractC38141kxA03 == null) {
                                    }
                                    abstractC38141kx = (AbstractC38141kx) c2l6._children.put(strA26, abstractC38141kx322222);
                                    if (abstractC38141kx == null) {
                                    }
                                }
                                break;
                            default:
                                abstractC38141kxA03 = A02(abstractC78133k5, c4mv);
                                AbstractC38141kx abstractC38141kx3222222 = abstractC38141kxA03;
                                if (abstractC38141kxA03 == null) {
                                }
                                abstractC38141kx = (AbstractC38141kx) c2l6._children.put(strA26, abstractC38141kx3222222);
                                if (abstractC38141kx == null) {
                                }
                                break;
                        }
                    } else {
                        c77173i9 = new C77173i9(c38941mF);
                        AbstractC38141kx abstractC38141kx4 = (AbstractC38141kx) c2l6._children.put(strA26, c77173i9);
                        if (abstractC38141kx4 != null) {
                            A07(c4mv, abstractC38141kx4, c77173i9, c38941mF, c2l6, strA26);
                        }
                        c77853jY.A00(abstractC88674Bj2);
                    }
                    strA26 = abstractC78133k5.A26();
                }
                i = c77853jY.A00;
                if (i != 0) {
                    return;
                }
                AbstractC88674Bj[] abstractC88674BjArr = c77853jY.A01;
                int i4 = i - 1;
                c77853jY.A00 = i4;
                c77173i9 = abstractC88674BjArr[i4];
                if (c77173i9 == null) {
                    return;
                }
            } else {
                C77173i9 c77173i92 = (C77173i9) c77173i9;
                while (true) {
                    EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
                    if (enumC39391nPA222 == null) {
                        enumC39391nPA222 = EnumC39391nP.A04;
                    }
                    switch (enumC39391nPA222._id) {
                        case 1:
                            c77853jY.A00(c77173i9);
                            c77173i9 = new C2L6(c38941mF);
                            break;
                        case 2:
                        case 5:
                        default:
                            c77173i92.A0h(A02(abstractC78133k5, c4mv));
                        case 3:
                            c77853jY.A00(c77173i9);
                            c77173i9 = new C77173i9(c38941mF);
                            break;
                        case 4:
                            break;
                        case 6:
                            c77173i92.A0h(C2R9.A00(abstractC78133k5.A24()));
                        case 7:
                            c77173i92.A0h(A05(abstractC78133k5, c38941mF, i2));
                        case 8:
                            c77173i92.A0h(A03(abstractC78133k5, c4mv, c38941mF));
                        case 9:
                            c77173i92.A0h(C77863jZ.A01);
                        case 10:
                            c77173i92.A0h(C77863jZ.A00);
                        case 11:
                            c77173i92.A0h(C105504xM.A00);
                    }
                }
                i = c77853jY.A00;
                if (i != 0) {
                }
            }
        }
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        C38921mD c38921mD = c4mv._config;
        Boolean boolA0E = c38921mD.A0E(C77173i9.class);
        Boolean boolA0E2 = c38921mD.A0E(C2L6.class);
        Boolean boolA0E3 = c38921mD.A0E(AbstractC38141kx.class);
        boolean zBooleanValue = boolA0E != null ? boolA0E.booleanValue() : boolA0E3 != null ? boolA0E3.booleanValue() : true;
        boolean zBooleanValue2 = boolA0E2 != null ? boolA0E2.booleanValue() : boolA0E3 != null ? boolA0E3.booleanValue() : true;
        return (zBooleanValue == this._mergeArrays && zBooleanValue2 == this._mergeObjects) ? this : A14(zBooleanValue, zBooleanValue2);
    }

    public BaseNodeDeserializer(Boolean bool, Class cls) {
        super(cls);
        this._supportsUpdates = bool;
        this._mergeArrays = true;
        this._mergeObjects = true;
    }
}
