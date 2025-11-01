package p000X;

import android.content.Intent;
import java.net.URISyntaxException;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.13g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C259613g {
    public long A00;
    public long A01;
    public Intent A02;
    public C11L A03;
    public C11L A04;
    public C11L A05;
    public C11L A06;
    public C11L A07;
    public String A08;
    public String A09;
    public String A0A;

    public static C259613g A01(Object obj) throws JSONException, URISyntaxException {
        try {
            String str = (String) obj;
            if (str.length() > 50000) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            Intent uri = Intent.parseUri(jSONObject.getString("key_intent"), 0);
            String string = jSONObject.getString("key_notifid");
            long j = jSONObject.getLong("key_timestamp_received");
            long j2 = jSONObject.getLong("key_timestamp_last_retried");
            C11L c11lA01 = jSONObject.has("key_log_event") ? C11L.A01(Boolean.valueOf(jSONObject.getBoolean("key_log_event"))) : C072009u.A00;
            C11L c11lA00 = A00("key_queue_time_ms", jSONObject);
            String strOptString = jSONObject.optString("key_job_id");
            String strOptString2 = jSONObject.optString("key_source");
            C11L c11lA002 = A00("key_mqtt_process_time_ms", jSONObject);
            C11L c11lA003 = A00("key_ttl_s", jSONObject);
            C11L c11lA012 = jSONObject.has("key_is_delivered") ? C11L.A01(Boolean.valueOf(jSONObject.getBoolean("key_is_delivered"))) : C072009u.A00;
            C259613g c259613g = new C259613g();
            c259613g.A02 = uri;
            c259613g.A09 = string;
            c259613g.A04 = c11lA01;
            c259613g.A03 = c11lA00;
            c259613g.A08 = strOptString;
            c259613g.A0A = strOptString2;
            c259613g.A05 = c11lA002;
            c259613g.A06 = c11lA003;
            c259613g.A07 = C072009u.A00;
            c259613g.A01 = j;
            c259613g.A00 = j2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (c11lA012.A04() && AnonymousClass001.A1U(c11lA012.A03())) {
                c259613g.A07 = C11L.A01(AnonymousClass001.A0K());
            }
            return c259613g;
        } catch (Exception unused) {
            return null;
        }
    }

    public static C11L A00(String str, JSONObject jSONObject) {
        return jSONObject.has(str) ? C11L.A01(Long.valueOf(jSONObject.getLong(str))) : C072009u.A00;
    }

    public String A02() throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.putOpt("key_intent", this.A02.toUri(0));
            jSONObjectA15.putOpt("key_notifid", this.A09);
            jSONObjectA15.putOpt("key_timestamp_received", Long.valueOf(this.A01));
            jSONObjectA15.putOpt("key_timestamp_last_retried", Long.valueOf(this.A00));
            C11L c11l = this.A06;
            if (c11l.A04()) {
                jSONObjectA15.putOpt("key_ttl_s", c11l.A03());
            }
            C11L c11l2 = this.A04;
            if (c11l2.A04()) {
                jSONObjectA15.putOpt("key_log_event", c11l2.A03());
            }
            jSONObjectA15.putOpt("key_job_id", this.A08);
            jSONObjectA15.putOpt("key_source", this.A0A);
            C11L c11l3 = this.A03;
            if (c11l3.A04()) {
                jSONObjectA15.putOpt("key_queue_time_ms", c11l3.A03());
            }
            C11L c11l4 = this.A05;
            if (c11l4.A04()) {
                jSONObjectA15.putOpt("key_mqtt_process_time_ms", c11l4.A03());
            }
            C11L c11l5 = this.A07;
            if (c11l5.A04()) {
                jSONObjectA15.putOpt("key_is_delivered", c11l5.A03());
            }
            String string = jSONObjectA15.toString();
            int length = string.length();
            if (length <= 50000) {
                return string;
            }
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0V("Payload size limit exceeded with ", length));
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }
}
