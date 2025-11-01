package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.81g */
/* loaded from: classes5.dex */
public final class C1720581g implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;

    @NeverInline
    public C1720581g(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(fbUserSession, context, threadKey);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = threadKey;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent")) {
            throw C18P.A0c(str);
        }
        C24750yX.A0G(interfaceC872644c, 0);
        Context context = this.A00;
        ThreadKey threadKey = this.A02;
        AbstractC165637oT.A0Z(threadKey, C273318u.A05(context, 99300)).A03(new C21184ABo(interfaceC872644c, this, 3));
    }
}
