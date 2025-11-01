package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class NsF implements MailboxCallback {

    /* renamed from: $t */
    public final int f2921$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public NsF(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f2921$t = i;
        this.A03 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
        this.A04 = str;
        this.A02 = obj4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f2921$t != 0) {
            MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, ECE.A00(324), "MarkSafetyInterventionAsSeenForThread", L7S.A00(this, 38));
            return;
        }
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C24750yX.A0G(mailboxNullable, 0);
        String str = (String) mailboxNullable.value;
        if (str != null) {
            C71Q c71q = (C71Q) this.A03;
            C273418w.A0G(c71q.A05);
            FbUserSession fbUserSession = (FbUserSession) this.A00;
            if (!C18N.A1V(C1DO.A09, C1CO.A08(), 36322937854381606L)) {
                C71Q.A03(fbUserSession, c71q, (SettableFuture) this.A02, this.A04, str);
                return;
            }
            MailboxFeature mailboxFeature = (MailboxFeature) this.A01;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new L7O(mailboxFeature, mailboxFutureImplA04, str, 1), false);
            c71q.A02 = (C4AO) mailboxFutureImplA04.addResultCallback(C273418w.A0E(c71q.A07), new GxI(fbUserSession, this.A02, c71q, this.A04, str, 0));
        }
    }
}
