package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class H6L implements InterfaceC30531Og {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final ThreadKey A04;
    public final Context A05;
    public final FbUserSession A06;

    public H6L(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(threadKey, context, fbUserSession);
        this.A04 = threadKey;
        this.A05 = context;
        this.A06 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66937);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 82440);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 82302);
        this.A00 = C18N.A0L();
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals(AbstractC93724aA.A00(1050))) {
            throw C18P.A0c(str);
        }
        ThreadKey threadKey = this.A04;
        long jA0x = threadKey.A0x();
        C03G c03g = new C03G();
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A02);
        ECr eCrA00 = ECr.A00(c03g, 30);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCrA00);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, C35681Gye.A00(mailboxFeatureA0Z, mailboxFutureImplA06, 21, jA0x), false);
        Number number = (Number) c03g.element;
        MailboxFeature mailboxFeatureA0Z2 = AbstractC22357AkI.A0Z(this.A03);
        String strValueOf = String.valueOf(jA0x);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeatureA0Z2.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm2, new C35640Gwp(mailboxFeatureA0Z2, mailboxFutureImplA04, strValueOf, 14), false);
        C03G c03g2 = new C03G();
        ECr.A01(mailboxFutureImplA04, c03g2, 28);
        Number number2 = (Number) c03g2.element;
        MailboxFeature mailboxFeatureA0Z3 = AbstractC22357AkI.A0Z(this.A01);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z3, 0);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P, new C35640Gwp(mailboxFeatureA0Z3, mailboxFutureImplA042, strValueOf, 1), false);
        C03G c03g3 = new C03G();
        ECr.A01(mailboxFutureImplA042, c03g3, 29);
        Number number3 = (Number) c03g3.element;
        long jMin = number != null ? Math.min(Long.MAX_VALUE, number.longValue()) : Long.MAX_VALUE;
        if (number2 != null) {
            jMin = Math.min(jMin, number2.longValue());
        }
        if (number3 != null) {
            jMin = Math.min(jMin, number3.longValue());
        }
        Long lValueOf = jMin == Long.MAX_VALUE ? null : Long.valueOf(jMin);
        long jA0x2 = threadKey.A0x();
        C28051Cd c28051Cd = C1DM.A08;
        C28051Cd c28051CdA0K = C18O.A0K(C1DM.A46.A06(Uri.encode(String.valueOf(jA0x2))), "/encypted_backup_first_client_encrypted_message_timestamp");
        if (c28051CdA0K != null) {
            C48c c48cEdit = C273418w.A0B(this.A00).edit();
            if (lValueOf == null) {
                c48cEdit.Co4(c28051CdA0K);
            } else {
                c48cEdit.CkB(c28051CdA0K, lValueOf.longValue());
            }
            c48cEdit.commitImmediately();
        }
    }
}
