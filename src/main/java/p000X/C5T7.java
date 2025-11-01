package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.5T7 */
/* loaded from: classes4.dex */
public final class C5T7 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C5T8 A03;
    public final Context A04;
    public final FbUserSession A05;

    public C5T7(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A04 = context;
        this.A05 = fbUserSession;
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 65700);
        C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession, 16585);
        this.A00 = c273418wA00;
        this.A02 = C273518x.A00(68574);
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        this.A03 = new C5T8((C4GJ) c273418wA00.A00.get());
    }

    public final void A00(ThreadKey threadKey) {
        if (threadKey == null || !threadKey.A12()) {
            return;
        }
        C37781kC c37781kC = (C37781kC) this.A01.A00.get();
        long j = threadKey.A01;
        PrivacyContext privacyContextA00 = ((C48272Au) this.A02.A00.get()).A00("529121621636450");
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("runTamThreadBannerEnsureRestrictBottomBannerForCanonicalThread", "direct_db_procedures");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C56267RzJ(c1070751e, privacyContextA00, c37781kC, iA00, 5, j));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }
}
