package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1xo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44711xo {
    public final C44721xp A00;

    public C44711xo(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C44721xp(context, fbUserSession, abstractC90674Kz);
    }
}
