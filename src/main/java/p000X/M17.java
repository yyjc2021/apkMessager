package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.secure.securewebview.SecureWebView;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class M17 extends SecureWebView implements InterfaceC50565OYz {
    public int A00;
    public long A01;
    public long A02;
    public Context A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public NH0 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;

    private final void A00(String str, Object obj) throws JSONException {
        if (this.A0F) {
            return;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("type", str);
            jSONObjectA15.put("content", obj);
            jSONObjectA15.put(Property.SYMBOL_Z_ORDER_SOURCE, "android");
        } catch (JSONException e) {
            ((NP2) C273418w.A0D(this.A0B)).A0L("send_message_error", "Unexpected exception while constructing JSONObject to be dispatched to Javascript.", e);
        }
        C273418w.A07(this.A04).A06(new OCA(this, jSONObjectA15));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // p000X.InterfaceC50565OYz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Be5(String str) {
        String str2;
        ImmutableList immutableListA00;
        if (this.A0F) {
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("Referer", str);
        C48215Mw4 c48215Mw4 = this.A0E.A09;
        if (c48215Mw4 == null || !c48215Mw4.A0u) {
            C14000cq c14000cq = new C14000cq();
            c14000cq.A05("https");
            c14000cq.A02("facebook.com");
            c14000cq.A04("/games/instant/console/");
            if (c14000cq.A00().A01(C0C4.A04(str))) {
                QuicksilverIntentExtras quicksilverIntentExtras = this.A0E.A0A;
                Uri.Builder builderAppendQueryParameter = AbstractC44811L6q.A03(str).appendQueryParameter("entry_point", quicksilverIntentExtras == null ? "" : quicksilverIntentExtras.A0M);
                C24750yX.A0C(builderAppendQueryParameter);
                str = C24750yX.A03(builderAppendQueryParameter.build());
                setWebChromeClient(new LJ7());
                if (AbstractC44813L6s.A0C(this.A05) == ViewerContext.A01 || (str2 = AbstractC44813L6s.A0C(this.A05).mSessionCookiesString) == null || (immutableListA00 = ((C43Z) C273418w.A0D(this.A0C)).A00(str2)) == null) {
                    if (C53A.A02(C0C4.A04(str))) {
                        C273418w.A0G(this.A06);
                        if (this.A03 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ((NP2) C273418w.A0D(this.A0B)).A0J("cloud_webview_authentication_failure", "Auth failed");
                        return;
                    }
                    return;
                }
                CookieManager cookieManager = CookieManager.getInstance();
                C4GG c4ggA0e = C18N.A0e(immutableListA00);
                while (c4ggA0e.hasNext()) {
                    cookieManager.setCookie(str, c4ggA0e.next().toString());
                }
                cookieManager.flush();
            }
        }
        loadUrl(str, mapA0w);
    }

    @Override // p000X.InterfaceC50565OYz
    public void Cmi(String str, String str2, String str3) throws JSONException {
        C24750yX.A0G(str, 0);
        if (this.A0F) {
            return;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("code", str3);
            jSONObjectA152.put("message", str2);
            jSONObjectA15.put("promiseID", str);
            jSONObjectA15.put("data", jSONObjectA152);
            CvB(MJD.A0I, jSONObjectA15);
        } catch (JSONException e) {
            ((NP2) C273418w.A0D(this.A0B)).A0L("send_message_error", "Unexpected exception while constructing JSONObject to be dispatched to Javascript.", e);
        }
    }

    @Override // p000X.InterfaceC50565OYz
    public void CsM(String str, Object obj) throws JSONException {
        C24750yX.A0G(str, 0);
        if (this.A0F) {
            return;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("promiseID", str);
            jSONObjectA15.put("data", obj);
            CvB(MJD.A0L, jSONObjectA15);
        } catch (JSONException e) {
            ((NP2) C273418w.A0D(this.A0B)).A0L("send_message_error", "Unexpected exception while constructing JSONObject to be dispatched to Javascript.", e);
            Cmi(str, "Internal error while trying to resolve the promise.", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        }
    }

    @Override // p000X.InterfaceC50565OYz
    public void CvA(MJD mjd) throws JSONException {
        C24750yX.A0G(mjd, 0);
        if (this.A0F) {
            return;
        }
        CvB(mjd, "");
    }

    @Override // p000X.InterfaceC50565OYz
    public void CvB(MJD mjd, Object obj) throws JSONException {
        C24750yX.A0G(mjd, 0);
        A00(mjd.toString(), obj);
    }

    @Override // p000X.InterfaceC50565OYz
    public void DAa() throws JSONException {
        A00("OPEN_SOFT_KEYBOARD", "");
    }

    @Override // android.webkit.WebView, p000X.InterfaceC50565OYz
    public void destroy() {
        if (this.A0F) {
            return;
        }
        this.A0F = true;
        C24750yX.areEqual(Thread.currentThread(), AbstractC36437HSs.A15());
        removeJavascriptInterface("QuicksilverAndroid");
        super.destroy();
    }

    @Override // android.webkit.WebView, p000X.InterfaceC50565OYz
    public void onPause() throws JSONException {
        if (this.A0F) {
            return;
        }
        super.onPause();
        CvA(MJD.A0C);
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-590966509);
        C24750yX.A0G(motionEvent, 0);
        if (!this.A0H && this.A01 != 0) {
            this.A0H = true;
            ((NP2) C273418w.A0D(this.A0B)).A0A(EnumC46668MKu.A13);
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-905827712, iA05);
        return zOnTouchEvent;
    }
}
