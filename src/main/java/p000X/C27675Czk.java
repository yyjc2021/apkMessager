package p000X;

import android.app.Application;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Czk */
/* loaded from: classes6.dex */
public final class C27675Czk {
    @NeverInline
    public static C23161AyD A00(Application application, FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C18P.A1I(application, fbUserSession);
        C23161AyD c23161AyD = new C23161AyD(application);
        c23161AyD.A00 = application;
        c23161AyD.A01 = fbUserSession;
        c23161AyD.A02 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23161AyD;
    }
}
