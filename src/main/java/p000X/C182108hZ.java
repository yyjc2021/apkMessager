package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8hZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C182108hZ {
    public final C182118ha A00;

    public C182108hZ(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadSummary threadSummary, C60Y c60y, C60U c60u, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, C135196Vp c135196Vp, ThreadViewParams threadViewParams, MigColorScheme migColorScheme, User user, Capabilities capabilities, String str, String str2) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C182118ha(context, c0x0, fbUserSession, abstractC90674Kz, threadSummary, c60y, c60u, interfaceC141096ir, interfaceC165037nE, c135196Vp, threadViewParams, migColorScheme, user, capabilities, str2);
    }
}
