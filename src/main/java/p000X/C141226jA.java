package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadview.ReportThreadViewOpen;

/* renamed from: X.6jA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141226jA implements InterfaceC30531Og {
    public C4AO A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C2X3 A04;
    public final FbUserSession A05;

    public C141226jA(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A05 = fbUserSession;
        this.A03 = C273518x.A00(68574);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 65699);
        this.A04 = new C2X3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        ?? r4;
        ThreadKey threadKey;
        long j;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode == -1991585123) {
            if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                r4 = 0;
                C24750yX.A0G(onThreadOpened, 0);
                threadKey = onThreadOpened.A01;
                if (!threadKey.A17() && !threadKey.A18()) {
                    return;
                }
                j = 0;
                if (this.A04.A01(j)) {
                }
            }
            throw C18P.A0c(str);
        }
        if (iHashCode != 120335550) {
            if (iHashCode == 1956440992 && str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                C4AO c4ao = this.A00;
                if (c4ao != null) {
                    c4ao.cancel();
                }
                this.A00 = null;
                this.A04.A00(C0RG.A0C);
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
            r4 = 0;
            C24750yX.A0G(onThreadVisible, 0);
            threadKey = onThreadVisible.A00;
            if (threadKey.A17() || threadKey.A18()) {
                j = 2700000;
                if (this.A04.A01(j)) {
                    return;
                }
                ReportThreadViewOpen reportThreadViewOpen = new ReportThreadViewOpen(threadKey, threadKey.A0z().hashCode());
                C140056gy c140056gyA00 = AbstractC141026ih.A00();
                c140056gyA00.A00 = this.A01;
                C25W.A01(c140056gyA00, reportThreadViewOpen);
                MailboxFeature mailboxFeature = (MailboxFeature) this.A02.A00.get();
                long jA0x = threadKey.A0x();
                PrivacyContext privacyContextA00 = ((C48272Au) this.A03.A00.get()).A00("951388345621219");
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(r4);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new ELY(r4, jA0x, mailboxFeature, mailboxFutureImpl, privacyContextA00))) {
                    mailboxFutureImpl.cancel(r4);
                }
                this.A00 = (C4AO) mailboxFutureImpl.addResultCallback(new C22406Al6(this, 18));
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
