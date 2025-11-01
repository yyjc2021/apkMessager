package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.41G */
/* loaded from: classes3.dex */
public final class C41G {
    public final boolean A00(FbUserSession fbUserSession) {
        boolean zA1X;
        C24750yX.A0G(fbUserSession, 0);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326395303058504L)) {
            return false;
        }
        AnonymousClass251 anonymousClass251 = (AnonymousClass251) C1C7.A02(null, fbUserSession, 67908);
        Boolean bool = anonymousClass251.A00;
        if (bool != null) {
            zA1X = bool.booleanValue();
        } else {
            AnonymousClass251.A00(anonymousClass251, null);
            zA1X = C18N.A1X(C1CO.A08(), 36326395303124041L);
        }
        return zA1X && C18N.A1X(C1CO.A08(), 36326545626782867L);
    }

    public final boolean A01(FbUserSession fbUserSession) {
        boolean zA1X;
        C24750yX.A0G(fbUserSession, 0);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326395303058504L)) {
            return false;
        }
        AnonymousClass251 anonymousClass251 = (AnonymousClass251) C1C7.A02(null, fbUserSession, 67908);
        Boolean bool = anonymousClass251.A00;
        if (bool != null) {
            zA1X = bool.booleanValue();
        } else {
            AnonymousClass251.A00(anonymousClass251, null);
            zA1X = C18N.A1X(C1CO.A08(), 36326395303124041L);
        }
        return zA1X && C18N.A1X(C1CO.A08(), 36326395302927430L);
    }
}
