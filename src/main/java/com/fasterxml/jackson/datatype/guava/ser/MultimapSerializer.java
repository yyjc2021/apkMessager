package com.fasterxml.jackson.datatype.guava.ser;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.google.common.collect.NaturalOrdering;
import com.google.common.collect.TreeMultimap;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC52808Ptk;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass588;
import p000X.C0RU;
import p000X.C18N;
import p000X.C38801m1;
import p000X.C4G6;
import p000X.C4MK;
import p000X.C4UL;
import p000X.C63862uu;
import p000X.C79333mP;
import p000X.EnumC38901mB;
import p000X.EnumC39391nP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class MultimapSerializer extends ContainerSerializer implements InterfaceC55745Rnp {
    public static final long serialVersionUID = 1;
    public AbstractC52808Ptk _dynamicValueSerializers;
    public Object _filterId;
    public Set _ignoredEntries;
    public JsonSerializer _keySerializer;
    public InterfaceC56093Rvi _property;
    public boolean _sortKeys;
    public C63862uu _type;
    public JsonSerializer _valueSerializer;
    public AbstractC111145Jc _valueTypeSerializer;

    private final void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, C4G6 c4g6) {
        Class<?> cls;
        Set set = this._ignoredEntries;
        AbstractC52808Ptk abstractC52808Ptk = this._dynamicValueSerializers;
        Iterator itA12 = AnonymousClass001.A12(c4g6.AA8());
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            if (set == null || !set.contains(key)) {
                if (key == null) {
                    abstractC90784Lo._nullKeySerializer.A0D(c4mk, abstractC90784Lo, null);
                } else {
                    this._keySerializer.A0D(c4mk, abstractC90784Lo, key);
                }
                c4mk.A0l();
                for (Object obj : (Collection) entryA13.getValue()) {
                    if (obj == null) {
                        abstractC90784Lo.A0W(c4mk);
                    } else {
                        JsonSerializer jsonSerializerA00 = this._valueSerializer;
                        if (jsonSerializerA00 == null && (jsonSerializerA00 = abstractC52808Ptk.A00((cls = obj.getClass()))) == null) {
                            jsonSerializerA00 = abstractC90784Lo.A0L(this._property, cls);
                            AbstractC52808Ptk abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA00, cls);
                            if (abstractC52808Ptk != abstractC52808PtkA01) {
                                this._dynamicValueSerializers = abstractC52808PtkA01;
                            }
                            abstractC52808Ptk = this._dynamicValueSerializers;
                        }
                        AbstractC111145Jc abstractC111145Jc = this._valueTypeSerializer;
                        if (abstractC111145Jc == null) {
                            jsonSerializerA00.A0D(c4mk, abstractC90784Lo, obj);
                        } else {
                            jsonSerializerA00.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, obj);
                        }
                    }
                }
                c4mk.A0i();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws C79333mP {
        C4G6 c4g6 = (C4G6) obj;
        c4mk.A11(c4g6);
        C4UL c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A06, abstractC111145Jc, c4g6);
        if (!c4g6.isEmpty()) {
            if (!this._sortKeys) {
                if (abstractC90784Lo._config.A0I(EnumC38901mB.ORDER_MAP_ENTRIES_BY_KEYS)) {
                    try {
                        NaturalOrdering naturalOrdering = NaturalOrdering.A02;
                        TreeMultimap treeMultimap = new TreeMultimap(new TreeMap(naturalOrdering));
                        treeMultimap.A00 = naturalOrdering;
                        treeMultimap.A01 = naturalOrdering;
                        treeMultimap.Cjy(c4g6);
                        c4g6 = treeMultimap;
                    } catch (ClassCastException unused) {
                    } catch (NullPointerException unused2) {
                        abstractC90784Lo.A0a("Failed to sort Multimap entries due to `NullPointerException`: `null` key?");
                        throw C0RU.createAndThrow();
                    }
                }
                Object obj2 = this._filterId;
                if (obj2 != null) {
                    A0I(abstractC90784Lo, obj2);
                    throw C0RU.createAndThrow();
                }
                A00(c4mk, abstractC90784Lo, c4g6);
            }
        }
        abstractC111145Jc.A02(c4mk, c4ulA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x001c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws C79333mP {
        C4G6 c4g6 = (C4G6) obj;
        c4mk.A0m();
        c4mk.A11(c4g6);
        if (!c4g6.isEmpty()) {
            if (!this._sortKeys) {
                if (abstractC90784Lo._config.A0I(EnumC38901mB.ORDER_MAP_ENTRIES_BY_KEYS)) {
                    try {
                        NaturalOrdering naturalOrdering = NaturalOrdering.A02;
                        TreeMultimap treeMultimap = new TreeMultimap(new TreeMap(naturalOrdering));
                        treeMultimap.A00 = naturalOrdering;
                        treeMultimap.A01 = naturalOrdering;
                        treeMultimap.Cjy(c4g6);
                        c4g6 = treeMultimap;
                    } catch (ClassCastException unused) {
                    } catch (NullPointerException unused2) {
                        abstractC90784Lo.A0a("Failed to sort Multimap entries due to `NullPointerException`: `null` key?");
                        throw C0RU.createAndThrow();
                    }
                }
                Object obj2 = this._filterId;
                if (obj2 != null) {
                    A0I(abstractC90784Lo, obj2);
                    throw C0RU.createAndThrow();
                }
                A00(c4mk, abstractC90784Lo, c4g6);
            }
        }
        c4mk.A0j();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return ((C4G6) obj).isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) throws C79333mP {
        JsonSerializer jsonSerializerAJt;
        Boolean boolA01;
        JsonSerializer jsonSerializer = this._valueSerializer;
        if (jsonSerializer == 0) {
            AbstractC38111ku abstractC38111ku = this._type._valueType;
            jsonSerializerAJt = jsonSerializer;
            if (Modifier.isFinal(abstractC38111ku._class.getModifiers())) {
                jsonSerializerAJt = abstractC90784Lo.A0I(interfaceC56093Rvi, abstractC38111ku);
            }
        } else {
            boolean z = jsonSerializer instanceof InterfaceC55745Rnp;
            jsonSerializerAJt = jsonSerializer;
            if (z) {
                jsonSerializerAJt = ((InterfaceC55745Rnp) jsonSerializer).AJt(interfaceC56093Rvi, abstractC90784Lo);
            }
        }
        AbstractC72713Vx abstractC72713VxA02 = abstractC90784Lo._config.A02();
        AbstractC65042x3 abstractC65042x3Ayn = interfaceC56093Rvi == null ? null : interfaceC56093Rvi.Ayn();
        Object objA0f = this._filterId;
        JsonSerializer jsonSerializer2 = jsonSerializerAJt;
        jsonSerializer2 = jsonSerializerAJt;
        if (abstractC65042x3Ayn != null && abstractC72713VxA02 != null) {
            Object objA0h = abstractC72713VxA02.A0h(abstractC65042x3Ayn);
            jsonSerializerA0Q = objA0h != null ? abstractC90784Lo.A0Q(abstractC65042x3Ayn, objA0h) : null;
            Object objA0c = abstractC72713VxA02.A0c(abstractC65042x3Ayn);
            JsonSerializer jsonSerializerA0Q = jsonSerializerAJt;
            if (objA0c != null) {
                jsonSerializerA0Q = abstractC90784Lo.A0Q(abstractC65042x3Ayn, objA0c);
            }
            objA0f = abstractC72713VxA02.A0f(abstractC65042x3Ayn);
            jsonSerializer2 = jsonSerializerA0Q;
        }
        if (jsonSerializer2 == null) {
            jsonSerializer2 = this._valueSerializer;
        }
        JsonSerializer jsonSerializerA0H = A0H(interfaceC56093Rvi, jsonSerializer2, abstractC90784Lo);
        if (jsonSerializerA0H == null) {
            AbstractC38111ku abstractC38111ku2 = this._type._valueType;
            if (abstractC38111ku2._asStatic) {
                jsonSerializerA0H = abstractC90784Lo.A0I(interfaceC56093Rvi, abstractC38111ku2);
            }
        } else {
            jsonSerializerA0H = abstractC90784Lo.A0K(interfaceC56093Rvi, jsonSerializerA0H);
        }
        JsonSerializer jsonSerializerA0G = (jsonSerializerA0Q == null && (jsonSerializerA0Q = this._keySerializer) == null) ? abstractC90784Lo.A0G(interfaceC56093Rvi, this._type._keyType) : abstractC90784Lo.A0K(interfaceC56093Rvi, jsonSerializerA0Q);
        AbstractC111145Jc abstractC111145JcA04 = this._valueTypeSerializer;
        if (abstractC111145JcA04 != null) {
            abstractC111145JcA04 = abstractC111145JcA04.A04(interfaceC56093Rvi);
        }
        ?? A0x = this._ignoredEntries;
        boolean zBooleanValue = false;
        Set set = A0x;
        set = A0x;
        if (abstractC72713VxA02 != null && abstractC65042x3Ayn != null) {
            Set setA02 = abstractC72713VxA02.A08(abstractC65042x3Ayn).A02();
            if (setA02 != null && !setA02.isEmpty()) {
                A0x = A0x == 0 ? AnonymousClass001.A0x() : C18N.A0y(A0x);
                Iterator it = setA02.iterator();
                while (it.hasNext()) {
                    AbstractC93734aB.A1a(A0x, it);
                }
            }
            Boolean boolA0U = abstractC72713VxA02.A0U(abstractC65042x3Ayn);
            set = A0x;
            if (boolA0U != null) {
                set = A0x;
                if (boolA0U.booleanValue()) {
                    zBooleanValue = true;
                    set = A0x;
                }
            }
        }
        C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType);
        if (c38801m1A02 != null && (boolA01 = c38801m1A02.A01(AnonymousClass588.A05)) != null) {
            zBooleanValue = boolA01.booleanValue();
        }
        MultimapSerializer multimapSerializer = new MultimapSerializer(this._handledType, false);
        multimapSerializer._type = this._type;
        multimapSerializer._property = interfaceC56093Rvi;
        multimapSerializer._keySerializer = jsonSerializerA0G;
        multimapSerializer._valueTypeSerializer = abstractC111145JcA04;
        multimapSerializer._valueSerializer = jsonSerializerA0H;
        multimapSerializer._dynamicValueSerializers = this._dynamicValueSerializers;
        multimapSerializer._ignoredEntries = set;
        multimapSerializer._filterId = objA0f;
        multimapSerializer._sortKeys = zBooleanValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return multimapSerializer;
    }
}
