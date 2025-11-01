package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.8YW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8YW {
    public final C8YX A00;

    public C8YW(Context context, FbUserSession fbUserSession, Message message, C181248fy c181248fy, C181298g4 c181298g4, String str, boolean z, boolean z2, boolean z3) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C8YX(context, fbUserSession, message, c181248fy, c181298g4, z, z2, z3);
    }
}
