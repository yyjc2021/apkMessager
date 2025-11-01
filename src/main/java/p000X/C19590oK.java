package p000X;

import android.content.Intent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.0oK */
/* loaded from: classes.dex */
public final class C19590oK {
    public C19360nw A00;
    public Map A01;
    public C09C[] A02;

    public static C19590oK A00(JSONObject jSONObject) {
        String string;
        if (jSONObject == null) {
            return null;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        C09C[] c09cArrA00 = new C09C[0];
        try {
            Iterator<String> itKeys = jSONObject.keys();
            C19360nw c19360nwA00 = null;
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                if (!strA0h.equals("selector_config")) {
                    if (strA0h.equals("clip_data")) {
                        c19360nwA00 = C19360nw.A00(jSONObject.getJSONObject("clip_data"));
                    } else if (jSONObject.has(strA0h)) {
                        mapA0w.put(strA0h, C19480o8.A00(jSONObject.get(strA0h)));
                    }
                }
            }
            if (jSONObject.has("selector_config") && (string = jSONObject.getString("selector_config")) != null) {
                c09cArrA00 = C09C.A00(string);
            }
            if (mapA0w.isEmpty()) {
                return null;
            }
            int length = c09cArrA00.length;
            C19590oK c19590oK = new C19590oK();
            c19590oK.A01 = mapA0w;
            if (length > 0) {
                c19590oK.A02 = c09cArrA00;
            } else {
                c19590oK.A02 = null;
            }
            c19590oK.A00 = c19360nwA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c19590oK;
        } catch (IllegalArgumentException | JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x0101, code lost:
    
        r7 = r12.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0103, code lost:
    
        if (r7 == null) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0109, code lost:
    
        if (r14.has("clip_data") == false) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x010b, code lost:
    
        r8 = r14.getJSONArray("clip_data");
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x010f, code lost:
    
        if (r8 == null) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0111, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0116, code lost:
    
        if (r6 >= r8.length()) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0118, code lost:
    
        r5 = r8.getJSONObject(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x011c, code lost:
    
        r3 = p000X.AnonymousClass001.A12(r7.A00);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0126, code lost:
    
        if (r3.hasNext() == false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0128, code lost:
    
        r0 = p000X.AnonymousClass001.A13(r3);
        r2 = p000X.AnonymousClass001.A0j(r0);
        r1 = (p000X.C19480o8) r0.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x013a, code lost:
    
        if (r5.has(r2) == false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0144, code lost:
    
        if (p000X.C19480o8.A01(r1, r5.getString(r2)) != false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0149, code lost:
    
        r3 = r12.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x014b, code lost:
    
        if (r3 == null) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x014d, code lost:
    
        r2 = r3.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x014e, code lost:
    
        if (r2 <= 0) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0150, code lost:
    
        if (r13 == null) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0152, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0159, code lost:
    
        if (r3[r1].A01(r13, null) == false) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x015b, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x015d, code lost:
    
        if (r1 >= r2) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0163, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(Intent intent, JSONObject jSONObject) throws JSONException, NumberFormatException {
        JSONArray jSONArray;
        int i;
        JSONArray jSONArray2;
        int i2;
        String string;
        try {
            Iterator itA12 = AnonymousClass001.A12(this.A01);
            loop0: while (true) {
                if (!itA12.hasNext()) {
                    break;
                }
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                if ("categories".equals(strA0j)) {
                    if (jSONObject.has(strA0j) && (jSONArray = jSONObject.getJSONArray(strA0j)) != null) {
                        C19480o8 c19480o8 = (C19480o8) entryA13.getValue();
                        while (i < jSONArray.length()) {
                            i = C19480o8.A01(c19480o8, jSONArray.getString(i)) ? 0 : i + 1;
                        }
                        break loop0;
                    }
                    break;
                }
                if ("extra_names".equals(strA0j)) {
                    if (jSONObject.has(strA0j) && (jSONArray2 = jSONObject.getJSONArray(strA0j)) != null) {
                        C19480o8 c19480o82 = (C19480o8) entryA13.getValue();
                        Map map = this.A01;
                        C19480o8 c19480o83 = map.containsKey("extra_value_types") ? (C19480o8) map.get("extra_value_types") : null;
                        while (i2 < jSONArray2.length()) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                            String string2 = jSONObject2.has("name") ? jSONObject2.getString("name") : "";
                            String string3 = jSONObject2.has("value_type") ? jSONObject2.getString("value_type") : "";
                            i2 = (C19480o8.A01(c19480o82, string2) && (c19480o83 == null ? string3.equals("") : C19480o8.A01(c19480o83, string3))) ? 0 : i2 + 1;
                        }
                        break loop0;
                    }
                    break;
                }
                if ("extra_value_types".equals(strA0j)) {
                    continue;
                } else if ("flags".equals(strA0j)) {
                    int i3 = jSONObject.has(strA0j) ? jSONObject.getInt(strA0j) : 0;
                    int i4 = Integer.parseInt(((C19480o8) entryA13.getValue()).A00.toString());
                    if (i3 != i4 && (i3 & i4) <= 0) {
                        break;
                    }
                } else {
                    if (jSONObject.has(strA0j)) {
                        string = jSONObject.getString(strA0j);
                        if (string == null) {
                            break;
                        }
                    } else {
                        string = "";
                    }
                    if (!C19480o8.A01((C19480o8) entryA13.getValue(), string)) {
                        break;
                    }
                }
            }
        } catch (NumberFormatException | JSONException unused) {
        }
        return false;
        int i5 = i5 + 1;
    }
}
