package com.facebook.react.bridge;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50867Og2;
import p000X.AnonymousClass001;
import p000X.C0KE;
import p000X.C0OO;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C54500R8i;
import p000X.InterfaceC55540Rk8;
import p000X.InterfaceC55702Rn3;
import p000X.Q7D;
import p000X.QWE;
import p000X.RXW;

/* loaded from: classes10.dex */
public class ReadableNativeMap extends NativeMap implements InterfaceC55540Rk8 {
    public static final Q7D Companion = new Q7D();
    public static int jniPassCounter;
    public String[] keysStorage;
    public Map localMapStorage;
    public Map localTypeMapStorage;

    private final /* synthetic */ Object checkInstance(String str, Object obj, Class cls) {
        throw AnonymousClass001.A0q("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static final int getJNIPassCounter() {
        return jniPassCounter;
    }

    private final String[] getKeys() {
        String[] strArrImportKeys;
        String[] strArr = this.keysStorage;
        if (strArr != null) {
            return strArr;
        }
        synchronized (this) {
            strArrImportKeys = this.keysStorage;
            if (strArrImportKeys == null) {
                strArrImportKeys = importKeys();
                this.keysStorage = strArrImportKeys;
                jniPassCounter++;
            }
        }
        return strArrImportKeys;
    }

    private final Map getLocalMap() {
        Map map;
        Map map2 = this.localMapStorage;
        if (map2 != null) {
            return map2;
        }
        synchronized (this) {
            Map map3 = this.localMapStorage;
            map = map3;
            if (map3 == null) {
                String[] keys = getKeys();
                int length = keys.length;
                HashMap mapA0w = AnonymousClass001.A0w();
                Object[] objArrImportValues = importValues();
                for (int i = 0; i < length; i++) {
                    mapA0w.put(keys[i], objArrImportValues[i]);
                }
                this.localMapStorage = mapA0w;
                jniPassCounter++;
                map = mapA0w;
            }
        }
        return map;
    }

    private final Map getLocalTypeMap() {
        Map map;
        Map map2 = this.localTypeMapStorage;
        if (map2 != null) {
            return map2;
        }
        synchronized (this) {
            Map map3 = this.localTypeMapStorage;
            map = map3;
            if (map3 == null) {
                String[] keys = getKeys();
                HashMap mapA0w = AnonymousClass001.A0w();
                Object[] objArrImportTypes = importTypes();
                int length = keys.length;
                for (int i = 0; i < length; i++) {
                    String str = keys[i];
                    Object obj = objArrImportTypes[i];
                    C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableType");
                    mapA0w.put(str, (ReadableType) obj);
                }
                this.localTypeMapStorage = mapA0w;
                jniPassCounter++;
                map = mapA0w;
            }
        }
        return map;
    }

    private final Object getNullableValue(String str) {
        return getLocalMap().get(str);
    }

    private final Object getValue(String str) {
        if (!hasKey(str)) {
            throw new NoSuchKeyException(str);
        }
        Object obj = getLocalMap().get(str);
        C0OO.A00(obj);
        C24750yX.A0C(obj);
        return obj;
    }

    private final native String[] importKeys();

    private final native Object[] importTypes();

    private final native Object[] importValues();

    public boolean equals(Object obj) {
        if (obj instanceof ReadableNativeMap) {
            return C24750yX.areEqual(getLocalMap(), ((ReadableNativeMap) obj).getLocalMap());
        }
        return false;
    }

    public InterfaceC55702Rn3 getArray(String str) {
        String simpleName;
        C24750yX.A0G(str, 0);
        Object obj = getLocalMap().get(str);
        InterfaceC55702Rn3 interfaceC55702Rn3 = null;
        if (obj != null) {
            interfaceC55702Rn3 = (InterfaceC55702Rn3) (obj instanceof InterfaceC55702Rn3 ? obj : null);
            if (interfaceC55702Rn3 == null) {
                Class<?> cls = obj.getClass();
                if (cls == null || (simpleName = cls.getSimpleName()) == null) {
                    simpleName = "NULL";
                }
                String strA13 = AbstractC10760Rg.A13("Value for ", str, " cannot be cast from ", simpleName, " to ", "ReadableArray");
                C24750yX.A0G(strA13, 1);
                throw new UnexpectedNativeTypeException(strA13);
            }
        }
        return interfaceC55702Rn3;
    }

    public boolean getBoolean(String str) {
        String simpleName;
        C24750yX.A0G(str, 0);
        Class cls = Boolean.TYPE;
        Object value = getValue(str);
        Object obj = value;
        if (!(value instanceof Boolean)) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            return bool.booleanValue();
        }
        Class<?> cls2 = value.getClass();
        if (cls2 == null || (simpleName = cls2.getSimpleName()) == null) {
            simpleName = "NULL";
        }
        throw AbstractC50867Og2.A0R(cls, str, simpleName);
    }

    public double getDouble(String str) {
        String simpleName;
        C24750yX.A0G(str, 0);
        Class cls = Double.TYPE;
        Object value = getValue(str);
        Object obj = value;
        if (!(value instanceof Double)) {
            obj = null;
        }
        Number number = (Number) obj;
        if (number != null) {
            return number.doubleValue();
        }
        Class<?> cls2 = value.getClass();
        if (cls2 == null || (simpleName = cls2.getSimpleName()) == null) {
            simpleName = "NULL";
        }
        throw AbstractC50867Og2.A0R(cls, str, simpleName);
    }

    public QWE getDynamic(String str) {
        QWE qwe;
        C24750yX.A0G(str, 0);
        C0KE c0ke = (C0KE) QWE.A01.get();
        if (c0ke == null || (qwe = (QWE) c0ke.A3k()) == null) {
            qwe = new QWE();
        }
        qwe.A00 = this;
        return qwe;
    }

    public Iterator getEntryIterator() {
        String[] keys = getKeys();
        Object[] objArrImportValues = importValues();
        jniPassCounter++;
        return new RXW(objArrImportValues, keys);
    }

    public int getInt(String str) {
        String simpleName;
        C24750yX.A0G(str, 0);
        Class cls = Double.TYPE;
        Object value = getValue(str);
        Object obj = value;
        if (!(value instanceof Double)) {
            obj = null;
        }
        Number number = (Number) obj;
        if (number != null) {
            return (int) number.doubleValue();
        }
        Class<?> cls2 = value.getClass();
        if (cls2 == null || (simpleName = cls2.getSimpleName()) == null) {
            simpleName = "NULL";
        }
        throw AbstractC50867Og2.A0R(cls, str, simpleName);
    }

    public long getLong(String str) {
        String simpleName;
        C24750yX.A0G(str, 0);
        Class cls = Long.TYPE;
        Object value = getValue(str);
        Object obj = value;
        if (!(value instanceof Long)) {
            obj = null;
        }
        Number number = (Number) obj;
        if (number != null) {
            return number.longValue();
        }
        Class<?> cls2 = value.getClass();
        if (cls2 == null || (simpleName = cls2.getSimpleName()) == null) {
            simpleName = "NULL";
        }
        throw AbstractC50867Og2.A0R(cls, str, simpleName);
    }

    public ReadableNativeMap getMap(String str) {
        String simpleName;
        C24750yX.A0G(str, 0);
        Object obj = getLocalMap().get(str);
        ReadableNativeMap readableNativeMap = null;
        if (obj != null) {
            readableNativeMap = (ReadableNativeMap) (obj instanceof ReadableNativeMap ? obj : null);
            if (readableNativeMap == null) {
                Class<?> cls = obj.getClass();
                if (cls == null || (simpleName = cls.getSimpleName()) == null) {
                    simpleName = "NULL";
                }
                String strA13 = AbstractC10760Rg.A13("Value for ", str, " cannot be cast from ", simpleName, " to ", "ReadableNativeMap");
                C24750yX.A0G(strA13, 1);
                throw new UnexpectedNativeTypeException(strA13);
            }
        }
        return readableNativeMap;
    }

    public String getString(String str) {
        String simpleName;
        C24750yX.A0G(str, 0);
        Object obj = getLocalMap().get(str);
        String str2 = null;
        if (obj != null) {
            str2 = (String) (obj instanceof String ? obj : null);
            if (str2 == null) {
                Class<?> cls = obj.getClass();
                if (cls == null || (simpleName = cls.getSimpleName()) == null) {
                    simpleName = "NULL";
                }
                String strA13 = AbstractC10760Rg.A13("Value for ", str, " cannot be cast from ", simpleName, " to ", "String");
                C24750yX.A0G(strA13, 1);
                throw new UnexpectedNativeTypeException(strA13);
            }
        }
        return str2;
    }

    public ReadableType getType(String str) {
        C24750yX.A0G(str, 0);
        ReadableType readableType = (ReadableType) getLocalTypeMap().get(str);
        if (readableType != null) {
            return readableType;
        }
        throw new NoSuchKeyException(str);
    }

    public boolean hasKey(String str) {
        C24750yX.A0G(str, 0);
        return getLocalMap().containsKey(str);
    }

    public int hashCode() {
        return getLocalMap().hashCode();
    }

    public boolean isNull(String str) {
        C24750yX.A0G(str, 0);
        if (getLocalMap().containsKey(str)) {
            return getLocalMap().get(str) == null;
        }
        throw new NoSuchKeyException(str);
    }

    public ReadableMapKeySetIterator keySetIterator() {
        return new C54500R8i(getKeys());
    }

    public HashMap toHashMap() {
        Cloneable cloneableDEz;
        HashMap mapA12 = AbstractC50863Ofy.A12(getLocalMap());
        Iterator itA0t = C18O.A0t(mapA12);
        while (itA0t.hasNext()) {
            Object next = itA0t.next();
            AbstractC44810L6p.A1J(next);
            String str = (String) next;
            switch (getType(str).ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                    ReadableNativeMap map = getMap(str);
                    C0OO.A00(map);
                    cloneableDEz = map.toHashMap();
                    mapA12.put(str, cloneableDEz);
                case 5:
                    InterfaceC55702Rn3 array = getArray(str);
                    C0OO.A00(array);
                    cloneableDEz = array.DEz();
                    mapA12.put(str, cloneableDEz);
                default:
                    throw C18N.A16();
            }
        }
        return mapA12;
    }

    private final /* synthetic */ Object getNullableValue(String str, Class cls) {
        if (getLocalMap().get(str) == null) {
            return null;
        }
        throw AnonymousClass001.A0q("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    private final /* synthetic */ Object getValue(String str, Class cls) {
        getValue(str);
        throw AnonymousClass001.A0q("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }
}
