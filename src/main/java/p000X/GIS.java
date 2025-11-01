package p000X;

import android.net.Uri;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes7.dex */
public final class GIS {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public static final Uri A00(Uri uri, String str) {
        Uri uriA04 = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            uriA04 = C0C4.A04(str);
            return uriA04;
        } catch (SecurityException unused) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Failed to parse uri: %s", str);
            C24750yX.A0C(strLocaleSafe);
            A01(strLocaleSafe, uri);
            return uriA04;
        }
    }

    public static final void A01(String str, Uri uri) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(416));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.Uri, uri.toString());
            AbstractC22352AkD.A1D(c62112rgA0A, "non_fatal_error");
            c62112rgA0A.A7f("error_message", str);
            c62112rgA0A.Beo();
        }
    }
}
