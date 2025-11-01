package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.3GA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3GA {
    public final C3CH A00;

    public C3GA(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C3CH c3ch = new C3CH();
        c3ch.A02 = C1Y9.A02;
        c3ch.A07 = C1YE.A01;
        c3ch.A01 = fbUserSession;
        c3ch.A00 = context;
        c3ch.A03 = abstractC90674Kz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c3ch;
    }
}
