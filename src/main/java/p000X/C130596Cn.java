package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6Cn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130596Cn {
    public final C130606Co A00;

    public C130596Cn(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C130606Co(context, fbUserSession, threadKey);
    }
}
