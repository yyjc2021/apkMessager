package p000X;

import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.14i */
/* loaded from: classes.dex */
public final class C262414i {
    public int A00;
    public EnumC24480xt A01;
    public Boolean A02;
    public Boolean A03;
    public Boolean A04;
    public Byte A05;
    public Integer A06;
    public Integer A07;
    public Long A08;
    public Long A09;
    public Long A0A;
    public Long A0B;
    public Long A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public List A0K;
    public Map A0L;

    public static Long A00(Integer num, JSONObject jSONObject) {
        String strA00 = AbstractC261714b.A00(num);
        if (jSONObject.has(strA00)) {
            return Long.valueOf(jSONObject.optLong(strA00));
        }
        return null;
    }

    public static String A01(Integer num, JSONObject jSONObject) {
        String strA00 = AbstractC261714b.A00(num);
        if (jSONObject.has(strA00)) {
            return jSONObject.optString(strA00);
        }
        return null;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ConnectPayloadUserName {");
        sbA0k.append("user_id = <redacted>, ");
        sbA0k.append("user_agent = ");
        sbA0k.append(this.A0J);
        sbA0k.append(", ");
        sbA0k.append("capabilities = ");
        sbA0k.append(this.A08);
        sbA0k.append(", ");
        sbA0k.append("mqtt_session_id = ");
        sbA0k.append(this.A0B);
        sbA0k.append(", ");
        sbA0k.append("network_type = ");
        Integer num = this.A07;
        sbA0k.append(num);
        sbA0k.append(", ");
        sbA0k.append("network_subtype = ");
        sbA0k.append(num);
        sbA0k.append(", ");
        sbA0k.append("chat_on = ");
        sbA0k.append(this.A02);
        sbA0k.append(", ");
        sbA0k.append("no_auto_fg = ");
        sbA0k.append(this.A04);
        sbA0k.append(", ");
        sbA0k.append("device_client_id = <redacted>");
        sbA0k.append(", ");
        sbA0k.append("device_client_secret = <redacted>");
        sbA0k.append(", ");
        sbA0k.append("fg_keepalive = ");
        sbA0k.append(this.A03);
        sbA0k.append(", ");
        sbA0k.append("client_type = ");
        sbA0k.append(this.A0E);
        sbA0k.append(", ");
        sbA0k.append("app_id = ");
        sbA0k.append(this.A0D);
        sbA0k.append(", ");
        sbA0k.append("connect_payload_hash = ");
        sbA0k.append(this.A0F);
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
