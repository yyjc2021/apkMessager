package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.5t4 */
/* loaded from: classes4.dex */
public final class C5t4 extends C4C0 {
    public FbUserSession A00;
    public C4EB A01;
    public C273418w A02;

    public static final void A00(FbUserSession fbUserSession, C5t4 c5t4) {
        CB2 cb2 = new CB2(((MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 65705)).mMailboxApiHandleMetaProvider);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cb2.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C30190ECh(cb2, mailboxFutureImplA04, 8), false);
        mailboxFutureImplA04.addResultCallback(new ED3(c5t4, 2));
    }

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36321421730793045L)) {
            Context contextA0D = C18N.A0D();
            C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(AbstractC93734aB.A12(contextA0D)), new C30203ECw(contextA0D, this, 4), "com.facebook.orca.ACTION_FOLDER_COUNTS_UPDATED");
            this.A01 = c28301DrA0N;
            c28301DrA0N.Cm1();
            A00(fbUserSession, this);
        }
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        C4EB c4eb = this.A01;
        if (c4eb != null) {
            c4eb.DGl();
        }
    }
}
