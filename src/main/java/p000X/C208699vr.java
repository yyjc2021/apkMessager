package p000X;

import android.net.Uri;

/* renamed from: X.9vr */
/* loaded from: classes5.dex */
public final class C208699vr {
    public final C273418w A00 = C273518x.A00(68528);

    public final Uri A00(Uri uri) throws NumberFormatException {
        String scheme = uri.getScheme();
        if (scheme == null || !scheme.equals("tam-attachment")) {
            return uri;
        }
        String strA0w = C18N.A0w(C18O.A0w(C24750yX.A03(uri), "//", 0), 1);
        long j = Long.parseLong(C18N.A0w(C18O.A0w(strA0w, "?", 0), 0));
        String strA0w2 = C18N.A0w(C18O.A0w((CharSequence) C18O.A0w(strA0w, "content_token=", 0).get(1), "&", 0), 0);
        C123075qq c123075qq = (C123075qq) C273418w.A0D(this.A00);
        C24750yX.A0G(strA0w2, 1);
        return c123075qq.A01(null, strA0w2, null, j);
    }
}
