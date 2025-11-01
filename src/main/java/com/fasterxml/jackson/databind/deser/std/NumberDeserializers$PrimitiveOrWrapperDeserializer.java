package com.fasterxml.jackson.databind.deser.std;

import p000X.C0RU;
import p000X.C38991mN;
import p000X.C4MV;
import p000X.C4R4;
import p000X.EnumC38931mE;
import p000X.EnumC39421nW;

/* loaded from: classes3.dex */
public abstract class NumberDeserializers$PrimitiveOrWrapperDeserializer extends StdScalarDeserializer {
    public static final long serialVersionUID = 1;
    public final Object _emptyValue;
    public final EnumC39421nW _logicalType;
    public final Object _nullValue;
    public final boolean _primitive;

    public NumberDeserializers$PrimitiveOrWrapperDeserializer(EnumC39421nW enumC39421nW, Class cls, Object obj, Object obj2) {
        super(cls);
        this._logicalType = enumC39421nW;
        this._nullValue = obj;
        this._emptyValue = obj2;
        this._primitive = cls.isPrimitive();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return this._emptyValue;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, p000X.InterfaceC89324Ep
    public final Object B2d(C4MV c4mv) throws C4R4 {
        if (!this._primitive || !c4mv.A0r(EnumC38931mE.A0B)) {
            return this._nullValue;
        }
        c4mv.A0e(this, "Cannot map `null` into type %s (set DeserializationConfig.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES to 'false' to allow)", C38991mN.A07(A0Y()));
        throw C0RU.createAndThrow();
    }
}
