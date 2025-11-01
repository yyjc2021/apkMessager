package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Rz2, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56251Rz2 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3269$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C56251Rz2(MailboxFutureImpl mailboxFutureImpl, C476027o c476027o, String str, int i, long j) {
        this.f3269$t = 0;
        this.A02 = c476027o;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3269$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 132);
                L7B l7b = C476027o.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, false, 0, 1, "MCAMailboxStatus", "RichStatusOptimisticMarkRead", c56229RydA00);
                return;
            case 1:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 164);
                str = "MCAMailboxTam";
                str2 = "TamClientAddStickerToCollection";
                break;
            case 2:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 165);
                str = "MCAMailboxTam";
                str2 = "TamClientRemoveCustomStickerFromCollection";
                break;
            case 3:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 13);
                str = "MCAMailboxTam";
                str2 = "TamClientThreadSessionInsert";
                break;
            default:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 15);
                str = "MCAMailboxTam";
                str2 = "TamClientThreadSessionActivate";
                break;
        }
        L7B l7b2 = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, dbConnectionResolutionCallbackA00);
    }

    public C56251Rz2(C1070751e c1070751e, C37781kC c37781kC, String str, int i, int i2, long j) {
        this.f3269$t = i2;
        this.A02 = c37781kC;
        this.A00 = i;
        this.A03 = c1070751e;
        this.A01 = j;
        this.A04 = str;
    }
}
