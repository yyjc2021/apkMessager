package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137136bh {
    public final C137146bi A00;

    public C137136bh(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C137146bi(context, fbUserSession, abstractC90674Kz, interfaceC161447h8, interfaceC161457h9);
    }
}
