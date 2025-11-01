package p000X;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import com.facebook.secure.securewebview.SecureWebView;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class M16 extends SecureWebView {
    public Handler A00;
    public C176248Ks A01;
    public InterfaceC50478OUp A02;
    public String A03;
    public List A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public static void A00(M16 m16) {
        m16.A02 = NzS.A00;
        m16.A04 = new ArrayList();
        m16.A00 = new Handler();
        C21210rH c21210rH = new C21210rH();
        c21210rH.A02();
        ((SecureWebView) m16).A01 = c21210rH.A01();
        m16.setFocusable(true);
        m16.setFocusableInTouchMode(true);
        m16.getSettings().setJavaScriptEnabled(true);
        m16.getSettings().setMinimumFontSize(1);
        m16.getSettings().setMinimumLogicalFontSize(1);
        m16.getSettings().setSupportZoom(true);
        m16.getSettings().setMediaPlaybackRequiresUserGesture(false);
        CookieManager.getInstance().setAcceptThirdPartyCookies(m16, true);
        m16.A06(new M19(m16, 2));
        m16.getSettings().setDomStorageEnabled(true);
        m16.getSettings().setCacheMode(-1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final void A09(MJD mjd, Object obj) throws JSONException, MM1 {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            AbstractC44814L6t.A1R(mjd, "type", jSONObjectA15);
            jSONObjectA15.put("content", obj);
            jSONObjectA15.put(Property.SYMBOL_Z_ORDER_SOURCE, "android");
            this.A00.post(new OCB(this, jSONObjectA15));
        } catch (JSONException unused) {
            String strA0Z = AnonymousClass001.A0Z(mjd, "Unexpected exception while constructing JSONObject to be dispatched to Javascript: ", AnonymousClass001.A0k());
            C24750yX.A0G(strA0Z, 1);
            MM1 mm1 = new MM1();
            mm1.logMessage = strA0Z;
            throw mm1;
        }
    }

    public final void A0A(String str, String str2, String str3) throws JSONException, MM1 {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("code", str3);
            jSONObjectA152.put("message", str2);
            jSONObjectA15.put("promiseID", str);
            jSONObjectA15.put("data", jSONObjectA152);
            A09(MJD.A0I, jSONObjectA15);
        } catch (JSONException unused) {
            MM1 mm1 = new MM1();
            mm1.logMessage = "Unexpected exception while constructing JSONObject to be dispatched to Javascript: rejectPromise";
            throw mm1;
        }
    }

    public final void A0B(String str, List list) {
        this.A05 = false;
        this.A07 = false;
        this.A02.Bfp(EnumC46668MKu.A0Q);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("Referer", str);
        C18960nH.A0F("QuicksilverWebViewActivity", "Before load");
        if (list == null) {
            loadUrl(str, mapA0w);
        } else {
            SecureWebView.A04(this, AbstractC13030bB.A00, str, list, mapA0w);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-1385922162);
        C24750yX.A0G(motionEvent, 0);
        if (!this.A07 && this.A05) {
            this.A07 = true;
            this.A02.Bfp(EnumC46668MKu.A13);
        }
        if (this.A06) {
            ViewParent parent = getParent();
            C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            int action = motionEvent.getAction();
            if (action == 0) {
                viewGroup.requestDisallowInterceptTouchEvent(true);
            } else if (action == 1 || action == 3) {
                viewGroup.requestDisallowInterceptTouchEvent(false);
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-1175665964, iA05);
        return zOnTouchEvent;
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(1483105426);
        if (i != 8) {
            super.onWindowVisibilityChanged(0);
        }
        C0DX.A0C(-767418557, iA06);
    }
}
