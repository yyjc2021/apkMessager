package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC52808Ptk;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;
import p000X.InterfaceC55745Rnp;

@JacksonStdImpl
/* loaded from: classes10.dex */
public class ObjectArraySerializer extends ArraySerializerBase implements InterfaceC55745Rnp {
    public AbstractC52808Ptk _dynamicSerializers;
    public JsonSerializer _elementSerializer;
    public AbstractC38111ku _elementType;
    public boolean _staticTyping;
    public AbstractC111145Jc _valueTypeSerializer;

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0098: INVOKE (r9v0 ?? I:X.4Lo), (r4 I:java.lang.Object), (r0 I:java.lang.Throwable), (r5 I:int) STATIC call: com.fasterxml.jackson.databind.ser.std.StdSerializer.A04(X.4Lo, java.lang.Object, java.lang.Throwable, int):void A[MD:(X.4Lo, java.lang.Object, java.lang.Throwable, int):void throws java.lang.Throwable (m)], block:B:110:0x0098 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0098: INVOKE (r9v0 ?? I:X.4Lo), (r4v0 ?? I:java.lang.Object), (r0v0 ?? I:java.lang.Throwable), (r5 I:int) STATIC call: com.fasterxml.jackson.databind.ser.std.StdSerializer.A04(X.4Lo, java.lang.Object, java.lang.Throwable, int):void A[MD:(X.4Lo, java.lang.Object, java.lang.Throwable, int):void throws java.lang.Throwable (m)], block:B:110:0x0098 */
    public static void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, ObjectArraySerializer objectArraySerializer, Object[] objArr) throws Throwable {
        Object objA04;
        int iA04;
        AbstractC52808Ptk abstractC52808PtkA01;
        AbstractC52808Ptk abstractC52808PtkA012;
        int length = objArr.length;
        if (length != 0) {
            JsonSerializer jsonSerializer = objectArraySerializer._elementSerializer;
            try {
                if (jsonSerializer != null) {
                    AbstractC111145Jc abstractC111145Jc = objectArraySerializer._valueTypeSerializer;
                    int i = 0;
                    do {
                        Object obj = objArr[i];
                        if (obj == null) {
                            abstractC90784Lo.A0W(c4mk);
                        } else if (abstractC111145Jc == null) {
                            jsonSerializer.A0D(c4mk, abstractC90784Lo, obj);
                        } else {
                            jsonSerializer.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, obj);
                        }
                        i++;
                    } while (i < length);
                    return;
                }
                AbstractC111145Jc abstractC111145Jc2 = objectArraySerializer._valueTypeSerializer;
                int i2 = 0;
                if (abstractC111145Jc2 != null) {
                    AbstractC52808Ptk abstractC52808Ptk = objectArraySerializer._dynamicSerializers;
                    do {
                        Object obj2 = objArr[i2];
                        if (obj2 == null) {
                            abstractC90784Lo.A0W(c4mk);
                        } else {
                            Class<?> cls = obj2.getClass();
                            JsonSerializer jsonSerializerA00 = abstractC52808Ptk.A00(cls);
                            if (jsonSerializerA00 == null && abstractC52808Ptk != (abstractC52808PtkA012 = abstractC52808Ptk.A01((jsonSerializerA00 = abstractC90784Lo.A0L(objectArraySerializer._property, cls)), cls))) {
                                objectArraySerializer._dynamicSerializers = abstractC52808PtkA012;
                            }
                            jsonSerializerA00.A0C(c4mk, abstractC90784Lo, abstractC111145Jc2, obj2);
                        }
                        i2++;
                    } while (i2 < length);
                    return;
                }
                AbstractC52808Ptk abstractC52808Ptk2 = objectArraySerializer._dynamicSerializers;
                do {
                    Object obj3 = objArr[i2];
                    if (obj3 == null) {
                        abstractC90784Lo.A0W(c4mk);
                    } else {
                        Class<?> cls2 = obj3.getClass();
                        JsonSerializer jsonSerializerA002 = abstractC52808Ptk2.A00(cls2);
                        if (jsonSerializerA002 == null) {
                            AbstractC38111ku abstractC38111ku = objectArraySerializer._elementType;
                            if (abstractC38111ku.A0T()) {
                                AbstractC38111ku abstractC38111kuA0E = abstractC90784Lo.A0E(abstractC38111ku, cls2);
                                jsonSerializerA002 = abstractC90784Lo.A0F(objectArraySerializer._property, abstractC38111kuA0E);
                                abstractC52808PtkA01 = abstractC52808Ptk2.A01(jsonSerializerA002, abstractC38111kuA0E._class);
                                if (abstractC52808Ptk2 != abstractC52808PtkA01) {
                                    objectArraySerializer._dynamicSerializers = abstractC52808PtkA01;
                                }
                            } else {
                                jsonSerializerA002 = abstractC90784Lo.A0L(objectArraySerializer._property, cls2);
                                abstractC52808PtkA01 = abstractC52808Ptk2.A01(jsonSerializerA002, cls2);
                                if (abstractC52808Ptk2 != abstractC52808PtkA01) {
                                    objectArraySerializer._dynamicSerializers = abstractC52808PtkA01;
                                }
                            }
                        }
                        jsonSerializerA002.A0D(c4mk, abstractC90784Lo, obj3);
                    }
                    i2++;
                } while (i2 < length);
            } catch (Exception e) {
                StdSerializer.A04(abstractC90784Lo, objA04, e, iA04);
                throw C0RU.createAndThrow();
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws Throwable {
        Boolean bool;
        Object[] objArr = (Object[]) obj;
        int length = objArr.length;
        if (length == 1 && (((bool = this._unwrapSingle) == null && JsonSerializer.A08(abstractC90784Lo)) || bool == Boolean.TRUE)) {
            A00(c4mk, abstractC90784Lo, this, objArr);
            return;
        }
        c4mk.A14(objArr, length);
        A00(c4mk, abstractC90784Lo, this, objArr);
        c4mk.A0i();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return ((Object[]) obj).length == 0;
    }
}
