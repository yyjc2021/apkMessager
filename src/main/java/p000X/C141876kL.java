package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6kL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141876kL implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;

    @NeverInline
    public C141876kL(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(82539);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            throw C18P.A0c(str);
        }
        ((C5S9) this.A01.A00.get()).A00(this.A00);
    }
}
