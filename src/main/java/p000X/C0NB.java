package p000X;

import android.text.TextUtils;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NB, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0NB {
    public final List A00 = new LinkedList();

    public synchronized void A01(C12D c12d) {
        this.A00.add(c12d);
    }

    public final synchronized void A02(JSONObject jSONObject) {
        for (C12D c12d : this.A00) {
            try {
                String strB1B = c12d.B1B();
                if (!TextUtils.isEmpty(strB1B)) {
                    jSONObject.put("host_name_v6", strB1B);
                }
                String strAYt = c12d.AYt();
                if (!TextUtils.isEmpty(strAYt)) {
                    jSONObject.put("analytics_endpoint", strAYt);
                }
                Object objAxY = c12d.AxY();
                if (objAxY != null) {
                    jSONObject.put("background_keepalive_interval_persistent_sec", objAxY);
                }
                Object objAxb = c12d.Axb();
                if (objAxb != null) {
                    jSONObject.put("mqtt_connect_timeout_sec", objAxb);
                }
                Object objAxa = c12d.Axa();
                if (objAxa != null) {
                    jSONObject.put("response_timeout_sec", objAxa);
                }
                Object objB5i = c12d.B5i();
                if (objB5i != null) {
                    jSONObject.put("ping_delay_s", objB5i);
                }
                Object objAxZ = c12d.AxZ();
                if (objAxZ != null) {
                    jSONObject.put("foreground_keepalive_interval_sec", objAxZ);
                }
                Object objBDd = c12d.BDd();
                if (objBDd != null) {
                    jSONObject.put("short_mqtt_connection_sec", objBDd);
                }
            } catch (JSONException unused) {
            }
        }
    }

    public abstract C07780Cf A03();

    public abstract void A04();

    public abstract void A05();
}
