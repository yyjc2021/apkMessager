package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.81x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1721581x implements InterfaceC30531Og {
    public final C5O2 A00;
    public final Context A01;
    public final FbUserSession A02;
    public final ThreadKey A03;

    public C1721581x(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = threadKey;
        this.A00 = ((C67F) C1C7.A02(null, fbUserSession, 68553)).Aid(threadKey);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            throw C18P.A0c(str);
        }
        this.A00.A01.A00(C130496Cd.A01);
    }
}
