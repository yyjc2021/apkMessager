package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Csg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27324Csg {
    public FbUserSession A00;
    public C23J A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public InterfaceC76223ei A05;

    public static final void A00(C27324Csg c27324Csg) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c27324Csg.A04);
        C22388Ako c22388AkoA00 = C22388Ako.A00(c27324Csg, 71);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
        if (interfaceExecutorC879147rARm.CtE(C22463Am3.A00(mailboxFeatureA0Z, mailboxFutureImplA06, 78))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
