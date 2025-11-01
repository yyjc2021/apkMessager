package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OCB implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverWebViewBase$evaluate$1";
    public final /* synthetic */ M16 A00;
    public final /* synthetic */ JSONObject A01;

    public OCB(M16 m16, JSONObject jSONObject) {
        this.A01 = jSONObject;
        this.A00 = m16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.evaluateJavascript(StringFormatUtil.formatStrLocaleSafe("e = new Event('message');e.data = %s;window.dispatchEvent(e);", this.A01), null);
    }
}
