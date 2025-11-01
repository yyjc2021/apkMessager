package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.FdQ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32853FdQ {
    public FbUserSession A00;

    public final Uri A00(Uri uri) {
        if (uri == null) {
            return null;
        }
        return GST.A04(uri) ? C18N.A1X(C1CO.A03(), 72339915124772427L) ? GST.A01(uri) : uri : (NPS.A06(uri) && C18N.A1X(C1CO.A03(), 72339915124772427L)) ? NPS.A02(uri) : uri;
    }
}
