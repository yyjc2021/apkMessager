package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.JsonDeserializer;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.Collection;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.C38921mD;
import p000X.C4MV;
import p000X.EnumC39421nW;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class TypeWrappedDeserializer extends JsonDeserializer implements Serializable {
    public static final long serialVersionUID = 1;
    public JsonDeserializer _deserializer;
    public AbstractC83623uT _typeDeserializer;

    @NeverInline
    public TypeWrappedDeserializer(JsonDeserializer jsonDeserializer, AbstractC83623uT abstractC83623uT) {
        this._typeDeserializer = abstractC83623uT;
        this._deserializer = jsonDeserializer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return this._deserializer.A0Q(abstractC78133k5, c4mv, this._typeDeserializer);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        throw AnonymousClass001.A0P("Type-wrapped deserializer's deserializeWithType should never get called");
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        return this._deserializer.A0R(abstractC78133k5, c4mv, obj);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Collection A0S() {
        return this._deserializer.A0S();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return this._deserializer.A0U(c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return this._deserializer.A0V();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return this._deserializer.A0W(c38921mD);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Class A0Y() {
        return this._deserializer.A0Y();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, p000X.InterfaceC89324Ep
    public Object B2d(C4MV c4mv) {
        return this._deserializer.B2d(c4mv);
    }
}
