package p000X;

import com.facebook.litho.BaseMountingView;
import com.facebook.litho.annotations.Prop;
import java.lang.reflect.Field;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.4Lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC90734Lh {
    public static final HashSet A00 = new HashSet(AbstractC16250gj.A1H("delegate", "feedPrefetcher", "parentFeedContextChain", "child", "children", "childComponent", "trackingCode", "eventsController", "itemAnimator", "onScrollListeners", "recyclerConfiguration", "threadTileViewData", "textColorStateList", "typeface", "text", "params"));

    public static final String A00(Object obj, int i) {
        if (obj == null) {
            return "";
        }
        String strA0Y = AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(obj.toString(), " \n", " "), "\n", " "), "\"", "");
        if (strA0Y.length() <= i) {
            return strA0Y;
        }
        String strSubstring = strA0Y.substring(0, i);
        C24750yX.A0C(strSubstring);
        return AbstractC10760Rg.A0Z(strSubstring, "...");
    }

    public static final JSONObject A01(Object obj) throws IllegalAccessException, JSONException, SecurityException, IllegalArgumentException {
        Prop prop;
        JSONObject jSONObject = new JSONObject();
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        C24750yX.A0C(declaredFields);
        for (Field field : declaredFields) {
            try {
                if (!A00.contains(field.getName()) && (prop = (Prop) field.getAnnotation(Prop.class)) != null) {
                    field.setAccessible(true);
                    int iOrdinal = prop.resType().ordinal();
                    if (iOrdinal != 6 && iOrdinal != 11 && iOrdinal != 7 && iOrdinal != 8) {
                        if (iOrdinal != 1) {
                            Object obj2 = field.get(obj);
                            if (obj2 != null) {
                                jSONObject.put(field.getName(), obj2);
                            }
                        } else {
                            String strA00 = A00(field.get(obj), 50);
                            if (strA00.length() > 0) {
                                jSONObject.put(field.getName(), strA00);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                try {
                    jSONObject.put("DUMP-ERROR", A00(e.getMessage(), 50));
                } catch (Exception unused) {
                }
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(BaseMountingView baseMountingView, C4AC c4ac, StringBuilder sb) {
        String str;
        C42051so c42051so;
        C42051so c42051so2;
        sb.append(" ");
        String str2 = ".";
        if (baseMountingView != null) {
            str = baseMountingView.getVisibility() != 0 ? "." : "V";
        }
        sb.append(str);
        sb.append((c4ac == null || (c42051so2 = c4ac.A01.A0M) == null || c42051so2.A0C != 1) ? "." : "F");
        sb.append((baseMountingView == null || !baseMountingView.isEnabled()) ? "." : "E");
        sb.append(".");
        sb.append((baseMountingView == null || !baseMountingView.isHorizontalScrollBarEnabled()) ? "." : "H");
        sb.append((baseMountingView == null || !baseMountingView.isVerticalScrollBarEnabled()) ? "." : "V");
        if (c4ac != null && (c42051so = c4ac.A01.A0M) != null && c42051so.A0K != null) {
            str2 = "C";
        }
        sb.append(str2);
        sb.append(". ..");
    }
}
