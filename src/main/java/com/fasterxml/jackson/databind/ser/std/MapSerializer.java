package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC51869P7k;
import p000X.AbstractC52808Ptk;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass583;
import p000X.AnonymousClass588;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C38101kt;
import p000X.C38661ln;
import p000X.C38791m0;
import p000X.C38801m1;
import p000X.C38991mN;
import p000X.C4MK;
import p000X.C4R5;
import p000X.C4UL;
import p000X.C51889PKs;
import p000X.C54707RJm;
import p000X.EnumC38671lo;
import p000X.EnumC38901mB;
import p000X.EnumC39391nP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes10.dex */
public class MapSerializer extends ContainerSerializer implements InterfaceC55745Rnp {
    public static final long serialVersionUID = 1;
    public AbstractC52808Ptk _dynamicValueSerializers;
    public Object _filterId;
    public Set _ignoredEntries;
    public Set _includedEntries;
    public C54707RJm _inclusionChecker;
    public JsonSerializer _keySerializer;
    public AbstractC38111ku _keyType;
    public InterfaceC56093Rvi _property;
    public boolean _sortKeys;
    public boolean _suppressNulls;
    public Object _suppressableValue;
    public JsonSerializer _valueSerializer;
    public AbstractC38111ku _valueType;
    public boolean _valueTypeIsStatic;
    public AbstractC111145Jc _valueTypeSerializer;
    public static final AbstractC38111ku A01 = C38101kt.A05;
    public static final Object A00 = EnumC38671lo.NON_EMPTY;

    public MapSerializer(AbstractC111145Jc abstractC111145Jc, MapSerializer mapSerializer, Object obj, boolean z) {
        super(Map.class, false);
        this._ignoredEntries = mapSerializer._ignoredEntries;
        this._includedEntries = mapSerializer._includedEntries;
        this._keyType = mapSerializer._keyType;
        this._valueType = mapSerializer._valueType;
        this._valueTypeIsStatic = mapSerializer._valueTypeIsStatic;
        this._valueTypeSerializer = abstractC111145Jc;
        this._keySerializer = mapSerializer._keySerializer;
        this._valueSerializer = mapSerializer._valueSerializer;
        this._dynamicValueSerializers = mapSerializer._dynamicValueSerializers;
        this._property = mapSerializer._property;
        this._filterId = mapSerializer._filterId;
        this._sortKeys = mapSerializer._sortKeys;
        this._suppressableValue = obj;
        this._suppressNulls = z;
        this._inclusionChecker = mapSerializer._inclusionChecker;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private final JsonSerializer A00(AbstractC90784Lo abstractC90784Lo, Object obj) {
        AbstractC52808Ptk abstractC52808PtkA01;
        Class<?> cls = obj.getClass();
        AbstractC52808Ptk abstractC52808Ptk = this._dynamicValueSerializers;
        JsonSerializer jsonSerializerA00 = abstractC52808Ptk.A00(cls);
        if (jsonSerializerA00 == null) {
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
        return jsonSerializerA00;
    }

    public static MapSerializer A01(AbstractC38111ku abstractC38111ku, JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2, AbstractC111145Jc abstractC111145Jc, Object obj, Set set, Set set2, boolean z) {
        AbstractC38111ku abstractC38111kuA0C;
        AbstractC38111ku abstractC38111kuA0B;
        if (abstractC38111ku == null) {
            abstractC38111kuA0C = A01;
            abstractC38111kuA0B = abstractC38111kuA0C;
        } else {
            abstractC38111kuA0C = abstractC38111ku.A0C();
            abstractC38111kuA0B = abstractC38111ku._class == Properties.class ? C38101kt.A05 : abstractC38111ku.A0B();
        }
        boolean z2 = false;
        if (z) {
            z2 = true;
            if (abstractC38111kuA0B._class == Object.class) {
                z2 = false;
            }
        } else if (abstractC38111kuA0B != null && Modifier.isFinal(abstractC38111kuA0B._class.getModifiers())) {
            z2 = true;
        }
        MapSerializer mapSerializer = new MapSerializer(Map.class, false);
        if (set == null || set.isEmpty()) {
            set = null;
        }
        mapSerializer._ignoredEntries = set;
        mapSerializer._includedEntries = set2;
        mapSerializer._keyType = abstractC38111kuA0C;
        mapSerializer._valueType = abstractC38111kuA0B;
        mapSerializer._valueTypeIsStatic = z2;
        mapSerializer._valueTypeSerializer = abstractC111145Jc;
        mapSerializer._keySerializer = jsonSerializer;
        mapSerializer._valueSerializer = jsonSerializer2;
        mapSerializer._dynamicValueSerializers = C51889PKs.A00;
        mapSerializer._property = null;
        mapSerializer._filterId = null;
        mapSerializer._sortKeys = false;
        mapSerializer._suppressableValue = null;
        mapSerializer._suppressNulls = false;
        mapSerializer._inclusionChecker = AnonymousClass583.A00(set, set2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (obj == null || mapSerializer._filterId == obj) {
            return mapSerializer;
        }
        C38991mN.A0G(MapSerializer.class, mapSerializer, "withFilterId");
        return new MapSerializer(mapSerializer, obj, mapSerializer._sortKeys);
    }

    private void A05(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj, Map map) throws Throwable {
        JsonSerializer jsonSerializer;
        JsonSerializer jsonSerializerA00;
        boolean zEquals;
        boolean zA1W = C18O.A1W(A00, obj);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            if (key == null) {
                jsonSerializer = abstractC90784Lo._nullKeySerializer;
            } else {
                C54707RJm c54707RJm = this._inclusionChecker;
                if (c54707RJm == null || !c54707RJm.A00(key)) {
                    jsonSerializer = this._keySerializer;
                }
            }
            Object value = entryA13.getValue();
            if (value != null) {
                jsonSerializerA00 = this._valueSerializer;
                if (jsonSerializerA00 == null) {
                    jsonSerializerA00 = A00(abstractC90784Lo, value);
                }
                if (zA1W) {
                    zEquals = jsonSerializerA00.A0G(abstractC90784Lo, value);
                } else if (obj != null) {
                    zEquals = obj.equals(value);
                } else {
                    jsonSerializer.A0D(c4mk, abstractC90784Lo, key);
                    jsonSerializerA00.A0C(c4mk, abstractC90784Lo, this._valueTypeSerializer, value);
                }
                if (zEquals) {
                    continue;
                } else {
                    jsonSerializer.A0D(c4mk, abstractC90784Lo, key);
                    jsonSerializerA00.A0C(c4mk, abstractC90784Lo, this._valueTypeSerializer, value);
                }
            } else if (this._suppressNulls) {
                continue;
            } else {
                jsonSerializerA00 = abstractC90784Lo._nullValueSerializer;
                jsonSerializer.A0D(c4mk, abstractC90784Lo, key);
                try {
                    jsonSerializerA00.A0C(c4mk, abstractC90784Lo, this._valueTypeSerializer, value);
                } catch (Exception e) {
                    StdSerializer.A03(abstractC90784Lo, map, String.valueOf(key), e);
                    throw C0RU.createAndThrow();
                }
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws Throwable {
        Map map = (Map) obj;
        c4mk.A11(map);
        C4UL c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A06, abstractC111145Jc, map);
        A0L(c4mk, abstractC90784Lo, map);
        abstractC111145Jc.A02(c4mk, c4ulA06);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws Throwable {
        Map map = (Map) obj;
        c4mk.A13(map);
        A0L(c4mk, abstractC90784Lo, map);
        c4mk.A0j();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        boolean zEquals;
        Map map = (Map) obj;
        if (map.isEmpty()) {
            return true;
        }
        Object obj2 = this._suppressableValue;
        if (obj2 == null && !this._suppressNulls) {
            return false;
        }
        JsonSerializer jsonSerializer = this._valueSerializer;
        boolean zA1W = C18O.A1W(A00, obj2);
        Iterator itA0u = C18O.A0u(map);
        if (jsonSerializer != null) {
            while (itA0u.hasNext()) {
                Object next = itA0u.next();
                if (next != null) {
                    if (zA1W) {
                        zEquals = jsonSerializer.A0G(abstractC90784Lo, next);
                    } else {
                        if (obj2 == null) {
                            return false;
                        }
                        zEquals = obj2.equals(map);
                    }
                    if (!zEquals) {
                        return false;
                    }
                } else if (!this._suppressNulls) {
                    return false;
                }
            }
            return true;
        }
        while (itA0u.hasNext()) {
            Object next2 = itA0u.next();
            if (next2 != null) {
                try {
                    JsonSerializer jsonSerializerA00 = A00(abstractC90784Lo, next2);
                    if (zA1W) {
                        if (!jsonSerializerA00.A0G(abstractC90784Lo, next2)) {
                            return false;
                        }
                    } else if (obj2 == null || !obj2.equals(map)) {
                        return false;
                    }
                } catch (AbstractC51869P7k unused) {
                    return false;
                }
            } else if (!this._suppressNulls) {
                return false;
            }
        }
        return true;
    }

    public void A0K(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Map map) throws Throwable {
        Object obj = null;
        if (this._valueTypeSerializer != null) {
            A05(c4mk, abstractC90784Lo, null, map);
            return;
        }
        JsonSerializer jsonSerializer = this._keySerializer;
        try {
            Iterator itA12 = AnonymousClass001.A12(map);
            Object key = null;
            while (itA12.hasNext()) {
                try {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object value = entryA13.getValue();
                    key = entryA13.getKey();
                    if (key == null) {
                        abstractC90784Lo._nullKeySerializer.A0D(c4mk, abstractC90784Lo, null);
                    } else {
                        C54707RJm c54707RJm = this._inclusionChecker;
                        if (c54707RJm == null || !c54707RJm.A00(key)) {
                            jsonSerializer.A0D(c4mk, abstractC90784Lo, key);
                        }
                    }
                    if (value == null) {
                        abstractC90784Lo.A0W(c4mk);
                    } else {
                        JsonSerializer jsonSerializerA00 = this._valueSerializer;
                        if (jsonSerializerA00 == null) {
                            jsonSerializerA00 = A00(abstractC90784Lo, value);
                        }
                        jsonSerializerA00.A0D(c4mk, abstractC90784Lo, value);
                    }
                } catch (Exception e) {
                    e = e;
                    obj = key;
                    StdSerializer.A03(abstractC90784Lo, map, String.valueOf(obj), e);
                    throw C0RU.createAndThrow();
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0078 A[PHI: r11
      0x0078: PHI (r11v2 java.util.Map) = (r11v0 java.util.Map), (r11v1 java.util.Map), (r11v0 java.util.Map) binds: [B:9:0x0016, B:37:0x0077, B:7:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0L(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Map map) throws Throwable {
        TreeMap treeMap;
        Iterator itA12;
        JsonSerializer jsonSerializerA00;
        boolean zEquals;
        Object obj;
        JsonSerializer jsonSerializer;
        JsonSerializer jsonSerializerA002;
        boolean zEquals2;
        if (map.isEmpty()) {
            return;
        }
        if (!this._sortKeys) {
            if (abstractC90784Lo._config.A0I(EnumC38901mB.ORDER_MAP_ENTRIES_BY_KEYS)) {
                if (map instanceof SortedMap) {
                    obj = this._filterId;
                    if (obj == null) {
                        A0I(abstractC90784Lo, obj);
                    } else {
                        Object obj2 = this._suppressableValue;
                        try {
                            if (obj2 == null && !this._suppressNulls) {
                                JsonSerializer jsonSerializer2 = this._valueSerializer;
                                if (jsonSerializer2 == null) {
                                    A0K(c4mk, abstractC90784Lo, map);
                                    return;
                                }
                                JsonSerializer jsonSerializer3 = this._keySerializer;
                                AbstractC111145Jc abstractC111145Jc = this._valueTypeSerializer;
                                Iterator itA122 = AnonymousClass001.A12(map);
                                while (itA122.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA122);
                                    Object key = entryA13.getKey();
                                    C54707RJm c54707RJm = this._inclusionChecker;
                                    if (c54707RJm == null || !c54707RJm.A00(key)) {
                                        if (key == null) {
                                            abstractC90784Lo._nullKeySerializer.A0D(c4mk, abstractC90784Lo, null);
                                        } else {
                                            jsonSerializer3.A0D(c4mk, abstractC90784Lo, key);
                                        }
                                        Object value = entryA13.getValue();
                                        if (value == null) {
                                            abstractC90784Lo.A0W(c4mk);
                                        } else if (abstractC111145Jc == null) {
                                            jsonSerializer2.A0D(c4mk, abstractC90784Lo, value);
                                        } else {
                                            jsonSerializer2.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, value);
                                        }
                                    }
                                }
                                return;
                            }
                            if (this._valueTypeSerializer != null) {
                                A05(c4mk, abstractC90784Lo, obj2, map);
                                return;
                            }
                            boolean zA1W = C18O.A1W(A00, obj2);
                            Iterator itA123 = AnonymousClass001.A12(map);
                            while (itA123.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(itA123);
                                Object key2 = entryA132.getKey();
                                if (key2 == null) {
                                    jsonSerializer = abstractC90784Lo._nullKeySerializer;
                                } else {
                                    C54707RJm c54707RJm2 = this._inclusionChecker;
                                    if (c54707RJm2 == null || !c54707RJm2.A00(key2)) {
                                        jsonSerializer = this._keySerializer;
                                    }
                                }
                                Object value2 = entryA132.getValue();
                                if (value2 != null) {
                                    jsonSerializerA002 = this._valueSerializer;
                                    if (jsonSerializerA002 == null) {
                                        jsonSerializerA002 = A00(abstractC90784Lo, value2);
                                    }
                                    if (zA1W) {
                                        zEquals2 = jsonSerializerA002.A0G(abstractC90784Lo, value2);
                                    } else if (obj2 != null) {
                                        zEquals2 = obj2.equals(value2);
                                    } else {
                                        jsonSerializer.A0D(c4mk, abstractC90784Lo, key2);
                                        jsonSerializerA002.A0D(c4mk, abstractC90784Lo, value2);
                                    }
                                    if (!zEquals2) {
                                        jsonSerializer.A0D(c4mk, abstractC90784Lo, key2);
                                        jsonSerializerA002.A0D(c4mk, abstractC90784Lo, value2);
                                    }
                                } else if (!this._suppressNulls) {
                                    jsonSerializerA002 = abstractC90784Lo._nullValueSerializer;
                                    jsonSerializer.A0D(c4mk, abstractC90784Lo, key2);
                                    jsonSerializerA002.A0D(c4mk, abstractC90784Lo, value2);
                                }
                            }
                            return;
                        } catch (Exception e) {
                            StdSerializer.A03(abstractC90784Lo, map, String.valueOf(itA12), e);
                        }
                    }
                } else {
                    if ((map instanceof HashMap) && map.containsKey(null)) {
                        treeMap = new TreeMap();
                        itA12 = AnonymousClass001.A12(map);
                        while (itA12.hasNext()) {
                            Map.Entry entryA133 = AnonymousClass001.A13(itA12);
                            Object key3 = entryA133.getKey();
                            Object value3 = entryA133.getValue();
                            if (key3 == null) {
                                JsonSerializer jsonSerializer4 = abstractC90784Lo._nullKeySerializer;
                                if (value3 != null) {
                                    jsonSerializerA00 = this._valueSerializer;
                                    if (jsonSerializerA00 == null) {
                                        jsonSerializerA00 = A00(abstractC90784Lo, value3);
                                    }
                                    Object obj3 = this._suppressableValue;
                                    if (obj3 == A00) {
                                        zEquals = jsonSerializerA00.A0G(abstractC90784Lo, value3);
                                    } else {
                                        if (obj3 != null) {
                                            zEquals = obj3.equals(value3);
                                        }
                                        jsonSerializer4.A0D(c4mk, abstractC90784Lo, null);
                                        jsonSerializerA00.A0D(c4mk, abstractC90784Lo, value3);
                                    }
                                    if (zEquals) {
                                        continue;
                                    } else {
                                        jsonSerializer4.A0D(c4mk, abstractC90784Lo, null);
                                        jsonSerializerA00.A0D(c4mk, abstractC90784Lo, value3);
                                    }
                                } else if (this._suppressNulls) {
                                    continue;
                                } else {
                                    jsonSerializerA00 = abstractC90784Lo._nullValueSerializer;
                                    try {
                                        jsonSerializer4.A0D(c4mk, abstractC90784Lo, null);
                                        jsonSerializerA00.A0D(c4mk, abstractC90784Lo, value3);
                                    } catch (Exception e2) {
                                        StdSerializer.A03(abstractC90784Lo, value3, "", e2);
                                    }
                                }
                            } else {
                                treeMap.put(key3, value3);
                            }
                        }
                    } else {
                        treeMap = new TreeMap(map);
                    }
                    map = treeMap;
                    obj = this._filterId;
                    if (obj == null) {
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060 A[PHI: r3
      0x0060: PHI (r3v4 com.fasterxml.jackson.databind.JsonSerializer) = (r3v3 com.fasterxml.jackson.databind.JsonSerializer), (r3v6 com.fasterxml.jackson.databind.JsonSerializer) binds: [B:14:0x0024, B:16:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    @Override // p000X.InterfaceC55745Rnp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) throws C4R5 {
        AbstractC65042x3 abstractC65042x3Ayn;
        boolean z;
        JsonSerializer jsonSerializerA0Q;
        JsonSerializer jsonSerializerA0H;
        boolean zA0b;
        boolean zBooleanValue;
        Set set;
        Set set2;
        C38801m1 c38801m1A02;
        MapSerializer mapSerializer;
        Set set3;
        C38661ln c38661lnAUX;
        EnumC38671lo enumC38671lo;
        int iOrdinal;
        Object objA0f;
        Boolean boolA01;
        AbstractC38111ku abstractC38111ku;
        AbstractC72713Vx abstractC72713VxA02 = abstractC90784Lo._config.A02();
        Object objA07 = null;
        if (interfaceC56093Rvi != null) {
            abstractC65042x3Ayn = interfaceC56093Rvi.Ayn();
            if (abstractC65042x3Ayn != null && abstractC72713VxA02 != null) {
                z = true;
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
                JsonSerializer jsonSerializerA0G = (jsonSerializerA0Q == null && (jsonSerializerA0Q = this._keySerializer) == null) ? abstractC90784Lo.A0G(interfaceC56093Rvi, this._keyType) : abstractC90784Lo.A0K(interfaceC56093Rvi, jsonSerializerA0Q);
                ?? A0x = this._ignoredEntries;
                ?? A0x2 = this._includedEntries;
                zA0b = false;
                if (z) {
                    Set setA02 = abstractC72713VxA02.A08(abstractC65042x3Ayn).A02();
                    if (setA02 != null && !setA02.isEmpty()) {
                        A0x = A0x == 0 ? AnonymousClass001.A0x() : C18N.A0y(A0x);
                        Iterator it = setA02.iterator();
                        while (it.hasNext()) {
                            AbstractC93734aB.A1a(A0x, it);
                        }
                    }
                    Set set4 = abstractC72713VxA02.A0A(abstractC65042x3Ayn)._included;
                    if (set4 != null) {
                        A0x2 = A0x2 == 0 ? AnonymousClass001.A0x() : C18N.A0y(A0x2);
                        Iterator it2 = set4.iterator();
                        while (it2.hasNext()) {
                            AbstractC93734aB.A1a(A0x2, it2);
                        }
                    }
                    zBooleanValue = Boolean.TRUE.equals(abstractC72713VxA02.A0U(abstractC65042x3Ayn));
                    set2 = A0x2;
                    set = A0x;
                } else {
                    zBooleanValue = false;
                    set2 = A0x2;
                    set = A0x;
                }
                c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, Map.class);
                if (c38801m1A02 != null && (boolA01 = c38801m1A02.A01(AnonymousClass588.A05)) != null) {
                    zBooleanValue = boolA01.booleanValue();
                }
                C38991mN.A0G(MapSerializer.class, this, "withResolved");
                mapSerializer = new MapSerializer(Map.class, false);
                if (set != null) {
                    boolean zIsEmpty = set.isEmpty();
                    set3 = set;
                    if (zIsEmpty) {
                        set3 = null;
                    }
                }
                mapSerializer._ignoredEntries = set3;
                mapSerializer._includedEntries = set2;
                mapSerializer._keyType = this._keyType;
                mapSerializer._valueType = this._valueType;
                mapSerializer._valueTypeIsStatic = this._valueTypeIsStatic;
                mapSerializer._valueTypeSerializer = this._valueTypeSerializer;
                mapSerializer._keySerializer = jsonSerializerA0G;
                mapSerializer._valueSerializer = jsonSerializerA0H;
                mapSerializer._dynamicValueSerializers = C51889PKs.A00;
                mapSerializer._property = interfaceC56093Rvi;
                mapSerializer._filterId = this._filterId;
                mapSerializer._sortKeys = this._sortKeys;
                mapSerializer._suppressableValue = this._suppressableValue;
                mapSerializer._suppressNulls = this._suppressNulls;
                mapSerializer._inclusionChecker = AnonymousClass583.A00(set3, set2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (zBooleanValue != mapSerializer._sortKeys) {
                    mapSerializer = new MapSerializer(mapSerializer, this._filterId, zBooleanValue);
                }
                if (abstractC65042x3Ayn != null && (objA0f = abstractC72713VxA02.A0f(abstractC65042x3Ayn)) != null && mapSerializer._filterId != objA0f) {
                    C38991mN.A0G(MapSerializer.class, mapSerializer, "withFilterId");
                    mapSerializer = new MapSerializer(mapSerializer, objA0f, mapSerializer._sortKeys);
                }
                C38791m0 c38791m0 = abstractC90784Lo._config;
                c38661lnAUX = interfaceC56093Rvi != null ? interfaceC56093Rvi.AUX(c38791m0, Map.class) : c38791m0.A01(Map.class);
                if (c38661lnAUX != null && (enumC38671lo = c38661lnAUX._contentInclusion) != EnumC38671lo.USE_DEFAULTS) {
                    iOrdinal = enumC38671lo.ordinal();
                    if (iOrdinal != 4) {
                        objA07 = JsonSerializer.A07(this._valueType);
                    } else if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            objA07 = A00;
                        } else {
                            if (iOrdinal == 5) {
                                objA07 = abstractC90784Lo.A0V(c38661lnAUX._contentFilter);
                                if (objA07 != null) {
                                    zA0b = abstractC90784Lo.A0b(objA07);
                                }
                                if (objA07 == mapSerializer._suppressableValue) {
                                }
                                C38991mN.A0G(MapSerializer.class, mapSerializer, "withContentInclusion");
                                return new MapSerializer(mapSerializer._valueTypeSerializer, mapSerializer, objA07, zA0b);
                            }
                            if (iOrdinal == 1) {
                            }
                            if (objA07 == mapSerializer._suppressableValue || zA0b != mapSerializer._suppressNulls) {
                                C38991mN.A0G(MapSerializer.class, mapSerializer, "withContentInclusion");
                                return new MapSerializer(mapSerializer._valueTypeSerializer, mapSerializer, objA07, zA0b);
                            }
                        }
                    } else if (this._valueType.A0A()) {
                    }
                    zA0b = true;
                    if (objA07 == mapSerializer._suppressableValue) {
                    }
                    C38991mN.A0G(MapSerializer.class, mapSerializer, "withContentInclusion");
                    return new MapSerializer(mapSerializer._valueTypeSerializer, mapSerializer, objA07, zA0b);
                }
                return mapSerializer;
            }
            JsonSerializer jsonSerializerA0Q2 = this._valueSerializer;
            jsonSerializerA0H = A0H(interfaceC56093Rvi, jsonSerializerA0Q2, abstractC90784Lo);
            if (jsonSerializerA0H == null) {
                abstractC38111ku = this._valueType;
                if (abstractC38111ku._class != Object.class) {
                }
            }
            if (jsonSerializerA0Q == null) {
            }
            ?? A0x3 = this._ignoredEntries;
            ?? A0x22 = this._includedEntries;
            zA0b = false;
            if (z) {
            }
            c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, Map.class);
            if (c38801m1A02 != null) {
                zBooleanValue = boolA01.booleanValue();
            }
            C38991mN.A0G(MapSerializer.class, this, "withResolved");
            mapSerializer = new MapSerializer(Map.class, false);
            if (set != null) {
            }
            mapSerializer._ignoredEntries = set3;
            mapSerializer._includedEntries = set2;
            mapSerializer._keyType = this._keyType;
            mapSerializer._valueType = this._valueType;
            mapSerializer._valueTypeIsStatic = this._valueTypeIsStatic;
            mapSerializer._valueTypeSerializer = this._valueTypeSerializer;
            mapSerializer._keySerializer = jsonSerializerA0G;
            mapSerializer._valueSerializer = jsonSerializerA0H;
            mapSerializer._dynamicValueSerializers = C51889PKs.A00;
            mapSerializer._property = interfaceC56093Rvi;
            mapSerializer._filterId = this._filterId;
            mapSerializer._sortKeys = this._sortKeys;
            mapSerializer._suppressableValue = this._suppressableValue;
            mapSerializer._suppressNulls = this._suppressNulls;
            mapSerializer._inclusionChecker = AnonymousClass583.A00(set3, set2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (zBooleanValue != mapSerializer._sortKeys) {
            }
            if (abstractC65042x3Ayn != null) {
                C38991mN.A0G(MapSerializer.class, mapSerializer, "withFilterId");
                mapSerializer = new MapSerializer(mapSerializer, objA0f, mapSerializer._sortKeys);
            }
            C38791m0 c38791m02 = abstractC90784Lo._config;
            if (interfaceC56093Rvi != null) {
            }
            if (c38661lnAUX != null) {
                iOrdinal = enumC38671lo.ordinal();
                if (iOrdinal != 4) {
                }
                zA0b = true;
                if (objA07 == mapSerializer._suppressableValue) {
                }
                C38991mN.A0G(MapSerializer.class, mapSerializer, "withContentInclusion");
                return new MapSerializer(mapSerializer._valueTypeSerializer, mapSerializer, objA07, zA0b);
            }
            return mapSerializer;
        }
        abstractC65042x3Ayn = null;
        z = false;
        jsonSerializerA0Q = null;
        JsonSerializer jsonSerializerA0Q22 = this._valueSerializer;
        jsonSerializerA0H = A0H(interfaceC56093Rvi, jsonSerializerA0Q22, abstractC90784Lo);
        if (jsonSerializerA0H == null) {
        }
        if (jsonSerializerA0Q == null) {
        }
        ?? A0x32 = this._ignoredEntries;
        ?? A0x222 = this._includedEntries;
        zA0b = false;
        if (z) {
        }
        c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, Map.class);
        if (c38801m1A02 != null) {
        }
        C38991mN.A0G(MapSerializer.class, this, "withResolved");
        mapSerializer = new MapSerializer(Map.class, false);
        if (set != null) {
        }
        mapSerializer._ignoredEntries = set3;
        mapSerializer._includedEntries = set2;
        mapSerializer._keyType = this._keyType;
        mapSerializer._valueType = this._valueType;
        mapSerializer._valueTypeIsStatic = this._valueTypeIsStatic;
        mapSerializer._valueTypeSerializer = this._valueTypeSerializer;
        mapSerializer._keySerializer = jsonSerializerA0G;
        mapSerializer._valueSerializer = jsonSerializerA0H;
        mapSerializer._dynamicValueSerializers = C51889PKs.A00;
        mapSerializer._property = interfaceC56093Rvi;
        mapSerializer._filterId = this._filterId;
        mapSerializer._sortKeys = this._sortKeys;
        mapSerializer._suppressableValue = this._suppressableValue;
        mapSerializer._suppressNulls = this._suppressNulls;
        mapSerializer._inclusionChecker = AnonymousClass583.A00(set3, set2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (zBooleanValue != mapSerializer._sortKeys) {
        }
        if (abstractC65042x3Ayn != null) {
        }
        C38791m0 c38791m022 = abstractC90784Lo._config;
        if (interfaceC56093Rvi != null) {
        }
        if (c38661lnAUX != null) {
        }
        return mapSerializer;
    }

    public MapSerializer(MapSerializer mapSerializer, Object obj, boolean z) {
        super(Map.class, false);
        this._ignoredEntries = mapSerializer._ignoredEntries;
        this._includedEntries = mapSerializer._includedEntries;
        this._keyType = mapSerializer._keyType;
        this._valueType = mapSerializer._valueType;
        this._valueTypeIsStatic = mapSerializer._valueTypeIsStatic;
        this._valueTypeSerializer = mapSerializer._valueTypeSerializer;
        this._keySerializer = mapSerializer._keySerializer;
        this._valueSerializer = mapSerializer._valueSerializer;
        this._dynamicValueSerializers = C51889PKs.A00;
        this._property = mapSerializer._property;
        this._filterId = obj;
        this._sortKeys = z;
        this._suppressableValue = mapSerializer._suppressableValue;
        this._suppressNulls = mapSerializer._suppressNulls;
        this._inclusionChecker = mapSerializer._inclusionChecker;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
