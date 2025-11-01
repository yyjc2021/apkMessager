package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5tA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124265tA {
    public final C124275tB A00;

    public C124265tA(Context context, FbUserSession fbUserSession, InterfaceC162487io interfaceC162487io, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C124275tB(context, fbUserSession, interfaceC162487io);
    }
}
