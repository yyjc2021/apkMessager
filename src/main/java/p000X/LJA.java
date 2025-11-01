package p000X;

import android.app.AlertDialog;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.VideoView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.browser.lite.BrowserLiteWebChromeClient;
import com.facebook.orca.R;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class LJA extends WebChromeClient {
    public BrowserLiteWebChromeClient A00;

    public static final long A00(String str) {
        Long lA0g;
        if (str.length() == 0 || (lA0g = AbstractC18180ln.A0g(str)) == null) {
            return -1L;
        }
        long jLongValue = lA0g.longValue();
        if (jLongValue >= 0) {
            return jLongValue;
        }
        return -1L;
    }

    public static void A01(Object obj) {
        C24750yX.A0K(((M1G) ((ORW) obj)).A00, "null cannot be cast to non-null type com.facebook.browser.lite.webview.BrowserLiteWebView");
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        return null;
    }

    @Override // android.webkit.WebChromeClient
    public void getVisitedHistory(ValueCallback valueCallback) {
        C24750yX.A0G(valueCallback, 0);
    }

    @Override // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView) {
        C24750yX.A0G(webView, 0);
        if (webView instanceof ORW) {
            BrowserLiteWebChromeClient browserLiteWebChromeClient = this.A00;
            LVJ lvjA00 = M1G.A00(webView);
            LLK llk = browserLiteWebChromeClient.A0A;
            if (llk.BKL() == lvjA00) {
                LLK.A0D(llk);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f7  */
    @Override // android.webkit.WebChromeClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        double dMax;
        C48157Mur c48157Mur;
        Double dA0j;
        double dDoubleValue;
        C48157Mur c48157Mur2;
        Double dA0j2;
        C48157Mur c48157Mur3;
        C24750yX.A0G(consoleMessage, 0);
        BrowserLiteWebChromeClient browserLiteWebChromeClient = this.A00;
        String strMessage = consoleMessage.message();
        if (!TextUtils.isEmpty(strMessage)) {
            if (AbstractC47479Mio.A00[consoleMessage.messageLevel().ordinal()] == 1) {
                LVK lvk = browserLiteWebChromeClient.A0G;
                C24750yX.A0G(strMessage, 0);
                MVK mvkA00 = LVK.A00(lvk);
                if (mvkA00.A04) {
                    if (C24750yX.A0W("FBNavResponseStart:", 1, strMessage)) {
                        LVK lvk2 = mvkA00.A01;
                        long jA00 = A00(AbstractC93734aB.A18(strMessage, 19));
                        if (!lvk2.A0R()) {
                            long j = lvk2.A08;
                            if (j < jA00 && j == -1) {
                                lvk2.A08 = jA00;
                                long j2 = lvk2.A06;
                                if (j2 != -1) {
                                    NBY.A01.A03("BrowserLiteWebView", "onResponseStart: %d ms", C18N.A1a(jA00 - j2));
                                    C48157Mur c48157Mur4 = lvk2.A0D;
                                    if (c48157Mur4 != null && c48157Mur4.A01 == 0) {
                                        c48157Mur4.A01 = jA00;
                                        C48408N3o c48408N3o = c48157Mur4.A05.A0f;
                                        if (c48408N3o.A0g) {
                                            c48408N3o.A0I = jA00;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (C24750yX.A0W("FBNavResponseEnd:", 1, strMessage)) {
                        mvkA00.A01.A0M(A00(AbstractC93734aB.A18(strMessage, 17)));
                    } else if (C24750yX.A0W("FBNavDomContentLoaded:", 1, strMessage)) {
                        mvkA00.A01.A0K(A00(AbstractC93734aB.A18(strMessage, 22)));
                    } else if (C24750yX.A0W("FBNavLoadEventEnd:", 1, strMessage)) {
                        mvkA00.A01.A0L(A00(AbstractC93734aB.A18(strMessage, 18)));
                    } else if (C24750yX.A0W("FBNavAmpDetect:", 1, strMessage)) {
                        LVK lvk3 = mvkA00.A01;
                        boolean z = Boolean.parseBoolean(AbstractC93734aB.A18(strMessage, 15));
                        if (!lvk3.A0R()) {
                            if (!lvk3.A0W && z) {
                                NBY.A01.A03("BrowserLiteWebView", "AMP powered page detected!", new Object[0]);
                            }
                            lvk3.A0W = z;
                        }
                    } else if (C24750yX.A0W("FBNavFirstContentfulPaint:", 1, strMessage)) {
                        LVK lvk4 = mvkA00.A01;
                        long jA002 = A00(AbstractC93734aB.A18(strMessage, 26));
                        if (!lvk4.A0S && (c48157Mur3 = lvk4.A0D) != null) {
                            if (c48157Mur3.A00 == 0) {
                                c48157Mur3.A00 = jA002;
                                LLK llk = c48157Mur3.A05;
                                AbstractC48721NNh.A01(llk.A1M, "BLWV.onFirstContentfulPaint", Mb0.A00(jA002));
                                LLK.A0G(llk, "BLWV.onFirstContentfulPaint");
                                if (llk.A1Q.indexOf(lvk4) == 0) {
                                    C48408N3o c48408N3o2 = llk.A0f;
                                    if (c48408N3o2.A0g) {
                                        c48408N3o2.A0F = jA002;
                                    }
                                    llk.A0P();
                                }
                                MOO moo = llk.A1O;
                                ArrayList arrayList = llk.A0q;
                                if (arrayList != null) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    String strA0g = AbstractC44813L6s.A0g("onFirstContentfulPaint", sbA0k);
                                    long jA06 = AbstractC44812L6r.A06(strA0g);
                                    OY0 oy0 = moo.A00;
                                    AbstractC48721NNh.A03(oy0, sbA0k);
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC50583Oaz) it.next()).onFirstContentfulPaint(lvk4, jA002);
                                    }
                                    AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
                                }
                            }
                            lvk4.A0S = true;
                        }
                    } else if (C24750yX.A0W("FBNavLargestContentfulPaint:", 1, strMessage)) {
                        LVK lvk5 = mvkA00.A01;
                        long jA003 = A00(AbstractC93734aB.A18(strMessage, 28));
                        C48157Mur c48157Mur5 = lvk5.A0D;
                        if (c48157Mur5 != null && (!lvk5.A04().supportMultipleWindows() || c48157Mur5.A05.A1Q.indexOf(lvk5) == 0)) {
                            if (lvk5.A0H() != null) {
                                String strA0H = lvk5.A0H();
                                C24750yX.A0G(strA0H, 0);
                                String strA01 = lvk5.A0O;
                                if (strA01 == null) {
                                    strA01 = LVK.A01(lvk5);
                                }
                                lvk5.A0O = strA01;
                                if (!strA0H.equals(strA01)) {
                                    LLK llk2 = c48157Mur5.A05;
                                    if (C24750yX.areEqual(llk2.A0m, lvk5.A0H()) && !llk2.A13) {
                                        llk2 = c48157Mur5.A05;
                                        C48408N3o c48408N3o3 = llk2.A0f;
                                        if (c48408N3o3.A0g) {
                                            c48408N3o3.A0G = jA003;
                                        }
                                        AbstractC48721NNh.A01(llk2.A1M, "BLWV.onLargestContentfulPaint", Mb0.A00(jA003));
                                        LLK.A0G(llk2, "BLWV.onLargestContentfulPaint");
                                    }
                                    MOO moo2 = llk2.A1O;
                                    ArrayList arrayList2 = llk2.A0q;
                                    if (arrayList2 != null) {
                                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                        String strA0g2 = AbstractC44813L6s.A0g("onLargestContentfulPaint", sbA0k2);
                                        long jA062 = AbstractC44812L6r.A06(strA0g2);
                                        OY0 oy02 = moo2.A00;
                                        AbstractC48721NNh.A03(oy02, sbA0k2);
                                        Iterator it2 = arrayList2.iterator();
                                        while (it2.hasNext()) {
                                            ((InterfaceC50583Oaz) it2.next()).onLargestContentfulPaint(lvk5, jA003);
                                        }
                                        AbstractC48721NNh.A02(oy02, strA0g2, sbA0k2, jA062);
                                    }
                                }
                            }
                        }
                    } else if (C24750yX.A0W("FBNavINP:", 1, strMessage)) {
                        LVK lvk6 = mvkA00.A01;
                        long jA004 = A00(AbstractC93734aB.A18(strMessage, 9));
                        C48157Mur c48157Mur6 = lvk6.A0D;
                        if (c48157Mur6 != null) {
                            C48408N3o c48408N3o4 = c48157Mur6.A05.A0f;
                            if (c48408N3o4.A0g) {
                                c48408N3o4.A0L = Math.max(jA004, c48408N3o4.A0L);
                            }
                        }
                    } else if (C24750yX.A0W("FBNavMaxLongtaskMs:", 1, strMessage)) {
                        if (mvkA00.A06) {
                            LVK lvk7 = mvkA00.A01;
                            String strA18 = AbstractC93734aB.A18(strMessage, 19);
                            if (strA18.length() == 0 || (dA0j2 = AbstractC18190lo.A0j(strA18)) == null) {
                                dDoubleValue = -1.0d;
                                long jA02 = C09670Ly.A02(dDoubleValue);
                                c48157Mur2 = lvk7.A0D;
                                if (c48157Mur2 != null) {
                                    C48408N3o c48408N3o5 = c48157Mur2.A05.A0f;
                                    if (c48408N3o5.A0g) {
                                        Long l = c48408N3o5.A0W;
                                        if (l != null) {
                                            jA02 = Math.max(l.longValue(), jA02);
                                        }
                                        c48408N3o5.A0W = Long.valueOf(jA02);
                                    }
                                }
                            } else {
                                dDoubleValue = dA0j2.doubleValue();
                                if (dDoubleValue < 0.0d) {
                                }
                                long jA022 = C09670Ly.A02(dDoubleValue);
                                c48157Mur2 = lvk7.A0D;
                                if (c48157Mur2 != null) {
                                }
                            }
                        }
                    } else if (C24750yX.A0W("FBNavCLS:", 1, strMessage)) {
                        String strA182 = AbstractC93734aB.A18(strMessage, 9);
                        if (strA182.length() == 0 || (dA0j = AbstractC18190lo.A0j(strA182)) == null) {
                            dMax = -1.0d;
                            c48157Mur = mvkA00.A01.A0D;
                            if (c48157Mur != null) {
                                C48408N3o c48408N3o6 = c48157Mur.A05.A0f;
                                if (c48408N3o6.A0g) {
                                    Double d = c48408N3o6.A0V;
                                    if (d != null) {
                                        dMax = Math.max(d.doubleValue(), dMax);
                                    }
                                    c48408N3o6.A0V = Double.valueOf(dMax);
                                }
                            }
                        } else {
                            dMax = dA0j.doubleValue();
                            if (dMax < 0.0d) {
                            }
                            c48157Mur = mvkA00.A01.A0D;
                            if (c48157Mur != null) {
                            }
                        }
                    }
                }
            }
            MOO moo3 = browserLiteWebChromeClient.A0F;
            List list = browserLiteWebChromeClient.A0I;
            if (list != null) {
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                String strA0g3 = AbstractC44813L6s.A0g("onConsoleMessage", sbA0k3);
                long jA063 = AbstractC44812L6r.A06(strA0g3);
                OY0 oy03 = moo3.A00;
                AbstractC48721NNh.A03(oy03, sbA0k3);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    it3.next();
                }
                AbstractC48721NNh.A02(oy03, strA0g3, sbA0k3, jA063);
            }
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        C18O.A1L(webView, 0, message);
        if (webView instanceof ORW) {
            BrowserLiteWebChromeClient browserLiteWebChromeClient = this.A00;
            LVJ lvjA00 = M1G.A00(webView);
            LLK llk = browserLiteWebChromeClient.A0A;
            boolean z3 = z2;
            if (llk.BKL() == lvjA00 && z3) {
                C48408N3o c48408N3o = llk.A0f;
                if (c48408N3o.A0g) {
                    c48408N3o.A0U = true;
                }
                LVJ lvj = (LVJ) LLK.A07(llk);
                Object obj = message.obj;
                C24750yX.A0K(obj, "null cannot be cast to non-null type android.webkit.WebView.WebViewTransport");
                WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) obj;
                M1G m1g = lvj.A02;
                if (m1g == null) {
                    AbstractC44810L6p.A14();
                    throw C0RU.createAndThrow();
                }
                webViewTransport.setWebView(m1g);
                message.sendToTarget();
                return true;
            }
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String host;
        OZQ ozq;
        boolean zA0Q = C24750yX.A0Q(0, str, callback);
        BrowserLiteWebChromeClient browserLiteWebChromeClient = this.A00;
        FragmentActivity activity = browserLiteWebChromeClient.A0A.getActivity();
        if (activity == null || activity.isFinishing() || browserLiteWebChromeClient.A03 == null) {
            callback.invoke(str, false, false);
            return;
        }
        if (browserLiteWebChromeClient.A0J) {
            try {
                host = new URI(str).getHost();
            } catch (Exception unused) {
                host = str;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            String string = activity.getString(R.string._name_removed__res_0x7f14005f, Arrays.copyOf(new Object[]{host}, zA0Q ? 1 : 0));
            C24750yX.A0C(string);
            builder.setMessage(string).setPositiveButton(C18N.A0t(activity, R.string._name_removed__res_0x7f140063), new NQf(callback, browserLiteWebChromeClient, str, zA0Q ? 1 : 0)).setNegativeButton(C18N.A0t(activity, R.string._name_removed__res_0x7f140064), new NQf(callback, browserLiteWebChromeClient, str, 0)).setOnCancelListener(new NQS(callback, browserLiteWebChromeClient, str)).show();
            if (!browserLiteWebChromeClient.A0K || (ozq = browserLiteWebChromeClient.A0B) == null) {
                return;
            }
            ozq.Ber(browserLiteWebChromeClient.A0H.A02(MJR.A26, C0RG.A01, "Request location permission"));
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        this.A00.A05();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        C24750yX.A0G(webView, 0);
        C18Q.A0W(str, str2, jsResult);
        if (webView instanceof ORW) {
            A01(webView);
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        C24750yX.A0G(webView, 0);
        C18Q.A0W(str, str2, jsResult);
        if (webView instanceof ORW) {
            A01(webView);
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        C24750yX.A0G(webView, 0);
        C18Q.A0W(str, str2, jsResult);
        if (webView instanceof ORW) {
            A01(webView);
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        C24750yX.A0G(webView, 0);
        AbstractC22363AkO.A1U(str, str2, str3, jsPromptResult);
        if (webView instanceof ORW) {
            BrowserLiteWebChromeClient browserLiteWebChromeClient = this.A00;
            A01(webView);
            C49136NhJ c49136NhJ = new C49136NhJ(jsPromptResult);
            MOO moo = browserLiteWebChromeClient.A0F;
            List list = browserLiteWebChromeClient.A0I;
            boolean z = false;
            if (list != null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                C0CT.A01(1L, AbstractC44813L6s.A0g("onJsPrompt", sbA0k), 816672587);
                OY0 oy0 = moo.A00;
                AbstractC48721NNh.A03(oy0, AbstractC44811L6q.A0o(sbA0k));
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((InterfaceC50581Oax) it.next()).onJsPrompt(str, str2, str3, c49136NhJ)) {
                        z = true;
                        break;
                    }
                }
                AbstractC48721NNh.A00(oy0, AnonymousClass001.A0e("_end", AbstractC44811L6q.A0o(sbA0k)));
                C0CT.A00(1L, 1323293114);
                return z;
            }
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsTimeout() {
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        C24750yX.A0G(permissionRequest, 0);
        BrowserLiteWebChromeClient browserLiteWebChromeClient = this.A00;
        String[] resources = permissionRequest.getResources();
        if (resources == null || resources.length != 1) {
            return;
        }
        String str = resources[0];
        switch (str.hashCode()) {
            case -1660821873:
                if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    String[] strArr = {str};
                    String[] strArr2 = {"android.permission.CAMERA"};
                    String[] strArr3 = {AbstractC165597oP.A00(47)};
                    FragmentActivity activity = browserLiteWebChromeClient.A0A.getActivity();
                    if (activity != null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        if (activity.getPackageManager() != null && activity.getPackageManager().hasSystemFeature(strArr3[0])) {
                            if (AbstractC08530Ft.A00(activity, strArr2[0]) != 0) {
                                NBY.A00("BrowserLiteWebChromeClient", AbstractC10760Rg.A0k("Does not have ", strArr2[0], " permission"), new Object[0]);
                                arrayListA0t.add(strArr2[0]);
                            }
                            if (arrayListA0t.isEmpty()) {
                                browserLiteWebChromeClient.A0L = true;
                                AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                                String string = activity.getString(R.string._name_removed__res_0x7f14005e, AbstractC44811L6q.A1a(permissionRequest.getOrigin().getHost(), 1));
                                C24750yX.A0C(string);
                                browserLiteWebChromeClient.A01 = builder.setMessage(string).setPositiveButton(C18N.A0t(activity, R.string._name_removed__res_0x7f140063), new NQi(0, activity, permissionRequest, browserLiteWebChromeClient, strArr)).setNegativeButton(C18N.A0t(activity, R.string._name_removed__res_0x7f140064), new DialogInterfaceOnClickListenerC48741NQe(1, activity, permissionRequest, browserLiteWebChromeClient)).setOnCancelListener(new NQU(2, activity, permissionRequest, browserLiteWebChromeClient)).show();
                                break;
                            }
                        } else {
                            NBY.A00("BrowserLiteWebChromeClient", AbstractC10760Rg.A0Z("Does not have ", strArr3[0]), new Object[0]);
                            break;
                        }
                    }
                }
                break;
            case 1069496794:
                if (str.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                    permissionRequest.grant(new String[]{str});
                    break;
                }
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        C24750yX.A0G(permissionRequest, 0);
        BrowserLiteWebChromeClient browserLiteWebChromeClient = this.A00;
        browserLiteWebChromeClient.A0L = false;
        AlertDialog alertDialog = browserLiteWebChromeClient.A01;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        browserLiteWebChromeClient.A01.dismiss();
        browserLiteWebChromeClient.A01 = null;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        C24750yX.A0G(webView, 0);
        if (webView instanceof ORW) {
            this.A00.A07(M1G.A00(webView), i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        C24750yX.A0I(webView, bitmap);
        if (webView instanceof ORW) {
            A01(webView);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        C24750yX.A0I(webView, str);
        if (webView instanceof ORW) {
            BrowserLiteWebChromeClient browserLiteWebChromeClient = this.A00;
            LVJ lvjA00 = M1G.A00(webView);
            String string = "about:blank".equals(str) ? null : Html.fromHtml(str).toString();
            M1G m1g = lvjA00.A02;
            if (m1g == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            if (m1g.getVisibility() == 0) {
                browserLiteWebChromeClient.A0A.A0U(string);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        C24750yX.A0I(webView, str);
        if (webView instanceof ORW) {
            A01(webView);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onRequestFocus(WebView webView) {
        C24750yX.A0G(webView, 0);
        if (webView instanceof ORW) {
            A01(webView);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        boolean zA0U = C24750yX.A0U(view, customViewCallback);
        BrowserLiteWebChromeClient browserLiteWebChromeClient = this.A00;
        try {
            if (view instanceof FrameLayout) {
                FrameLayout frameLayout = browserLiteWebChromeClient.A08;
                frameLayout.addView(view);
                frameLayout.setVisibility(zA0U ? 1 : 0);
                AbstractC22355AkG.A0B(browserLiteWebChromeClient.A0A.requireActivity()).setSystemUiVisibility(4);
                browserLiteWebChromeClient.A07 = customViewCallback;
                View focusedChild = ((FrameLayout) view).getFocusedChild();
                if (focusedChild instanceof VideoView) {
                    VideoView videoView = (VideoView) focusedChild;
                    browserLiteWebChromeClient.A09 = videoView;
                    videoView.setOnCompletionListener(browserLiteWebChromeClient);
                    browserLiteWebChromeClient.A09.setOnErrorListener(browserLiteWebChromeClient);
                }
                ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs = browserLiteWebChromeClient.A0D;
                if (viewOnTouchListenerC45174LUs != null) {
                    LVK lvkBKL = viewOnTouchListenerC45174LUs.A02.A02.BKL();
                    if (lvkBKL != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(lvkBKL.A05());
                        marginLayoutParamsA0i.bottomMargin = zA0U ? 1 : 0;
                        lvkBKL.A05().setLayoutParams(marginLayoutParamsA0i);
                    }
                    viewOnTouchListenerC45174LUs.A01.setVisibility(8);
                }
                MOO moo = browserLiteWebChromeClient.A0F;
                List list = browserLiteWebChromeClient.A0I;
                if (list != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    String strA0g = AbstractC44813L6s.A0g("onFullScreenStateEntered", sbA0k);
                    long jA06 = AbstractC44812L6r.A06(strA0g);
                    OY0 oy0 = moo.A00;
                    AbstractC48721NNh.A03(oy0, sbA0k);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC50581Oax) it.next()).onFullScreenStateEntered(view);
                    }
                    AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
                }
            }
        } catch (Throwable th) {
            NBY.A01.A02("BrowserLiteWebChromeClient", "Failed enter fullscreen %s", th, th.getMessage());
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        C24750yX.A0G(webView, 0);
        C18P.A1I(valueCallback, fileChooserParams);
        if (webView instanceof ORW) {
            return this.A00.onShowFileChooser(M1G.A00(webView), valueCallback, fileChooserParams);
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i, String str2) {
        AbstractC93754aD.A1K(str, str2);
    }
}
