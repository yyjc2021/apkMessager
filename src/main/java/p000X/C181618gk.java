package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8gk */
/* loaded from: classes5.dex */
public final class C181618gk {
    @NeverInline
    public static final boolean A00(FbUserSession fbUserSession) {
        Object objMo10or = ((C2Vc) C1C7.A05(fbUserSession, 65616)).A01("keyboard_smartcompose_enabled").mo10or(AnonymousClass001.A0K());
        C24750yX.A0C(objMo10or);
        return AnonymousClass001.A1U(objMo10or);
    }

    public final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321816867784876L) && A00(fbUserSession);
    }
}
