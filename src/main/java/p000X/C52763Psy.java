package p000X;

import android.net.Uri;

/* renamed from: X.Psy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52763Psy {
    public Uri A00;
    public String A01;
    public String A02;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NavDeepLinkRequest");
        sbA0k.append("{");
        Uri uri = this.A00;
        if (uri != null) {
            sbA0k.append(" uri=");
            sbA0k.append(String.valueOf(uri));
        }
        String str = this.A01;
        if (str != null) {
            sbA0k.append(" action=");
            sbA0k.append(str);
        }
        String str2 = this.A02;
        if (str2 != null) {
            sbA0k.append(" mimetype=");
            sbA0k.append(str2);
        }
        String strA0e = AnonymousClass001.A0e(" }", sbA0k);
        C24750yX.A0C(strA0e);
        return strA0e;
    }
}
