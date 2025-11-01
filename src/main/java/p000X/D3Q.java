package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* loaded from: classes6.dex */
public final class D3Q {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public PrivacyContext A05;

    public static final void A00(OTz oTz, D3Q d3q, C31761EsB c31761EsB, boolean z) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(d3q.A02);
        Long lValueOf = Long.valueOf(c31761EsB.A00);
        String str = c31761EsB.A05;
        if (z) {
            L7P l7p = new L7P(oTz, d3q, 9);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, l7p);
            if (interfaceExecutorC879147rA0I.CtE(new Ns8(mailboxFeatureA0Z, mailboxFutureImplA06, lValueOf, str, 1))) {
                return;
            }
            mailboxFutureImplA06.A08();
            return;
        }
        L7P l7p2 = new L7P(oTz, d3q, 10);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm, l7p2);
        if (interfaceExecutorC879147rARm.CtE(new Ns8(mailboxFeatureA0Z, mailboxFutureImplA062, lValueOf, str, 2))) {
            return;
        }
        mailboxFutureImplA062.A08();
    }

    public static final void A01(OTz oTz, D3Q d3q, C31761EsB c31761EsB, boolean z) {
        C1070751e c1070751e;
        int i;
        ThreadKey threadKey = c31761EsB.A03;
        String str = c31761EsB.A06;
        if (str == null || AbstractC18130li.A0Q(str) || threadKey == null || !threadKey.A15()) {
            A00(oTz, d3q, c31761EsB, z);
            return;
        }
        FbUserSession fbUserSession = d3q.A00;
        if (!C18N.A1X(C1CO.A08(), 36318707313227841L)) {
            ((C34136G8n) C273418w.A0D(d3q.A01)).A00(fbUserSession, new C22493AmX(6, oTz, d3q, c31761EsB, z), str, c31761EsB.A00);
            return;
        }
        C877146l c877146l = (C877146l) C273418w.A0D(d3q.A03);
        Long lValueOf = Long.valueOf(c31761EsB.A00);
        String str2 = c31761EsB.A05;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c877146l.mMailboxApiHandleMetaProvider.ARm(0);
        if (z) {
            c1070751e = new C1070751e(interfaceExecutorC879147rARm);
            int iA03 = AbstractC62092re.A03(c1070751e, "messengerRestrictContact");
            C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C35684Gyh(c1070751e, c877146l, (Number) lValueOf, str2, iA03, 9), false), iA03);
            i = 13;
        } else {
            c1070751e = new C1070751e(interfaceExecutorC879147rARm);
            int iA032 = AbstractC62092re.A03(c1070751e, "messengerUnrestrictContact");
            C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C35684Gyh(c1070751e, c877146l, (Number) lValueOf, str2, iA032, 10), false), iA032);
            i = 14;
        }
        c1070751e.addResultCallback(new L7P(oTz, d3q, i));
    }
}
