package p000X;

import android.os.Handler;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.JoC */
/* loaded from: classes8.dex */
public abstract class AbstractC41819JoC {
    public static Object A00(C118825ig c118825ig, String str) {
        try {
            return C18N.A18(str).get("v");
        } catch (JSONException e) {
            if (c118825ig == null) {
                return null;
            }
            AbstractC41934Js0.A00(c118825ig, e);
            return null;
        }
    }

    public static Object A01(Object obj) {
        if (!(obj instanceof JSONArray)) {
            return obj;
        }
        try {
            JSONArray jSONArray = (JSONArray) obj;
            ArrayList arrayListA0u = AnonymousClass001.A0u(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayListA0u.add(jSONArray.get(i));
            }
            return arrayListA0u;
        } catch (JSONException e) {
            AbstractC19000nL.A04("NTStateUtil", "Failed to convert JSONArray to regular array", e);
            return obj;
        }
    }

    public static boolean A02(Object obj, Object obj2) {
        Object objA01 = A01(obj);
        Object objA012 = A01(obj2);
        if (objA012 instanceof Boolean) {
            Integer num = 1;
            if (num.equals(objA01)) {
                objA01 = true;
            } else {
                Integer num2 = 0;
                if (num2.equals(objA01)) {
                    objA01 = false;
                }
            }
        }
        if ((objA01 instanceof Number) && (objA012 instanceof Number)) {
            return Math.abs(((Number) objA01).doubleValue() - ((Number) objA012).doubleValue()) < 1.0E-6d;
        }
        Handler handler = C42033JuD.A00;
        return AbstractC57752iI.A00(objA01, objA012);
    }
}
