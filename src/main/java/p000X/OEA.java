package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OEA implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverServiceMessageHandler$onSetPlayerDataAsync$1";
    public final /* synthetic */ LID A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public OEA(LID lid, String str, JSONObject jSONObject) {
        this.A00 = lid;
        this.A01 = str;
        this.A02 = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        this.A00.A0L.A0P(this.A01, this.A02);
    }
}
