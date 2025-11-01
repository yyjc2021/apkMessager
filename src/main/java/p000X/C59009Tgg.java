package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.Tgg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59009Tgg implements MailboxCallback {

    /* renamed from: $t */
    public final int f3376$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C59009Tgg(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f3376$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        if (this.f3376$t == 0) {
            MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxAttachments", "AttachmentCtaByCtaId", C56231Ryf.A00(this, 14));
            return;
        }
        AbstractC1070851f.A06(this.A00);
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
        MailboxNullable mailboxNullableA0x = ECF.A0x(null);
        PrivacyContext privacyContext = (PrivacyContext) this.A03;
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 163);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0x, 0, 1, null, privacyContext, "MCAMailboxTam", "TamClientSpamMessageFetch", c56229RydA00);
    }
}
