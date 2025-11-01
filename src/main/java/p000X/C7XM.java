package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.7XM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7XM {
    public final C155877Ss A00;

    public C7XM(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, C60U c60u, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C155877Ss c155877Ss = new C155877Ss();
        c155877Ss.A03 = C1Y9.A02;
        c155877Ss.A08 = C1YE.A01;
        c155877Ss.A02 = fbUserSession;
        c155877Ss.A00 = context;
        c155877Ss.A0A = interfaceC165037nE;
        c155877Ss.A07 = threadKey;
        c155877Ss.A09 = c60u;
        c155877Ss.A0B = migColorScheme;
        c155877Ss.A01 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c155877Ss;
    }
}
