package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.util.Map;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC52808Ptk;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C38661ln;
import p000X.C4MK;
import p000X.C4R5;
import p000X.C4UL;
import p000X.C51889PKs;
import p000X.C79333mP;
import p000X.EnumC38671lo;
import p000X.EnumC39391nP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes10.dex */
public class MapEntrySerializer extends ContainerSerializer implements InterfaceC55745Rnp {
    public static final Object A00 = EnumC38671lo.NON_EMPTY;
    public AbstractC52808Ptk _dynamicValueSerializers;
    public AbstractC38111ku _entryType;
    public JsonSerializer _keySerializer;
    public AbstractC38111ku _keyType;
    public InterfaceC56093Rvi _property;
    public boolean _suppressNulls;
    public Object _suppressableValue;
    public JsonSerializer _valueSerializer;
    public AbstractC38111ku _valueType;
    public boolean _valueTypeIsStatic;
    public AbstractC111145Jc _valueTypeSerializer;

    public MapEntrySerializer(JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2, MapEntrySerializer mapEntrySerializer, Object obj, boolean z) {
        super(Map.class, false);
        this._entryType = mapEntrySerializer._entryType;
        this._keyType = mapEntrySerializer._keyType;
        this._valueType = mapEntrySerializer._valueType;
        this._valueTypeIsStatic = mapEntrySerializer._valueTypeIsStatic;
        this._valueTypeSerializer = mapEntrySerializer._valueTypeSerializer;
        this._keySerializer = jsonSerializer;
        this._valueSerializer = jsonSerializer2;
        this._dynamicValueSerializers = C51889PKs.A00;
        this._property = mapEntrySerializer._property;
        this._suppressableValue = obj;
        this._suppressNulls = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Map.Entry entry) throws Throwable {
        JsonSerializer jsonSerializerA00;
        Class<?> cls;
        AbstractC52808Ptk abstractC52808Ptk;
        AbstractC52808Ptk abstractC52808PtkA01;
        AbstractC111145Jc abstractC111145Jc = this._valueTypeSerializer;
        Object key = entry.getKey();
        JsonSerializer jsonSerializer = key == null ? abstractC90784Lo._nullKeySerializer : this._keySerializer;
        Object value = entry.getValue();
        if (value != null) {
            jsonSerializerA00 = this._valueSerializer;
            if (jsonSerializerA00 == null && (jsonSerializerA00 = (abstractC52808Ptk = this._dynamicValueSerializers).A00((cls = value.getClass()))) == null) {
                AbstractC38111ku abstractC38111ku = this._valueType;
                if (abstractC38111ku.A0T()) {
                    AbstractC38111ku abstractC38111kuA0E = abstractC90784Lo.A0E(abstractC38111ku, cls);
                    jsonSerializerA00 = abstractC90784Lo.A0F(this._property, abstractC38111kuA0E);
                    abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA00, abstractC38111kuA0E._class);
                } else {
                    jsonSerializerA00 = abstractC90784Lo.A0L(this._property, cls);
                    abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA00, cls);
                }
                if (abstractC52808Ptk != abstractC52808PtkA01) {
                    this._dynamicValueSerializers = abstractC52808PtkA01;
                }
            }
            Object obj = this._suppressableValue;
            if (obj != null && ((obj == A00 && jsonSerializerA00.A0G(abstractC90784Lo, value)) || this._suppressableValue.equals(value))) {
                return;
            }
        } else if (this._suppressNulls) {
            return;
        } else {
            jsonSerializerA00 = abstractC90784Lo._nullValueSerializer;
        }
        jsonSerializer.A0D(c4mk, abstractC90784Lo, key);
        try {
            if (abstractC111145Jc == null) {
                jsonSerializerA00.A0D(c4mk, abstractC90784Lo, value);
            } else {
                jsonSerializerA00.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, value);
            }
        } catch (Exception e) {
            StdSerializer.A03(abstractC90784Lo, entry, AnonymousClass001.A0Z(key, "", AnonymousClass001.A0k()), e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws Throwable {
        Map.Entry entry = (Map.Entry) obj;
        c4mk.A11(entry);
        C4UL c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A06, abstractC111145Jc, entry);
        A00(c4mk, abstractC90784Lo, entry);
        abstractC111145Jc.A02(c4mk, c4ulA06);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws Throwable {
        Map.Entry entry = (Map.Entry) obj;
        c4mk.A13(entry);
        A00(c4mk, abstractC90784Lo, entry);
        c4mk.A0j();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        Class<?> cls;
        AbstractC52808Ptk abstractC52808Ptk;
        Object value = ((Map.Entry) obj).getValue();
        if (value == null) {
            return this._suppressNulls;
        }
        if (this._suppressableValue == null) {
            return false;
        }
        JsonSerializer jsonSerializerA00 = this._valueSerializer;
        if (jsonSerializerA00 == null && (jsonSerializerA00 = (abstractC52808Ptk = this._dynamicValueSerializers).A00((cls = value.getClass()))) == null) {
            try {
                jsonSerializerA00 = abstractC90784Lo.A0L(this._property, cls);
                AbstractC52808Ptk abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA00, cls);
                if (abstractC52808Ptk != abstractC52808PtkA01) {
                    this._dynamicValueSerializers = abstractC52808PtkA01;
                }
            } catch (C79333mP unused) {
                return false;
            }
        }
        Object obj2 = this._suppressableValue;
        return obj2 == A00 ? jsonSerializerA00.A0G(abstractC90784Lo, value) : obj2.equals(value);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c A[PHI: r3
      0x009c: PHI (r3v3 com.fasterxml.jackson.databind.JsonSerializer) = (r3v2 com.fasterxml.jackson.databind.JsonSerializer), (r3v6 com.fasterxml.jackson.databind.JsonSerializer) binds: [B:22:0x0040, B:24:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC55745Rnp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) throws C4R5 {
        JsonSerializer jsonSerializerA0Q;
        JsonSerializer jsonSerializerA0H;
        Object obj;
        C38661ln c38661lnAUX;
        EnumC38671lo enumC38671lo;
        AbstractC38111ku abstractC38111ku;
        AbstractC65042x3 abstractC65042x3Ayn;
        AbstractC72713Vx abstractC72713VxA02 = abstractC90784Lo._config.A02();
        Object objA07 = null;
        if (interfaceC56093Rvi != null && (abstractC65042x3Ayn = interfaceC56093Rvi.Ayn()) != null && abstractC72713VxA02 != null) {
            Object objA0h = abstractC72713VxA02.A0h(abstractC65042x3Ayn);
            jsonSerializerA0Q = objA0h != null ? abstractC90784Lo.A0Q(abstractC65042x3Ayn, objA0h) : null;
            Object objA0c = abstractC72713VxA02.A0c(abstractC65042x3Ayn);
            if (objA0c == null || (jsonSerializerA0Q = abstractC90784Lo.A0Q(abstractC65042x3Ayn, objA0c)) == null) {
            }
            jsonSerializerA0H = A0H(interfaceC56093Rvi, jsonSerializerA0Q, abstractC90784Lo);
            if (jsonSerializerA0H == null && this._valueTypeIsStatic) {
                abstractC38111ku = this._valueType;
                if (abstractC38111ku._class != Object.class) {
                    jsonSerializerA0H = abstractC90784Lo.A0F(interfaceC56093Rvi, abstractC38111ku);
                }
            }
            JsonSerializer jsonSerializerA0K = (jsonSerializerA0Q == null || (jsonSerializerA0Q = this._keySerializer) != null) ? abstractC90784Lo.A0K(interfaceC56093Rvi, jsonSerializerA0Q) : abstractC90784Lo.A0G(interfaceC56093Rvi, this._keyType);
            obj = this._suppressableValue;
            boolean zA0b = this._suppressNulls;
            if (interfaceC56093Rvi != null || (c38661lnAUX = interfaceC56093Rvi.AUX(abstractC90784Lo._config, null)) == null || (enumC38671lo = c38661lnAUX._contentInclusion) == EnumC38671lo.USE_DEFAULTS) {
                objA07 = obj;
            } else {
                int iOrdinal = enumC38671lo.ordinal();
                if (iOrdinal == 4) {
                    objA07 = JsonSerializer.A07(this._valueType);
                } else if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        objA07 = A00;
                    } else if (iOrdinal != 5) {
                        zA0b = false;
                        if (iOrdinal == 1) {
                        }
                    } else {
                        objA07 = abstractC90784Lo.A0V(c38661lnAUX._contentFilter);
                        if (objA07 != null) {
                            zA0b = abstractC90784Lo.A0b(objA07);
                        }
                    }
                } else if (this._valueType.A0A()) {
                }
                zA0b = true;
            }
            return new MapEntrySerializer(jsonSerializerA0K, jsonSerializerA0H, this, objA07, zA0b);
        }
        jsonSerializerA0Q = null;
        JsonSerializer jsonSerializerA0Q2 = this._valueSerializer;
        jsonSerializerA0H = A0H(interfaceC56093Rvi, jsonSerializerA0Q2, abstractC90784Lo);
        if (jsonSerializerA0H == null) {
            abstractC38111ku = this._valueType;
            if (abstractC38111ku._class != Object.class) {
            }
        }
        if (jsonSerializerA0Q == null) {
        }
        obj = this._suppressableValue;
        boolean zA0b2 = this._suppressNulls;
        if (interfaceC56093Rvi != null) {
            objA07 = obj;
        }
        return new MapEntrySerializer(jsonSerializerA0K, jsonSerializerA0H, this, objA07, zA0b2);
    }
}
