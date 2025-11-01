package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8ZW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8ZW {
    public final C8ZX A00;

    public C8ZW(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC165037nE interfaceC165037nE, InterfaceC22325Ajm interfaceC22325Ajm, C6ZT c6zt, C181488gO c181488gO, EnumC182458iJ enumC182458iJ, C6ZV c6zv, Capabilities capabilities, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C8ZX(context, c0x0, fbUserSession, abstractC90674Kz, interfaceC165037nE, interfaceC22325Ajm, c6zt, c181488gO, enumC182458iJ, c6zv, capabilities);
    }
}
