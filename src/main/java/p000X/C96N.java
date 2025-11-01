package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.96N, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C96N {
    public final C96M A00;

    public C96N(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, Capabilities capabilities, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C96M(context, c0x0, fbUserSession, interfaceC187048r6, c181488gO, capabilities);
    }
}
