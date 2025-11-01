package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.util.Collection;
import java.util.Iterator;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC52808Ptk;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;

/* loaded from: classes10.dex */
public class CollectionSerializer extends AsArraySerializerBase {
    public static final long serialVersionUID = 1;

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0095: INVOKE (r9v0 ?? I:X.4Lo), (r11v0 ?? I:java.lang.Object), (r0v0 ?? I:java.lang.Throwable), (r4 I:int) STATIC call: com.fasterxml.jackson.databind.ser.std.StdSerializer.A04(X.4Lo, java.lang.Object, java.lang.Throwable, int):void A[MD:(X.4Lo, java.lang.Object, java.lang.Throwable, int):void throws java.lang.Throwable (m)], block:B:91:0x0095 */
    public static void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, CollectionSerializer collectionSerializer, Collection collection) throws Throwable {
        int iA04;
        AbstractC52808Ptk abstractC52808PtkA01;
        c4mk.A11(collection);
        JsonSerializer jsonSerializer = collectionSerializer._elementSerializer;
        try {
            if (jsonSerializer != null) {
                Iterator it = collection.iterator();
                if (it.hasNext()) {
                    AbstractC111145Jc abstractC111145Jc = collectionSerializer._valueTypeSerializer;
                    int i = 0;
                    do {
                        Object next = it.next();
                        if (next == null) {
                            abstractC90784Lo.A0W(c4mk);
                        } else if (abstractC111145Jc == null) {
                            jsonSerializer.A0D(c4mk, abstractC90784Lo, next);
                        } else {
                            jsonSerializer.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, next);
                        }
                        i++;
                    } while (it.hasNext());
                    return;
                }
                return;
            }
            Iterator it2 = collection.iterator();
            if (it2.hasNext()) {
                AbstractC52808Ptk abstractC52808Ptk = collectionSerializer._dynamicSerializers;
                AbstractC111145Jc abstractC111145Jc2 = collectionSerializer._valueTypeSerializer;
                int i2 = 0;
                do {
                    Object next2 = it2.next();
                    if (next2 == null) {
                        abstractC90784Lo.A0W(c4mk);
                    } else {
                        Class<?> cls = next2.getClass();
                        JsonSerializer jsonSerializerA00 = abstractC52808Ptk.A00(cls);
                        if (jsonSerializerA00 == null) {
                            AbstractC38111ku abstractC38111ku = collectionSerializer._elementType;
                            if (abstractC38111ku.A0T()) {
                                AbstractC38111ku abstractC38111kuA0E = abstractC90784Lo.A0E(abstractC38111ku, cls);
                                jsonSerializerA00 = abstractC90784Lo.A0F(collectionSerializer._property, abstractC38111kuA0E);
                                abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA00, abstractC38111kuA0E._class);
                                if (abstractC52808Ptk != abstractC52808PtkA01) {
                                    collectionSerializer._dynamicSerializers = abstractC52808PtkA01;
                                }
                                abstractC52808Ptk = collectionSerializer._dynamicSerializers;
                            } else {
                                jsonSerializerA00 = abstractC90784Lo.A0L(collectionSerializer._property, cls);
                                abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA00, cls);
                                if (abstractC52808Ptk != abstractC52808PtkA01) {
                                    collectionSerializer._dynamicSerializers = abstractC52808PtkA01;
                                }
                                abstractC52808Ptk = collectionSerializer._dynamicSerializers;
                            }
                        }
                        if (abstractC111145Jc2 == null) {
                            jsonSerializerA00.A0D(c4mk, abstractC90784Lo, next2);
                        } else {
                            jsonSerializerA00.A0C(c4mk, abstractC90784Lo, abstractC111145Jc2, next2);
                        }
                    }
                    i2++;
                } while (it2.hasNext());
            }
        } catch (Exception e) {
            StdSerializer.A04(abstractC90784Lo, collection, e, iA04);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws Throwable {
        Boolean bool;
        Collection collection = (Collection) obj;
        int size = collection.size();
        if (size == 1 && (((bool = this._unwrapSingle) == null && JsonSerializer.A08(abstractC90784Lo)) || bool == Boolean.TRUE)) {
            A00(c4mk, abstractC90784Lo, this, collection);
            return;
        }
        c4mk.A14(collection, size);
        A00(c4mk, abstractC90784Lo, this, collection);
        c4mk.A0i();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return ((Collection) obj).isEmpty();
    }
}
