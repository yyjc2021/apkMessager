package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import org.json.JSONObject;

/* renamed from: X.2En, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C49112En {
    public long A00;
    public Integer A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;

    public static void A00(C49112En c49112En, JSONObject jSONObject) {
        c49112En.A04 = jSONObject.optString("name", null);
        c49112En.A03 = jSONObject.optString("cctype", null);
        c49112En.A05 = jSONObject.optString("policy_id", null);
        c49112En.A02 = jSONObject.has(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY) ? Integer.valueOf(jSONObject.getInt(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY)) : null;
        c49112En.A01 = jSONObject.has("sample_rate") ? Integer.valueOf(jSONObject.getInt("sample_rate")) : null;
        c49112En.A00 = jSONObject.optLong("timestamp");
    }
}
