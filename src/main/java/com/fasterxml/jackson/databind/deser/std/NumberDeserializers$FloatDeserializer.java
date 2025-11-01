package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC78133k5;
import p000X.C0RU;
import p000X.C18N;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C83213tU;
import p000X.EnumC38731lu;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.EnumC64502w5;

@JacksonStdImpl
/* loaded from: classes2.dex */
public class NumberDeserializers$FloatDeserializer extends NumberDeserializers$PrimitiveOrWrapperDeserializer {
    public static final NumberDeserializers$FloatDeserializer A00;
    public static final NumberDeserializers$FloatDeserializer A01;
    public static final long serialVersionUID = 1;

    static {
        Class cls = Float.TYPE;
        Float fValueOf = Float.valueOf(0.0f);
        EnumC39421nW enumC39421nW = EnumC39421nW.Float;
        A00 = new NumberDeserializers$FloatDeserializer(enumC39421nW, cls, fValueOf, fValueOf);
        A01 = new NumberDeserializers$FloatDeserializer(enumC39421nW, Float.class, null, fValueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
    
        if (r1 == p000X.EnumC38731lu.AsEmpty) goto L40;
     */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Float A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        float fA1e;
        Object objA0s;
        if (abstractC78133k5.A1b(EnumC39391nP.A0A)) {
            fA1e = abstractC78133k5.A1e();
        } else {
            if (!this._primitive) {
                int iA14 = abstractC78133k5.A14();
                if (iA14 != 1) {
                    if (iA14 == 3) {
                        objA0s = A0s(abstractC78133k5, c4mv);
                    } else if (iA14 == 11) {
                        objA0s = B2d(c4mv);
                    } else if (iA14 != 6) {
                        if (iA14 == 7) {
                            EnumC38731lu enumC38731luA0h = A0h(abstractC78133k5, c4mv, this._valueClass);
                            if (enumC38731luA0h != EnumC38731lu.AsNull) {
                            }
                            objA0s = B2d(c4mv);
                        } else if (iA14 != 8) {
                            c4mv.A0W(abstractC78133k5, A0f(c4mv));
                        }
                        fA1e = abstractC78133k5.A1e();
                    } else {
                        String strA24 = abstractC78133k5.A24();
                        Float fA0p = A0p(strA24);
                        if (fA0p != null) {
                            return fA0p;
                        }
                        EnumC38731lu enumC38731luA0j = A0j(c4mv, strA24);
                        if (enumC38731luA0j != EnumC38731lu.AsNull) {
                            if (enumC38731luA0j != EnumC38731lu.AsEmpty) {
                                String strTrim = strA24.trim();
                                if (!A13(c4mv, strTrim)) {
                                    if (C83213tU.A0B(strTrim)) {
                                        abstractC78133k5.A1A().A02(strTrim.length());
                                        try {
                                            return Float.valueOf(C83213tU.A02(strTrim, abstractC78133k5.A1c(EnumC64502w5.A03)));
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }
                                    c4mv.A0m(this._valueClass, strTrim, "not a valid `Float` value", C18N.A1Z());
                                    throw C0RU.createAndThrow();
                                }
                            }
                            objA0s = this._emptyValue;
                        }
                        objA0s = B2d(c4mv);
                    }
                    return (Float) objA0s;
                }
                c4mv.A0Y(abstractC78133k5, this._valueClass);
                throw C0RU.createAndThrow();
            }
            fA1e = A0b(abstractC78133k5, c4mv);
        }
        return Float.valueOf(fA1e);
    }
}
