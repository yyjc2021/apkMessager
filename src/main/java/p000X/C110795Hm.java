package p000X;

import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5Hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110795Hm {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public Map A0E = AnonymousClass001.A0w();
    public Map A0F = AnonymousClass001.A0w();
    public C110805Hn A06 = new C110805Hn();
    public List A0D = AnonymousClass001.A0t();

    public static C110805Hn A00(JSONObject jSONObject) throws JSONException {
        try {
            boolean z = jSONObject.getBoolean("is_jio_headers_enabled");
            String string = jSONObject.getString("header_request_api");
            String string2 = jSONObject.getString("api_key");
            String string3 = jSONObject.getString("msisdn_cached_time");
            String string4 = jSONObject.getString("encrypted_device_id");
            C110805Hn c110805Hn = new C110805Hn();
            c110805Hn.A04 = z;
            c110805Hn.A03 = string;
            c110805Hn.A00 = string2;
            c110805Hn.A01 = string3;
            c110805Hn.A02 = string4;
            return c110805Hn;
        } catch (JSONException unused) {
            return new C110805Hn();
        }
    }
}
