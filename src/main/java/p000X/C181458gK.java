package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8gK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181458gK {
    public final C181468gL A00;

    public C181458gK(Context context, FbUserSession fbUserSession, C181248fy c181248fy, C181298g4 c181298g4, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C181468gL(context, fbUserSession, c181248fy, c181298g4);
    }
}
