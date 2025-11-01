package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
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
public class NumberDeserializers$DoubleDeserializer extends NumberDeserializers$PrimitiveOrWrapperDeserializer {
    public static final NumberDeserializers$DoubleDeserializer A00;
    public static final NumberDeserializers$DoubleDeserializer A01;
    public static final long serialVersionUID = 1;

    static {
        Class cls = Double.TYPE;
        Double dValueOf = Double.valueOf(0.0d);
        EnumC39421nW enumC39421nW = EnumC39421nW.Float;
        A00 = new NumberDeserializers$DoubleDeserializer(enumC39421nW, cls, dValueOf, dValueOf);
        A01 = new NumberDeserializers$DoubleDeserializer(enumC39421nW, Double.class, null, dValueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Double A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        double dA0a;
        if (abstractC78133k5.A1b(EnumC39391nP.A0A)) {
            dA0a = abstractC78133k5.A1d();
        } else {
            if (!this._primitive) {
                return A01(abstractC78133k5, c4mv);
            }
            dA0a = A0a(abstractC78133k5, c4mv);
        }
        return Double.valueOf(dA0a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        if (r1 == p000X.EnumC38731lu.AsEmpty) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Double A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Object objA0s;
        int iA14 = abstractC78133k5.A14();
        if (iA14 != 1) {
            if (iA14 == 3) {
                objA0s = A0s(abstractC78133k5, c4mv);
            } else if (iA14 == 11) {
                objA0s = B2d(c4mv);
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
                    return Double.valueOf(abstractC78133k5.A1d());
                }
                String strA24 = abstractC78133k5.A24();
                Double dA0o = A0o(strA24);
                if (dA0o != null) {
                    return dA0o;
                }
                EnumC38731lu enumC38731luA0j = A0j(c4mv, strA24);
                if (enumC38731luA0j != EnumC38731lu.AsNull) {
                    if (enumC38731luA0j != EnumC38731lu.AsEmpty) {
                        String strTrim = strA24.trim();
                        if (!A13(c4mv, strTrim)) {
                            if (C83213tU.A0B(strTrim)) {
                                abstractC78133k5.A1A().A02(strTrim.length());
                                try {
                                    return Double.valueOf(C83213tU.A00(strTrim, abstractC78133k5.A1c(EnumC64502w5.A03)));
                                } catch (IllegalArgumentException unused) {
                                }
                            }
                            c4mv.A0m(this._valueClass, strTrim, "not a valid `Double` value", C18N.A1Z());
                            throw C0RU.createAndThrow();
                        }
                    }
                    objA0s = this._emptyValue;
                }
                objA0s = B2d(c4mv);
            }
            return (Double) objA0s;
        }
        c4mv.A0Y(abstractC78133k5, this._valueClass);
        throw C0RU.createAndThrow();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) throws C4R4 {
        double dA0a;
        if (abstractC78133k5.A1b(EnumC39391nP.A0A)) {
            dA0a = abstractC78133k5.A1d();
        } else {
            if (!this._primitive) {
                return A01(abstractC78133k5, c4mv);
            }
            dA0a = A0a(abstractC78133k5, c4mv);
        }
        return Double.valueOf(dA0a);
    }
}
