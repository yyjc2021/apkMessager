package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.List;

/* renamed from: X.3uH */
/* loaded from: classes3.dex */
public abstract class AbstractC83543uH {
    public static final boolean A00(Uri uri) {
        List<String> pathSegments;
        return A01(uri) && uri != null && (pathSegments = uri.getPathSegments()) != null && C24750yX.areEqual(pathSegments.get(1), "r");
    }

    public static final boolean A01(Uri uri) {
        if (uri != null) {
            List<String> pathSegments = uri.getPathSegments();
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C4A5 c4a5A03 = C1CO.A03();
            if (pathSegments != null) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                if (pathSegments.size() <= ((int) mobileConfigUnsafeContext.AxI(72620793100304568L)) && pathSegments.size() > 1 && (C24750yX.areEqual(pathSegments.get(0), "share") || C24750yX.areEqual(pathSegments.get(0), mobileConfigUnsafeContext.BGD(72902268076884027L)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A02(Uri uri) {
        if (!A01(uri)) {
            return false;
        }
        List<String> pathSegments = uri != null ? uri.getPathSegments() : null;
        C1BN.A0A();
        if (pathSegments != null) {
            return C24750yX.areEqual(pathSegments.get(1), "v") || (C24750yX.areEqual(pathSegments.get(1), "video") && !C18N.A1X(C1CO.A03(), 72340447699670203L));
        }
        return false;
    }
}
