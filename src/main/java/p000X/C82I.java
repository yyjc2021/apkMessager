package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.82I, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C82I implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final InterfaceC90084Ig A01;

    @NeverInline
    public C82I(FbUserSession fbUserSession, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(interfaceC90084Ig, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = interfaceC90084Ig;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C0X0 c0x0BjJ;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            throw C18P.A0c(str);
        }
        OnThreadClosed onThreadClosed = (OnThreadClosed) interfaceC872644c;
        C24750yX.A0G(onThreadClosed, 0);
        ThreadKey threadKey = onThreadClosed.A01;
        if ((threadKey.A1R() || threadKey.A15()) && (c0x0BjJ = this.A01.BjJ()) != null) {
            ((C140346hS) ((C82J) AbstractC29061Hl.A06(this.A00, 66846)).A06.A00.get()).A00().addResultCallback(new C187358rd((Function1) new C186668qQ(30, c0x0BjJ, this), 23));
        }
    }
}
