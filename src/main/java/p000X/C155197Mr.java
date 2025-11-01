package p000X;

import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.7Mr */
/* loaded from: classes4.dex */
public final class C155197Mr extends Exception {
    public String mNativeStackTrace;
    public Map mThreadStackTraces;

    public JSONObject A00() {
        if (this.mThreadStackTraces == null) {
            return null;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONObjectA15.put("message", getMessage());
            jSONObjectA15.put("threads", jSONArray);
            Iterator itA12 = AnonymousClass001.A12(this.mThreadStackTraces);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                Thread thread = (Thread) entryA13.getKey();
                jSONObjectA152.put("name", thread.getName());
                jSONObjectA152.put("priority", thread.getPriority());
                JSONArray jSONArray2 = new JSONArray();
                for (StackTraceElement stackTraceElement : (StackTraceElement[]) entryA13.getValue()) {
                    jSONArray2.put(stackTraceElement.toString());
                }
                jSONObjectA152.put(AnonymousClass000.A00(10), jSONArray2);
                jSONArray.put(jSONObjectA152);
            }
        } catch (Throwable unused) {
        }
        return jSONObjectA15;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this;
    }
}
