package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Nsc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49642Nsc implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C48521N8o A02;
    public final /* synthetic */ C48363N0d A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ MailboxCallback A05;
    public final /* synthetic */ C46268LvK A06;
    public final /* synthetic */ Integer A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;

    public C49642Nsc(C48521N8o c48521N8o, C48363N0d c48363N0d, ThreadKey threadKey, MailboxCallback mailboxCallback, C46268LvK c46268LvK, Integer num, String str, String str2, long j, long j2) {
        this.A03 = c48363N0d;
        this.A09 = str;
        this.A08 = str2;
        this.A01 = j;
        this.A00 = j2;
        this.A04 = threadKey;
        this.A07 = num;
        this.A06 = c46268LvK;
        this.A05 = mailboxCallback;
        this.A02 = c48521N8o;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int iA00;
        Integer numA0s;
        MailboxCallback mailboxCallback;
        long j;
        long j2;
        boolean z;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C24750yX.A0G(mailboxNullable, 0);
        C48363N0d c48363N0d = this.A03;
        String str = this.A09;
        String str2 = this.A08;
        long j3 = this.A01;
        long j4 = this.A00;
        ThreadKey threadKey = this.A04;
        Integer num = this.A07;
        C46268LvK c46268LvK = this.A06;
        MailboxCallback mailboxCallback2 = this.A05;
        ECS ecs = (ECS) mailboxNullable.value;
        C24750yX.A0G(num, 5);
        long jA0x = threadKey.A0x();
        long jA05 = AbstractC22362AkN.A05(c48363N0d.A04);
        long j5 = (ecs == null || C18N.A04(ecs) <= 0) ? 0L : ecs.mResultSet.getLong(0, 0);
        Integer num2 = C0RG.A00;
        if (num == num2) {
            iA00 = AbstractC47394MhP.A00(num2);
            numA0s = AbstractC22354AkF.A0s();
            mailboxCallback = null;
            z = true;
            j = j4;
            j2 = j3;
        } else {
            if (ecs == null || !ecs.mResultSet.getBoolean(0, 1) || j5 <= 0) {
                C18960nH.A0E("HTReactions", AbstractC10760Rg.A0Z("Unable to fetch FBId for reaction ", str));
                return;
            }
            iA00 = AbstractC47394MhP.A00(C0RG.A0C);
            numA0s = AbstractC22354AkF.A0s();
            mailboxCallback = null;
            j = j4;
            j2 = j3;
            z = false;
        }
        c46268LvK.A01(mailboxCallback2, mailboxCallback, numA0s, str2, str, iA00, jA05, jA0x, j, j2, j5, z);
    }
}
