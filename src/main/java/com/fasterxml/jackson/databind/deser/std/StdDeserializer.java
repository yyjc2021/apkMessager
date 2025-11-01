package com.fasterxml.jackson.databind.deser.std;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC38111ku;
import p000X.AbstractC50874OgB;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC76803hP;
import p000X.AbstractC78133k5;
import p000X.AbstractC79493mh;
import p000X.AnonymousClass001;
import p000X.AnonymousClass588;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C38921mD;
import p000X.C38991mN;
import p000X.C39001mO;
import p000X.C4HE;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C4X5;
import p000X.C83213tU;
import p000X.C83723uf;
import p000X.C91974Ri;
import p000X.EnumC38691lq;
import p000X.EnumC38731lu;
import p000X.EnumC38841m5;
import p000X.EnumC38931mE;
import p000X.EnumC39101mb;
import p000X.EnumC39341nK;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.EnumC64502w5;
import p000X.EnumC83733ug;
import p000X.InterfaceC55881Rrc;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC89324Ep;
import p000X.RDE;

/* loaded from: classes3.dex */
public abstract class StdDeserializer extends JsonDeserializer implements Serializable {
    public static final int A00 = EnumC38931mE.A0O._mask | EnumC38931mE.A0Q._mask;
    public static final long serialVersionUID = 1;
    public final Class _valueClass;
    public final AbstractC38111ku _valueType;

    public StdDeserializer(AbstractC38111ku abstractC38111ku) {
        this._valueClass = abstractC38111ku == null ? Object.class : abstractC38111ku._class;
        this._valueType = abstractC38111ku;
    }

    private final int A08(C4MV c4mv, String str) throws C91974Ri {
        try {
            int length = str.length();
            if (length <= 9) {
                return C83213tU.A03(str);
            }
            c4mv.A00.A1A().A03(length);
            long jA06 = C83213tU.A06(str);
            if (jA06 >= -2147483648L && jA06 <= 2147483647L) {
                return (int) jA06;
            }
            c4mv.A0m(Integer.TYPE, str, "Overflow: numeric value (%s) out of range of int (%d -%d)", str, Integer.MIN_VALUE, Integer.MAX_VALUE);
            throw C0RU.createAndThrow();
        } catch (IllegalArgumentException unused) {
            c4mv.A0m(Integer.TYPE, str, "not a valid `int` value", new Object[0]);
            throw C0RU.createAndThrow();
        }
    }

    public static JsonDeserializer A09(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv, JsonDeserializer jsonDeserializer) {
        AbstractC65042x3 abstractC65042x3Ayn;
        Object objA0m;
        AbstractC72713Vx abstractC72713VxA02 = c4mv._config.A02();
        if (abstractC72713VxA02 == null || interfaceC56093Rvi == null || (abstractC65042x3Ayn = interfaceC56093Rvi.Ayn()) == null || (objA0m = abstractC72713VxA02.A0m(abstractC65042x3Ayn)) == null) {
            return jsonDeserializer;
        }
        InterfaceC55881Rrc interfaceC55881RrcA0A = c4mv.A0A(objA0m);
        AbstractC38111ku abstractC38111kuAtO = interfaceC55881RrcA0A.AtO(c4mv.A09());
        if (jsonDeserializer == null) {
            jsonDeserializer = c4mv.A0F(interfaceC56093Rvi, abstractC38111kuAtO);
        }
        return new StdDelegatingDeserializer(abstractC38111kuAtO, jsonDeserializer, interfaceC55881RrcA0A);
    }

    private EnumC38731lu A0A(C4MV c4mv, EnumC39421nW enumC39421nW, Class cls, String str) throws C4R4 {
        EnumC38731lu enumC38731luA0O;
        String str2;
        if (str.isEmpty()) {
            enumC38731luA0O = c4mv.A0O(enumC39421nW, cls, C0RG.A1O);
            str2 = "empty String (\"\")";
        } else {
            if (!A0J(str)) {
                if (c4mv.A0q(EnumC39341nK.UNTYPED_SCALARS)) {
                    return EnumC38731lu.TryConvert;
                }
                enumC38731luA0O = c4mv.A0O(enumC39421nW, cls, C0RG.A0j);
                if (enumC38731luA0O == EnumC38731lu.Fail) {
                    c4mv.A0e(this, "Cannot coerce String value (\"%s\") to %s (but might if coercion using `CoercionConfig` was enabled)", str, A0v());
                    throw C0RU.createAndThrow();
                }
                return enumC38731luA0O;
            }
            enumC38731luA0O = c4mv.A0N(EnumC38731lu.Fail, enumC39421nW, cls);
            str2 = "blank String (all whitespace)";
        }
        A11(c4mv, enumC38731luA0O, cls, str, str2);
        return enumC38731luA0O;
    }

    public static final InterfaceC89324Ep A0B(EnumC38691lq enumC38691lq, InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv, JsonDeserializer jsonDeserializer) {
        if (enumC38691lq == EnumC38691lq.FAIL) {
            if (interfaceC56093Rvi == null) {
                return RDE.A02(c4mv.A0E(jsonDeserializer == null ? Object.class : jsonDeserializer.A0Y()));
            }
            return RDE.A00(interfaceC56093Rvi);
        }
        if (enumC38691lq == EnumC38691lq.AS_EMPTY) {
            if (jsonDeserializer != null) {
                if (jsonDeserializer instanceof BeanDeserializerBase) {
                    BeanDeserializerBase beanDeserializerBase = (BeanDeserializerBase) jsonDeserializer;
                    if (!beanDeserializerBase._valueInstantiator.A0V()) {
                        AbstractC38111ku abstractC38111kuBLU = interfaceC56093Rvi == null ? beanDeserializerBase._beanType : interfaceC56093Rvi.BLU();
                        c4mv.A0C(abstractC38111kuBLU, String.format("Cannot create empty instance of %s, no default Creator", abstractC38111kuBLU));
                        throw C0RU.createAndThrow();
                    }
                }
                EnumC83733ug enumC83733ugA0M = jsonDeserializer.A0M();
                if (enumC83733ugA0M != EnumC83733ug.ALWAYS_NULL) {
                    if (enumC83733ugA0M != EnumC83733ug.CONSTANT) {
                        return new C4X5(jsonDeserializer);
                    }
                    Object objA0U = jsonDeserializer.A0U(c4mv);
                    if (objA0U != null) {
                        return new C83723uf(objA0U);
                    }
                }
                return C83723uf.A00;
            }
        } else if (enumC38691lq == EnumC38691lq.SKIP) {
            return C83723uf.A01;
        }
        return null;
    }

    private Boolean A0C(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Class cls) {
        EnumC38731lu enumC38731luA0O = c4mv.A0O(EnumC39421nW.Boolean, cls, C0RG.A0C);
        int iOrdinal = enumC38731luA0O.ordinal();
        boolean z = true;
        if (iOrdinal != 3) {
            if (iOrdinal == 2) {
                return null;
            }
            if (iOrdinal != 0) {
                if (abstractC78133k5.A1i() != EnumC39101mb.INT) {
                    z = !ConstantsKt.CAMERA_ID_FRONT.equals(abstractC78133k5.A24());
                } else if (abstractC78133k5.A1f() == 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            AbstractC76803hP.A0X(abstractC78133k5, c4mv, enumC38731luA0O, this, cls);
        }
        return Boolean.FALSE;
    }

    @NeverInline
    public static Object A0D(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return c4mv.A0r(EnumC38931mE.A0O) ? abstractC78133k5.A1s() : c4mv.A0r(EnumC38931mE.A0Q) ? Long.valueOf(abstractC78133k5.A1g()) : abstractC78133k5.A1n();
    }

    private void A0E(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        if (abstractC78133k5.A22() != EnumC39391nP.A01) {
            A0z(c4mv);
            throw C0RU.createAndThrow();
        }
    }

    private void A0F(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        String str = String.format("Cannot deserialize instance of %s out of %s token: nested Arrays not allowed with %s", C38991mN.A06(this._valueClass), EnumC39391nP.A05, "DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS");
        c4mv.A0V(abstractC78133k5, abstractC78133k5.A2C(), A0f(c4mv), str, new Object[0]);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A0G(C4MV c4mv, String str) throws C4R4 {
        boolean z;
        EnumC38931mE enumC38931mE;
        EnumC38841m5 enumC38841m5 = EnumC38841m5.A04;
        if (c4mv._config.A09(enumC38841m5)) {
            EnumC38931mE enumC38931mE2 = EnumC38931mE.A0B;
            if (!c4mv.A0r(enumC38931mE2)) {
                return;
            }
            z = false;
            enumC38931mE = enumC38931mE2;
        } else {
            z = true;
            enumC38931mE = enumC38841m5;
        }
        c4mv.A0e(this, "Cannot coerce %s to Null value as %s (%s `%s.%s` to allow)", str.isEmpty() ? "empty String (\"\")" : String.format("String \"%s\"", str), A0v(), z ? "enable" : "disable", enumC38931mE.getDeclaringClass().getSimpleName(), enumC38931mE.name());
        throw C0RU.createAndThrow();
    }

    public static boolean A0H(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 'f') {
            return "false".equals(str);
        }
        if (cCharAt == 'F') {
            return "FALSE".equals(str) || "False".equals(str);
        }
        return false;
    }

    public static boolean A0I(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 't') {
            return "true".equals(str);
        }
        if (cCharAt == 'T') {
            return "TRUE".equals(str) || "True".equals(str);
        }
        return false;
    }

    public static final boolean A0J(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) > ' ') {
                return false;
            }
        }
        return true;
    }

    public static final boolean A0K(String str) {
        int i;
        int length = str.length();
        if (length > 0) {
            char cCharAt = str.charAt(0);
            if (cCharAt == '-' || cCharAt == '+') {
                i = length != 1 ? 1 : 0;
            }
            do {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 <= '9' && cCharAt2 >= '0') {
                    i++;
                }
            } while (i < length);
            return true;
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Class A0Y() {
        return this._valueClass;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0025, code lost:
    
        if (r1 != p000X.EnumC38731lu.AsEmpty) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte A0Z(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 1) {
            c4mv.A0Y(abstractC78133k5, Byte.TYPE);
        } else {
            if (iA14 != 3) {
                if (iA14 != 11) {
                    if (iA14 != 6) {
                        if (iA14 != 7) {
                            if (iA14 == 8) {
                                EnumC38731lu enumC38731luA0g = A0g(abstractC78133k5, c4mv, Byte.TYPE);
                                if (enumC38731luA0g != EnumC38731lu.AsNull) {
                                }
                            }
                            c4mv.A0W(abstractC78133k5, c4mv.A0E(Byte.TYPE));
                        }
                        return abstractC78133k5.A11();
                    }
                    String strA24 = abstractC78133k5.A24();
                    EnumC38731lu enumC38731luA0A = A0A(c4mv, EnumC39421nW.Integer, Byte.TYPE, strA24);
                    if (enumC38731luA0A != EnumC38731lu.AsNull) {
                        if (enumC38731luA0A != EnumC38731lu.AsEmpty) {
                            String strTrim = strA24.trim();
                            if (StrictModeDI.empty.equals(strTrim)) {
                                A0G(c4mv, strTrim);
                                return (byte) 0;
                            }
                            AbstractC76803hP.A0Y(abstractC78133k5, strTrim);
                            try {
                                int iA03 = C83213tU.A03(strTrim);
                                if (iA03 >= -128 && iA03 <= 255) {
                                    return (byte) iA03;
                                }
                                c4mv.A0m(this._valueClass, strTrim, "overflow, value cannot be represented as 8-bit value", new Object[0]);
                            } catch (IllegalArgumentException unused) {
                                c4mv.A0m(this._valueClass, strTrim, "not a valid `byte` value", new Object[0]);
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                    return (byte) 0;
                }
                A10(c4mv);
                return (byte) 0;
            }
            if (!c4mv.A0r(EnumC38931mE.A0M)) {
                c4mv.A0W(abstractC78133k5, c4mv.A0E(Byte.TYPE));
            } else {
                if (abstractC78133k5.A22() != EnumC39391nP.A05) {
                    byte bA0Z = A0Z(abstractC78133k5, c4mv);
                    A0E(abstractC78133k5, c4mv);
                    return bA0Z;
                }
                A0F(abstractC78133k5, c4mv);
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0018, code lost:
    
        if (r1 != 8) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final double A0a(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 1) {
            c4mv.A0Y(abstractC78133k5, Double.TYPE);
        } else {
            if (iA14 != 3) {
                if (iA14 != 11) {
                    if (iA14 != 6) {
                        if (iA14 == 7) {
                            EnumC38731lu enumC38731luA0h = A0h(abstractC78133k5, c4mv, Double.TYPE);
                            if (enumC38731luA0h == EnumC38731lu.AsNull || enumC38731luA0h == EnumC38731lu.AsEmpty) {
                                return 0.0d;
                            }
                        }
                        return abstractC78133k5.A1d();
                    }
                    String strA24 = abstractC78133k5.A24();
                    Double dA0o = A0o(strA24);
                    if (dA0o != null) {
                        return dA0o.doubleValue();
                    }
                    EnumC39421nW enumC39421nW = EnumC39421nW.Integer;
                    Class cls = Double.TYPE;
                    EnumC38731lu enumC38731luA0A = A0A(c4mv, enumC39421nW, cls, strA24);
                    if (enumC38731luA0A != EnumC38731lu.AsNull) {
                        if (enumC38731luA0A != EnumC38731lu.AsEmpty) {
                            String strTrim = strA24.trim();
                            if (!StrictModeDI.empty.equals(strTrim)) {
                                try {
                                    return C83213tU.A00(strTrim, abstractC78133k5.A1c(EnumC64502w5.A03));
                                } catch (IllegalArgumentException unused) {
                                    c4mv.A0m(cls, strTrim, "not a valid `double` value (as String to convert)", C18N.A1Z());
                                    throw C0RU.createAndThrow();
                                }
                            }
                            A0G(c4mv, strTrim);
                        }
                    }
                    return 0.0d;
                }
                A10(c4mv);
                return 0.0d;
            }
            if (c4mv.A0r(EnumC38931mE.A0M)) {
                if (abstractC78133k5.A22() != EnumC39391nP.A05) {
                    double dA0a = A0a(abstractC78133k5, c4mv);
                    A0E(abstractC78133k5, c4mv);
                    return dA0a;
                }
                A0F(abstractC78133k5, c4mv);
            }
            c4mv.A0Y(abstractC78133k5, Double.TYPE);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0017, code lost:
    
        if (r1 != 8) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float A0b(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 1) {
            c4mv.A0Y(abstractC78133k5, Float.TYPE);
        } else {
            if (iA14 != 3) {
                if (iA14 != 11) {
                    if (iA14 != 6) {
                        if (iA14 == 7) {
                            EnumC38731lu enumC38731luA0h = A0h(abstractC78133k5, c4mv, Float.TYPE);
                            if (enumC38731luA0h == EnumC38731lu.AsNull || enumC38731luA0h == EnumC38731lu.AsEmpty) {
                                return 0.0f;
                            }
                        }
                        return abstractC78133k5.A1e();
                    }
                    String strA24 = abstractC78133k5.A24();
                    Float fA0p = A0p(strA24);
                    if (fA0p != null) {
                        return fA0p.floatValue();
                    }
                    EnumC39421nW enumC39421nW = EnumC39421nW.Integer;
                    Class cls = Float.TYPE;
                    EnumC38731lu enumC38731luA0A = A0A(c4mv, enumC39421nW, cls, strA24);
                    if (enumC38731luA0A != EnumC38731lu.AsNull) {
                        if (enumC38731luA0A != EnumC38731lu.AsEmpty) {
                            String strTrim = strA24.trim();
                            if (!StrictModeDI.empty.equals(strTrim)) {
                                if (C83213tU.A0B(strTrim)) {
                                    c4mv.A00.A1A().A02(strTrim.length());
                                    try {
                                        return C83213tU.A02(strTrim, abstractC78133k5.A1c(EnumC64502w5.A03));
                                    } catch (IllegalArgumentException unused) {
                                    }
                                }
                                c4mv.A0m(cls, strTrim, "not a valid `float` value", C18N.A1Z());
                                throw C0RU.createAndThrow();
                            }
                            A0G(c4mv, strTrim);
                        }
                    }
                    return 0.0f;
                }
                A10(c4mv);
                return 0.0f;
            }
            if (c4mv.A0r(EnumC38931mE.A0M)) {
                if (abstractC78133k5.A22() != EnumC39391nP.A05) {
                    float fA0b = A0b(abstractC78133k5, c4mv);
                    A0E(abstractC78133k5, c4mv);
                    return fA0b;
                }
                A0F(abstractC78133k5, c4mv);
            }
            c4mv.A0Y(abstractC78133k5, Float.TYPE);
        }
        throw C0RU.createAndThrow();
    }

    public final int A0c(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 1) {
            c4mv.A0Y(abstractC78133k5, Integer.TYPE);
        } else {
            if (iA14 != 3) {
                if (iA14 != 11) {
                    if (iA14 == 6) {
                        String strA24 = abstractC78133k5.A24();
                        EnumC38731lu enumC38731luA0A = A0A(c4mv, EnumC39421nW.Integer, Integer.TYPE, strA24);
                        if (enumC38731luA0A != EnumC38731lu.AsNull) {
                            if (enumC38731luA0A != EnumC38731lu.AsEmpty) {
                                String strTrim = strA24.trim();
                                if (!StrictModeDI.empty.equals(strTrim)) {
                                    return A08(c4mv, strTrim);
                                }
                                A0G(c4mv, strTrim);
                            }
                        }
                    } else {
                        if (iA14 == 7) {
                            return abstractC78133k5.A1f();
                        }
                        if (iA14 == 8) {
                            EnumC38731lu enumC38731luA0g = A0g(abstractC78133k5, c4mv, Integer.TYPE);
                            if (enumC38731luA0g != EnumC38731lu.AsNull && enumC38731luA0g != EnumC38731lu.AsEmpty) {
                                return abstractC78133k5.A1y();
                            }
                        }
                    }
                    return 0;
                }
                A10(c4mv);
                return 0;
            }
            if (c4mv.A0r(EnumC38931mE.A0M)) {
                if (abstractC78133k5.A22() != EnumC39391nP.A05) {
                    int iA0c = A0c(abstractC78133k5, c4mv);
                    A0E(abstractC78133k5, c4mv);
                    return iA0c;
                }
                A0F(abstractC78133k5, c4mv);
            }
            c4mv.A0Y(abstractC78133k5, Integer.TYPE);
        }
        throw C0RU.createAndThrow();
    }

    public final long A0d(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 1) {
            c4mv.A0Y(abstractC78133k5, Long.TYPE);
        } else {
            if (iA14 != 3) {
                if (iA14 != 11) {
                    if (iA14 == 6) {
                        String strA24 = abstractC78133k5.A24();
                        EnumC39421nW enumC39421nW = EnumC39421nW.Integer;
                        Class cls = Long.TYPE;
                        EnumC38731lu enumC38731luA0A = A0A(c4mv, enumC39421nW, cls, strA24);
                        if (enumC38731luA0A != EnumC38731lu.AsNull) {
                            if (enumC38731luA0A != EnumC38731lu.AsEmpty) {
                                String strTrim = strA24.trim();
                                if (!StrictModeDI.empty.equals(strTrim)) {
                                    AbstractC76803hP.A0Y(c4mv.A00, strTrim);
                                    try {
                                        return C83213tU.A06(strTrim);
                                    } catch (IllegalArgumentException unused) {
                                        c4mv.A0m(cls, strTrim, "not a valid `long` value", C18N.A1Z());
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                A0G(c4mv, strTrim);
                            }
                        }
                    } else {
                        if (iA14 == 7) {
                            return abstractC78133k5.A1g();
                        }
                        if (iA14 == 8) {
                            EnumC38731lu enumC38731luA0g = A0g(abstractC78133k5, c4mv, Long.TYPE);
                            if (enumC38731luA0g != EnumC38731lu.AsNull && enumC38731luA0g != EnumC38731lu.AsEmpty) {
                                return abstractC78133k5.A16();
                            }
                        }
                    }
                    return 0L;
                }
                A10(c4mv);
                return 0L;
            }
            if (c4mv.A0r(EnumC38931mE.A0M)) {
                if (abstractC78133k5.A22() != EnumC39391nP.A05) {
                    long jA0d = A0d(abstractC78133k5, c4mv);
                    A0E(abstractC78133k5, c4mv);
                    return jA0d;
                }
                A0F(abstractC78133k5, c4mv);
            }
            c4mv.A0Y(abstractC78133k5, Long.TYPE);
        }
        throw C0RU.createAndThrow();
    }

    public AbstractC38111ku A0e() {
        return this instanceof ContainerDeserializerBase ? ((ContainerDeserializerBase) this)._containerType : this._valueType;
    }

    public AbstractC38111ku A0f(C4MV c4mv) {
        AbstractC38111ku abstractC38111ku = this._valueType;
        return abstractC38111ku == null ? c4mv.A0E(this._valueClass) : abstractC38111ku;
    }

    public EnumC38731lu A0g(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Class cls) {
        EnumC38731lu enumC38731luA0O = c4mv.A0O(EnumC39421nW.Integer, cls, C0RG.A0N);
        if (enumC38731luA0O != EnumC38731lu.Fail) {
            return enumC38731luA0O;
        }
        A11(c4mv, enumC38731luA0O, cls, abstractC78133k5.A1n(), AbstractC10760Rg.A0k("Floating-point value (", abstractC78133k5.A24(), ")"));
        throw C0RU.createAndThrow();
    }

    public EnumC38731lu A0h(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Class cls) {
        EnumC38731lu enumC38731luA0O = c4mv.A0O(EnumC39421nW.Float, cls, C0RG.A0C);
        if (enumC38731luA0O != EnumC38731lu.Fail) {
            return enumC38731luA0O;
        }
        AbstractC76803hP.A0X(abstractC78133k5, c4mv, enumC38731luA0O, this, cls);
        throw C0RU.createAndThrow();
    }

    public EnumC38731lu A0i(C4MV c4mv) {
        return c4mv.A0O(A0V(), A0Y(), C0RG.A15);
    }

    public EnumC38731lu A0j(C4MV c4mv, String str) {
        return A0A(c4mv, A0V(), A0Y(), str);
    }

    public InterfaceC89324Ep A0k(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv, JsonDeserializer jsonDeserializer) {
        EnumC38691lq enumC38691lq = interfaceC56093Rvi != null ? interfaceC56093Rvi.B0A()._contentNulls : c4mv._config._configOverrides._defaultSetterInfo._contentNulls;
        if (enumC38691lq == EnumC38691lq.SKIP) {
            return C83723uf.A01;
        }
        if (enumC38691lq != EnumC38691lq.FAIL) {
            InterfaceC89324Ep interfaceC89324EpA0B = A0B(enumC38691lq, interfaceC56093Rvi, c4mv, jsonDeserializer);
            return interfaceC89324EpA0B == null ? jsonDeserializer : interfaceC89324EpA0B;
        }
        if (interfaceC56093Rvi != null) {
            return RDE.A01(interfaceC56093Rvi, interfaceC56093Rvi.BLU().A0B());
        }
        AbstractC38111ku abstractC38111kuA0E = c4mv.A0E(jsonDeserializer.A0Y());
        if (abstractC38111kuA0E.A0c()) {
            abstractC38111kuA0E = abstractC38111kuA0E.A0B();
        }
        return RDE.A02(abstractC38111kuA0E);
    }

    public AbstractC50874OgB A0l() {
        if (this instanceof FactoryBasedEnumDeserializer) {
            return ((FactoryBasedEnumDeserializer) this)._valueInstantiator;
        }
        if (this instanceof MapDeserializer) {
            return ((MapDeserializer) this)._valueInstantiator;
        }
        if (this instanceof EnumMapDeserializer) {
            return ((EnumMapDeserializer) this)._valueInstantiator;
        }
        if (this instanceof CollectionDeserializer) {
            return ((CollectionDeserializer) this)._valueInstantiator;
        }
        return null;
    }

    public Boolean A0m(AnonymousClass588 anonymousClass588, InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv, Class cls) {
        C38921mD c38921mD = c4mv._config;
        return (interfaceC56093Rvi != null ? interfaceC56093Rvi.AUW(c38921mD, cls) : c38921mD.A00(cls)).A01(anonymousClass588);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x003e, code lost:
    
        if (A0I(r3) != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x004c, code lost:
    
        if (A0H(r3) != false) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean A0n(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Class cls) throws C4R4 {
        int iA14 = abstractC78133k5.A14();
        if (iA14 != 1) {
            if (iA14 == 3) {
                return (Boolean) A0s(abstractC78133k5, c4mv);
            }
            if (iA14 != 6) {
                if (iA14 == 7) {
                    return A0C(abstractC78133k5, c4mv, cls);
                }
                switch (iA14) {
                    case 9:
                        return true;
                    case 10:
                        return false;
                    case 11:
                        return null;
                }
            }
            String strA24 = abstractC78133k5.A24();
            EnumC38731lu enumC38731luA0A = A0A(c4mv, EnumC39421nW.Boolean, cls, strA24);
            if (enumC38731luA0A == EnumC38731lu.AsNull) {
                return null;
            }
            if (enumC38731luA0A != EnumC38731lu.AsEmpty) {
                String strTrim = strA24.trim();
                int length = strTrim.length();
                if (length != 4) {
                    if (length == 5) {
                    }
                }
                if (A13(c4mv, strTrim)) {
                    return null;
                }
                c4mv.A0m(cls, strTrim, "only \"true\" or \"false\" recognized", new Object[0]);
            }
            return false;
        }
        c4mv.A0Y(abstractC78133k5, cls);
        throw C0RU.createAndThrow();
    }

    public Double A0o(String str) {
        double d;
        if (str.isEmpty()) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt != '-') {
            if (cCharAt != 'I') {
                if (cCharAt != 'N' || !"NaN".equals(str)) {
                    return null;
                }
                d = Double.NaN;
            } else {
                if (!"Infinity".equals(str) && !"INF".equals(str)) {
                    return null;
                }
                d = Double.POSITIVE_INFINITY;
            }
        } else {
            if (!"-Infinity".equals(str) && !"-INF".equals(str)) {
                return null;
            }
            d = Double.NEGATIVE_INFINITY;
        }
        return Double.valueOf(d);
    }

    public Float A0p(String str) {
        float f;
        if (str.isEmpty()) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt != '-') {
            if (cCharAt != 'I') {
                if (cCharAt != 'N' || !"NaN".equals(str)) {
                    return null;
                }
                f = Float.NaN;
            } else {
                if (!"Infinity".equals(str) && !"INF".equals(str)) {
                    return null;
                }
                f = Float.POSITIVE_INFINITY;
            }
        } else {
            if (!"-Infinity".equals(str) && !"-INF".equals(str)) {
                return null;
            }
            f = Float.NEGATIVE_INFINITY;
        }
        return Float.valueOf(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer A0q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Class cls) throws C4R4 {
        Object objA0s;
        boolean z;
        int iA1f;
        int iA14 = abstractC78133k5.A14();
        if (iA14 != 1) {
            if (iA14 == 3) {
                objA0s = A0s(abstractC78133k5, c4mv);
            } else if (iA14 == 11) {
                objA0s = B2d(c4mv);
            } else {
                if (iA14 != 6) {
                    if (iA14 == 7) {
                        iA1f = abstractC78133k5.A1f();
                    } else if (iA14 != 8) {
                        C4HE.A01(abstractC78133k5, c4mv, this);
                    } else {
                        EnumC38731lu enumC38731luA0g = A0g(abstractC78133k5, c4mv, cls);
                        if (enumC38731luA0g != EnumC38731lu.AsNull) {
                            if (enumC38731luA0g != EnumC38731lu.AsEmpty) {
                                iA1f = abstractC78133k5.A1y();
                            }
                            objA0s = A0U(c4mv);
                        }
                        objA0s = B2d(c4mv);
                    }
                    return Integer.valueOf(iA1f);
                }
                String strA24 = abstractC78133k5.A24();
                EnumC38731lu enumC38731luA0j = A0j(c4mv, strA24);
                if (enumC38731luA0j != EnumC38731lu.AsNull) {
                    if (enumC38731luA0j != EnumC38731lu.AsEmpty) {
                        String strTrim = strA24.trim();
                        if (!A13(c4mv, strTrim)) {
                            try {
                                int length = strTrim.length();
                                if (length <= 9) {
                                    return Integer.valueOf(C83213tU.A03(strTrim));
                                }
                                c4mv.A00.A1A().A03(length);
                                long jA06 = C83213tU.A06(strTrim);
                                if (jA06 >= -2147483648L) {
                                    z = jA06 > 2147483647L;
                                }
                                if (!z) {
                                    return Integer.valueOf((int) jA06);
                                }
                                c4mv.A0m(Integer.class, strTrim, "Overflow: numeric value (%s) out of range of `java.lang.Integer` (%d -%d)", strTrim, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                throw C0RU.createAndThrow();
                            } catch (IllegalArgumentException unused) {
                                c4mv.A0m(Integer.class, strTrim, "not a valid `java.lang.Integer` value", new Object[0]);
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                    objA0s = A0U(c4mv);
                }
                objA0s = B2d(c4mv);
            }
            return (Integer) objA0s;
        }
        c4mv.A0Y(abstractC78133k5, cls);
        throw C0RU.createAndThrow();
    }

    public final Long A0r(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Class cls) throws C4R4 {
        Object objA0s;
        long jA1g;
        int iA14 = abstractC78133k5.A14();
        if (iA14 != 1) {
            if (iA14 == 3) {
                objA0s = A0s(abstractC78133k5, c4mv);
            } else if (iA14 == 11) {
                objA0s = B2d(c4mv);
            } else {
                if (iA14 != 6) {
                    if (iA14 == 7) {
                        jA1g = abstractC78133k5.A1g();
                    } else if (iA14 != 8) {
                        C4HE.A01(abstractC78133k5, c4mv, this);
                    } else {
                        EnumC38731lu enumC38731luA0g = A0g(abstractC78133k5, c4mv, cls);
                        if (enumC38731luA0g != EnumC38731lu.AsNull) {
                            if (enumC38731luA0g != EnumC38731lu.AsEmpty) {
                                jA1g = abstractC78133k5.A16();
                            }
                            objA0s = A0U(c4mv);
                        }
                        objA0s = B2d(c4mv);
                    }
                    return Long.valueOf(jA1g);
                }
                String strA24 = abstractC78133k5.A24();
                EnumC38731lu enumC38731luA0j = A0j(c4mv, strA24);
                if (enumC38731luA0j != EnumC38731lu.AsNull) {
                    if (enumC38731luA0j != EnumC38731lu.AsEmpty) {
                        String strTrim = strA24.trim();
                        if (!A13(c4mv, strTrim)) {
                            AbstractC76803hP.A0Y(c4mv.A00, strTrim);
                            try {
                                return Long.valueOf(C83213tU.A06(strTrim));
                            } catch (IllegalArgumentException unused) {
                                c4mv.A0m(Long.class, strTrim, "not a valid `java.lang.Long` value", C18N.A1Z());
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                    objA0s = A0U(c4mv);
                }
                objA0s = B2d(c4mv);
            }
            return (Long) objA0s;
        }
        c4mv.A0Y(abstractC78133k5, cls);
        throw C0RU.createAndThrow();
    }

    public Object A0s(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        EnumC38731lu enumC38731luA0i = A0i(c4mv);
        boolean zA0r = c4mv.A0r(EnumC38931mE.A0M);
        if (zA0r || enumC38731luA0i != EnumC38731lu.Fail) {
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            EnumC39391nP enumC39391nP = EnumC39391nP.A01;
            if (enumC39391nPA22 == enumC39391nP) {
                int iOrdinal = enumC38731luA0i.ordinal();
                if (iOrdinal == 3) {
                    return A0U(c4mv);
                }
                if (iOrdinal == 2 || iOrdinal == 1) {
                    return B2d(c4mv);
                }
            } else if (zA0r) {
                if (abstractC78133k5.A1b(EnumC39391nP.A05)) {
                    A0F(abstractC78133k5, c4mv);
                } else {
                    Object objA0P = A0P(abstractC78133k5, c4mv);
                    if (abstractC78133k5.A22() == enumC39391nP) {
                        return objA0P;
                    }
                    A0z(c4mv);
                }
            }
            c4mv.A0V(abstractC78133k5, EnumC39391nP.A05, A0f(c4mv), null, C18N.A1Z());
        } else {
            c4mv.A0V(abstractC78133k5, EnumC39391nP.A05, A0f(c4mv), null, C18N.A1Z());
        }
        throw C0RU.createAndThrow();
    }

    public Object A0t(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C91974Ri {
        AbstractC50874OgB abstractC50874OgBA0l = A0l();
        Class clsA0Y = A0Y();
        String strA25 = abstractC78133k5.A25();
        if (abstractC50874OgBA0l != null && abstractC50874OgBA0l.A0T()) {
            return abstractC50874OgBA0l.A0H(c4mv, strA25);
        }
        if (strA25.isEmpty()) {
            return A0u(c4mv, c4mv.A0O(A0V(), clsA0Y, C0RG.A1O), clsA0Y);
        }
        if (A0J(strA25)) {
            return A0u(c4mv, c4mv.A0N(EnumC38731lu.Fail, A0V(), clsA0Y), clsA0Y);
        }
        if (abstractC50874OgBA0l != null) {
            strA25 = strA25.trim();
            if (abstractC50874OgBA0l.A0Q() && c4mv.A0O(EnumC39421nW.Integer, Integer.class, C0RG.A0j) == EnumC38731lu.TryConvert) {
                return abstractC50874OgBA0l.A0D(c4mv, A08(c4mv, strA25));
            }
            if (abstractC50874OgBA0l.A0R() && c4mv.A0O(EnumC39421nW.Integer, Long.class, C0RG.A0j) == EnumC38731lu.TryConvert) {
                AbstractC76803hP.A0Y(c4mv.A00, strA25);
                try {
                    return abstractC50874OgBA0l.A0E(c4mv, C83213tU.A06(strA25));
                } catch (IllegalArgumentException unused) {
                    c4mv.A0m(Long.TYPE, strA25, "not a valid `long` value", new Object[0]);
                    throw C0RU.createAndThrow();
                }
            }
            if (abstractC50874OgBA0l.A0O() && c4mv.A0O(EnumC39421nW.Boolean, Boolean.class, C0RG.A0j) == EnumC38731lu.TryConvert) {
                String strTrim = strA25.trim();
                if ("true".equals(strTrim)) {
                    return abstractC50874OgBA0l.A0K(c4mv, true);
                }
                if ("false".equals(strTrim)) {
                    return abstractC50874OgBA0l.A0K(c4mv, false);
                }
            }
        }
        c4mv.A0f(abstractC50874OgBA0l, clsA0Y, "no String-argument constructor/factory method to deserialize from String value ('%s')", strA25);
        throw C0RU.createAndThrow();
    }

    public Object A0u(C4MV c4mv, EnumC38731lu enumC38731lu, Class cls) {
        int iOrdinal = enumC38731lu.ordinal();
        if (iOrdinal == 3) {
            return A0U(c4mv);
        }
        if (iOrdinal != 0) {
            return null;
        }
        A11(c4mv, enumC38731lu, cls, "", "empty String (\"\")");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A0v() {
        boolean z;
        String strA08;
        StringBuilder sbA0n;
        AbstractC38111ku abstractC38111kuA0e = A0e();
        if (abstractC38111kuA0e == null || abstractC38111kuA0e._class.isPrimitive()) {
            Class clsA0Y = A0Y();
            C39001mO[] c39001mOArr = C38991mN.A01;
            z = true;
            if (!clsA0Y.isArray() && !Collection.class.isAssignableFrom(clsA0Y) && !Map.class.isAssignableFrom(clsA0Y)) {
                z = false;
            }
            strA08 = C38991mN.A08(clsA0Y);
        } else if (!abstractC38111kuA0e.A0c()) {
            z = abstractC38111kuA0e.A0A();
            strA08 = C38991mN.A04(abstractC38111kuA0e);
        }
        if (z) {
            sbA0n = AnonymousClass001.A0k();
            sbA0n.append("element of ");
        } else {
            sbA0n = AnonymousClass001.A0n(strA08);
            strA08 = " value";
        }
        return AnonymousClass001.A0e(strA08, sbA0n);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A0w(AbstractC78133k5 abstractC78133k5, C4MV c4mv, InterfaceC89324Ep interfaceC89324Ep) throws C4R4 {
        Object objValueOf;
        Integer num;
        String str;
        String strA25;
        EnumC38731lu enumC38731luA0O = EnumC38731lu.TryConvert;
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 1) {
            c4mv.A0Y(abstractC78133k5, String.class);
        } else {
            if (iA14 == 12) {
                Object objA1o = abstractC78133k5.A1o();
                if (objA1o instanceof byte[]) {
                    return c4mv._config._base._defaultBase64.A06((byte[]) objA1o);
                }
                if (objA1o == null) {
                    return null;
                }
                return objA1o.toString();
            }
            switch (iA14) {
                case 6:
                    return abstractC78133k5.A24();
                case 7:
                    objValueOf = abstractC78133k5.A1n();
                    num = C0RG.A0C;
                    enumC38731luA0O = c4mv.A0O(EnumC39421nW.Textual, String.class, num);
                    if (enumC38731luA0O == EnumC38731lu.Fail) {
                        switch (num.intValue()) {
                            case 2:
                                str = "Integer";
                                break;
                            case 3:
                                str = "Float";
                                break;
                            default:
                                str = "Boolean";
                                break;
                        }
                        A11(c4mv, enumC38731luA0O, String.class, objValueOf, AbstractC10760Rg.A0x(str, " value (", abstractC78133k5.A24(), ")"));
                        break;
                    }
                    if (enumC38731luA0O == EnumC38731lu.AsNull) {
                        if (enumC38731luA0O != EnumC38731lu.AsEmpty) {
                            if (abstractC78133k5.A2C()._isScalar && (strA25 = abstractC78133k5.A25()) != null) {
                                return strA25;
                            }
                            c4mv.A0Y(abstractC78133k5, String.class);
                            break;
                        } else {
                            return "";
                        }
                    } else {
                        return (String) interfaceC89324Ep.B2d(c4mv);
                    }
                case 8:
                    objValueOf = abstractC78133k5.A1n();
                    num = C0RG.A0N;
                    enumC38731luA0O = c4mv.A0O(EnumC39421nW.Textual, String.class, num);
                    if (enumC38731luA0O == EnumC38731lu.Fail) {
                    }
                    if (enumC38731luA0O == EnumC38731lu.AsNull) {
                    }
                    break;
                case 9:
                case 10:
                    objValueOf = Boolean.valueOf(abstractC78133k5.A1R());
                    num = C0RG.A0Y;
                    enumC38731luA0O = c4mv.A0O(EnumC39421nW.Textual, String.class, num);
                    if (enumC38731luA0O == EnumC38731lu.Fail) {
                    }
                    if (enumC38731luA0O == EnumC38731lu.AsNull) {
                    }
                    break;
                default:
                    if (enumC38731luA0O == EnumC38731lu.AsNull) {
                    }
                    break;
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x0082, code lost:
    
        if (r1 != 1) goto L100;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Date A0x(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Object objA0U;
        int iA14 = abstractC78133k5.A14();
        if (iA14 != 1) {
            if (iA14 != 3) {
                if (iA14 != 11) {
                    if (iA14 == 6) {
                        String strTrim = abstractC78133k5.A24().trim();
                        try {
                            if (strTrim.isEmpty()) {
                                if (A0j(c4mv, strTrim).ordinal() == 3) {
                                    return new Date(0L);
                                }
                                return null;
                            }
                            if (StrictModeDI.empty.equals(strTrim)) {
                                return null;
                            }
                            return c4mv.A0U(strTrim);
                        } catch (IllegalArgumentException e) {
                            c4mv.A0m(this._valueClass, strTrim, "not a valid representation (error: %s)", C38991mN.A0A(e));
                        }
                    } else if (iA14 == 7) {
                        try {
                            return new Date(abstractC78133k5.A1g());
                        } catch (AbstractC79493mh unused) {
                            c4mv.A0k(this._valueClass, abstractC78133k5.A1n(), "not a valid 64-bit `long` for creating `java.util.Date`", C18N.A1Z());
                        }
                    }
                }
                objA0U = B2d(c4mv);
            } else {
                EnumC38731lu enumC38731luA0i = A0i(c4mv);
                boolean zA0r = c4mv.A0r(EnumC38931mE.A0M);
                if (zA0r || enumC38731luA0i != EnumC38731lu.Fail) {
                    EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                    if (enumC39391nPA22 == EnumC39391nP.A01) {
                        int iOrdinal = enumC38731luA0i.ordinal();
                        if (iOrdinal != 3) {
                            if (iOrdinal != 2) {
                            }
                            objA0U = B2d(c4mv);
                        } else {
                            objA0U = A0U(c4mv);
                        }
                    } else if (zA0r) {
                        if (enumC39391nPA22 != EnumC39391nP.A05) {
                            Date dateA0x = A0x(abstractC78133k5, c4mv);
                            A0E(abstractC78133k5, c4mv);
                            return dateA0x;
                        }
                        A0F(abstractC78133k5, c4mv);
                    }
                    Class cls = this._valueClass;
                    c4mv.A0V(abstractC78133k5, EnumC39391nP.A05, c4mv.A0E(cls), null, C18N.A1Z());
                } else {
                    Class cls2 = this._valueClass;
                    c4mv.A0V(abstractC78133k5, EnumC39391nP.A05, c4mv.A0E(cls2), null, C18N.A1Z());
                }
            }
            return (Date) objA0U;
        }
        c4mv.A0Y(abstractC78133k5, this._valueClass);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0025, code lost:
    
        if (r1 != p000X.EnumC38731lu.AsEmpty) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final short A0y(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 1) {
            c4mv.A0Y(abstractC78133k5, Short.TYPE);
        } else {
            if (iA14 != 3) {
                if (iA14 != 11) {
                    if (iA14 != 6) {
                        if (iA14 != 7) {
                            if (iA14 == 8) {
                                EnumC38731lu enumC38731luA0g = A0g(abstractC78133k5, c4mv, Short.TYPE);
                                if (enumC38731luA0g != EnumC38731lu.AsNull) {
                                }
                            }
                            c4mv.A0W(abstractC78133k5, c4mv.A0E(Short.TYPE));
                        }
                        return abstractC78133k5.A1I();
                    }
                    String strA24 = abstractC78133k5.A24();
                    EnumC39421nW enumC39421nW = EnumC39421nW.Integer;
                    Class cls = Short.TYPE;
                    EnumC38731lu enumC38731luA0A = A0A(c4mv, enumC39421nW, cls, strA24);
                    if (enumC38731luA0A != EnumC38731lu.AsNull) {
                        if (enumC38731luA0A != EnumC38731lu.AsEmpty) {
                            String strTrim = strA24.trim();
                            if (StrictModeDI.empty.equals(strTrim)) {
                                A0G(c4mv, strTrim);
                                return (short) 0;
                            }
                            AbstractC76803hP.A0Y(abstractC78133k5, strTrim);
                            try {
                                int iA03 = C83213tU.A03(strTrim);
                                if (iA03 >= -32768 && iA03 <= 32767) {
                                    return (short) iA03;
                                }
                                c4mv.A0m(cls, strTrim, "overflow, value cannot be represented as 16-bit value", new Object[0]);
                            } catch (IllegalArgumentException unused) {
                                c4mv.A0m(cls, strTrim, "not a valid `short` value", new Object[0]);
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                    return (short) 0;
                }
                A10(c4mv);
                return (short) 0;
            }
            if (!c4mv.A0r(EnumC38931mE.A0M)) {
                c4mv.A0W(abstractC78133k5, c4mv.A0E(Short.TYPE));
            } else {
                if (abstractC78133k5.A22() != EnumC39391nP.A05) {
                    short sA0y = A0y(abstractC78133k5, c4mv);
                    A0E(abstractC78133k5, c4mv);
                    return sA0y;
                }
                A0F(abstractC78133k5, c4mv);
            }
        }
        throw C0RU.createAndThrow();
    }

    public void A0z(C4MV c4mv) throws C4R4 {
        c4mv.A0a(EnumC39391nP.A01, this, "Attempted to unwrap '%s' value from an array (with `DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS`) but it contains more than one value", A0Y().getName());
        throw C0RU.createAndThrow();
    }

    public final void A10(C4MV c4mv) throws C4R4 {
        if (c4mv.A0r(EnumC38931mE.A0B)) {
            c4mv.A0e(this, "Cannot coerce `null` to %s (disable `DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES` to allow)", A0v());
            throw C0RU.createAndThrow();
        }
    }

    public void A11(C4MV c4mv, EnumC38731lu enumC38731lu, Class cls, Object obj, String str) {
        StringBuilder sbA0k;
        if (enumC38731lu == EnumC38731lu.Fail) {
            String strA08 = C38991mN.A08(cls);
            if (cls.isArray() || Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls)) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("element of ");
            } else {
                sbA0k = AnonymousClass001.A0n(strA08);
                strA08 = " value";
            }
            throw new C91974Ri(c4mv.A00, cls, obj, String.format("Cannot coerce %s to %s (but could if coercion was enabled using `CoercionConfig`)", str, AnonymousClass001.A0e(strA08, sbA0k)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0041, code lost:
    
        if (A0I(r2) != false) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A12(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 1) {
            c4mv.A0Y(abstractC78133k5, Boolean.TYPE);
        } else {
            if (iA14 != 3) {
                if (iA14 == 6) {
                    String strA24 = abstractC78133k5.A24();
                    EnumC39421nW enumC39421nW = EnumC39421nW.Boolean;
                    Class cls = Boolean.TYPE;
                    EnumC38731lu enumC38731luA0A = A0A(c4mv, enumC39421nW, cls, strA24);
                    if (enumC38731luA0A != EnumC38731lu.AsNull) {
                        if (enumC38731luA0A != EnumC38731lu.AsEmpty) {
                            String strTrim = strA24.trim();
                            int length = strTrim.length();
                            if (length != 4) {
                                if (length == 5 && A0H(strTrim)) {
                                    return false;
                                }
                            }
                            if (StrictModeDI.empty.equals(strTrim)) {
                                A0G(c4mv, strTrim);
                                return false;
                            }
                            c4mv.A0m(cls, strTrim, "only \"true\"/\"True\"/\"TRUE\" or \"false\"/\"False\"/\"FALSE\" recognized", new Object[0]);
                        }
                    }
                } else {
                    if (iA14 == 7) {
                        return Boolean.TRUE.equals(A0C(abstractC78133k5, c4mv, Boolean.TYPE));
                    }
                    switch (iA14) {
                        case 9:
                            return true;
                        case 11:
                            A10(c4mv);
                        case 10:
                            return false;
                    }
                }
                return false;
            }
            if (c4mv.A0r(EnumC38931mE.A0M)) {
                if (abstractC78133k5.A22() != EnumC39391nP.A05) {
                    boolean zA12 = A12(abstractC78133k5, c4mv);
                    A0E(abstractC78133k5, c4mv);
                    return zA12;
                }
                A0F(abstractC78133k5, c4mv);
            }
        }
        throw C0RU.createAndThrow();
    }

    public boolean A13(C4MV c4mv, String str) throws C4R4 {
        if (!StrictModeDI.empty.equals(str)) {
            return false;
        }
        EnumC38841m5 enumC38841m5 = EnumC38841m5.A04;
        if (c4mv._config.A09(enumC38841m5)) {
            return true;
        }
        c4mv.A0e(this, "Cannot coerce %s to Null value as %s (%s `%s.%s` to allow)", "String \"null\"", A0v(), "enable", enumC38841m5.getDeclaringClass().getSimpleName(), "ALLOW_COERCION_OF_SCALARS");
        throw C0RU.createAndThrow();
    }

    public StdDeserializer(StdDeserializer stdDeserializer) {
        this._valueClass = stdDeserializer._valueClass;
        this._valueType = stdDeserializer._valueType;
    }

    public StdDeserializer(Class cls) {
        this._valueClass = cls;
        this._valueType = null;
    }
}
