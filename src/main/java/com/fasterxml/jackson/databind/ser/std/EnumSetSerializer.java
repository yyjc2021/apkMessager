package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.util.AbstractCollection;
import java.util.EnumSet;
import java.util.Iterator;
import p000X.AbstractC90784Lo;
import p000X.C4MK;

/* loaded from: classes10.dex */
public class EnumSetSerializer extends AsArraySerializerBase {
    public static void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, EnumSetSerializer enumSetSerializer, EnumSet enumSet) {
        JsonSerializer jsonSerializerA0L = enumSetSerializer._elementSerializer;
        Iterator it = enumSet.iterator();
        while (it.hasNext()) {
            Enum r2 = (Enum) it.next();
            if (jsonSerializerA0L == null) {
                jsonSerializerA0L = abstractC90784Lo.A0L(enumSetSerializer._property, r2.getDeclaringClass());
            }
            jsonSerializerA0L.A0D(c4mk, abstractC90784Lo, r2);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Boolean bool;
        EnumSet enumSet = (EnumSet) obj;
        int size = enumSet.size();
        if (size == 1 && (((bool = this._unwrapSingle) == null && JsonSerializer.A08(abstractC90784Lo)) || bool == Boolean.TRUE)) {
            A00(c4mk, abstractC90784Lo, this, enumSet);
            return;
        }
        c4mk.A14(enumSet, size);
        A00(c4mk, abstractC90784Lo, this, enumSet);
        c4mk.A0i();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return ((AbstractCollection) obj).isEmpty();
    }
}
