package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fth, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33679Fth {
    public final C32835Fd2 A00;

    public C33679Fth(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC30126E9m interfaceC30126E9m, HPU hpu, InterfaceC30127E9n interfaceC30127E9n, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32835Fd2 c32835Fd2 = new C32835Fd2();
        c32835Fd2.A03 = C1Y9.A02;
        c32835Fd2.A0G = C1YE.A01;
        c32835Fd2.A00 = context;
        c32835Fd2.A0E = threadKey;
        c32835Fd2.A01 = c0x0;
        c32835Fd2.A0I = hpu;
        c32835Fd2.A0H = interfaceC30126E9m;
        c32835Fd2.A0J = interfaceC30127E9n;
        c32835Fd2.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32835Fd2;
    }
}
