package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AKP implements InterfaceC30531Og {
    public final A4Z A00;
    public final InterfaceC90084Ig A01;
    public final Context A02;
    public final FbUserSession A03;
    public final ThreadKey A04;

    @NeverInline
    public AKP(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0J(1, context, threadKey, fbUserSession, interfaceC90084Ig);
        this.A02 = context;
        this.A04 = threadKey;
        this.A03 = fbUserSession;
        this.A01 = interfaceC90084Ig;
        C273318u.A00(148078).get();
        this.A00 = new A4Z(fbUserSession, context);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                throw C18P.A0c(str);
            }
            A4Z a4z = this.A00;
            ((C23K) C273418w.A0D(a4z.A06)).A01(a4z.A08);
            return;
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        A4Z a4z2 = this.A00;
        ThreadKey threadKey = onThreadOpened.A01;
        C0X0 c0x0BjJ = this.A01.BjJ();
        if (c0x0BjJ != null) {
            a4z2.A01 = c0x0BjJ;
            AbstractC42681u7.A02(null, null, new C22684Apk(a4z2, c0x0BjJ, threadKey, null, 33), AbstractC93754aD.A10(), 3);
        }
    }
}
