package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8h5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8h5 {
    public final C181818h6 A00;

    public C8h5(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C181818h6(context, fbUserSession, abstractC90674Kz, threadKey);
    }
}
