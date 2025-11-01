package p000X;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.webkit.URLUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HZ */
/* loaded from: classes.dex */
public abstract class C0HZ {
    /* JADX WARN: Removed duplicated region for block: B:181:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00e7 A[PHI: r10
      0x00e7: PHI (r10v8 boolean) = (r10v0 boolean), (r10v9 boolean) binds: [B:182:0x00e5, B:180:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00ed A[PHI: r10
      0x00ed: PHI (r10v7 boolean) = (r10v0 boolean), (r10v8 boolean) binds: [B:182:0x00e5, B:184:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x01f1 A[PHI: r10 r20
      0x01f1: PHI (r10v1 boolean) = (r10v7 boolean), (r10v8 boolean) binds: [B:186:0x00ef, B:184:0x00eb] A[DONT_GENERATE, DONT_INLINE]
      0x01f1: PHI (r20v0 boolean) = (r20v2 boolean), (r20v3 boolean) binds: [B:186:0x00ef, B:184:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C08800Hc A00(Intent intent, C0HY c0hy, C0HY c0hy2) throws JSONException {
        C08800Hc c08800HcA00;
        Object obj;
        int size;
        List listUnmodifiableList;
        Object obj2;
        String string;
        Pattern pattern;
        Uri uri;
        if (intent == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList();
        jSONObject.put("action", intent.getAction());
        jSONObject.put("package", intent.getPackage());
        jSONObject.put("type", intent.getType());
        Uri data = intent.getData();
        if (data != null) {
            arrayList.add(data);
            jSONObject.put("data", new C0Ha().A03(data, c0hy).A01());
        }
        ClipData clipDataA00 = AbstractC08790Hb.A00(intent);
        if (clipDataA00 != null) {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < clipDataA00.getItemCount(); i++) {
                ClipData.Item itemAt = clipDataA00.getItemAt(i);
                if (itemAt != null && (uri = itemAt.getUri()) != null) {
                    arrayList.add(uri);
                    jSONArray.put(new C0Ha().A03(uri, c0hy).A01());
                }
            }
            jSONObject.put("clip_data", jSONArray);
        }
        Set<String> categories = intent.getCategories();
        if (categories != null && !categories.isEmpty()) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator<String> it = categories.iterator();
            while (it.hasNext()) {
                jSONArray2.put(it.next());
            }
            jSONObject.put("categories", jSONArray2);
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            jSONObject.put("component_name", component.toString());
        }
        Rect sourceBounds = intent.getSourceBounds();
        if (sourceBounds != null) {
            jSONObject.put("source_bounds", sourceBounds.toString());
        }
        Bundle extras = intent.getExtras();
        if (extras != null && extras.size() > 0) {
            C0Ha c0Ha = new C0Ha();
            JSONArray jSONArray3 = new JSONArray();
            if (c0hy2 != null) {
                boolean z = true;
                if (!c0hy2.A02) {
                    z = false;
                    if (c0hy2 != null) {
                        boolean z2 = true;
                        if (!c0hy2.A04) {
                            z2 = false;
                            if (c0hy2 == null) {
                                size = 0;
                                listUnmodifiableList = Collections.emptyList();
                            } else {
                                List list = c0hy2.A00;
                                size = Collections.unmodifiableList(list).size();
                                listUnmodifiableList = Collections.unmodifiableList(list);
                            }
                            for (String str : extras.keySet()) {
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    obj2 = extras.get(str);
                                } catch (BadParcelableException unused) {
                                    obj2 = null;
                                }
                                String canonicalName = obj2 == null ? "" : obj2.getClass().getCanonicalName();
                                jSONObject2.put("name", str);
                                jSONObject2.put("value_type", canonicalName);
                                if (obj2 == null) {
                                    string = "";
                                } else {
                                    string = obj2.toString();
                                    if (URLUtil.isValidUrl(string) && c0hy != null) {
                                        string = AnonymousClass089.A00(c0Ha.A03(Uri.parse(string), c0hy));
                                    }
                                }
                                if (z) {
                                    jSONObject2.put("value", string);
                                } else if (z2 && c0hy2 != null && size > 0) {
                                    int i2 = 0;
                                    do {
                                        List list2 = (List) listUnmodifiableList.get(i2);
                                        int size2 = list2.size();
                                        z = false;
                                        if (size2 != 0 && list2.get(0) != null && str != null && ((Pattern) list2.get(0)).matcher(str).matches() && size2 != 1 && list2.get(1) != null && canonicalName != null && ((Pattern) list2.get(1)).matcher(canonicalName).matches() && size2 != 2 && (pattern = (Pattern) list2.get(2)) != null) {
                                            Matcher matcher = pattern.matcher(obj2 == null ? "" : obj2.toString());
                                            if (matcher.matches()) {
                                                int iGroupCount = matcher.groupCount();
                                                if (iGroupCount > 0) {
                                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                                    for (int i3 = 1; i3 < iGroupCount; i3++) {
                                                        sbA0k.append(matcher.group(i2));
                                                        sbA0k.append(';');
                                                    }
                                                    string = AnonymousClass001.A0e(matcher.group(iGroupCount), sbA0k);
                                                } else {
                                                    string = matcher.group(0);
                                                }
                                                jSONObject2.put("value", string);
                                            }
                                        }
                                        i2++;
                                    } while (i2 < size);
                                }
                                jSONArray3.put(jSONObject2);
                            }
                            jSONObject.put("extra_names", jSONArray3);
                        }
                    }
                }
            }
        }
        Intent selector = intent.getSelector();
        if (selector != null && (c08800HcA00 = A00(selector, c0hy, c0hy2)) != null && (obj = c08800HcA00.A01) != null) {
            jSONObject.put("selector", obj);
        }
        if (intent.getFlags() > 0) {
            jSONObject.put("flags", intent.getFlags());
        }
        C08800Hc c08800Hc = new C08800Hc();
        c08800Hc.A01 = jSONObject;
        c08800Hc.A00 = arrayList;
        return c08800Hc;
    }
}
