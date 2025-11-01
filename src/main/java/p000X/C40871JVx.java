package p000X;

import android.net.Uri;

/* renamed from: X.JVx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40871JVx {
    public C03R A00;

    public final boolean A00(String str) {
        Uri uri;
        String str2;
        Uri uri2;
        C03R c03r = this.A00;
        if (!C24750yX.areEqual((c03r == null || (str2 = (String) c03r.second) == null || (uri2 = Uri.parse(str2)) == null) ? null : uri2.getPath(), (str == null || (uri = Uri.parse(str)) == null) ? null : uri.getPath())) {
            return false;
        }
        C03R c03r2 = this.A00;
        Number number = c03r2 != null ? (Number) c03r2.first : null;
        return number != null && AnonymousClass001.A06() - number.longValue() < 900;
    }
}
