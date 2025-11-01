package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5pt */
/* loaded from: classes4.dex */
public final class C122615pt implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;

    @NeverInline
    public C122615pt(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 69584);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C122625pu c122625pu;
        boolean z;
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            throw C18P.A0c(str);
        }
        FbUserSession fbUserSession = this.A00;
        if (!C18N.A1X(C1CO.A03(), 72341517146070002L)) {
            c122625pu = (C122625pu) C273418w.A0D(this.A01);
            z = true;
        } else {
            if (C18N.A1X(C1CO.A03(), 2378184526359829491L)) {
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 99768);
                C187358rd c187358rd = new C187358rd(this, 29);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187358rd);
                if (interfaceExecutorC879147rARm.CtE(new C30190ECh(mailboxFeature, mailboxFutureImplA06, 12))) {
                    return;
                }
                mailboxFutureImplA06.cancel(false);
                return;
            }
            c122625pu = (C122625pu) C273418w.A0D(this.A01);
            z = false;
        }
        c122625pu.A00(z);
    }
}
