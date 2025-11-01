package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.orca.R;
import com.facebook.secure.securewebview.SecureWebView;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KZ3 implements Runnable {
    public static final String __redex_internal_original_name = "GenericXmaYoutubePlayerWebviewController$loadYoutubeWebview$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ C41668JlR A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public KZ3(Context context, C41668JlR c41668JlR, String str, int i, boolean z) {
        this.A02 = c41668JlR;
        this.A01 = context;
        this.A03 = str;
        this.A04 = z;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, Resources.NotFoundException, IOException {
        C41668JlR c41668JlR = this.A02;
        Context context = this.A01;
        String str = this.A03;
        boolean z = this.A04;
        int i = this.A00;
        C41668JlR.A00(c41668JlR);
        SecureWebView secureWebView = c41668JlR.A00;
        if (secureWebView != null) {
            secureWebView.onResume();
        }
        SecureWebView secureWebView2 = c41668JlR.A00;
        if (secureWebView2 != null) {
            String str2 = null;
            try {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.generic_xma_youtube_player_iframe);
                C24750yX.A0G(inputStreamOpenRawResource, 0);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                AbstractC38271lA.A00(inputStreamOpenRawResource, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                C24750yX.A0C(byteArray);
                str2 = new String(byteArray, AnonymousClass062.A05);
                inputStreamOpenRawResource.close();
            } catch (IOException e) {
                C18960nH.A0Q("GenericXmaYoutubePlayerWebviewController", e, "failed loading youtube html");
                if (str2 == null) {
                    return;
                }
            }
            JSONObject jSONObjectPut = AnonymousClass001.A15().put("videoId", str).put("playerVars", AnonymousClass001.A15().put("rel", 0).put("cc_load_policy", 1).put("fs", 0).put("origin", "https://www.messenger.com").put("enablejsapi", 1).put("modestbranding", 1).put("start", i)).put("events", AnonymousClass001.A15().put("onReady", "onPlayerReady").put("onStateChange", "onPlayerStateChange")).put(Property.ICON_TEXT_FIT_HEIGHT, "100%").put(Property.ICON_TEXT_FIT_WIDTH, "100%");
            C24750yX.A0C(jSONObjectPut);
            secureWebView2.loadDataWithBaseURL("https://www.youtube.com", AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(str2, "<<INJECTED_SKIP_AUTOPLAY>>", z ? "true" : "false"), "<<INJECTED_PLAYER_INIT_PARAMS>>", C24750yX.A03(jSONObjectPut)), AbstractC93724aA.A00(473), "UTF-8", "https://www.youtube.com");
        }
    }
}
