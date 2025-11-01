package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC76803hP;
import p000X.AbstractC78133k5;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C4HE;
import p000X.C4MV;
import p000X.C4R4;
import p000X.EnumC38731lu;
import p000X.EnumC39421nW;

@JacksonStdImpl
/* loaded from: classes3.dex */
public class NumberDeserializers$CharacterDeserializer extends NumberDeserializers$PrimitiveOrWrapperDeserializer {
    public static final NumberDeserializers$CharacterDeserializer A00;
    public static final NumberDeserializers$CharacterDeserializer A01;
    public static final long serialVersionUID = 1;

    static {
        Class cls = Character.TYPE;
        EnumC39421nW enumC39421nW = EnumC39421nW.Integer;
        A00 = new NumberDeserializers$CharacterDeserializer(enumC39421nW, cls, (char) 0, (char) 0);
        A01 = new NumberDeserializers$CharacterDeserializer(enumC39421nW, Character.class, null, (char) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Character A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Object objA0s;
        char cCharAt;
        int iA14 = abstractC78133k5.A14();
        if (iA14 != 1) {
            if (iA14 != 3) {
                if (iA14 != 11) {
                    if (iA14 == 6) {
                        String strA24 = abstractC78133k5.A24();
                        if (strA24.length() == 1) {
                            cCharAt = strA24.charAt(0);
                            return Character.valueOf(cCharAt);
                        }
                        EnumC38731lu enumC38731luA0j = A0j(c4mv, strA24);
                        if (enumC38731luA0j != EnumC38731lu.AsNull) {
                            if (enumC38731luA0j != EnumC38731lu.AsEmpty) {
                                String strTrim = strA24.trim();
                                if (!A13(c4mv, strTrim)) {
                                    c4mv.A0m(A0Y(), strTrim, "Expected either Integer value code or 1-character String", new Object[0]);
                                }
                            }
                            objA0s = this._emptyValue;
                        }
                    } else if (iA14 != 7) {
                        C4HE.A01(abstractC78133k5, c4mv, this);
                    } else {
                        EnumC38731lu enumC38731luA0O = c4mv.A0O(this._logicalType, this._valueClass, C0RG.A0C);
                        int iOrdinal = enumC38731luA0O.ordinal();
                        if (iOrdinal == 0) {
                            AbstractC76803hP.A0X(abstractC78133k5, c4mv, enumC38731luA0O, this, this._valueClass);
                        } else if (iOrdinal != 2) {
                            if (iOrdinal != 3) {
                                int iA1f = abstractC78133k5.A1f();
                                if (iA1f >= 0 && iA1f <= 65535) {
                                    cCharAt = (char) iA1f;
                                    return Character.valueOf(cCharAt);
                                }
                                c4mv.A0k(A0Y(), Integer.valueOf(iA1f), "value outside valid Character range (0x0000 - 0xFFFF)", new Object[0]);
                            }
                            objA0s = this._emptyValue;
                        }
                    }
                } else if (this._primitive) {
                    A10(c4mv);
                }
                objA0s = B2d(c4mv);
            } else {
                objA0s = A0s(abstractC78133k5, c4mv);
            }
            return (Character) objA0s;
        }
        c4mv.A0Y(abstractC78133k5, this._valueClass);
        throw C0RU.createAndThrow();
    }
}
