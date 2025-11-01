package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC78133k5;
import p000X.C0RU;
import p000X.C4HE;
import p000X.C4MV;
import p000X.C4Qv;
import p000X.C4R4;
import p000X.C83213tU;
import p000X.EnumC38731lu;
import p000X.EnumC39421nW;

@JacksonStdImpl
/* loaded from: classes3.dex */
public class NumberDeserializers$ShortDeserializer extends NumberDeserializers$PrimitiveOrWrapperDeserializer {
    public static final NumberDeserializers$ShortDeserializer A00;
    public static final NumberDeserializers$ShortDeserializer A01;
    public static final long serialVersionUID = 1;

    static {
        Class cls = Short.TYPE;
        EnumC39421nW enumC39421nW = EnumC39421nW.Integer;
        A00 = new NumberDeserializers$ShortDeserializer(enumC39421nW, cls, (short) 0, (short) 0);
        A01 = new NumberDeserializers$ShortDeserializer(enumC39421nW, Short.class, null, (short) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        if (r1 == p000X.EnumC38731lu.AsEmpty) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Short A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4, C4Qv {
        short sA1I;
        Object objA0s;
        boolean z;
        if (abstractC78133k5.A1V()) {
            sA1I = abstractC78133k5.A1I();
        } else {
            if (!this._primitive) {
                int iA14 = abstractC78133k5.A14();
                if (iA14 != 1) {
                    if (iA14 == 3) {
                        objA0s = A0s(abstractC78133k5, c4mv);
                    } else if (iA14 == 11) {
                        objA0s = B2d(c4mv);
                    } else if (iA14 != 6) {
                        if (iA14 != 7) {
                            if (iA14 != 8) {
                                C4HE.A01(abstractC78133k5, c4mv, this);
                            } else {
                                EnumC38731lu enumC38731luA0g = A0g(abstractC78133k5, c4mv, this._valueClass);
                                if (enumC38731luA0g != EnumC38731lu.AsNull) {
                                }
                                objA0s = B2d(c4mv);
                            }
                        }
                        sA1I = abstractC78133k5.A1I();
                    } else {
                        String strA24 = abstractC78133k5.A24();
                        EnumC38731lu enumC38731luA0j = A0j(c4mv, strA24);
                        if (enumC38731luA0j != EnumC38731lu.AsNull) {
                            if (enumC38731luA0j != EnumC38731lu.AsEmpty) {
                                String strTrim = strA24.trim();
                                if (!A13(c4mv, strTrim)) {
                                    try {
                                        int iA03 = C83213tU.A03(strTrim);
                                        if (iA03 >= -32768) {
                                            z = false;
                                            if (iA03 > 32767) {
                                            }
                                            if (z) {
                                                sA1I = (short) iA03;
                                            } else {
                                                c4mv.A0m(this._valueClass, strTrim, "overflow, value cannot be represented as 16-bit value", new Object[0]);
                                            }
                                        }
                                        z = true;
                                        if (z) {
                                        }
                                    } catch (IllegalArgumentException unused) {
                                        c4mv.A0m(this._valueClass, strTrim, "not a valid Short value", new Object[0]);
                                        throw C0RU.createAndThrow();
                                    }
                                }
                            }
                            objA0s = this._emptyValue;
                        }
                        objA0s = B2d(c4mv);
                    }
                    return (Short) objA0s;
                }
                c4mv.A0Y(abstractC78133k5, this._valueClass);
                throw C0RU.createAndThrow();
            }
            sA1I = A0y(abstractC78133k5, c4mv);
        }
        return Short.valueOf(sA1I);
    }
}
