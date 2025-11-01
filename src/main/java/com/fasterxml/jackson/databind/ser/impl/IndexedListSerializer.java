package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.util.List;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC52808Ptk;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;

@JacksonStdImpl
/* loaded from: classes10.dex */
public final class IndexedListSerializer extends AsArraySerializerBase {
    public static final long serialVersionUID = 1;

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00ce: INVOKE (r9v0 ?? I:X.4Lo), (r11v0 ?? I:java.lang.Object), (r0v0 ?? I:java.lang.Throwable), (r5 I:int) STATIC call: com.fasterxml.jackson.databind.ser.std.StdSerializer.A04(X.4Lo, java.lang.Object, java.lang.Throwable, int):void A[MD:(X.4Lo, java.lang.Object, java.lang.Throwable, int):void throws java.lang.Throwable (m)], block:B:139:0x00ce */
    public static void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, IndexedListSerializer indexedListSerializer, List list) throws Throwable {
        int iA04;
        AbstractC52808Ptk abstractC52808PtkA01;
        AbstractC52808Ptk abstractC52808PtkA012;
        JsonSerializer jsonSerializer = indexedListSerializer._elementSerializer;
        try {
            if (jsonSerializer != null) {
                int size = list.size();
                if (size != 0) {
                    AbstractC111145Jc abstractC111145Jc = indexedListSerializer._valueTypeSerializer;
                    for (int i = 0; i < size; i++) {
                        Object obj = list.get(i);
                        if (obj == null) {
                            abstractC90784Lo.A0W(c4mk);
                        } else if (abstractC111145Jc == null) {
                            jsonSerializer.A0D(c4mk, abstractC90784Lo, obj);
                        } else {
                            jsonSerializer.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, obj);
                        }
                    }
                    return;
                }
                return;
            }
            if (indexedListSerializer._valueTypeSerializer == null) {
                int size2 = list.size();
                if (size2 != 0) {
                    AbstractC52808Ptk abstractC52808Ptk = indexedListSerializer._dynamicSerializers;
                    for (int i2 = 0; i2 < size2; i2++) {
                        Object obj2 = list.get(i2);
                        if (obj2 == null) {
                            abstractC90784Lo.A0W(c4mk);
                        } else {
                            Class<?> cls = obj2.getClass();
                            JsonSerializer jsonSerializerA00 = abstractC52808Ptk.A00(cls);
                            if (jsonSerializerA00 == null) {
                                AbstractC38111ku abstractC38111ku = indexedListSerializer._elementType;
                                if (abstractC38111ku.A0T()) {
                                    AbstractC38111ku abstractC38111kuA0E = abstractC90784Lo.A0E(abstractC38111ku, cls);
                                    jsonSerializerA00 = abstractC90784Lo.A0F(indexedListSerializer._property, abstractC38111kuA0E);
                                    abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA00, abstractC38111kuA0E._class);
                                    if (abstractC52808Ptk != abstractC52808PtkA01) {
                                        indexedListSerializer._dynamicSerializers = abstractC52808PtkA01;
                                    }
                                    abstractC52808Ptk = indexedListSerializer._dynamicSerializers;
                                } else {
                                    jsonSerializerA00 = abstractC90784Lo.A0L(indexedListSerializer._property, cls);
                                    abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA00, cls);
                                    if (abstractC52808Ptk != abstractC52808PtkA01) {
                                        indexedListSerializer._dynamicSerializers = abstractC52808PtkA01;
                                    }
                                    abstractC52808Ptk = indexedListSerializer._dynamicSerializers;
                                }
                            }
                            jsonSerializerA00.A0D(c4mk, abstractC90784Lo, obj2);
                        }
                    }
                    return;
                }
                return;
            }
            int size3 = list.size();
            if (size3 != 0) {
                AbstractC111145Jc abstractC111145Jc2 = indexedListSerializer._valueTypeSerializer;
                AbstractC52808Ptk abstractC52808Ptk2 = indexedListSerializer._dynamicSerializers;
                for (int i3 = 0; i3 < size3; i3++) {
                    Object obj3 = list.get(i3);
                    if (obj3 == null) {
                        abstractC90784Lo.A0W(c4mk);
                    } else {
                        Class<?> cls2 = obj3.getClass();
                        JsonSerializer jsonSerializerA002 = abstractC52808Ptk2.A00(cls2);
                        if (jsonSerializerA002 == null) {
                            AbstractC38111ku abstractC38111ku2 = indexedListSerializer._elementType;
                            if (abstractC38111ku2.A0T()) {
                                AbstractC38111ku abstractC38111kuA0E2 = abstractC90784Lo.A0E(abstractC38111ku2, cls2);
                                jsonSerializerA002 = abstractC90784Lo.A0F(indexedListSerializer._property, abstractC38111kuA0E2);
                                abstractC52808PtkA012 = abstractC52808Ptk2.A01(jsonSerializerA002, abstractC38111kuA0E2._class);
                                if (abstractC52808Ptk2 != abstractC52808PtkA012) {
                                    indexedListSerializer._dynamicSerializers = abstractC52808PtkA012;
                                }
                                abstractC52808Ptk2 = indexedListSerializer._dynamicSerializers;
                            } else {
                                jsonSerializerA002 = abstractC90784Lo.A0L(indexedListSerializer._property, cls2);
                                abstractC52808PtkA012 = abstractC52808Ptk2.A01(jsonSerializerA002, cls2);
                                if (abstractC52808Ptk2 != abstractC52808PtkA012) {
                                    indexedListSerializer._dynamicSerializers = abstractC52808PtkA012;
                                }
                                abstractC52808Ptk2 = indexedListSerializer._dynamicSerializers;
                            }
                        }
                        jsonSerializerA002.A0C(c4mk, abstractC90784Lo, abstractC111145Jc2, obj3);
                    }
                }
            }
        } catch (Exception e) {
            StdSerializer.A04(abstractC90784Lo, list, e, iA04);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws Throwable {
        Boolean bool;
        List list = (List) obj;
        int size = list.size();
        if (size == 1 && (((bool = this._unwrapSingle) == null && JsonSerializer.A08(abstractC90784Lo)) || bool == Boolean.TRUE)) {
            A00(c4mk, abstractC90784Lo, this, list);
            return;
        }
        c4mk.A14(list, size);
        A00(c4mk, abstractC90784Lo, this, list);
        c4mk.A0i();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return ((List) obj).isEmpty();
    }
}
