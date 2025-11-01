package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8h9 */
/* loaded from: classes5.dex */
public final class C181848h9 {
    public final C181858hA A00;

    public C181848h9(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, NavigationTrigger navigationTrigger, C60U c60u, InterfaceC141096ir interfaceC141096ir, ThreadViewColorScheme threadViewColorScheme, InterfaceC36401HRb interfaceC36401HRb, C134296Sd c134296Sd, Capabilities capabilities, String str, String str2) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C181858hA(context, c0x0, fbUserSession, threadKey, navigationTrigger, c60u, interfaceC141096ir, threadViewColorScheme, interfaceC36401HRb, c134296Sd, capabilities, str2);
    }
}
