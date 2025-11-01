package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.HBu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36026HBu implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsQueryManager$retrieveCommunityMembersRangeFromDatabase$1$1";
    public final /* synthetic */ GKZ A00;
    public final /* synthetic */ MailboxNullable A01;

    public RunnableC36026HBu(GKZ gkz, MailboxNullable mailboxNullable) {
        this.A00 = gkz;
        this.A01 = mailboxNullable;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        GKZ gkz = this.A00;
        MailboxNullable mailboxNullable = this.A01;
        C24750yX.A0F(mailboxNullable);
        ECI.A1M(gkz.A02);
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs != null) {
            if (C18N.A04(ecs) > 0) {
                boolean z = ecs.mResultSet.getBoolean(0, 0);
                boolean z2 = ecs.mResultSet.getBoolean(0, 0);
                if (z || z2) {
                    return;
                }
            }
            ECI.A1M(gkz.A02);
            if (gkz.A0E) {
                return;
            }
            gkz.A0E = true;
            C52742Wq c52742Wq = gkz.A01;
            String str = gkz.A0A;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            long j = Long.parseLong(str);
            int i = GKZ.A0H.value;
            C17700kr c17700kr = C17700kr.A00;
            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(gkz.A05).A00("951388345621219");
            ECr eCrA00 = ECr.A00(gkz, 16);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, eCrA00);
            if (interfaceExecutorC879147rA0P.CtE(new C59098TiB(c52742Wq, mailboxFutureImplA06, privacyContextA00, null, null, null, c17700kr, i, 0, j, true, false, false, false))) {
                return;
            }
            mailboxFutureImplA06.cancel(false);
        }
    }
}
