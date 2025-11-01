package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8h2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8h2 {
    public final C181798h3 A00;

    public C8h2(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, C60U c60u, InterfaceC141096ir interfaceC141096ir, C134296Sd c134296Sd, Capabilities capabilities, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C181798h3(context, c0x0, fbUserSession, abstractC90674Kz, threadKey, c60u, interfaceC141096ir, c134296Sd, capabilities);
    }
}
