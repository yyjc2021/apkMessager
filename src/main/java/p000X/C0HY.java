package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0HY {
    public final List A00;
    public final List A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0HY A00(String str, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("keep_all_value")) {
                z = jSONObject.getBoolean("keep_all_value");
            }
            if (jSONObject.has("keep_value_with_config")) {
                z2 = jSONObject.getBoolean("keep_value_with_config");
            }
            if (jSONObject.has("preserve_encoding")) {
                z3 = jSONObject.getBoolean("preserve_encoding");
            }
            boolean z4 = jSONObject.has("keep_path_with_config") && jSONObject.getBoolean("keep_path_with_config");
            List listEmptyList = Collections.emptyList();
            if (jSONObject.has("matchers")) {
                listEmptyList = A01(jSONObject.getJSONArray("matchers"), i);
            }
            List listEmptyList2 = Collections.emptyList();
            if (jSONObject.has("path_matchers")) {
                listEmptyList2 = A01(jSONObject.getJSONArray("path_matchers"), 3);
            }
            if (z2) {
                if (z) {
                    throw AnonymousClass001.A0P("We cannot keep all value and keep value based on config.");
                }
                if (listEmptyList.isEmpty()) {
                    throw AnonymousClass001.A0P("Field matchers cannot be empty when we are keeping value baesd on config.");
                }
            }
            return new C0HY(listEmptyList, listEmptyList2, z, z2, z3, z4);
        } catch (JSONException unused) {
            return null;
        }
    }

    public C0HY(List list, List list2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A02 = z;
        this.A04 = z2;
        this.A00 = list;
        this.A05 = z3;
        this.A03 = z4;
        this.A01 = list2;
    }

    public static ArrayList A01(JSONArray jSONArray, int i) {
        JSONArray jSONArray2;
        ArrayList arrayListA0u = AnonymousClass001.A0u(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length() && (jSONArray2 = jSONArray.getJSONArray(i2)) != null && jSONArray2.length() == i; i2++) {
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(i);
            for (int i3 = 0; i3 < i; i3++) {
                arrayListA0u2.add(Pattern.compile(jSONArray2.getString(i3)));
            }
            arrayListA0u.add(arrayListA0u2);
        }
        return arrayListA0u;
    }
}
