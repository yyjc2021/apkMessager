package p000X;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebView;
import android.widget.ProgressBar;
import com.facebook.messaging.dma.p041ui.MsplitContactExportWebviewLauncher;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.securewebview.SecureWebView;

/* loaded from: classes9.dex */
public final class M1A extends C21370rX implements InterfaceC21420rc {
    public final /* synthetic */ MsplitContactExportWebviewLauncher A00;

    public M1A(MsplitContactExportWebviewLauncher msplitContactExportWebviewLauncher) {
        this.A00 = msplitContactExportWebviewLauncher;
    }

    @Override // p000X.C21370rX
    public void A05(WebView webView, String str) {
        C24750yX.A0I(webView, str);
        ProgressBar progressBar = this.A00.A00;
        if (progressBar == null) {
            C24750yX.A0O("loadingIndicator");
            throw C0RU.createAndThrow();
        }
        progressBar.setVisibility(8);
        super.A05(webView, str);
    }

    @Override // p000X.C21370rX
    public void A06(WebView webView, String str, Bitmap bitmap) {
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        String str2;
        boolean zA0U = C24750yX.A0U(webView, str);
        MsplitContactExportWebviewLauncher msplitContactExportWebviewLauncher = this.A00;
        ProgressBar progressBar = msplitContactExportWebviewLauncher.A00;
        if (progressBar == null) {
            C24750yX.A0O("loadingIndicator");
            throw C0RU.createAndThrow();
        }
        progressBar.setVisibility(zA0U ? 1 : 0);
        msplitContactExportWebviewLauncher.A2g();
        if (AbstractC18130li.A0V(str, AbstractC76793hO.A00(169), zA0U)) {
            quickPerformanceLoggerA0C = C273418w.A0C(msplitContactExportWebviewLauncher.A08);
            str2 = "starter_page_load";
        } else {
            if (!AbstractC18130li.A0V(str, "https://m.facebook.com/ig/login", zA0U)) {
                if (AbstractC18130li.A0V(str, "https://m.facebook.com/msplit/export-contact/", zA0U)) {
                    quickPerformanceLoggerA0C = C273418w.A0C(msplitContactExportWebviewLauncher.A08);
                    str2 = "export_completed_page_load";
                }
                super.A06(webView, str, bitmap);
            }
            quickPerformanceLoggerA0C = C273418w.A0C(msplitContactExportWebviewLauncher.A08);
            str2 = "login_page_load";
        }
        quickPerformanceLoggerA0C.markerPoint(479607691, str2);
        super.A06(webView, str, bitmap);
    }

    @Override // p000X.InterfaceC21420rc
    public boolean AP7(WebView webView, String str) {
        String str2;
        C24750yX.A0G(str, 1);
        MsplitContactExportWebviewLauncher msplitContactExportWebviewLauncher = this.A00;
        String str3 = msplitContactExportWebviewLauncher.A06;
        if (str3 == null) {
            str2 = "terminalUrl";
        } else if (AbstractC18130li.A0V(str, str3, false)) {
            Uri uriA0F = AbstractC93734aB.A0F(str);
            str2 = "nonce";
            String queryParameter = uriA0F.getQueryParameter("nonce");
            if (queryParameter == null) {
                queryParameter = "";
            }
            msplitContactExportWebviewLauncher.A05 = queryParameter;
            String queryParameter2 = uriA0F.getQueryParameter("msplit_zippy_id");
            String str4 = queryParameter2 != null ? queryParameter2 : "";
            msplitContactExportWebviewLauncher.A07 = str4;
            String str5 = msplitContactExportWebviewLauncher.A05;
            if (str5 != null) {
                if (str5.length() <= 0 || str4.length() <= 0) {
                    C273418w.A0C(msplitContactExportWebviewLauncher.A08).markerEnd(479607691, (short) 3);
                } else {
                    C273418w.A0C(msplitContactExportWebviewLauncher.A08).markerEnd(479607691, (short) 2);
                    Uri.Builder builderAuthority = new Uri.Builder().scheme("fb-messenger-secure").authority("msplit_contacts_import");
                    String str6 = msplitContactExportWebviewLauncher.A05;
                    if (str6 != null) {
                        Uri.Builder builderAppendQueryParameter = builderAuthority.appendQueryParameter("nonce", str6);
                        String str7 = msplitContactExportWebviewLauncher.A07;
                        if (str7 == null) {
                            str2 = "zippyDbId";
                        } else {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(C24750yX.A03(AbstractC22356AkH.A0A(builderAppendQueryParameter, "msplit_zippy_id", str7))));
                            intent.setFlags(268435456);
                            AbstractC10200Or.A09(msplitContactExportWebviewLauncher, intent);
                        }
                    }
                }
                msplitContactExportWebviewLauncher.finish();
                return true;
            }
        } else {
            if (!AbstractC18130li.A0V(str, "https://m.facebook.com/msplit/export-contact/", false)) {
                if (!AbstractC18130li.A0V(str, "messenger.com/help", false)) {
                    return false;
                }
                ((G9H) AbstractC272018e.A05(99785)).A00(msplitContactExportWebviewLauncher, AbstractC22356AkH.A0A(new Uri.Builder().scheme("https").authority("extbrowser"), "url", AbstractC93734aB.A0F(str).toString()));
                return true;
            }
            Uri.Builder builderBuildUpon = AbstractC93734aB.A0F(str).buildUpon();
            C24750yX.A0C(builderBuildUpon);
            String str8 = C18P.A0Y().A17;
            C24750yX.A0C(str8);
            builderBuildUpon.appendQueryParameter("uid", str8);
            String strA03 = C24750yX.A03(builderBuildUpon.build());
            SecureWebView secureWebView = msplitContactExportWebviewLauncher.A03;
            if (secureWebView != null) {
                secureWebView.loadUrl(strA03);
                return true;
            }
            str2 = "secureWebView";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
