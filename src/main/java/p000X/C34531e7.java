package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.1e7 */
/* loaded from: classes2.dex */
public final class C34531e7 {
    public final C34541e8 A00;

    public C34531e7(Context context, FbUserSession fbUserSession, C33931d2 c33931d2, C33941d3 c33941d3, InterfaceC883249o interfaceC883249o, MigColorScheme migColorScheme, String str, int i, boolean z) {
        if (!str.equals("Messenger")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C34541e8(context, fbUserSession, c33931d2, c33941d3, interfaceC883249o, migColorScheme, i, z);
    }
}
