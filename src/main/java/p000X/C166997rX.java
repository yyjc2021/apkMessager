package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7rX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166997rX implements InterfaceC30531Og {
    public C186388pu A00;
    public final Context A01;
    public final FbUserSession A02;

    @NeverInline
    public C166997rX(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = new C186388pu();
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C186388pu c186388pu;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
            C24750yX.A0G(onThreadOpened, 0);
            c186388pu = new C186388pu(true, String.valueOf(onThreadOpened.A01.A0x()));
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                throw C18P.A0c(str);
            }
            String str2 = this.A00.A00;
            if (str2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C03R c03r = C82K.A00;
            if (C24750yX.areEqual(c03r != null ? c03r.first : null, str2)) {
                C82K.A00 = null;
            }
            c186388pu = new C186388pu();
        }
        this.A00 = c186388pu;
    }
}
