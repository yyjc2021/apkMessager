package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6dF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137976dF {
    public final C137986dG A00;

    public C137976dF(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C137986dG(context, fbUserSession, abstractC90674Kz);
    }
}
