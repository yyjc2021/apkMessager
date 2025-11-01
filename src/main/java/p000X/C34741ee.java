package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34741ee {
    public final C34751ef A00;

    public C34741ee(Context context, FbUserSession fbUserSession, C33961d5 c33961d5, EnumC34711eb enumC34711eb, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C34751ef(context, fbUserSession, c33961d5, enumC34711eb);
    }
}
