package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.ser.std.ToEmptyObjectSerializer;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C3M0;
import p000X.C4MK;
import p000X.EnumC38901mB;

/* loaded from: classes2.dex */
public class UnknownSerializer extends ToEmptyObjectSerializer {
    public UnknownSerializer() {
        super(Object.class, false);
    }

    private void A00(AbstractC90784Lo abstractC90784Lo, Object obj) {
        Class<?> cls = obj.getClass();
        boolean zA00 = C3M0.A00(cls);
        abstractC90784Lo.A0D(String.format(zA00 ? "No serializer found for class %s and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS). This appears to be a native image, in which case you may need to configure reflection for the class that is to be serialized" : "No serializer found for class %s and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS)", cls.getName()), this._handledType);
        throw C0RU.createAndThrow();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ToEmptyObjectSerializer, com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        if (abstractC90784Lo._config.A0I(EnumC38901mB.FAIL_ON_EMPTY_BEANS)) {
            A00(abstractC90784Lo, obj);
            throw C0RU.createAndThrow();
        }
        super.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, obj);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ToEmptyObjectSerializer, com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        if (abstractC90784Lo._config.A0I(EnumC38901mB.FAIL_ON_EMPTY_BEANS)) {
            A00(abstractC90784Lo, obj);
            throw C0RU.createAndThrow();
        }
        super.A0D(c4mk, abstractC90784Lo, obj);
    }
}
