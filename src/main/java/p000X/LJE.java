package p000X;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.HttpAuthHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.about.deactivate.DeactivateMessengerActivity;
import com.facebook.messaging.attribution.AttributionReportFragment;
import com.facebook.messaging.neue.nux.webview.NeueNuxWebViewActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.nativetemplates.p080fb.action.zeroopenzeroratedcheckoutv2.OpenZeroRatedCheckoutActivity;
import com.facebook.secure.securewebview.SecureWebView;
import com.facebook.webview.FacebookWebViewDoNotUse;
import com.google.common.base.Preconditions;
import java.io.ByteArrayInputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class LJE extends WebViewClient {

    /* renamed from: $t */
    public final int f2713$t;
    public final Object A00;

    public LJE(Object obj, int i) {
        this.f2713$t = i;
        this.A00 = obj;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) throws JSONException {
        String strA0w;
        if (4 - this.f2713$t != 0) {
            super.doUpdateVisitedHistory(webView, str, z);
            return;
        }
        int iA0Q = C24750yX.A0Q(0, webView, str);
        super.doUpdateVisitedHistory(webView, str, z);
        OpenZeroRatedCheckoutActivity openZeroRatedCheckoutActivity = (OpenZeroRatedCheckoutActivity) this.A00;
        char[] cArr = new char[iA0Q];
        cArr[0] = '?';
        List listA0M = AbstractC18130li.A0M(str, cArr, 0);
        if (listA0M == null || (strA0w = C18N.A0w(listA0M, 0)) == null) {
            strA0w = "";
        }
        LinkedList linkedList = openZeroRatedCheckoutActivity.A0R;
        if (!linkedList.contains(strA0w)) {
            linkedList.add(strA0w);
            OpenZeroRatedCheckoutActivity.A1B(openZeroRatedCheckoutActivity, AbstractC10760Rg.A0V("on_page_visited_", linkedList.size()), strA0w);
        }
        OpenZeroRatedCheckoutActivity.A1B(openZeroRatedCheckoutActivity, "on_page_visited", linkedList.toString());
        OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A0K, openZeroRatedCheckoutActivity, str, null);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) throws JSONException {
        if (4 - this.f2713$t != 0) {
            super.onLoadResource(webView, str);
            return;
        }
        C24750yX.A0I(webView, str);
        super.onLoadResource(webView, str);
        OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A0A, (OpenZeroRatedCheckoutActivity) this.A00, str, null);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) throws JSONException {
        View view;
        switch (this.f2713$t) {
            case 0:
                C24750yX.A0G(str, 1);
                Uri uriA0F = AbstractC93734aB.A0F(str);
                C45178LUw c45178LUw = (C45178LUw) this.A00;
                Uri uriA0F2 = AbstractC93734aB.A0F(c45178LUw.A04);
                String strA02 = NQ1.A02(uriA0F);
                String strA022 = NQ1.A02(uriA0F2);
                if (strA02 == null || !strA02.equals(strA022) || uriA0F.getPath() == null || !C24750yX.areEqual(uriA0F.getPath(), uriA0F2.getPath())) {
                    return;
                }
                Button button = c45178LUw.A00;
                if (button == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                button.setVisibility(0);
                if (c45178LUw.A05) {
                    c45178LUw.A05 = false;
                    NestedScrollView nestedScrollView = c45178LUw.A01;
                    if (nestedScrollView == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    nestedScrollView.scrollTo(0, 0);
                    DialogC37022HhH dialogC37022HhH = c45178LUw.A02;
                    if (dialogC37022HhH == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    dialogC37022HhH.show();
                    return;
                }
                return;
            case 1:
                DeactivateMessengerActivity deactivateMessengerActivity = (DeactivateMessengerActivity) this.A00;
                AbstractC36438HSt.A1A(deactivateMessengerActivity.A00);
                view = deactivateMessengerActivity.A01;
                break;
            case 2:
                AttributionReportFragment attributionReportFragment = (AttributionReportFragment) this.A00;
                AbstractC36438HSt.A1A(attributionReportFragment.A00);
                view = attributionReportFragment.A01;
                break;
            case 3:
                NeueNuxWebViewActivity neueNuxWebViewActivity = (NeueNuxWebViewActivity) this.A00;
                FacebookWebViewDoNotUse facebookWebViewDoNotUse = neueNuxWebViewActivity.A01;
                C24750yX.A0F(facebookWebViewDoNotUse);
                facebookWebViewDoNotUse.setVisibility(0);
                view = neueNuxWebViewActivity.A02;
                C24750yX.A0F(view);
                view.setVisibility(8);
            case 4:
                C24750yX.A0I(webView, str);
                super.onPageFinished(webView, str);
                OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A0D, (OpenZeroRatedCheckoutActivity) this.A00, str, null);
                return;
            case 5:
                C24750yX.A0I(webView, str);
                super.onPageFinished(webView, str);
                view = ((LLG) this.A00).A01;
                if (view == null) {
                    C24750yX.A0O("progressBar");
                    throw C0RU.createAndThrow();
                }
                view.setVisibility(8);
            default:
                MRY mry = ((LLL) this.A00).A00;
                Preconditions.checkNotNull(mry);
                view = mry.A01;
                view.setVisibility(8);
        }
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) throws JSONException {
        String str2;
        switch (this.f2713$t) {
            case 4:
                C24750yX.A0I(webView, str);
                super.onPageStarted(webView, str, bitmap);
                OpenZeroRatedCheckoutActivity openZeroRatedCheckoutActivity = (OpenZeroRatedCheckoutActivity) this.A00;
                Uri uriA0F = AbstractC93734aB.A0F(str);
                TextView textView = openZeroRatedCheckoutActivity.A06;
                if (textView != null) {
                    textView.setText(uriA0F.getHost());
                    OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A0E, openZeroRatedCheckoutActivity, str, null);
                    return;
                } else {
                    str2 = "urlTextView";
                    break;
                }
            case 5:
                boolean zA0U = C24750yX.A0U(webView, str);
                super.onPageStarted(webView, str, bitmap);
                ProgressBar progressBar = ((LLG) this.A00).A01;
                if (progressBar != null) {
                    progressBar.setVisibility(zA0U ? 1 : 0);
                    return;
                } else {
                    str2 = "progressBar";
                    break;
                }
            case 6:
                MRY mry = ((LLL) this.A00).A00;
                Preconditions.checkNotNull(mry);
                mry.A01.setVisibility(0);
                return;
            default:
                super.onPageStarted(webView, str, bitmap);
                return;
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        DeactivateMessengerActivity deactivateMessengerActivity;
        switch (this.f2713$t) {
            case 1:
                AbstractC93764aE.A0j(0, webView, str, str2);
                DeactivateMessengerActivity deactivateMessengerActivity2 = (DeactivateMessengerActivity) this.A00;
                C273418w.A06(deactivateMessengerActivity2.A02).DBI("deactivation_sync_web_view_received_error", StringFormatUtil.formatStrLocaleSafe("errorCode=%d description=%s failingUrl=%s", Integer.valueOf(i), str, new C0Ha().CtX(str2)));
                webView.setVisibility(8);
                deactivateMessengerActivity = deactivateMessengerActivity2;
                break;
            case 2:
                AbstractC93764aE.A0j(0, webView, str, str2);
                String strCtX = new C0Ha().CtX(str2);
                C24750yX.A0C(strCtX);
                AttributionReportFragment attributionReportFragment = (AttributionReportFragment) this.A00;
                C273418w.A06(attributionReportFragment.A04).DBI("attribution_report_webview_received_error", StringFormatUtil.formatStrLocaleSafe("errorCode=%d description=%s failingUrl=%s", Integer.valueOf(i), str, strCtX));
                webView.setVisibility(8);
                attributionReportFragment.A10();
                return;
            case 3:
                C24750yX.A0G(str, 2);
                NeueNuxWebViewActivity neueNuxWebViewActivity = (NeueNuxWebViewActivity) this.A00;
                C273418w.A06(neueNuxWebViewActivity.A04).DBI("neue_nux_web_view_received_error", StringFormatUtil.formatStrLocaleSafe("errorCode=%d description=%s", Integer.valueOf(i), str));
                C273418w c273418w = neueNuxWebViewActivity.A00;
                if (c273418w != null) {
                    AbstractC165617oR.A1T(ECH.A0e(c273418w), 2132029019);
                    deactivateMessengerActivity = neueNuxWebViewActivity;
                    break;
                } else {
                    C24750yX.A0O("toaster");
                    throw C0RU.createAndThrow();
                }
            default:
                super.onReceivedError(webView, i, str, str2);
                return;
        }
        deactivateMessengerActivity.finish();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) throws JSONException {
        String str3;
        if (4 - this.f2713$t != 0) {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            return;
        }
        C24750yX.A0G(webView, 0);
        AbstractC93764aE.A0j(1, httpAuthHandler, str, str2);
        OpenZeroRatedCheckoutActivity openZeroRatedCheckoutActivity = (OpenZeroRatedCheckoutActivity) this.A00;
        String str4 = openZeroRatedCheckoutActivity.A0E;
        if (str4 == null) {
            str3 = "proxyHost";
        } else {
            if (!AbstractC44811L6q.A1U(C0C4.A04(str4), str)) {
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                return;
            }
            if (openZeroRatedCheckoutActivity.A0H) {
                OpenZeroRatedCheckoutActivity.A1B(openZeroRatedCheckoutActivity, "iab_error_from_tunnel_request", null);
                long j = openZeroRatedCheckoutActivity.A02;
                if (j != 0) {
                    openZeroRatedCheckoutActivity.A0Q.flowEndFail(j, "Invalid session ID on Authentication request.", null);
                }
                SecureWebView secureWebView = openZeroRatedCheckoutActivity.A0A;
                if (secureWebView != null) {
                    secureWebView.setVisibility(8);
                    LinearLayout linearLayout = openZeroRatedCheckoutActivity.A03;
                    if (linearLayout == null) {
                        str3 = "errorComponent";
                    } else {
                        linearLayout.setVisibility(0);
                        ProgressBar progressBar = openZeroRatedCheckoutActivity.A04;
                        if (progressBar == null) {
                            str3 = "progressBar";
                        } else {
                            progressBar.setProgress(0);
                            EnumC46667MKt enumC46667MKt = EnumC46667MKt.A07;
                            SecureWebView secureWebView2 = openZeroRatedCheckoutActivity.A0A;
                            if (secureWebView2 != null) {
                                OpenZeroRatedCheckoutActivity.A1A(enumC46667MKt, openZeroRatedCheckoutActivity, secureWebView2.getUrl(), C18O.A0x("ERROR_DESCRIPTION", "Invalid session ID on Authentication request."));
                                return;
                            }
                            str3 = "webView";
                        }
                    }
                } else {
                    str3 = "webView";
                }
            } else {
                openZeroRatedCheckoutActivity.A0H = true;
                String str5 = openZeroRatedCheckoutActivity.A0F;
                str3 = "sessionId";
                if (str5 != null) {
                    C24750yX.A0C(String.format("onReceivedHttpAuthRequest sessionId: %s", AbstractC44811L6q.A1a(str5, 1)));
                    OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A04, openZeroRatedCheckoutActivity, null, null);
                    OpenZeroRatedCheckoutActivity.A1B(openZeroRatedCheckoutActivity, "iab_authentication_request", null);
                    String str6 = openZeroRatedCheckoutActivity.A0F;
                    if (str6 != null) {
                        httpAuthHandler.proceed("SESSION_ID", str6);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str3);
        throw C0RU.createAndThrow();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Fragment fragment;
        Bundle bundleA0G;
        switch (this.f2713$t) {
            case 5:
                fragment = (Fragment) this.A00;
                bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("WEB_VIEW_RESULT_ERROR_ENCOUNTERED", true);
                bundleA0G.putString("WEB_VIEW_RESULT_ERROR_MESSAGE_FOR_LOGGING", "Webview received http error");
                break;
            case 6:
                fragment = (Fragment) this.A00;
                int statusCode = webResourceResponse.getStatusCode();
                String reasonPhrase = webResourceResponse.getReasonPhrase();
                bundleA0G = C18N.A0G();
                bundleA0G.putString("ERROR_MESSAGE", reasonPhrase);
                bundleA0G.putInt("ERROR_CODE", statusCode);
                break;
            default:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                return;
        }
        AbstractC47409Mhe.A00(bundleA0G, fragment, false);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) throws JSONException {
        if (4 - this.f2713$t != 0) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        C24750yX.A0I(webView, webResourceRequest);
        OpenZeroRatedCheckoutActivity openZeroRatedCheckoutActivity = (OpenZeroRatedCheckoutActivity) this.A00;
        OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A0J, openZeroRatedCheckoutActivity, AbstractC44811L6q.A0V(webResourceRequest), null);
        Uri url = webResourceRequest.getUrl();
        C24750yX.A0C(url);
        JSONArray jSONArray = openZeroRatedCheckoutActivity.A0G;
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONArray jSONArray2 = openZeroRatedCheckoutActivity.A0G;
                if (jSONArray2 == null) {
                    C24750yX.A0O("iabBlockedUrlPatterns");
                    throw C0RU.createAndThrow();
                }
                if (AbstractC44811L6q.A1Y(url.toString(), Pattern.compile(jSONArray2.getString(i)))) {
                    return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(AbstractC44812L6r.A1Z("")));
                }
            }
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) throws JSONException {
        String str;
        if (4 - this.f2713$t != 0) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        int iA0Q = C24750yX.A0Q(0, webView, webResourceRequest);
        OpenZeroRatedCheckoutActivity openZeroRatedCheckoutActivity = (OpenZeroRatedCheckoutActivity) this.A00;
        OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A0L, openZeroRatedCheckoutActivity, AbstractC44811L6q.A0V(webResourceRequest), null);
        Uri url = webResourceRequest.getUrl();
        C24750yX.A0C(url);
        if (openZeroRatedCheckoutActivity.A07 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C4A5 c4a5A03 = C1CO.A03();
        if (AbstractC14510di.A00.contains(url.getScheme())) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
            if (mobileConfigUnsafeContext.Ac4(2378182984466501296L)) {
                Uri uriA04 = (mobileConfigUnsafeContext.Ac4(2378182984466566833L) && url.getHost() != null && String.valueOf(url.getHost()).equals("gcashdev.page.link")) ? C0C4.A04(AbstractC18140lj.A0Y(C24750yX.A03(url), "gcashdev.page.link", "gcashapp.page.link")) : url;
                String strBGD = mobileConfigUnsafeContext.BGD(72902925206356157L);
                C24750yX.A0C(strBGD);
                char[] cArr = new char[iA0Q];
                cArr[0] = ';';
                Iterator it = AbstractC18130li.A0M(strBGD, cArr, 0).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (String.valueOf(uriA04.getHost()).equals(it.next())) {
                        try {
                            AbstractC10200Or.A0B(openZeroRatedCheckoutActivity.getApplicationContext(), new Intent("android.intent.action.VIEW", uriA04));
                            return iA0Q;
                        } catch (Exception e) {
                            OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A08, openZeroRatedCheckoutActivity, url.toString(), C18O.A0x("ERROR_DESCRIPTION", AbstractC10760Rg.A1C("Failed to start https activity: ", e)));
                        }
                    }
                }
            }
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", url);
            if (!AbstractC17990lQ.A00(url) && !AbstractC17990lQ.A01(url)) {
                AbstractC10200Or.A0B(openZeroRatedCheckoutActivity.getApplicationContext(), intent);
                return iA0Q;
            }
            if (!C18N.A1X(c4a5A03, 72339975253462708L)) {
                OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A0C, openZeroRatedCheckoutActivity, url.toString(), null);
                AbstractC10200Or.A09(openZeroRatedCheckoutActivity.getApplicationContext(), intent);
                return iA0Q;
            }
            if (C18O.A1V(C24750yX.A03(url), Pattern.compile("^fb://(profile/\\d+|feed|cmon_status)$"))) {
                AbstractC10200Or.A09(openZeroRatedCheckoutActivity.getApplicationContext(), intent);
                str = "override_internal_url_allowed";
            } else {
                openZeroRatedCheckoutActivity.finish();
                str = "override_internal_url_denied";
            }
            OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A0C, openZeroRatedCheckoutActivity, url.toString(), C18O.A0x("OVERRIDE_INTERNAL_URL_LOADING_REQUEST_STATE", str));
            return iA0Q;
        } catch (Exception e2) {
            OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A08, openZeroRatedCheckoutActivity, url.toString(), C18O.A0x("ERROR_DESCRIPTION", AbstractC10760Rg.A1C("Failed to start activity: ", e2)));
            return iA0Q;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) throws JSONException {
        if (4 - this.f2713$t != 0) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            return;
        }
        AbstractC93764aE.A13(webView, webResourceRequest, webResourceError);
        OpenZeroRatedCheckoutActivity openZeroRatedCheckoutActivity = (OpenZeroRatedCheckoutActivity) this.A00;
        OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A09, openZeroRatedCheckoutActivity, AbstractC44811L6q.A0V(webResourceRequest), AbstractC93754aD.A0y("ERROR_DESCRIPTION", webResourceError.getDescription().toString(), C18N.A17("ERROR_CODE", String.valueOf(webResourceError.getErrorCode()))));
        String strA0V = AbstractC10760Rg.A0V("on_received_error_", openZeroRatedCheckoutActivity.A00);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(webResourceError.getErrorCode());
        sbA0k.append(':');
        OpenZeroRatedCheckoutActivity.A1B(openZeroRatedCheckoutActivity, strA0V, AnonymousClass001.A0b(webResourceError.getDescription(), sbA0k));
        openZeroRatedCheckoutActivity.A00++;
        String str = openZeroRatedCheckoutActivity.A0E;
        if (str == null) {
            C24750yX.A0O("proxyHost");
            throw C0RU.createAndThrow();
        }
        if (str.length() > 0) {
            return;
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Bundle bundleA0G;
        String str2;
        LLG llg;
        try {
            switch (this.f2713$t) {
                case 5:
                    if (str != null) {
                        LLG llg2 = (LLG) this.A00;
                        URI uri = new URI(str);
                        Iterator itA0z = C18N.A0z(llg2.A04);
                        while (itA0z.hasNext()) {
                            URI uri2 = (URI) C18N.A0o(itA0z);
                            String scheme = uri2.getScheme();
                            if (scheme == null || scheme.length() == 0 || C24750yX.areEqual(uri2.getScheme(), uri.getScheme())) {
                                String host = uri2.getHost();
                                if (host == null || host.length() == 0 || C24750yX.areEqual(uri2.getHost(), uri.getHost())) {
                                    String path = uri2.getPath();
                                    if (path == null || path.length() == 0 || C24750yX.areEqual(uri2.getPath(), uri.getPath())) {
                                        bundleA0G = C18N.A0G();
                                        str2 = "WEB_VIEW_RESULT_INTERCEPT_URL";
                                        llg = llg2;
                                        break;
                                    }
                                }
                            }
                        }
                        return false;
                    }
                    return false;
                case 6:
                    LLL lll = (LLL) this.A00;
                    URI uri3 = new URI(str);
                    for (URI uri4 : lll.A01) {
                        String scheme2 = uri3.getScheme();
                        Preconditions.checkNotNull(scheme2);
                        if (scheme2.equals(uri4.getScheme())) {
                            String host2 = uri3.getHost();
                            Preconditions.checkNotNull(host2);
                            if (host2.equals(uri4.getHost())) {
                                String path2 = uri3.getPath();
                                Preconditions.checkNotNull(path2);
                                if (path2.equals(uri4.getPath())) {
                                    bundleA0G = C18N.A0G();
                                    str2 = "WEB_FRAGMENT_INTERCEPTED_URL";
                                    llg = lll;
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return false;
                default:
                    return super.shouldOverrideUrlLoading(webView, str);
            }
            bundleA0G.putString(str2, str);
            AbstractC47409Mhe.A00(bundleA0G, llg, true);
            return true;
        } catch (URISyntaxException unused) {
            return false;
        }
    }
}
