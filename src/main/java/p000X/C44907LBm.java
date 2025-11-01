package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.LBm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44907LBm {
    public final C44906LBk A00;

    public C44907LBm(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        this.A00 = new C44906LBk(context, fbUserSession, abstractC90674Kz, threadKey);
    }
}
