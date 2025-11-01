package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183218jk {
    public final C183228jl A00;

    public C183218jk(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C183228jl(fbUserSession, context);
    }
}
