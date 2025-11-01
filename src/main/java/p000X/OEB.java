package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OEB implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverWebviewService$getAdActionListenerForPromise$1$onResolve$1";
    public final /* synthetic */ QuicksilverWebviewService A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public OEB(QuicksilverWebviewService quicksilverWebviewService, String str, JSONObject jSONObject) {
        this.A00 = quicksilverWebviewService;
        this.A01 = str;
        this.A02 = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.CsM(this.A01, this.A02);
    }
}
