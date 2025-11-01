package p000X;

import android.app.Application;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Czr */
/* loaded from: classes6.dex */
public final class C27682Czr {
    @NeverInline
    public static C23166AyI A00(Application application, FbUserSession fbUserSession, UserKey userKey) {
        C18Q.A0W(application, fbUserSession, userKey);
        C23166AyI c23166AyI = new C23166AyI(application);
        c23166AyI.A00 = application;
        c23166AyI.A01 = fbUserSession;
        c23166AyI.A02 = userKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23166AyI;
    }
}
