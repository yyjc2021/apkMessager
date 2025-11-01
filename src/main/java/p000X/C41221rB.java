package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1rB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41221rB {
    public final C41231rC A00;

    public C41221rB(FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C41231rC(fbUserSession, interfaceC875145m);
    }
}
