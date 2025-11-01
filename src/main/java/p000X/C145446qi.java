package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.ArrayList;

/* renamed from: X.6qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145446qi extends AnonymousClass798 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C171207yw A03;
    public final MailboxThreadSourceKey A04;
    public final Context A05;

    /* JADX WARN: Type inference failed for: r0v7, types: [X.7yw] */
    public C145446qi(final Context context, final FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(fbUserSession, 3);
        this.A05 = context;
        this.A04 = mailboxThreadSourceKey;
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(68018);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68019);
        this.A01.A00.get();
        final ThreadKey threadKey = mailboxThreadSourceKey.A00;
        this.A03 = new HOV(context, fbUserSession, threadKey) { // from class: X.7yw
            public final FbUserSession A00;
            public final C273418w A01;
            public final C273418w A02;
            public final C273418w A03;
            public final ThreadKey A04;
            public final Context A05;

            {
                C24750yX.A0G(threadKey, 2);
                this.A05 = context;
                this.A04 = threadKey;
                this.A00 = fbUserSession;
                this.A02 = C273318u.A01(context, 66203);
                this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 67022);
                this.A03 = C273318u.A01(context, 16689);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.HOV
            public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
                C186318pn c186318pn = (C186318pn) obj;
                C24750yX.A0G(c186318pn, 0);
                C5O7 c5o7 = (C5O7) ((C112255Nq) c186318pn.A00).A00.A04;
                if (c5o7 == null) {
                    return null;
                }
                ECS ecs = (ECS) c5o7.A04;
                if (ecs.mResultSet.getCount() <= 0) {
                    return null;
                }
                C0M4 c0m4 = this.A03.A00;
                C40321pS c40321pS = (C40321pS) c0m4.get();
                ThreadKey threadKey2 = this.A04;
                C28051Cd c28051Cd = C1DM.A5F;
                if (!((FbSharedPreferences) c40321pS.A03.get()).BRj(C5S3.A07(threadKey2)) && ecs.mResultSet.getBoolean(0, 118)) {
                    C40321pS c40321pS2 = (C40321pS) c0m4.get();
                    long j = ecs.mResultSet.getLong(0, 119);
                    C28051Cd c28051CdA07 = C5S3.A07(threadKey2);
                    C48c c48cA0V = C18P.A0V(c40321pS2.A03);
                    c48cA0V.CkB(c28051CdA07, j);
                    c48cA0V.commit();
                }
                ArrayList arrayListA1D = ecs.mResultSet.getInteger(0, 1) != 15 ? AbstractC16250gj.A1D(AbstractC165637oT.A1b(5)) : new ArrayList();
                InterfaceC161547hI interfaceC161547hI = (InterfaceC161547hI) c186318pn.A01;
                if (interfaceC161547hI == 0) {
                    return null;
                }
                ECS ecs2 = (ECS) interfaceC161547hI;
                if (ecs2.mResultSet.getCount() <= 0) {
                    return null;
                }
                if ((ecs2.mResultSet.getInteger(0, 2) == 0 || ecs2.mResultSet.getInteger(0, 2) == 2) && !arrayListA1D.contains(Integer.valueOf(ecs2.mResultSet.getInteger(0, 1))) && ecs2.mResultSet.getInteger(0, 4) == 0) {
                    return new C143726nf(AbstractC165627oS.A0o(this.A02), ((C209029wc) C273418w.A0D(this.A01)).A01(interfaceC161547hI, 0));
                }
                return null;
            }
        };
    }
}
