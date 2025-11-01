package com.fasterxml.jackson.databind.deser.std;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.math.BigDecimal;
import java.math.BigInteger;
import p000X.AbstractC76803hP;
import p000X.AbstractC78133k5;
import p000X.C0RU;
import p000X.C18N;
import p000X.C4HE;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C83213tU;
import p000X.EnumC38731lu;
import p000X.EnumC64502w5;

@JacksonStdImpl
/* loaded from: classes3.dex */
public class NumberDeserializers$BigIntegerDeserializer extends StdScalarDeserializer {
    public static final NumberDeserializers$BigIntegerDeserializer A00 = new NumberDeserializers$BigIntegerDeserializer();

    public NumberDeserializers$BigIntegerDeserializer() {
        super(BigInteger.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00 */
    public BigInteger A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Object objA0s;
        if (abstractC78133k5.A1V()) {
            return abstractC78133k5.A1s();
        }
        int iA14 = abstractC78133k5.A14();
        if (iA14 != 1) {
            if (iA14 == 3) {
                objA0s = A0s(abstractC78133k5, c4mv);
            } else if (iA14 == 6) {
                String strA24 = abstractC78133k5.A24();
                EnumC38731lu enumC38731luA0j = A0j(c4mv, strA24);
                if (enumC38731luA0j != EnumC38731lu.AsNull) {
                    if (enumC38731luA0j != EnumC38731lu.AsEmpty) {
                        String strTrim = strA24.trim();
                        if (!StrictModeDI.empty.equals(strTrim)) {
                            if (StdDeserializer.A0K(strTrim)) {
                                AbstractC76803hP.A0Y(abstractC78133k5, strTrim);
                                try {
                                    return C83213tU.A0A(strTrim, abstractC78133k5.A1c(EnumC64502w5.A02));
                                } catch (IllegalArgumentException unused) {
                                }
                            }
                            c4mv.A0m(this._valueClass, strTrim, "not a valid representation", C18N.A1Z());
                            throw C0RU.createAndThrow();
                        }
                    }
                    objA0s = BigInteger.ZERO;
                }
                objA0s = B2d(c4mv);
            } else if (iA14 != 8) {
                C4HE.A01(abstractC78133k5, c4mv, this);
            } else {
                EnumC38731lu enumC38731luA0g = A0g(abstractC78133k5, c4mv, this._valueClass);
                if (enumC38731luA0g != EnumC38731lu.AsNull) {
                    if (enumC38731luA0g != EnumC38731lu.AsEmpty) {
                        BigDecimal bigDecimalA1r = abstractC78133k5.A1r();
                        abstractC78133k5.A1A().A01(bigDecimalA1r.scale());
                        return bigDecimalA1r.toBigInteger();
                    }
                    objA0s = BigInteger.ZERO;
                }
                objA0s = B2d(c4mv);
            }
            return (BigInteger) objA0s;
        }
        c4mv.A0Y(abstractC78133k5, this._valueClass);
        throw C0RU.createAndThrow();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return BigInteger.ZERO;
    }
}
