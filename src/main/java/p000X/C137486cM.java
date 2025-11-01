package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6cM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137486cM {
    public final C137496cN A00;

    public C137486cM(Context context, FbUserSession fbUserSession, C137476cL c137476cL, String str) {
        if (!str.equals("Core")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C137496cN(context, fbUserSession, c137476cL);
    }
}
