package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OCA implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverWebView$sendMessage$1";
    public final /* synthetic */ M17 A00;
    public final /* synthetic */ JSONObject A01;

    public OCA(M17 m17, JSONObject jSONObject) {
        this.A01 = jSONObject;
        this.A00 = m17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.evaluateJavascript(StringFormatUtil.formatStrLocaleSafe("e = new Event('message');e.data = %s;window.dispatchEvent(e);", this.A01), null);
    }
}
