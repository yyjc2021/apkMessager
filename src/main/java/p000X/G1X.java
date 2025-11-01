package p000X;

import android.net.Uri;
import java.util.Set;

/* loaded from: classes7.dex */
public final class G1X {
    public final Uri.Builder A00;
    public final Set A01;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public G1X(String str, String str2) {
        boolean z;
        if (str != null) {
            z = str.length() == 0;
        }
        if (z) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (str2.length() == 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        this.A00 = new Uri.Builder().scheme("fb").authority("page").appendPath(str).appendQueryParameter("referrer", str2);
        C0SN c0snA0A = AbstractC93744aC.A0A();
        this.A01 = c0snA0A;
        c0snA0A.add("referrer");
    }
}
