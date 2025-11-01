package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.FeH */
/* loaded from: classes7.dex */
public final class C32897FeH {
    public int A00;
    public ThreadSummary A01;
    public Integer A02;
    public String A03;

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("thread_key", this.A03);
            jSONObjectA15.put("message_count", this.A00);
            return C24750yX.A03(jSONObjectA15);
        } catch (JSONException unused) {
            return "{}";
        }
    }
}
