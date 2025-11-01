package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;

@JacksonStdImpl
/* loaded from: classes2.dex */
public final class NumberDeserializers$BooleanDeserializer extends NumberDeserializers$PrimitiveOrWrapperDeserializer {
    public static final NumberDeserializers$BooleanDeserializer A00;
    public static final NumberDeserializers$BooleanDeserializer A01;
    public static final long serialVersionUID = 1;

    static {
        Class cls = Boolean.TYPE;
        Boolean bool = Boolean.FALSE;
        EnumC39421nW enumC39421nW = EnumC39421nW.Boolean;
        A00 = new NumberDeserializers$BooleanDeserializer(enumC39421nW, cls, bool, bool);
        A01 = new NumberDeserializers$BooleanDeserializer(enumC39421nW, Boolean.class, null, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Boolean A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        return enumC39391nPA2C == EnumC39391nP.A0D ? Boolean.TRUE : enumC39391nPA2C == EnumC39391nP.A08 ? Boolean.FALSE : this._primitive ? Boolean.valueOf(A12(abstractC78133k5, c4mv)) : A0n(abstractC78133k5, c4mv, this._valueClass);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        return enumC39391nPA2C == EnumC39391nP.A0D ? Boolean.TRUE : enumC39391nPA2C == EnumC39391nP.A08 ? Boolean.FALSE : this._primitive ? Boolean.valueOf(A12(abstractC78133k5, c4mv)) : A0n(abstractC78133k5, c4mv, this._valueClass);
    }
}
