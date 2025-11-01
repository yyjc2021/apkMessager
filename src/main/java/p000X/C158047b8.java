package p000X;

import android.os.Bundle;
import android.util.SparseArray;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.7b8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158047b8 {
    public static final C158047b8 A00 = new C158047b8();

    private final Object A00(Object obj) throws JSONException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Class<?> cls = obj.getClass();
        if (cls.isPrimitive() || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof CharSequence) || (obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character)) {
            return obj;
        }
        if (cls.isArray()) {
            JSONArray jSONArray = new JSONArray();
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                Object obj2 = Array.get(obj, i);
                if (obj2 == null) {
                    throw AnonymousClass001.A0O();
                }
                jSONArray.put(A00(obj2));
            }
            return jSONArray;
        }
        if (obj instanceof List) {
            JSONArray jSONArray2 = new JSONArray();
            for (Object obj3 : (List) obj) {
                C24750yX.A0F(obj3);
                jSONArray2.put(A00(obj3));
            }
            return jSONArray2;
        }
        if (obj instanceof Bundle) {
            return A01((Bundle) obj, this);
        }
        if (!(obj instanceof SparseArray)) {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("class", cls.getCanonicalName());
            jSONObjectA15.put("string", obj.toString());
            return jSONObjectA15;
        }
        SparseArray sparseArray = (SparseArray) obj;
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strValueOf = String.valueOf(sparseArray.keyAt(i2));
            Object objValueAt = sparseArray.valueAt(i2);
            C24750yX.A0C(objValueAt);
            jSONObjectA152.put(strValueOf, A00(objValueAt));
        }
        return jSONObjectA152;
    }

    public static final JSONObject A01(Bundle bundle, C158047b8 c158047b8) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA0z = AnonymousClass001.A0z(bundle);
        while (itA0z.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0z);
            Object obj = bundle.get(strA0h);
            if (strA0h == null) {
                strA0h = StrictModeDI.empty;
            }
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            jSONObjectA15.put(strA0h, c158047b8.A00(obj));
        }
        return jSONObjectA15;
    }
}
