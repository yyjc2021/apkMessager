package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase;
import java.util.Iterator;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC52808Ptk;
import p000X.AbstractC90784Lo;
import p000X.C4MK;

@JacksonStdImpl
/* loaded from: classes10.dex */
public class IteratorSerializer extends AsArraySerializerBase {
    public static void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, IteratorSerializer iteratorSerializer, Iterator it) {
        AbstractC52808Ptk abstractC52808PtkA01;
        if (it.hasNext()) {
            JsonSerializer jsonSerializer = iteratorSerializer._elementSerializer;
            if (jsonSerializer != null) {
                AbstractC111145Jc abstractC111145Jc = iteratorSerializer._valueTypeSerializer;
                do {
                    Object next = it.next();
                    if (next == null) {
                        abstractC90784Lo.A0W(c4mk);
                    } else if (abstractC111145Jc == null) {
                        jsonSerializer.A0D(c4mk, abstractC90784Lo, next);
                    } else {
                        jsonSerializer.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, next);
                    }
                } while (it.hasNext());
                return;
            }
            AbstractC111145Jc abstractC111145Jc2 = iteratorSerializer._valueTypeSerializer;
            AbstractC52808Ptk abstractC52808Ptk = iteratorSerializer._dynamicSerializers;
            do {
                Object next2 = it.next();
                if (next2 == null) {
                    abstractC90784Lo.A0W(c4mk);
                } else {
                    Class<?> cls = next2.getClass();
                    JsonSerializer jsonSerializerA00 = abstractC52808Ptk.A00(cls);
                    if (jsonSerializerA00 == null) {
                        AbstractC38111ku abstractC38111ku = iteratorSerializer._elementType;
                        if (abstractC38111ku.A0T()) {
                            AbstractC38111ku abstractC38111kuA0E = abstractC90784Lo.A0E(abstractC38111ku, cls);
                            jsonSerializerA00 = abstractC90784Lo.A0F(iteratorSerializer._property, abstractC38111kuA0E);
                            abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA00, abstractC38111kuA0E._class);
                        } else {
                            jsonSerializerA00 = abstractC90784Lo.A0L(iteratorSerializer._property, cls);
                            abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA00, cls);
                        }
                        if (abstractC52808Ptk != abstractC52808PtkA01) {
                            iteratorSerializer._dynamicSerializers = abstractC52808PtkA01;
                        }
                        abstractC52808Ptk = iteratorSerializer._dynamicSerializers;
                    }
                    if (abstractC111145Jc2 == null) {
                        jsonSerializerA00.A0D(c4mk, abstractC90784Lo, next2);
                    } else {
                        jsonSerializerA00.A0C(c4mk, abstractC90784Lo, abstractC111145Jc2, next2);
                    }
                }
            } while (it.hasNext());
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Iterator it = (Iterator) obj;
        c4mk.A12(it);
        A00(c4mk, abstractC90784Lo, this, it);
        c4mk.A0i();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return !((Iterator) obj).hasNext();
    }
}
