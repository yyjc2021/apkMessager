package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AKM implements InterfaceC30531Og {
    public final C273418w A00;
    public final ThreadKey A01;
    public final Context A02;
    public final FbUserSession A03;

    @NeverInline
    public AKM(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, fbUserSession, threadKey);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A01 = threadKey;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 69190);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            throw C18P.A0c(str);
        }
        ((C133806Qf) C273418w.A0D(this.A00)).Aid(this.A01).A01.A00(C130486Cc.A01);
    }
}
