package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.webkit.WebView;
import androidx.webkit.WebViewCompat;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.Executors;

/* loaded from: classes9.dex */
public final class OAE implements Runnable {
    public static final String __redex_internal_original_name = "IABJSUnifiedJSBridge$registerWebView$1";
    public final /* synthetic */ WebView A00;
    public final /* synthetic */ NLg A01;

    public OAE(WebView webView, NLg nLg) {
        this.A01 = nLg;
        this.A00 = webView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x004a  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.lang.String] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Resources.NotFoundException {
        ?? A0V;
        int length;
        String str;
        NLg nLg = this.A01;
        WeakHashMap weakHashMap = nLg.A03;
        WebView webView = this.A00;
        if (weakHashMap.containsKey(webView)) {
            return;
        }
        if (nLg.A00 == null) {
            nLg.A00 = UUID.randomUUID().toString();
            Context contextA0B = AbstractC93734aB.A0B(webView);
            WeakReference weakReference = AbstractC49047Nfd.A00;
            if (weakReference != null) {
                String strA0s = AbstractC44810L6p.A0s(weakReference);
                str = strA0s;
                if (strA0s == null) {
                    AbstractC49047Nfd.A00 = null;
                    A0V = AbstractC44813L6s.A0V(contextA0B.getResources(), R.raw.iabjs_iabjs_bridge_init);
                    try {
                        A0V = AbstractC44811L6q.A0f(A0V);
                        length = A0V.length();
                        str = A0V;
                        if (length < 2048) {
                            AbstractC49047Nfd.A00 = AbstractC93734aB.A1C(A0V);
                            str = A0V;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0GM.A00(A0V, th);
                            throw th2;
                        }
                    }
                }
                nLg.A01 = StringFormatUtil.formatStrLocaleSafe(str, nLg.A00);
                nLg.A02 = Executors.newSingleThreadExecutor(new ThreadFactoryC44817L6y(0));
            } else {
                A0V = AbstractC44813L6s.A0V(contextA0B.getResources(), R.raw.iabjs_iabjs_bridge_init);
                A0V = AbstractC44811L6q.A0f(A0V);
                length = A0V.length();
                str = A0V;
                if (length < 2048) {
                }
                nLg.A01 = StringFormatUtil.formatStrLocaleSafe(str, nLg.A00);
                nLg.A02 = Executors.newSingleThreadExecutor(new ThreadFactoryC44817L6y(0));
            }
        }
        if (NC9.A00("DOCUMENT_START_SCRIPT")) {
            Set setA06 = AbstractC23750vr.A06("*");
            String str2 = nLg.A01;
            if (str2 == null) {
                str2 = "";
            }
            weakHashMap.put(webView, WebViewCompat.A00(webView, str2, setA06));
        }
    }
}
