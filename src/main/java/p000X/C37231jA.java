package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1jA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37231jA {
    public final C37241jB A00;

    public C37231jA(Context context, FbUserSession fbUserSession, EnumC35341fo enumC35341fo, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C37241jB(context, fbUserSession, enumC35341fo);
    }
}
