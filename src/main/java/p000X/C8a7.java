package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8a7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8a7 {
    public final C178408a8 A00;

    public C8a7(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C178408a8(context, fbUserSession, abstractC90674Kz, interfaceC187048r6, c181488gO);
    }
}
