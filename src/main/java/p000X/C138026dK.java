package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6dK */
/* loaded from: classes4.dex */
public final class C138026dK {
    public final C138036dL A00;

    public C138026dK(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C138036dL(context, fbUserSession, abstractC90674Kz);
    }
}
