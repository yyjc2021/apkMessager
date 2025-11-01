package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6bm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137186bm {
    public final C137196bn A00;

    public C137186bm(Context context, FbUserSession fbUserSession, C136716az c136716az, C136706ay c136706ay, InterfaceC161457h9 interfaceC161457h9, EBB ebb, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C137196bn(context, fbUserSession, c136716az, c136706ay, interfaceC161457h9, ebb);
    }
}
