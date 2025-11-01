package com.fasterxml.jackson.databind.deser.std;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC76803hP;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C4HE;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C83213tU;
import p000X.EnumC38731lu;
import p000X.EnumC38931mE;
import p000X.EnumC64502w5;

@JacksonStdImpl
/* loaded from: classes3.dex */
public class NumberDeserializers$NumberDeserializer extends StdScalarDeserializer {
    public static final NumberDeserializers$NumberDeserializer A00 = new NumberDeserializers$NumberDeserializer();

    public NumberDeserializers$NumberDeserializer() {
        super(Number.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0091  */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        boolean z;
        boolean z2;
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 1) {
            c4mv.A0Y(abstractC78133k5, this._valueClass);
            throw C0RU.createAndThrow();
        }
        if (iA14 == 3) {
            return A0s(abstractC78133k5, c4mv);
        }
        if (iA14 != 6) {
            if (iA14 != 7) {
                if (iA14 != 8) {
                    C4HE.A01(abstractC78133k5, c4mv, this);
                    throw C0RU.createAndThrow();
                }
                if (c4mv.A0r(EnumC38931mE.A0N) && !abstractC78133k5.A1v()) {
                    return abstractC78133k5.A1r();
                }
            } else if (AnonymousClass001.A1N(StdDeserializer.A00 & c4mv._featureFlags)) {
                return StdDeserializer.A0D(abstractC78133k5, c4mv);
            }
            return abstractC78133k5.A1n();
        }
        String strA24 = abstractC78133k5.A24();
        EnumC38731lu enumC38731luA0j = A0j(c4mv, strA24);
        if (enumC38731luA0j != EnumC38731lu.AsNull) {
            if (enumC38731luA0j == EnumC38731lu.AsEmpty) {
                return A0U(c4mv);
            }
            String strTrim = strA24.trim();
            if (!StrictModeDI.empty.equals(strTrim)) {
                if (!"Infinity".equals(strTrim)) {
                    z = "INF".equals(strTrim);
                }
                if (z) {
                    return Double.valueOf(Double.POSITIVE_INFINITY);
                }
                if (!"-Infinity".equals(strTrim)) {
                    z2 = "-INF".equals(strTrim);
                }
                if (z2) {
                    return Double.valueOf(Double.NEGATIVE_INFINITY);
                }
                if ("NaN".equals(strTrim)) {
                    return Double.valueOf(Double.NaN);
                }
                if (StdDeserializer.A0K(strTrim)) {
                    AbstractC76803hP.A0Y(abstractC78133k5, strTrim);
                    if (c4mv.A0r(EnumC38931mE.A0O)) {
                        return C83213tU.A0A(strTrim, abstractC78133k5.A1c(EnumC64502w5.A02));
                    }
                    long jA06 = C83213tU.A06(strTrim);
                    return (c4mv.A0r(EnumC38931mE.A0Q) || jA06 > 2147483647L || jA06 < -2147483648L) ? Long.valueOf(jA06) : Integer.valueOf((int) jA06);
                }
                if (C83213tU.A0B(strTrim)) {
                    abstractC78133k5.A1A().A02(strTrim.length());
                    return c4mv.A0r(EnumC38931mE.A0N) ? C83213tU.A09(strTrim, abstractC78133k5.A1c(EnumC64502w5.A02)) : Double.valueOf(C83213tU.A00(strTrim, abstractC78133k5.A1c(EnumC64502w5.A03)));
                }
                c4mv.A0m(this._valueClass, strTrim, "not a valid number", C18N.A1Z());
                throw C0RU.createAndThrow();
            }
        }
        return B2d(c4mv);
    }
}
