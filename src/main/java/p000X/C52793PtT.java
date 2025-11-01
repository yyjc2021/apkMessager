package p000X;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.PtT, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52793PtT {
    public long A00;
    public long A01;
    public long A02;
    public EnumC52167Pdx A03;
    public AbstractC82143rW A04;
    public Integer A05;
    public Integer A06;
    public String A07;
    public StackTraceElement[] A08;

    public final JSONObject A00() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        AbstractC82143rW abstractC82143rW = this.A04;
        jSONObjectA15.put("renderStateId", abstractC82143rW.A01);
        Object obj = abstractC82143rW.A04.get("name");
        if (obj != null) {
            jSONObjectA15.put("name", obj);
        }
        jSONObjectA15.put("startTime", this.A02);
        jSONObjectA15.put("endTime", this.A00);
        if (this.A08 != null) {
            jSONObjectA15.put("stacktraceDumpTs", this.A01);
            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
            StackTraceElement[] stackTraceElementArr = this.A08;
            if (stackTraceElementArr != null) {
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    jSONArrayA12.put(stackTraceElement.toString());
                }
            }
            jSONObjectA15.put("stacktrace", jSONArrayA12);
            jSONObjectA15.put("threadName", this.A07);
            jSONObjectA15.put("threadPriority", this.A06);
            jSONObjectA15.put("mainThreadPriority", this.A05);
        }
        EnumC52167Pdx enumC52167Pdx = this.A03;
        if (enumC52167Pdx != null) {
            jSONObjectA15.put("debugErrorCode", enumC52167Pdx);
        }
        return jSONObjectA15;
    }
}
