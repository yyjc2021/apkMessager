package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.CmQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26962CmQ {
    public C26726CiZ A00;

    public static C26962CmQ A00(Context context, FbUserSession fbUserSession, C22598AoH c22598AoH) {
        C26726CiZ c26726CiZ = (C26726CiZ) C1Y5.A00("com_facebook_messaging_navigation_plugins_interfaces_drawer_header_HomeDrawerHeaderInterfaceSpec", "All", new Object[]{context, c22598AoH, fbUserSession});
        C26962CmQ c26962CmQ = new C26962CmQ();
        c26962CmQ.A00 = c26726CiZ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c26962CmQ;
    }
}
