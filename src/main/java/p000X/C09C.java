package p000X;

import android.content.Intent;
import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.09C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C09C {
    public static final C09C[] A04 = new C09C[0];
    public final C19590oK A00;
    public final C19590oK A01;
    public final C19360nw A02;
    public final Pattern A03;

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0027, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097 A[Catch: JSONException -> 0x00ad, TryCatch #0 {JSONException -> 0x00ad, blocks: (B:15:0x0017, B:18:0x001d, B:20:0x0023, B:21:0x0027, B:23:0x002d, B:24:0x0039, B:26:0x003f, B:27:0x004b, B:29:0x004f, B:31:0x0057, B:42:0x0084, B:32:0x005c, B:34:0x0064, B:35:0x0069, B:37:0x0071, B:38:0x0076, B:40:0x007e, B:50:0x009a, B:51:0x009e, B:54:0x00a4, B:49:0x0097, B:11:0x000e, B:14:0x0015), top: B:60:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(Intent intent, C08800Hc c08800Hc) {
        List<Uri> list;
        C19360nw c19360nw;
        C19590oK c19590oK;
        String authority;
        if (intent != null || c08800Hc != null) {
            if (c08800Hc != null) {
                list = c08800Hc.A00;
                c19360nw = this.A02;
                if (c19360nw == null) {
                    JSONObject jSONObject = c08800Hc != null ? null : c08800Hc.A01;
                    Intent selector = intent != null ? intent.getSelector() : null;
                    c19590oK = this.A01;
                    if (c19590oK != null) {
                        return true;
                    }
                    if (jSONObject != null) {
                        return c19590oK.A01(selector, jSONObject);
                    }
                } else if (list != null && !list.isEmpty()) {
                    for (Uri uri : list) {
                        Iterator itA12 = AnonymousClass001.A12(c19360nw.A00);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            String strA0j = AnonymousClass001.A0j(entryA13);
                            switch (strA0j.hashCode()) {
                                case -907987547:
                                    if (strA0j.equals("scheme")) {
                                        authority = uri.getScheme();
                                        break;
                                    }
                                    break;
                                case 3433509:
                                    if (strA0j.equals("path")) {
                                        authority = uri.getPath();
                                        break;
                                    }
                                    break;
                                case 107944136:
                                    if (strA0j.equals("query")) {
                                        authority = uri.getQuery();
                                        break;
                                    }
                                    break;
                                case 1475610435:
                                    if (strA0j.equals("authority")) {
                                        authority = uri.getAuthority();
                                        break;
                                    }
                                    break;
                            }
                            if (authority != null && C19480o8.A01((C19480o8) entryA13.getValue(), authority)) {
                            }
                        }
                        if (c08800Hc != null) {
                        }
                        if (intent != null) {
                        }
                        c19590oK = this.A01;
                        if (c19590oK != null) {
                        }
                    }
                }
            } else {
                if (intent == null) {
                    c08800Hc = null;
                } else {
                    try {
                        c08800Hc = C0HZ.A00(intent, null, null);
                        if (c08800Hc == null) {
                        }
                        list = c08800Hc.A00;
                        c19360nw = this.A02;
                        if (c19360nw == null) {
                        }
                    } catch (JSONException unused) {
                        return false;
                    }
                }
                list = null;
                c19360nw = this.A02;
                if (c19360nw == null) {
                }
            }
        }
        return false;
    }

    public static C09C[] A00(String str) {
        if (str == null) {
            return A04;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                C09C[] c09cArr = new C09C[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    C19590oK c19590oKA00 = null;
                    String string = jSONObject.has("endpoint_name") ? jSONObject.getString("endpoint_name") : null;
                    C19590oK c19590oKA002 = jSONObject.has("caller_info") ? C19590oK.A00(jSONObject.getJSONObject("caller_info")) : null;
                    C19360nw c19360nwA00 = jSONObject.has("uri_component") ? C19360nw.A00(jSONObject.getJSONObject("uri_component")) : null;
                    if (jSONObject.has("intent_field")) {
                        c19590oKA00 = C19590oK.A00(jSONObject.getJSONObject("intent_field"));
                    }
                    c09cArr[i] = new C09C(c19590oKA002, c19590oKA00, c19360nwA00, string);
                }
                return c09cArr;
            }
        } catch (JSONException unused) {
        }
        return A04;
    }

    @NeverInline
    public C09C(C19590oK c19590oK, C19590oK c19590oK2, C19360nw c19360nw, String str) {
        this.A03 = str == null ? null : Pattern.compile(str, 32);
        this.A01 = c19590oK2;
        this.A00 = c19590oK;
        this.A02 = c19360nw;
    }
}
