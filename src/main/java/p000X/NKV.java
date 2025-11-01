package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;

/* loaded from: classes9.dex */
public abstract class NKV {
    public static Handler A00;
    public static Nl6 A01;
    public static MUl A02;
    public static C47660Mm6 A03;
    public static final OY0 A04 = new C49103NgZ(19791876, 0);

    public static Uri A00(Uri uri) {
        if (uri.getQuery() == null) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Iterator<String> it = uri.getQueryParameterNames().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (!strA0h.equals("fbclid")) {
                Iterator<String> it2 = uri.getQueryParameters(strA0h).iterator();
                while (it2.hasNext()) {
                    builderClearQuery.appendQueryParameter(strA0h, AnonymousClass001.A0h(it2));
                }
            }
        }
        return builderClearQuery.build();
    }

    public static void A01() {
        Nl6 nl6;
        Looper mainLooper;
        MUl mUl = A02;
        if (mUl != null) {
            final LVK lvk = mUl.A01;
            Context context = lvk.A05().getContext();
            if (context == null || (mainLooper = context.getMainLooper()) == null) {
                lvk.A0J();
            } else {
                new Handler(mainLooper).post(new Runnable() { // from class: X.O7M
                    public static final String __redex_internal_original_name = "HotInstanceManagerForWebView$WebViewHotInstanceBag$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        lvk.A0J();
                    }
                });
            }
        }
        A02 = null;
        C47660Mm6 c47660Mm6 = A03;
        if (c47660Mm6 == null || (nl6 = A01) == null) {
            return;
        }
        ((AnonymousClass456) C273418w.A0D(c47660Mm6.A00)).DGz(nl6);
    }
}
