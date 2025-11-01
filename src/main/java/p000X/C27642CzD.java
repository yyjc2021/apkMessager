package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.CzD */
/* loaded from: classes6.dex */
public final class C27642CzD {
    public InterfaceC76223ei A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final String A05;

    public C27642CzD() {
        String strA0X = AnonymousClass001.A0X(this);
        C24750yX.A0C(strA0X);
        this.A05 = strA0X;
        this.A04 = AbstractC165607oQ.A0J();
        this.A02 = C273518x.A00(16407);
        this.A03 = C273318u.A00(98564);
        this.A01 = C273318u.A00(100461);
    }

    public final C2AH A00(FbUserSession fbUserSession) {
        MailboxFutureImpl mailboxFutureImplA00 = ((CBP) C1C7.A02(null, fbUserSession, 82437)).A00(null);
        C24750yX.A0G(mailboxFutureImplA00, 0);
        return C2AA.A02(new C28510Dc0((Function1) E0A.A00, 10), new C2C3(mailboxFutureImplA00), C273418w.A0E(this.A02));
    }

    public final void A01(FbUserSession fbUserSession, Function1 function1) {
        C2AH c2ahA00 = A00(fbUserSession);
        C273418w.A0J(this.A02, new C28533DcN(function1, this, 19), c2ahA00);
    }

    public final void A02(FbUserSession fbUserSession, boolean z) {
        Long lA0g;
        Long lA0g2;
        C273418w.A0G(this.A03);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        boolean z2 = fbUserSessionImpl.A04;
        if (z) {
            if (z2 || (lA0g2 = AbstractC18180ln.A0g(fbUserSessionImpl.A00)) == null) {
                return;
            }
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_inbox_reminder_notification_setting_turn_on");
            if (c62112rgA0A.isSampled()) {
                C62112rg.A06(c62112rgA0A, AbstractC93724aA.A00(129));
                c62112rgA0A.A7h(new B0V(), "event_data");
                c62112rgA0A.A6X("page_id", lA0g2);
                c62112rgA0A.Beo();
                return;
            }
            return;
        }
        if (z2 || (lA0g = AbstractC18180ln.A0g(fbUserSessionImpl.A00)) == null) {
            return;
        }
        C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1659));
        if (c62112rgA0A2.isSampled()) {
            C62112rg.A06(c62112rgA0A2, AbstractC93724aA.A00(129));
            c62112rgA0A2.A7h(new B0U(), "event_data");
            c62112rgA0A2.A6X("page_id", lA0g);
            c62112rgA0A2.Beo();
        }
    }

    public final boolean A03(FbUserSession fbUserSession) {
        boolean z = true;
        try {
            C32266F8r c32266F8r = (C32266F8r) ((MailboxNullable) ((CBP) C1C7.A02(null, fbUserSession, 82437)).A00(null).get()).value;
            if (c32266F8r != null) {
                z = !c32266F8r.mResultSet.getBoolean(0, 15);
                return z;
            }
        } catch (Exception e) {
            String str = this.A05;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            C18960nH.A0Q(str, e, AbstractC10760Rg.A0Z("Error loading notification settings: ", message));
        }
        return z;
    }
}
