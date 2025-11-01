package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.DaQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28433DaQ implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final InterfaceC90084Ig A03;
    public final AtomicBoolean A04;

    @NeverInline
    public C28433DaQ(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        AbstractC22363AkO.A1U(context, fbUserSession, threadKey, interfaceC90084Ig);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A03 = interfaceC90084Ig;
        this.A04 = AbstractC93744aC.A10();
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                throw C18P.A0c(str);
            }
            AbstractC171637zj.A00(this.A01, this.A02, 26);
        } else {
            if (this.A04.getAndSet(true)) {
                return;
            }
            ThreadKey threadKey = this.A02;
            if (!threadKey.A1P()) {
                C144536oz c144536ozA0D = ((C186188pa) AbstractC272018e.A05(167)).A0D(this.A01, threadKey.A0z());
                C24750yX.A0D(Bundle.EMPTY);
                if (c144536ozA0D.A02().A02.get() == EnumC171237yz.A03) {
                    return;
                }
            }
            AbstractC140736iB.A01(this.A00, new C28101DLv(this, 1), threadKey);
        }
    }
}
