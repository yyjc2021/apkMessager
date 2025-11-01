package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.TiS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59115TiS implements MailboxCallback {

    /* renamed from: $t */
    public final int f3404$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    @NeverInline
    public C59115TiS(C140336hR c140336hR, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, int i, long j, long j2) {
        this.f3404$t = i;
        this.A02 = c140336hR;
        this.A03 = mailboxFutureImpl;
        this.A04 = privacyContext;
        this.A01 = j;
        this.A00 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3404$t) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A04, "MCAMailboxCatchUp", "GetOldestUnreadMessage", C56231Ryf.A00(this, 33));
                break;
            case 1:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A04, "MCAMailboxCatchUp", "GetUnopenedContentInfo", C56231Ryf.A00(this, 34));
                break;
            case 2:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A04, "MCAMailboxCatchUp", "GetUnreadMessageInfo", C56231Ryf.A00(this, 35));
                break;
            case 3:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A04, "MCAMailboxCatchUp", "TamGetOldestUnreadMessage", C56231Ryf.A00(this, 36));
                break;
            case 4:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A04, "MCAMailboxCatchUp", "TamGetUnopenedContentInfo", C56231Ryf.A00(this, 37));
                break;
            case 5:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A04, "MCAMailboxCatchUp", "TamGetUnreadMessageInfo", C56231Ryf.A00(this, 38));
                break;
            case 6:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, false, 0, 1, AbstractC56224RyX.A0Z(C56583SIx.A00, mailbox, this.A04), null, "MCAMailboxThreadBans", "BanUserFromThread", C56230Rye.A00(this, 32));
                break;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, false, 0, 1, AbstractC56224RyX.A0Z(C56583SIx.A00, mailbox, this.A04), null, "MCAMailboxThreadBans", "UnbanUserFromThread", C56230Rye.A00(this, 33));
                break;
        }
    }

    public C59115TiS(MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, C56583SIx c56583SIx, int i, long j, long j2) {
        this.f3404$t = i;
        this.A02 = c56583SIx;
        this.A04 = mailboxFutureImpl;
        this.A03 = mailboxFutureImpl2;
        this.A01 = j;
        this.A00 = j2;
    }
}
