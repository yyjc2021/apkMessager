package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6cy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137846cy {
    public final C137856cz A00;

    public C137846cy(Context context, FbUserSession fbUserSession, InterfaceC161457h9 interfaceC161457h9, ThreadKey threadKey, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C137856cz(context, fbUserSession, interfaceC161457h9, threadKey);
    }
}
