package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.autofill.AutofillManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import com.facebook.browser.lite.HotInstanceManagerForWebView$ApplicationScopeWebViewContext;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p000X.AbstractC93734aB;
import p000X.C18960nH;
import p000X.NKV;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MYK {
    public Activity A00;
    public Intent A01;
    public NG3 A02;
    public C48706NLt A03;
    public OZQ A04;
    public C47661Mm7 A05;
    public OY0 A06;
    public C48408N3o A07;
    public String A08;
    public boolean A09;
    public boolean A0A;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d9  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.LVK, X.MZn] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LVK A00() {
        Context context;
        LVJ lvj;
        M1G m1g;
        boolean booleanExtra;
        WebSettings webSettingsA04;
        C47661Mm7 c47661Mm7;
        String stringExtra;
        String strA0Z;
        StringBuilder sbA0k;
        int length;
        C48408N3o c48408N3o;
        C48706NLt c48706NLt;
        NG3 ng3;
        ArrayList parcelableArrayListExtra;
        Intent intent;
        int intExtra;
        M1G m1g2;
        String stringExtra2;
        MOC c45049LMb;
        C48216Mw7 c48216Mw7;
        String strGroup;
        C48216Mw7 c48216Mw72;
        C47661Mm7 c47661Mm72;
        C48216Mw7 c48216Mw73;
        boolean z;
        MUl mUl;
        Nl6 nl6;
        Nl6 nl62;
        C48216Mw7 c48216Mw74;
        if (this.A0A) {
            throw AnonymousClass001.A0P("WebViewFactory.createWebView() hould nly be called once");
        }
        this.A0A = true;
        OY0 oy0 = this.A06;
        AbstractC48721NNh.A00(oy0, "BLF.createWebView_start");
        AbstractC48721NNh.A00(oy0, "BLF.createWebView.inflate_start");
        NEF nef = AbstractC47480Mip.A00;
        Intent intent2 = this.A01;
        Integer numA00 = NEF.A00(intent2);
        Integer num = C0RG.A00;
        if (AbstractC93744aC.A1X(numA00, num)) {
            if (nef.A01(intent2)) {
                Activity activity = this.A00;
                Integer numA002 = NEF.A00(intent2);
                C47661Mm7 c47661Mm73 = this.A05;
                if (c47661Mm73 == null || (c48216Mw74 = (C48216Mw7) c47661Mm73.A00.getValue()) == null) {
                    z = false;
                    mUl = NKV.A02;
                    if (mUl != null) {
                        LVK lvk = mUl.A01;
                        if (lvk.A0X) {
                            C18960nH.A0G("HotInstanceManagerForWebView", "resumeWebViewAndReleaseHotInstance find WebView is destroyed");
                            NKV.A02 = null;
                            C47660Mm6 c47660Mm6 = NKV.A03;
                            if (c47660Mm6 != null && (nl62 = NKV.A01) != null) {
                                ((AnonymousClass456) C273418w.A0D(c47660Mm6.A00)).DGz(nl62);
                            }
                        } else {
                            ((HotInstanceManagerForWebView$ApplicationScopeWebViewContext) lvk.A03()).setActivityContext(activity);
                            NKV.A02 = null;
                            C47660Mm6 c47660Mm62 = NKV.A03;
                            if (c47660Mm62 != null && (nl6 = NKV.A01) != null) {
                                ((AnonymousClass456) C273418w.A0D(c47660Mm62.A00)).DGz(nl6);
                            }
                            if (!z) {
                                WebSettings webSettingsA042 = lvk.A04();
                                String userAgentString = webSettingsA042.getUserAgentString();
                                int iIntValue = numA002.intValue();
                                MKT mkt = iIntValue != 2 ? iIntValue != 3 ? MKT.HOT_INSTANCE : MKT.FB_ANDROID_HOT_INSTANCE_V2 : MKT.ANDROID_INSTANT_HOT_INSTANCE;
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append(" FBNV/");
                                String strA0b = AnonymousClass001.A0b(Long.valueOf(mkt.mValue), sbA0k2);
                                if (userAgentString.endsWith(strA0b)) {
                                    webSettingsA042.setUserAgentString(userAgentString.substring(0, userAgentString.length() - strA0b.length()));
                                }
                            } else if (lvk.A04() instanceof LJB) {
                                LJB ljb = (LJB) lvk.A04();
                                MYB myb = ljb.A01;
                                C24750yX.A0G(myb, 2);
                                myb.A00 = null;
                                String strA00 = myb.A00();
                                C24750yX.A0G(strA00, 0);
                                ljb.A00.setUserAgentString(strA00);
                            }
                            lvk.A09(0);
                            LVJ lvj2 = (LVJ) lvk;
                            M1G m1g3 = lvj2.A02;
                            if (m1g3 != null) {
                                m1g3.onResume();
                                M1G m1g4 = lvj2.A02;
                                if (m1g4 != null) {
                                    m1g4.resumeTimers();
                                    this.A09 = true;
                                    lvj = lvk;
                                    lvj.A0F = new C47657Mm2(this);
                                    NLg nLgA00 = AbstractC47014Mah.A00();
                                    M1G m1gA05 = lvj.A05();
                                    C24750yX.A0K(m1gA05, "null cannot be cast to non-null type android.webkit.WebView");
                                    m1gA05.addJavascriptInterface(nLgA00, "iabjs_unified_bridge");
                                    N7R.A00(new OAE(m1gA05, nLgA00));
                                    lvj.A0I = new C49104Nga();
                                    if (!this.A09) {
                                        lvj.A0N(intent2);
                                    }
                                    AbstractC48721NNh.A00(oy0, "BLF.createWebView.inflate_end");
                                    LVJ lvj3 = lvj;
                                    m1g = lvj3.A02;
                                    if (m1g != null) {
                                        m1g.setBackgroundColor(0);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                                        M1G m1g5 = lvj3.A02;
                                        if (m1g5 != null) {
                                            m1g5.setLayoutParams(layoutParams);
                                            M1G m1g6 = lvj3.A02;
                                            if (m1g6 != null) {
                                                m1g6.setFocusable(true);
                                                M1G m1g7 = lvj3.A02;
                                                if (m1g7 != null) {
                                                    m1g7.setFocusableInTouchMode(true);
                                                    M1G m1g8 = lvj3.A02;
                                                    if (m1g8 != null) {
                                                        m1g8.setScrollbarFadingEnabled(true);
                                                        M1G m1g9 = lvj3.A02;
                                                        if (m1g9 != null) {
                                                            m1g9.setScrollBarStyle(33554432);
                                                            Intent intent3 = this.A01;
                                                            if (intent3.hasExtra("BrowserLiteIntent.EXTRA_INITIAL_SCALE")) {
                                                                int intExtra2 = intent3.getIntExtra("BrowserLiteIntent.EXTRA_INITIAL_SCALE", 0);
                                                                M1G m1g10 = lvj3.A02;
                                                                if (m1g10 != null) {
                                                                    m1g10.setInitialScale(intExtra2);
                                                                    if (this.A03.A04()) {
                                                                        boolean z2 = this.A02.A02();
                                                                        lvj.A0d = z2;
                                                                        Intent intent4 = this.A01;
                                                                        Bundle extras = intent4.getExtras();
                                                                        C47661Mm7 c47661Mm74 = this.A05;
                                                                        if (c47661Mm74 != null && (c48216Mw72 = (C48216Mw7) c47661Mm74.A00.getValue()) != null && (c47661Mm72 = this.A05) != null && (c48216Mw73 = (C48216Mw7) c47661Mm72.A00.getValue()) != null && c48216Mw73.A00()) {
                                                                            String defaultUserAgent = WebSettings.getDefaultUserAgent(this.A00);
                                                                            C24750yX.A0C(defaultUserAgent);
                                                                            MYB myb2 = new MYB();
                                                                            myb2.A03 = defaultUserAgent;
                                                                            myb2.A01 = c48216Mw72;
                                                                            myb2.A02 = C273518x.A00(65933);
                                                                            myb2.A04 = "";
                                                                            myb2.A05 = Pattern.compile("\\(Linux; Android .*?; wv\\)");
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            lvj.A0H = c48216Mw72;
                                                                            lvj.A0G = myb2;
                                                                        }
                                                                        lvj.A04().setSaveFormData(false);
                                                                        lvj.A04().setSavePassword(false);
                                                                        lvj.A04().setSupportZoom(true);
                                                                        lvj.A04().setBuiltInZoomControls(true);
                                                                        WebSettings webSettingsA043 = lvj.A04();
                                                                        Pattern pattern = AbstractC48728NNx.A01;
                                                                        String userAgentString2 = lvj.A04().getUserAgentString();
                                                                        if (!TextUtils.isEmpty(userAgentString2)) {
                                                                            Matcher matcher = AbstractC48728NNx.A01.matcher(userAgentString2);
                                                                            if (matcher.find() && (strGroup = matcher.group(1)) != null) {
                                                                                Integer.parseInt(strGroup);
                                                                            }
                                                                        }
                                                                        webSettingsA043.setSupportMultipleWindows(false);
                                                                        lvj.A04().setDisplayZoomControls(false);
                                                                        lvj.A04().setUseWideViewPort(intent4.getBooleanExtra("BrowserLiteIntent.EXTRA_USE_WIDE_VIEW_PORT", true));
                                                                        lvj.A04().setLoadWithOverviewMode(true);
                                                                        if (intent4.getBooleanExtra("BrowserLiteIntent.EXTRA_RESOURCE_MEDIA_PLAYBACK_REQUIRE_USER_GESTURE_ENABLED", false)) {
                                                                            lvj.A04().setMediaPlaybackRequiresUserGesture(false);
                                                                        }
                                                                        if (extras != null && extras.getBoolean("BrowserLiteIntent.EXTRA_LAME_DUCK_MODE", false)) {
                                                                            lvj.A04().setBlockNetworkLoads(true);
                                                                        }
                                                                        int i = Build.VERSION.SDK_INT;
                                                                        if (i >= 29 && extras != null) {
                                                                            String string = extras.getString("BrowserLiteIntent.EXTRA_FORCE_CONTENT_DARK_MODE", "");
                                                                            if ("AUTO".equals(string)) {
                                                                                lvj.A04().setForceDark(1);
                                                                            } else if ("ON".equals(string)) {
                                                                                lvj.A04().setForceDark(2);
                                                                            } else if ("OFF".equals(string)) {
                                                                                lvj.A04().setForceDark(0);
                                                                            }
                                                                        }
                                                                        try {
                                                                            lvj.A04().setJavaScriptEnabled(true);
                                                                        } catch (NullPointerException unused) {
                                                                        }
                                                                        M1G m1g11 = lvj3.A02;
                                                                        if (m1g11 != null) {
                                                                            m1g11.setHapticFeedbackEnabled(false);
                                                                            M1G m1g12 = lvj3.A02;
                                                                            if (m1g12 != null) {
                                                                                m1g12.clearSslPreferences();
                                                                                lvj.A04().setDatabaseEnabled(true);
                                                                                lvj.A04().setDomStorageEnabled(true);
                                                                                boolean booleanExtra2 = this.A01.getBooleanExtra("BrowserLiteIntent.EXTRA_ALLOW_THIRD_PARTY_COOKIES", true);
                                                                                C24750yX.A0C(CookieSyncManager.createInstance(this.A00));
                                                                                CookieManager cookieManager = CookieManager.getInstance();
                                                                                if (cookieManager == null) {
                                                                                    booleanExtra = intent4.getBooleanExtra("BrowserLiteIntent.EXTRA_MIXED_CONTENT_COMPATABILITY_MODE", false);
                                                                                    WebSettings webSettingsA044 = lvj.A04();
                                                                                    if (booleanExtra) {
                                                                                        webSettingsA044.setMixedContentMode(1);
                                                                                    } else {
                                                                                        webSettingsA044.setMixedContentMode(2);
                                                                                    }
                                                                                    webSettingsA04 = lvj.A04();
                                                                                    boolean booleanExtra3 = this.A01.getBooleanExtra("BrowserLiteIntent.EXTRA_USE_DEFAULT_USER_AGENT", false);
                                                                                    c47661Mm7 = this.A05;
                                                                                    if (c47661Mm7 == null && (c48216Mw7 = (C48216Mw7) c47661Mm7.A00.getValue()) != null && c48216Mw7.A00()) {
                                                                                        C24750yX.A0K(webSettingsA04, "null cannot be cast to non-null type com.facebook.browser.lite.webview.BrowserLiteWebViewSettings");
                                                                                        LJB ljb2 = (LJB) webSettingsA04;
                                                                                        MYB myb3 = ljb2.A01;
                                                                                        C24750yX.A0G(myb3, 2);
                                                                                        myb3.A07 = ljb2.A00.supportMultipleWindows();
                                                                                        myb3.A08 = booleanExtra3;
                                                                                        String strA002 = myb3.A00();
                                                                                        C24750yX.A0G(strA002, 0);
                                                                                        ljb2.A00.setUserAgentString(strA002);
                                                                                    } else {
                                                                                        String defaultUserAgent2 = WebSettings.getDefaultUserAgent(this.A00);
                                                                                        stringExtra = this.A01.getStringExtra(ECE.A00(279));
                                                                                        if (webSettingsA04.supportMultipleWindows()) {
                                                                                            if (stringExtra == null || (length = stringExtra.length()) == 0) {
                                                                                                sbA0k = AnonymousClass001.A0k();
                                                                                                sbA0k.append(' ');
                                                                                                sbA0k.append("");
                                                                                            } else {
                                                                                                sbA0k = AnonymousClass001.A0o(stringExtra);
                                                                                                sbA0k.insert(length - 1, "");
                                                                                            }
                                                                                            stringExtra = sbA0k.toString();
                                                                                        }
                                                                                        if (stringExtra != null && stringExtra.length() != 0 && !booleanExtra3 && (strA0Z = AbstractC10760Rg.A0Z(defaultUserAgent2, stringExtra)) != null) {
                                                                                            webSettingsA04.setUserAgentString(strA0Z);
                                                                                        }
                                                                                    }
                                                                                    c48408N3o = this.A07;
                                                                                    String stringExtra3 = this.A01.getStringExtra("BrowserLiteIntent.EXTRA_HELIUM_STARTUP_CLASS");
                                                                                    if (c48408N3o.A0g) {
                                                                                        c48408N3o.A0Z = stringExtra3;
                                                                                    }
                                                                                    lvj.A0M = new C49135NhI(this);
                                                                                    if (this.A05 != null) {
                                                                                        C1BN.A0A();
                                                                                        if (C18N.A1X(C1CO.A08(), 36310576963715674L)) {
                                                                                            WebSettings webSettingsA045 = lvj.A04();
                                                                                            if (NC9.A00("PAYMENT_REQUEST")) {
                                                                                                if (webSettingsA045 instanceof LJB) {
                                                                                                    webSettingsA045 = ((LJB) webSettingsA045).A00;
                                                                                                }
                                                                                                if (!NC9.A0a.A01()) {
                                                                                                    throw AnonymousClass001.A0q(AnonymousClass000.A00(53));
                                                                                                }
                                                                                                try {
                                                                                                    WebSettingsBoundaryInterface webSettingsBoundaryInterface = (WebSettingsBoundaryInterface) N6n.A00(WebSettingsBoundaryInterface.class, AbstractC47468Mid.A00.A00.convertSettings(webSettingsA045));
                                                                                                    c45049LMb = new MOC();
                                                                                                    c45049LMb.A00 = webSettingsBoundaryInterface;
                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                } catch (ClassCastException e) {
                                                                                                    if (i != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettingsA045.getClass().getCanonicalName())) {
                                                                                                        throw e;
                                                                                                    }
                                                                                                    Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e);
                                                                                                    c45049LMb = new C45049LMb();
                                                                                                }
                                                                                                if (!(c45049LMb instanceof C45049LMb)) {
                                                                                                    c45049LMb.A00.setPaymentRequestEnabled(true);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    Intent intent5 = this.A01;
                                                                                    long jA0A = AbstractC22360AkL.A0A(AbstractC48728NNx.A01(intent5, intent5.getStringExtra("BrowserLiteIntent.EXTRA_TRACKING_CODES")));
                                                                                    c48706NLt = this.A03;
                                                                                    if (c48706NLt.A04()) {
                                                                                        String stringExtra4 = this.A01.getStringExtra("BWP_MEDIA_ID");
                                                                                        if (stringExtra4 == null) {
                                                                                            stringExtra4 = "";
                                                                                        }
                                                                                        NHA.A02(this.A00, c48706NLt, false);
                                                                                        String str = this.A08;
                                                                                        C24750yX.A0G(str, 2);
                                                                                        MX7 mx7 = new MX7();
                                                                                        mx7.A00 = jA0A;
                                                                                        mx7.A01 = str;
                                                                                        mx7.A02 = stringExtra4;
                                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                        lvj.A0Q(mx7, "AmazonShopExternalInterfaceHandler");
                                                                                    }
                                                                                    ng3 = this.A02;
                                                                                    if (ng3.A02()) {
                                                                                        NH9.A02(this.A00, ng3, false);
                                                                                        String str2 = this.A08;
                                                                                        C24750yX.A0G(str2, 2);
                                                                                        C46923MWm c46923MWm = new C46923MWm();
                                                                                        c46923MWm.A00 = jA0A;
                                                                                        c46923MWm.A01 = str2;
                                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                        lvj.A0Q(c46923MWm, ng3.A01.AzP());
                                                                                    }
                                                                                    OY0 oy02 = this.A06;
                                                                                    AbstractC48721NNh.A00(oy02, "BLF.createWebView.injectSessionCookies_start");
                                                                                    parcelableArrayListExtra = this.A01.getParcelableArrayListExtra(ECE.A00(101));
                                                                                    if (parcelableArrayListExtra != null) {
                                                                                        HashMap mapA0w = AnonymousClass001.A0w();
                                                                                        Iterator it = parcelableArrayListExtra.iterator();
                                                                                        while (it.hasNext()) {
                                                                                            Bundle bundle = (Bundle) it.next();
                                                                                            String string2 = bundle.getString("KEY_URL");
                                                                                            ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_STRING_ARRAY");
                                                                                            if (string2 != null && string2.length() != 0 && stringArrayList != null && !stringArrayList.isEmpty()) {
                                                                                                if (!C24750yX.A0W("http", 1, string2) && AbstractC44810L6p.A1a("instagram.com", string2)) {
                                                                                                    string2 = AbstractC10760Rg.A0Z("https://", string2);
                                                                                                }
                                                                                                mapA0w.put(string2, stringArrayList);
                                                                                            }
                                                                                        }
                                                                                        N7R.A00(new RunnableC50140OEa(this.A00, this.A07, mapA0w, true));
                                                                                    }
                                                                                    AbstractC48721NNh.A00(oy02, "BLF.createWebView.injectSessionCookies_end");
                                                                                    intent = this.A01;
                                                                                    if (!intent.getBooleanExtra(ECE.A00(359), false) && (stringExtra2 = intent.getStringExtra(ECE.A00(358))) != null) {
                                                                                        Activity activity2 = this.A00;
                                                                                        Uri uriA04 = C0C4.A04(stringExtra2);
                                                                                        NHI.A00(activity2, AbstractC10760Rg.A0k(uriA04.getScheme(), "://", uriA04.getHost()));
                                                                                    }
                                                                                    intExtra = this.A01.getIntExtra("BrowserLiteIntent.EXTRA_WEBVIEW_LAYER_TYPE", -1);
                                                                                    if (intExtra >= 0 && intExtra <= 2) {
                                                                                        m1g2 = lvj3.A02;
                                                                                        if (m1g2 != null) {
                                                                                            m1g2.setLayerType(intExtra, null);
                                                                                        }
                                                                                    }
                                                                                    return lvj;
                                                                                }
                                                                                M1G m1g13 = lvj3.A02;
                                                                                if (m1g13 != null) {
                                                                                    cookieManager.setAcceptThirdPartyCookies(m1g13, booleanExtra2);
                                                                                    booleanExtra = intent4.getBooleanExtra("BrowserLiteIntent.EXTRA_MIXED_CONTENT_COMPATABILITY_MODE", false);
                                                                                    WebSettings webSettingsA0442 = lvj.A04();
                                                                                    if (booleanExtra) {
                                                                                    }
                                                                                    webSettingsA04 = lvj.A04();
                                                                                    boolean booleanExtra32 = this.A01.getBooleanExtra("BrowserLiteIntent.EXTRA_USE_DEFAULT_USER_AGENT", false);
                                                                                    c47661Mm7 = this.A05;
                                                                                    if (c47661Mm7 == null) {
                                                                                        String defaultUserAgent22 = WebSettings.getDefaultUserAgent(this.A00);
                                                                                        stringExtra = this.A01.getStringExtra(ECE.A00(279));
                                                                                        if (webSettingsA04.supportMultipleWindows()) {
                                                                                        }
                                                                                        if (stringExtra != null) {
                                                                                            webSettingsA04.setUserAgentString(strA0Z);
                                                                                        }
                                                                                        c48408N3o = this.A07;
                                                                                        String stringExtra32 = this.A01.getStringExtra("BrowserLiteIntent.EXTRA_HELIUM_STARTUP_CLASS");
                                                                                        if (c48408N3o.A0g) {
                                                                                        }
                                                                                        lvj.A0M = new C49135NhI(this);
                                                                                        if (this.A05 != null) {
                                                                                        }
                                                                                        Intent intent52 = this.A01;
                                                                                        long jA0A2 = AbstractC22360AkL.A0A(AbstractC48728NNx.A01(intent52, intent52.getStringExtra("BrowserLiteIntent.EXTRA_TRACKING_CODES")));
                                                                                        c48706NLt = this.A03;
                                                                                        if (c48706NLt.A04()) {
                                                                                        }
                                                                                        ng3 = this.A02;
                                                                                        if (ng3.A02()) {
                                                                                        }
                                                                                        OY0 oy022 = this.A06;
                                                                                        AbstractC48721NNh.A00(oy022, "BLF.createWebView.injectSessionCookies_start");
                                                                                        parcelableArrayListExtra = this.A01.getParcelableArrayListExtra(ECE.A00(101));
                                                                                        if (parcelableArrayListExtra != null) {
                                                                                        }
                                                                                        AbstractC48721NNh.A00(oy022, "BLF.createWebView.injectSessionCookies_end");
                                                                                        intent = this.A01;
                                                                                        if (!intent.getBooleanExtra(ECE.A00(359), false)) {
                                                                                            Activity activity22 = this.A00;
                                                                                            Uri uriA042 = C0C4.A04(stringExtra2);
                                                                                            NHI.A00(activity22, AbstractC10760Rg.A0k(uriA042.getScheme(), "://", uriA042.getHost()));
                                                                                        }
                                                                                        intExtra = this.A01.getIntExtra("BrowserLiteIntent.EXTRA_WEBVIEW_LAYER_TYPE", -1);
                                                                                        if (intExtra >= 0) {
                                                                                            m1g2 = lvj3.A02;
                                                                                            if (m1g2 != null) {
                                                                                            }
                                                                                        }
                                                                                        return lvj;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else if (this.A03.A04()) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    z = true;
                    if (!c48216Mw74.A00()) {
                    }
                    mUl = NKV.A02;
                    if (mUl != null) {
                    }
                }
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            if (NKV.A02 != null) {
                NKV.A01();
            }
            N7S n7s = N7S.A00;
            final Activity activity3 = this.A00;
            C24750yX.A0G(activity3, 0);
            synchronized (n7s) {
            }
            final Context applicationContext = activity3.getApplicationContext();
            context = new ContextWrapper(applicationContext, activity3) { // from class: com.facebook.browser.lite.HotInstanceManagerForWebView$ApplicationScopeWebViewContext
                public WeakReference mActivityWeakRef;
                public final Context mApplicationContext;

                {
                    super(applicationContext);
                    this.mActivityWeakRef = AbstractC93734aB.A1C(activity3);
                    this.mApplicationContext = applicationContext;
                }

                @Override // android.content.ContextWrapper
                public Context getBaseContext() {
                    Context context2 = (Context) this.mActivityWeakRef.get();
                    return context2 == null ? this.mApplicationContext : context2;
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public Object getSystemService(String str3) {
                    Context context2 = (Context) this.mActivityWeakRef.get();
                    if (context2 == null) {
                        context2 = this.mApplicationContext;
                    }
                    return context2.getSystemService(str3);
                }

                public void setActivityContext(Activity activity4) {
                    this.mActivityWeakRef = AbstractC93734aB.A1C(activity4);
                }

                public void startActivityForResult(String str3, Intent intent6, int i2, Bundle bundle2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    Object obj = this.mActivityWeakRef.get();
                    if (obj == null) {
                        C18960nH.A0G("HotInstanceManagerForWebView", "startActivityForResult called when activity is null");
                        return;
                    }
                    Handler handler = NKV.A00;
                    try {
                        obj.getClass().getMethod("startActivityForResult", String.class, Intent.class, Integer.TYPE, Bundle.class).invoke(obj, str3, intent6, Integer.valueOf(i2), bundle2);
                    } catch (IllegalAccessException | NoSuchMethodException e2) {
                        C18960nH.A0J("HotInstanceManagerForWebView", "Error while opening activity.startActivityForResult:", e2);
                    }
                }
            };
        } else {
            context = this.A00;
        }
        Context context2 = context;
        C24750yX.A0G(context2, 0);
        Intent intent6 = intent2;
        LVJ lvj4 = new LVJ();
        lvj4.A08 = -1L;
        lvj4.A07 = -1L;
        lvj4.A04 = -1L;
        lvj4.A05 = -1L;
        lvj4.A06 = -1L;
        ((LVK) lvj4).A01 = -1L;
        lvj4.A09 = -1L;
        ((LVK) lvj4).A03 = -1L;
        ((LVK) lvj4).A02 = -1L;
        lvj4.A0N = num;
        lvj4.A0I = new C49105Ngb();
        MOQ moq = new MOQ();
        moq.A00 = lvj4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lvj4.A0K = moq;
        MWN mwn = new MWN();
        mwn.A00 = moq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lvj4.A0B = mwn;
        MVK mvk = new MVK();
        mvk.A00 = context2;
        mvk.A01 = lvj4;
        mvk.A04 = true;
        mvk.A06 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lvj4.A0L = mvk;
        if (intent2 != null || ((context2 instanceof Activity) && (intent6 = ((Activity) context2).getIntent()) != null)) {
            lvj4.A0N(intent6);
        }
        AbstractC066106z.A00().toString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0CT.A01(32L, AbstractC10760Rg.A1D("Initialized SystemWebView: using Helium ", false), -1790042213);
        M1G m1g14 = new M1G(context2, null, R.attr.webViewStyle);
        WebSettings settings = m1g14.getSettings();
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(1);
        m1g14.A00 = lvj4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lvj4.A02 = m1g14;
        C0CT.A00(32L, 1327087846);
        lvj = lvj4;
        if (context2.getSystemService(AutofillManager.class) != null) {
            LJ6 lj6 = new LJ6();
            lj6.A00 = AbstractC93734aB.A1C(lvj4);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lvj4.A00 = lj6;
            AutofillManager autofillManager = (AutofillManager) context2.getSystemService(AutofillManager.class);
            lvj = lvj4;
            if (autofillManager != null) {
                autofillManager.registerCallback(lvj4.A00);
                lvj = lvj4;
            }
        }
        lvj.A0F = new C47657Mm2(this);
        NLg nLgA002 = AbstractC47014Mah.A00();
        M1G m1gA052 = lvj.A05();
        C24750yX.A0K(m1gA052, "null cannot be cast to non-null type android.webkit.WebView");
        m1gA052.addJavascriptInterface(nLgA002, "iabjs_unified_bridge");
        N7R.A00(new OAE(m1gA052, nLgA002));
        lvj.A0I = new C49104Nga();
        if (!this.A09) {
        }
        AbstractC48721NNh.A00(oy0, "BLF.createWebView.inflate_end");
        LVJ lvj32 = lvj;
        m1g = lvj32.A02;
        if (m1g != null) {
        }
        AbstractC44810L6p.A14();
        throw C0RU.createAndThrow();
    }
}
