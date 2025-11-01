package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class D9W {
    public static final D9W A00;

    static {
        D9W d9w = new D9W();
        A00 = d9w;
        d9w.toString();
    }

    public static final void A00(FbUserSession fbUserSession, C1CQ c1cq, User user) {
        MailboxFeature mailboxFeatureA0Y = AbstractC22364AkP.A0Y(fbUserSession);
        DTY dty = DTY.A00;
        int iOrdinal = c1cq.ordinal() - 1;
        long jA0B = AbstractC22358AkJ.A0B(user);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Y, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, dty);
        if (interfaceExecutorC879147rA0P.CtE(new DT1(iOrdinal, 2, jA0B, mailboxFeatureA0Y, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @NeverInline
    public static final void A01(FbUserSession fbUserSession, C1CQ c1cq, User user) {
        AbstractC93754aD.A1K(fbUserSession, user);
        ((C30276EGe) C1C7.A05(fbUserSession, 100916)).A01(AbstractC22358AkJ.A0B(user), c1cq.ordinal() - 1);
    }
}
