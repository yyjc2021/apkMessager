package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.util.Iterator;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C4MK;

@JacksonStdImpl
/* loaded from: classes10.dex */
public class IterableSerializer extends AsArraySerializerBase {
    public static void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, IterableSerializer iterableSerializer, Iterable iterable) {
        JsonSerializer jsonSerializer;
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            AbstractC111145Jc abstractC111145Jc = iterableSerializer._valueTypeSerializer;
            Class<?> cls = null;
            JsonSerializer jsonSerializerA0N = null;
            do {
                Object next = it.next();
                if (next == null) {
                    abstractC90784Lo.A0W(c4mk);
                } else {
                    JsonSerializer jsonSerializer2 = iterableSerializer._elementSerializer;
                    if (jsonSerializer2 == null) {
                        Class<?> cls2 = next.getClass();
                        if (cls2 != cls) {
                            jsonSerializerA0N = abstractC90784Lo.A0N(iterableSerializer._property, cls2);
                            cls = cls2;
                        }
                        jsonSerializer = jsonSerializerA0N;
                    } else {
                        jsonSerializer = jsonSerializerA0N;
                        jsonSerializerA0N = jsonSerializer2;
                    }
                    if (abstractC111145Jc == null) {
                        jsonSerializerA0N.A0D(c4mk, abstractC90784Lo, next);
                    } else {
                        jsonSerializerA0N.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, next);
                    }
                    jsonSerializerA0N = jsonSerializer;
                }
            } while (it.hasNext());
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Iterable iterable = (Iterable) obj;
        Boolean bool = this._unwrapSingle;
        if (((bool == null && JsonSerializer.A08(abstractC90784Lo)) || bool == Boolean.TRUE) && iterable != null) {
            Iterator it = iterable.iterator();
            if (it.hasNext()) {
                it.next();
                if (!it.hasNext()) {
                    A00(c4mk, abstractC90784Lo, this, iterable);
                    return;
                }
            }
        }
        c4mk.A12(iterable);
        A00(c4mk, abstractC90784Lo, this, iterable);
        c4mk.A0i();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return !((Iterable) obj).iterator().hasNext();
    }
}
