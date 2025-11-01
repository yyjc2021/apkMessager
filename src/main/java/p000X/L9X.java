package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes9.dex */
public final class L9X {
    public static final L9W A00(Uri uri, FbUserSession fbUserSession) {
        int iA03;
        C24750yX.A0G(fbUserSession, 0);
        L9W l9w = new L9W(uri);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        return (!mobileConfigUnsafeContext.Ac4(36315679359510488L) || (iA03 = C18N.A03(mobileConfigUnsafeContext, 36597154336280242L)) == 0) ? l9w : new C46220Lu5(l9w, iA03);
    }
}
