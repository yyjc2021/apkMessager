package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DaO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28431DaO implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final Context A02;

    @NeverInline
    public C28431DaO(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(threadKey, context, fbUserSession);
        this.A01 = threadKey;
        this.A02 = context;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            throw C18P.A0c(str);
        }
        C61Y c61y = ((C1280061e) AbstractC29061Hl.A06(this.A00, 83160)).Aid(this.A01).A01;
        C24750yX.A0G(c61y, 2);
        c61y.A00(C130546Ci.A01);
    }
}
