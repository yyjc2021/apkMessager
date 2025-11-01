package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.78H, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C78H implements InterfaceC30531Og {
    public final C273418w A00;
    public final FbUserSession A01;

    public C78H(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 16581);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
            ((C30401Np) this.A00.A00.get()).A04(EnumC96444fR.THREAD_VIEW);
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                throw C18P.A0c(str);
            }
            ((C30401Np) this.A00.A00.get()).A05(EnumC96444fR.THREAD_VIEW);
        }
    }
}
