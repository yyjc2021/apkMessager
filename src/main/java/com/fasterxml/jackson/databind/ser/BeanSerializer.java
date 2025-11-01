package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import java.util.Set;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;
import p000X.QY7;

/* loaded from: classes10.dex */
public class BeanSerializer extends BeanSerializerBase {
    public static final long serialVersionUID = 29;

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public JsonSerializer A09(QY7 qy7) {
        return new UnwrappingBeanSerializer(this, qy7);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public JsonSerializer A0A(Set set) {
        return new BeanSerializer(this, set, null);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        if (this._objectIdWriter != null) {
            c4mk.A11(obj);
            A0N(c4mk, abstractC90784Lo, obj, true);
            return;
        }
        c4mk.A13(obj);
        Object obj2 = this._propertyFilterId;
        if (obj2 != null) {
            A0I(abstractC90784Lo, obj2);
            throw C0RU.createAndThrow();
        }
        A0M(c4mk, abstractC90784Lo, obj);
        c4mk.A0j();
    }

    public String toString() {
        return AbstractC50864Ofz.A14(this._handledType, "BeanSerializer for ");
    }
}
