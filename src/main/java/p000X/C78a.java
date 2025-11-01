package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.78a, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C78a {
    public final C1517178b A00;

    public C78a(FbUserSession fbUserSession, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, String str) {
        if (!str.equals("MTV")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C1517178b(fbUserSession, interfaceC162797jO, capabilities);
    }
}
