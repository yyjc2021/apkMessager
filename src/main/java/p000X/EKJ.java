package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class EKJ implements HN1 {
    public final C273418w A00;
    public final String A01;
    public final FbUserSession A02;

    public EKJ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = AbstractC93754aD.A0Q(65603);
        this.A01 = ((FbUserSessionImpl) fbUserSession).A02;
    }

    @Override // p000X.HN1
    public void BiL(MontageCard montageCard) throws NumberFormatException {
        try {
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A00);
            long jA09 = AbstractC93734aB.A09(montageCard.A0G);
            long j = Long.parseLong(this.A01);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35682Gyf(4, j, jA09, mailboxFeatureA0Z, mailboxFutureImplA04), false);
        } catch (NumberFormatException e) {
            C18960nH.A0H("MontageMsysMarkReadHandler", "Unable to parse either card id or user id. Cannot convert String to long", e);
        }
    }
}
