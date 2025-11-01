package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.8YS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8YS {
    public final C8YT A00;

    public C8YS(Context context, FbUserSession fbUserSession, Message message, C181248fy c181248fy, String str) {
        if (!str.equals("MessageRowSuppliers")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C8YT(context, fbUserSession, message, c181248fy);
    }
}
