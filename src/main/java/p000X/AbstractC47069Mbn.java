package p000X;

import android.net.Uri;

/* renamed from: X.Mbn */
/* loaded from: classes9.dex */
public abstract class AbstractC47069Mbn {
    public static final String A00(String str) {
        AnonymousClass154 anonymousClass154;
        Uri uriA01;
        if (str == null || (uriA01 = C0C4.A01((anonymousClass154 = new AnonymousClass154()), str)) == null) {
            return null;
        }
        if (NQ1.A07(uriA01)) {
            uriA01 = NQ1.A00(uriA01, anonymousClass154);
        }
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(uriA01.getScheme());
        builder.authority(uriA01.getAuthority());
        return AbstractC44811L6q.A0U(builder);
    }
}
