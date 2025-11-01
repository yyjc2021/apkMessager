package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.60M */
/* loaded from: classes4.dex */
public final class C60M {
    public C60O A00;

    public final C60O A00(Context context, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(fbUserSession, 1);
        C60O c60o = this.A00;
        if (c60o != null) {
            return c60o;
        }
        AbstractC272018e.A05(67507);
        C60O c60o2 = new C60O(fbUserSession, context);
        this.A00 = c60o2;
        return c60o2;
    }
}
