package androidx.webkit;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import p000X.AbstractC47469Mie;
import p000X.AnonymousClass001;
import p000X.InterfaceC50425OSd;
import p000X.InterfaceC50547OXy;
import p000X.N1L;
import p000X.NC9;
import p000X.ORB;

/* loaded from: classes.dex */
public final class WebViewCompat {
    public static final Uri A01 = Uri.parse("*");
    public static final Uri A00 = Uri.parse("");
    public static final WeakHashMap A02 = new WeakHashMap();

    public static ORB A00(WebView webView, String str, Set set) {
        if (NC9.A0R.A01()) {
            return A01(webView).A00(str, (String[]) set.toArray(new String[0]));
        }
        throw AnonymousClass001.A0q("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static N1L A01(WebView webView) {
        if (!NC9.A0O.A01()) {
            return new N1L(A04(webView));
        }
        WeakHashMap weakHashMap = A02;
        N1L n1l = (N1L) weakHashMap.get(webView);
        if (n1l != null) {
            return n1l;
        }
        N1L n1l2 = new N1L(A04(webView));
        weakHashMap.put(webView, n1l2);
        return n1l2;
    }

    public static InterfaceC50547OXy A03() {
        return AbstractC47469Mie.A00;
    }

    public static void A05(WebView webView, InterfaceC50425OSd interfaceC50425OSd, String str, Set set) {
        if (!NC9.A0o.A01()) {
            throw AnonymousClass001.A0q("This method is not supported by the current version of the framework and the current WebView APK");
        }
        A01(webView).A01(interfaceC50425OSd, str, (String[]) set.toArray(new String[0]));
    }

    public static InterfaceC50547OXy A02() {
        return A03();
    }

    public static WebViewProviderBoundaryInterface A04(WebView webView) {
        return A02().AMH(webView);
    }

    public static PackageInfo getCurrentWebViewPackage(Context context) {
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage != null) {
            return currentWebViewPackage;
        }
        try {
            String str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
