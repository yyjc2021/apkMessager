package p000X;

import android.util.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class LEG {
    public static final LEG A00 = new LEG();

    private final void A00(JsonWriter jsonWriter, Object obj, boolean z, boolean z2) throws IOException {
        String string;
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return;
        }
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (z2) {
                jsonWriter.value(zBooleanValue ? 1L : 0L);
                return;
            } else {
                jsonWriter.value(zBooleanValue);
                return;
            }
        }
        if (obj instanceof String) {
            string = (String) obj;
        } else {
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                if (z) {
                    TreeMap treeMap = new TreeMap();
                    Iterator itA12 = AnonymousClass001.A12((Map) obj);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        Object key = entryA13.getKey();
                        treeMap.put(String.valueOf(key), entryA13.getValue());
                    }
                    Iterator itA10 = AnonymousClass001.A10(treeMap);
                    while (itA10.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA10);
                        String strA0j = AnonymousClass001.A0j(entryA132);
                        Object value = entryA132.getValue();
                        jsonWriter.name(strA0j);
                        A00(jsonWriter, value, z, z2);
                    }
                } else {
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        Object key2 = entry.getKey();
                        Object value2 = entry.getValue();
                        jsonWriter.name(String.valueOf(key2));
                        A00(jsonWriter, value2, z, z2);
                    }
                }
                jsonWriter.endObject();
                return;
            }
            if (obj instanceof List) {
                jsonWriter.beginArray();
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    A00(jsonWriter, it.next(), z, z2);
                }
                jsonWriter.endArray();
                return;
            }
            string = obj.toString();
        }
        jsonWriter.value(string);
    }

    public final String A01(Object obj, boolean z, boolean z2) throws IOException {
        if (!(obj instanceof List) && !(obj instanceof Map)) {
            return obj == null ? "" : obj.toString();
        }
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        try {
            A00(jsonWriter, obj, z, z2);
            jsonWriter.close();
            return C24750yX.A03(stringWriter);
        } catch (IOException e) {
            return AnonymousClass001.A0Z(e, "Exception in serialization ", AnonymousClass001.A0k());
        }
    }

    public final ArrayList A02(JSONArray jSONArray) throws JSONException {
        C24750yX.A0G(jSONArray, 0);
        int length = jSONArray.length();
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        for (int i = 0; i < length; i++) {
            Object objA0Y = jSONArray.get(i);
            if (objA0Y instanceof String) {
                arrayListA0u.add(objA0Y);
            } else {
                if (objA0Y instanceof JSONObject) {
                    objA0Y = A03((JSONObject) objA0Y);
                } else if (objA0Y instanceof JSONArray) {
                    objA0Y = A02((JSONArray) objA0Y);
                } else if (objA0Y instanceof Integer) {
                    objA0Y = Integer.valueOf(AnonymousClass001.A01(objA0Y));
                } else if (objA0Y instanceof Double) {
                    objA0Y = AbstractC36841HeB.A00(((Number) objA0Y).doubleValue());
                } else if (objA0Y instanceof Float) {
                    objA0Y = AbstractC36841HeB.A00(C18N.A00(objA0Y));
                } else if (!(objA0Y instanceof Boolean)) {
                    if (objA0Y instanceof Long) {
                        objA0Y = AbstractC93744aC.A0Y((Number) objA0Y);
                    }
                }
                arrayListA0u.add(objA0Y);
            }
        }
        return arrayListA0u;
    }

    public final HashMap A03(JSONObject jSONObject) throws JSONException {
        Object objA03;
        HashMap mapA0n = AbstractC44815L6u.A0n(jSONObject);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itKeys);
            Object obj = jSONObject.get(strA0h);
            if (!(obj instanceof String)) {
                if (obj instanceof JSONObject) {
                    objA03 = A03((JSONObject) obj);
                } else if (obj instanceof JSONArray) {
                    objA03 = A02((JSONArray) obj);
                } else if (obj instanceof Integer) {
                    objA03 = Integer.valueOf(AnonymousClass001.A01(obj));
                } else if (obj instanceof Double) {
                    objA03 = AbstractC36841HeB.A00(((Number) obj).doubleValue());
                } else if (obj instanceof Float) {
                    objA03 = AbstractC36841HeB.A00(C18N.A00(obj));
                } else if (!(obj instanceof Boolean)) {
                    if (obj instanceof Long) {
                        objA03 = AbstractC93744aC.A0Y((Number) obj);
                    }
                }
                mapA0n.put(strA0h, objA03);
            }
            mapA0n.put(strA0h, obj);
        }
        return mapA0n;
    }
}
