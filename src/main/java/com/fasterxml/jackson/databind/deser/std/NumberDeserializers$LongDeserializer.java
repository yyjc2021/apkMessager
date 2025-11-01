package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC78133k5;
import p000X.C4MV;
import p000X.C4R4;
import p000X.EnumC39421nW;

@JacksonStdImpl
/* loaded from: classes2.dex */
public final class NumberDeserializers$LongDeserializer extends NumberDeserializers$PrimitiveOrWrapperDeserializer {
    public static final NumberDeserializers$LongDeserializer A00;
    public static final NumberDeserializers$LongDeserializer A01;
    public static final long serialVersionUID = 1;

    static {
        Class cls = Long.TYPE;
        EnumC39421nW enumC39421nW = EnumC39421nW.Integer;
        A00 = new NumberDeserializers$LongDeserializer(enumC39421nW, cls, 0L, 0L);
        A01 = new NumberDeserializers$LongDeserializer(enumC39421nW, Long.class, null, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Long A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        long jA0d;
        if (abstractC78133k5.A1V()) {
            jA0d = abstractC78133k5.A1g();
        } else {
            if (!this._primitive) {
                return A0r(abstractC78133k5, c4mv, Long.class);
            }
            jA0d = A0d(abstractC78133k5, c4mv);
        }
        return Long.valueOf(jA0d);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return true;
    }
}
