package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigIntegerDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ByteDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$NumberDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashSet;
import p000X.AbstractC78133k5;
import p000X.C0RU;
import p000X.C18N;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C83213tU;
import p000X.EnumC38731lu;
import p000X.EnumC39421nW;
import p000X.EnumC64502w5;

/* renamed from: X.1nU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39411nU {
    public static final HashSet A00 = new HashSet();

    static {
        int i = 0;
        Class[] clsArr = {Boolean.class, Byte.class, Short.class, Character.class, Integer.class, Long.class, Float.class, Double.class, Number.class, BigDecimal.class, BigInteger.class};
        do {
            A00.add(clsArr[i].getName());
            i++;
        } while (i < 11);
    }

    public static StdDeserializer A00(Class cls, String str) {
        if (cls.isPrimitive()) {
            if (cls == Integer.TYPE) {
                return NumberDeserializers$IntegerDeserializer.A00;
            }
            if (cls == Boolean.TYPE) {
                return NumberDeserializers$BooleanDeserializer.A00;
            }
            if (cls == Long.TYPE) {
                return NumberDeserializers$LongDeserializer.A00;
            }
            if (cls == Double.TYPE) {
                return NumberDeserializers$DoubleDeserializer.A00;
            }
            if (cls == Character.TYPE) {
                return NumberDeserializers$CharacterDeserializer.A00;
            }
            if (cls == Byte.TYPE) {
                return NumberDeserializers$ByteDeserializer.A00;
            }
            if (cls == Short.TYPE) {
                return NumberDeserializers$ShortDeserializer.A00;
            }
            if (cls == Float.TYPE) {
                return NumberDeserializers$FloatDeserializer.A00;
            }
            if (cls == Void.TYPE) {
                return NullifyingDeserializer.A00;
            }
        } else {
            if (!A00.contains(str)) {
                return null;
            }
            if (cls == Integer.class) {
                return NumberDeserializers$IntegerDeserializer.A01;
            }
            if (cls == Boolean.class) {
                return NumberDeserializers$BooleanDeserializer.A01;
            }
            if (cls == Long.class) {
                return NumberDeserializers$LongDeserializer.A01;
            }
            if (cls == Double.class) {
                return NumberDeserializers$DoubleDeserializer.A01;
            }
            if (cls == Character.class) {
                return NumberDeserializers$CharacterDeserializer.A01;
            }
            if (cls == Byte.class) {
                return NumberDeserializers$ByteDeserializer.A01;
            }
            if (cls == Short.class) {
                return NumberDeserializers$ShortDeserializer.A01;
            }
            if (cls == Float.class) {
                return NumberDeserializers$FloatDeserializer.A01;
            }
            if (cls == Number.class) {
                return NumberDeserializers$NumberDeserializer.A00;
            }
            if (cls == BigDecimal.class) {
                return new StdScalarDeserializer() { // from class: com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigDecimalDeserializer
                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
                    
                        if (r1 == p000X.EnumC38731lu.AsEmpty) goto L33;
                     */
                    @Override // com.fasterxml.jackson.databind.JsonDeserializer
                    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public BigDecimal A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
                        Object objA0s;
                        int iA14 = abstractC78133k5.A14();
                        if (iA14 != 1) {
                            if (iA14 == 3) {
                                objA0s = A0s(abstractC78133k5, c4mv);
                            } else {
                                if (iA14 != 6) {
                                    if (iA14 == 7) {
                                        EnumC38731lu enumC38731luA0h = A0h(abstractC78133k5, c4mv, this._valueClass);
                                        if (enumC38731luA0h != EnumC38731lu.AsNull) {
                                        }
                                        objA0s = B2d(c4mv);
                                    } else if (iA14 != 8) {
                                        c4mv.A0W(abstractC78133k5, A0f(c4mv));
                                    }
                                    return abstractC78133k5.A1r();
                                }
                                String strA24 = abstractC78133k5.A24();
                                EnumC38731lu enumC38731luA0j = A0j(c4mv, strA24);
                                if (enumC38731luA0j != EnumC38731lu.AsNull) {
                                    if (enumC38731luA0j != EnumC38731lu.AsEmpty) {
                                        String strTrim = strA24.trim();
                                        if (!StrictModeDI.empty.equals(strTrim)) {
                                            if (C83213tU.A0B(strTrim)) {
                                                abstractC78133k5.A1A().A02(strTrim.length());
                                                try {
                                                    return C83213tU.A09(strTrim, abstractC78133k5.A1c(EnumC64502w5.A02));
                                                } catch (IllegalArgumentException unused) {
                                                }
                                            }
                                            c4mv.A0m(this._valueClass, strTrim, "not a valid representation", C18N.A1Z());
                                            throw C0RU.createAndThrow();
                                        }
                                    }
                                    objA0s = BigDecimal.ZERO;
                                }
                                objA0s = B2d(c4mv);
                            }
                            return (BigDecimal) objA0s;
                        }
                        c4mv.A0Y(abstractC78133k5, this._valueClass);
                        throw C0RU.createAndThrow();
                    }

                    @Override // com.fasterxml.jackson.databind.JsonDeserializer
                    public Object A0U(C4MV c4mv) {
                        return BigDecimal.ZERO;
                    }

                    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
                    public final EnumC39421nW A0V() {
                        return EnumC39421nW.Float;
                    }
                };
            }
            if (cls == BigInteger.class) {
                return NumberDeserializers$BigIntegerDeserializer.A00;
            }
        }
        throw AbstractC10760Rg.A04("Internal error: can't find deserializer for ", cls.getName());
    }
}
