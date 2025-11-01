package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DaJ implements InterfaceC30531Og {
    public InterfaceC880948m A00;
    public final Context A01;
    public final FbUserSession A02;

    @NeverInline
    public DaJ(FbUserSession fbUserSession, Context context) {
        this.A01 = context;
        this.A02 = fbUserSession;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        if (AbstractC22360AkL.A1b(str)) {
            this.A00 = AbstractC42681u7.A02(null, null, new C29054DmG(this, null, 23), AbstractC93754aD.A10(), 3);
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                throw C18P.A0c(str);
            }
            InterfaceC880948m interfaceC880948m = this.A00;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
        }
    }
}
