package p000X;

import android.app.Application;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Czl */
/* loaded from: classes6.dex */
public final class C27676Czl {
    @NeverInline
    public static C23163AyF A00(Application application, FbUserSession fbUserSession, EnumC25885CIf enumC25885CIf) {
        C18Q.A0W(application, fbUserSession, enumC25885CIf);
        C23163AyF c23163AyF = new C23163AyF(application);
        c23163AyF.A00 = application;
        c23163AyF.A01 = fbUserSession;
        c23163AyF.A02 = enumC25885CIf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23163AyF;
    }
}
