package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.C4MV;
import p000X.C4R4;
import p000X.EnumC39421nW;

@JacksonStdImpl
/* loaded from: classes2.dex */
public final class NumberDeserializers$IntegerDeserializer extends NumberDeserializers$PrimitiveOrWrapperDeserializer {
    public static final NumberDeserializers$IntegerDeserializer A00;
    public static final NumberDeserializers$IntegerDeserializer A01;
    public static final long serialVersionUID = 1;

    static {
        Class cls = Integer.TYPE;
        EnumC39421nW enumC39421nW = EnumC39421nW.Integer;
        A00 = new NumberDeserializers$IntegerDeserializer(enumC39421nW, cls, 0, 0);
        A01 = new NumberDeserializers$IntegerDeserializer(enumC39421nW, Integer.class, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Integer A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        int iA0c;
        if (abstractC78133k5.A1V()) {
            iA0c = abstractC78133k5.A1f();
        } else {
            if (!this._primitive) {
                return A0q(abstractC78133k5, c4mv, Integer.class);
            }
            iA0c = A0c(abstractC78133k5, c4mv);
        }
        return Integer.valueOf(iA0c);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) throws C4R4 {
        int iA0c;
        if (abstractC78133k5.A1V()) {
            iA0c = abstractC78133k5.A1f();
        } else {
            if (!this._primitive) {
                return A0q(abstractC78133k5, c4mv, Integer.class);
            }
            iA0c = A0c(abstractC78133k5, c4mv);
        }
        return Integer.valueOf(iA0c);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return true;
    }
}
