package p000X;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;

/* renamed from: X.0C9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0C9 {
    public static final Uri A01;
    public final C273418w A00 = C273518x.A00(114698);

    private final String A01(Long l, String str, boolean z) {
        if (str.startsWith("ls:") || URLUtil.isValidUrl(str)) {
            return str;
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 == null) {
            return null;
        }
        Uri.Builder builderEncodedFragment = A01.buildUpon().encodedPath(uriA04.getEncodedPath()).encodedQuery(uriA04.getEncodedQuery()).encodedFragment(uriA04.getEncodedFragment());
        if (z && l != null) {
            builderEncodedFragment.appendQueryParameter(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, l.toString());
        }
        Uri.Builder builderAppendQueryParameter = builderEncodedFragment.appendQueryParameter("device_id", A00().A03());
        C24750yX.A0C(builderAppendQueryParameter);
        A02(builderAppendQueryParameter);
        return builderAppendQueryParameter.build().toString();
    }

    public final String A03(Long l, String str, String str2) {
        return A04(l, str, str2, false);
    }

    static {
        Uri uriA04 = C0C4.A04("https://web.facebook.com");
        C24750yX.A0C(uriA04);
        A01 = uriA04;
    }

    private final C30851Pw A00() {
        return (C30851Pw) this.A00.A0L();
    }

    public final String A04(Long l, String str, String str2, boolean z) {
        long jLongValue;
        boolean zA02;
        if (str == null) {
            return null;
        }
        if (str2 == null || AbstractC18130li.A0Q(str2)) {
            return str;
        }
        if (l != null) {
            jLongValue = l.longValue();
            if (jLongValue < 1000000000000L) {
                jLongValue *= 1000;
            }
        } else {
            jLongValue = 0;
        }
        if (jLongValue == 0) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            zA02 = C0CU.A02(uriA04);
        } else {
            zA02 = false;
            if (jLongValue < System.currentTimeMillis()) {
                zA02 = true;
            }
        }
        return zA02 ? A01(Long.valueOf(jLongValue), str2, z) : str;
    }

    public static final void A02(Uri.Builder builder) {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        ViewerContext viewerContext = (ViewerContext) C273318u.A05(contextA00, 66264);
        if (viewerContext != null) {
            builder.appendQueryParameter("access_token", viewerContext.A00());
        }
    }

    public final boolean A05(long j) {
        Long lValueOf = Long.valueOf(j);
        if (lValueOf == null) {
            return false;
        }
        long jLongValue = lValueOf.longValue();
        if (jLongValue < 1000000000000L) {
            jLongValue *= 1000;
        }
        return jLongValue != 0 && jLongValue < System.currentTimeMillis();
    }
}
