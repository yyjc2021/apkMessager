package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* loaded from: classes9.dex */
public final class NsY implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C48521N8o A01;
    public final /* synthetic */ C48363N0d A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ MailboxCallback A04;
    public final /* synthetic */ C46268LvK A05;
    public final /* synthetic */ Integer A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public NsY(C48521N8o c48521N8o, C48363N0d c48363N0d, ThreadKey threadKey, MailboxCallback mailboxCallback, C46268LvK c46268LvK, Integer num, String str, String str2, long j) {
        this.A08 = str;
        this.A01 = c48521N8o;
        this.A02 = c48363N0d;
        this.A07 = str2;
        this.A00 = j;
        this.A03 = threadKey;
        this.A06 = num;
        this.A05 = c46268LvK;
        this.A04 = mailboxCallback;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
        if (ecsA0n != null) {
            if (C18N.A04(ecsA0n) < 1) {
                C18960nH.A0E("HTReactions", AbstractC10760Rg.A0Z("Unable to fetch FBId for reaction ", this.A08));
                return;
            }
            long j = ecsA0n.mResultSet.getLong(0, 0);
            C48363N0d c48363N0d = this.A02;
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A04(c48363N0d.A00, c48363N0d.A01, 66929);
            String str = this.A07;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new Ns7(mailboxFeature, mailboxFutureImplA04, str, 2, j), false);
            String str2 = this.A08;
            long j2 = this.A00;
            ThreadKey threadKey = this.A03;
            Integer num = this.A06;
            C46268LvK c46268LvK = this.A05;
            mailboxFutureImplA04.addResultCallback(new C49642Nsc(this.A01, c48363N0d, threadKey, this.A04, c46268LvK, num, str2, str, j, j2));
        }
    }
}
