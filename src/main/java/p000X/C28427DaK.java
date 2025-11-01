package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DaK */
/* loaded from: classes6.dex */
public final class C28427DaK implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final InterfaceC90084Ig A02;

    @NeverInline
    public C28427DaK(Context context, FbUserSession fbUserSession, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0W(context, interfaceC90084Ig, fbUserSession);
        this.A00 = context;
        this.A02 = interfaceC90084Ig;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        if (!AbstractC22353AkE.A1b(str)) {
            throw C18P.A0c(str);
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        C0X0 c0x0BjJ = this.A02.BjJ();
        C273418w c273418wA0L = C18N.A0L();
        C113085Ry c113085RyA02 = ((C5Rw) C273318u.A05(this.A00, 99300)).A02(onThreadOpened.A01);
        c113085RyA02.A02 = zA0Q;
        c113085RyA02.A03(new DLx(0, c273418wA0L, this, c0x0BjJ));
    }
}
