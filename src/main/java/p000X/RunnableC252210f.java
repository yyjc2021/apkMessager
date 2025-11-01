package p000X;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC252210f implements Runnable {
    public static final String __redex_internal_original_name = "CounterAnalytics$UploadEventsTask";
    public final /* synthetic */ C252310g A00;

    public RunnableC252210f(C252310g c252310g) {
        this.A00 = c252310g;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        C252310g c252310g = this.A00;
        Executor executor = C252310g.A04;
        C252410h c252410h = c252310g.A02;
        Map map = c252410h.A05;
        String string = "";
        if (!map.isEmpty()) {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            try {
                long j = c252410h.A01;
                c252410h.A01 = 1 + j;
                jSONObjectA15.put("seq", j);
                jSONObjectA15.put("time", C10W.A00(System.currentTimeMillis()));
                JSONArray jSONArray = new JSONArray();
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    jSONArray.put(((C10Y) it.next()).A01());
                }
                jSONObjectA15.put("data", jSONArray);
                jSONObjectA15.put("log_type", "client_event");
                jSONObjectA15.put("app_id", c252410h.A02);
                jSONObjectA15.put("app_ver", c252410h.A03);
                jSONObjectA15.put("build_num", c252410h.A04);
                jSONObjectA15.put("session_id", c252410h.A06);
                string = jSONObjectA15.toString();
            } catch (JSONException e) {
                C18960nH.A0R("CounterSession", e, "Failed to serialize");
            }
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            int iA00 = c252310g.A01.A00(string);
            if (iA00 != 200) {
                C18960nH.A0N("CounterAnalytics", "Unsuccessful upload. response code=%d", Integer.valueOf(iA00));
            } else {
                c252410h.A05.clear();
                c252410h.A00 = 0;
            }
        } catch (Exception e2) {
            C18960nH.A0I("CounterAnalytics", "Unsuccessful upload.", e2);
        }
    }
}
