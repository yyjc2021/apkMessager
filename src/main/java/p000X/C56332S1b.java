package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.S1b, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56332S1b {
    public final C56331S1a A00;

    @NeverInline
    public C56332S1b(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        this.A00 = new C56331S1a(context, fbUserSession, threadKey, interfaceC165037nE);
    }
}
