package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class TypeWrappedSerializer extends JsonSerializer implements InterfaceC55745Rnp {
    public JsonSerializer A00;
    public AbstractC111145Jc A01;

    public TypeWrappedSerializer(JsonSerializer jsonSerializer, AbstractC111145Jc abstractC111145Jc) {
        this.A01 = abstractC111145Jc;
        this.A00 = jsonSerializer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public Class A0B() {
        return Object.class;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        this.A00.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, obj);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        this.A00.A0C(c4mk, abstractC90784Lo, this.A01, obj);
    }

    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        JsonSerializer jsonSerializerA0K = this.A00;
        if (jsonSerializerA0K instanceof InterfaceC55745Rnp) {
            jsonSerializerA0K = abstractC90784Lo.A0K(interfaceC56093Rvi, jsonSerializerA0K);
        }
        if (jsonSerializerA0K == jsonSerializerA0K) {
            return this;
        }
        AbstractC111145Jc abstractC111145Jc = this.A01;
        TypeWrappedSerializer typeWrappedSerializer = new TypeWrappedSerializer();
        typeWrappedSerializer.A01 = abstractC111145Jc;
        typeWrappedSerializer.A00 = jsonSerializerA0K;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return typeWrappedSerializer;
    }
}
