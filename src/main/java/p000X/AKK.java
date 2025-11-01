package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AKK implements InterfaceC30531Og {
    public final InterfaceC163717ku A00;
    public final A4Z A01;
    public final Context A02;
    public final FbUserSession A03;

    @NeverInline
    public AKK(Context context, FbUserSession fbUserSession, InterfaceC163717ku interfaceC163717ku) {
        C24750yX.A0G(interfaceC163717ku, 3);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A00 = interfaceC163717ku;
        AbstractC272018e.A05(148078);
        this.A01 = new A4Z(fbUserSession, context);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                throw C18P.A0c(str);
            }
            A4Z a4z = this.A01;
            ((C23K) C273418w.A0D(a4z.A06)).A01(a4z.A08);
            return;
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        A4Z a4z2 = this.A01;
        ThreadKey threadKey = onThreadOpened.A01;
        C0X0 c0x0BH4 = this.A00.BH4();
        a4z2.A01 = c0x0BH4;
        AbstractC42681u7.A02(null, null, new C22684Apk(a4z2, c0x0BH4, threadKey, null, 33), AbstractC93754aD.A10(), 3);
    }
}
