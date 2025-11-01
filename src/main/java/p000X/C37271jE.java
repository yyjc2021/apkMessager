package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1jE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37271jE {
    public final C37281jF A00;

    public C37271jE(Context context, FbUserSession fbUserSession, InterfaceC89254Ef interfaceC89254Ef, String str) {
        if (!str.equals("Inbox")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C37281jF(context, fbUserSession, interfaceC89254Ef);
    }
}
