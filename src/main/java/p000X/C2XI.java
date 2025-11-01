package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.2XI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2XI {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C1Ae A03;

    public C2XI(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = C273318u.A03(interfaceC76673fl, 65604);
        this.A02 = C273318u.A03(interfaceC76673fl, 66264);
        this.A01 = C273518x.A00(68574);
    }

    public final void A00(MailboxCallback mailboxCallback) {
        C24750yX.A0G(mailboxCallback, 1);
        C62232rt c62232rt = new C62232rt(mailboxCallback, 5);
        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(this.A00);
        String str = ((ViewerContext) C273418w.A0D(this.A02)).mUserId;
        C24750yX.A0C(str);
        long j = Long.parseLong(str);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c62232rt);
        if (interfaceExecutorC879147rARm.CtE(new C56245Ryu(10, j, mailboxFeature, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
