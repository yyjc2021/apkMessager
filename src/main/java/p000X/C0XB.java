package p000X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.util.LruCache;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0XB, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0XB {
    public static final LruCache A00 = new LruCache(25);

    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0019 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Activity activity, Intent intent) {
        Uri data;
        String strDecode;
        C24750yX.A0G(activity, 0);
        if (AbstractC07730Ca.A00(activity, intent) != null || (data = intent.getData()) == null) {
            return;
        }
        Iterator<String> it = data.getQueryParameterNames().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            String queryParameter = data.getQueryParameter(strA0h);
            if (queryParameter != null) {
                try {
                    if (AbstractC18130li.A0V(queryParameter, "%3A%2F%2F", false) || AbstractC18130li.A0V(queryParameter, "://", false)) {
                        C12110Xb c12110XbA01 = C12110Xb.A01(queryParameter);
                        C24750yX.A0F(strA0h);
                        C03R c03r = new C03R("original_uri", data.toString());
                        C03R c03r2 = new C03R("original_query_param_name", strA0h);
                        C0YC c0yc = c12110XbA01.A03;
                        if (c0yc == null || (strDecode = c0yc.A00) == null) {
                            strDecode = null;
                        } else if (c0yc.A01) {
                            try {
                                strDecode = URLDecoder.decode(strDecode, "UTF-8");
                            } catch (UnsupportedEncodingException unused) {
                                strDecode = null;
                            }
                        }
                        Map mapA0D = C05A.A0D(c03r, c03r2, new C03R("redirect_uri_query_param", strDecode));
                        String str = c12110XbA01.A05;
                        C0XV c0xv = c12110XbA01.A04;
                        String str2 = c0xv == null ? null : c0xv.A00;
                        C0YC c0yc2 = c12110XbA01.A02;
                        String strDecode2 = c0yc2.A00;
                        if (strDecode2 == null) {
                            strDecode2 = "";
                            if (str != null && str2 != null) {
                                A00.put(AbstractC10760Rg.A0x(str, "://", str2, strDecode2), mapA0D);
                            }
                        } else if (c0yc2.A01) {
                            try {
                                strDecode2 = URLDecoder.decode(strDecode2, "UTF-8");
                                if (strDecode2 == null) {
                                }
                            } catch (UnsupportedEncodingException unused2) {
                            }
                            if (str != null) {
                            }
                        } else {
                            if (strDecode2 == null) {
                            }
                            if (str != null) {
                            }
                        }
                    }
                } catch (Exception unused3) {
                }
            }
        }
    }
}
