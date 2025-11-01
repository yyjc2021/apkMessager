package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.2jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58532jo {
    public final C58542jp A00;

    public C58532jo(Context context, FbUserSession fbUserSession, C4DF c4df, MigColorScheme migColorScheme, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C58542jp(context, fbUserSession, c4df, migColorScheme);
    }
}
