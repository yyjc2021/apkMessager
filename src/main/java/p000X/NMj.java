package p000X;

import android.text.TextUtils;
import com.fbpay.ptt.interfaces.Sensitive;
import com.fbpay.ptt.interfaces.SerializedName;
import com.google.gson.Gson;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class NMj {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static Object A00(Object obj, Map map, boolean z) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Object objA0w;
        if (obj == null || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof String)) {
            return obj;
        }
        if (obj instanceof Collection) {
            objA0w = AnonymousClass001.A0t();
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                objA0w.add(A00(it.next(), map, z));
            }
        } else {
            if (!(obj instanceof Map)) {
                if (obj instanceof MRZ) {
                    return processPttBloksPayload((MRZ) obj, map, z);
                }
                Class<?> cls = obj.getClass();
                HashMap mapA0w = AnonymousClass001.A0w();
                for (Field field : cls.getDeclaredFields()) {
                    processFieldPayload(field, obj, mapA0w, map, z);
                }
                return mapA0w;
            }
            objA0w = AnonymousClass001.A0w();
            Iterator itA12 = AnonymousClass001.A12((Map) obj);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                objA0w.put(entryA13.getKey(), A00(entryA13.getValue(), map, z));
            }
        }
        return objA0w;
    }

    public static C82663sU createPayloads(Object obj) {
        byte[] bytes;
        byte[] bytes2;
        C06D.A02(obj);
        QQB qqb = new QQB();
        qqb.A05 = false;
        Gson gsonA00 = qqb.A00();
        HashMap mapA0w = AnonymousClass001.A0w();
        String strA08 = gsonA00.A08(A00(obj, mapA0w, false));
        if (mapA0w.isEmpty()) {
            bytes = strA08.getBytes(Charset.defaultCharset());
            bytes2 = null;
        } else {
            String strA09 = gsonA00.A09(mapA0w, mapA0w.getClass());
            bytes = strA08.getBytes(Charset.defaultCharset());
            bytes2 = strA09.getBytes(Charset.defaultCharset());
        }
        return new C82663sU(bytes, bytes2);
    }

    public static void processFieldPayload(Field field, Object obj, Map map, Map map2, boolean z) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Object objA00;
        SerializedName serializedName;
        if (Modifier.isStatic(field.getModifiers()) || field.isSynthetic()) {
            return;
        }
        field.setAccessible(true);
        Object obj2 = field.get(obj);
        if (obj2 != null) {
            String name = (!field.isAnnotationPresent(SerializedName.class) || (serializedName = (SerializedName) field.getAnnotation(SerializedName.class)) == null || TextUtils.isEmpty(serializedName.value())) ? field.getName() : serializedName.value();
            if (z || !field.isAnnotationPresent(Sensitive.class) || (name.equalsIgnoreCase("csc") && (obj2 instanceof String) && ((String) obj2).isEmpty())) {
                objA00 = A00(obj2, map2, z);
            } else {
                map2.put(name, A00(obj2, map2, true));
                objA00 = "$e2ee";
            }
            map.put(name, objA00);
        }
    }

    public static Map processPttBloksPayload(MRZ mrz, Map map, boolean z) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Map mapUnmodifiableMap = Collections.unmodifiableMap(mrz.A00);
        Iterator itA12 = AnonymousClass001.A12(mapUnmodifiableMap);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            mapA0w.put(entryA13.getKey(), A00(entryA13.getValue(), map, z));
        }
        for (Object obj : Collections.unmodifiableSet(mrz.A01)) {
            if (mapUnmodifiableMap.containsKey(obj)) {
                map.put(obj, A00(mapUnmodifiableMap.get(obj), map, true));
                mapA0w.put(obj, "$e2ee");
            }
        }
        return mapA0w;
    }
}
