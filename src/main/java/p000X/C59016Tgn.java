package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Tgn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59016Tgn implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ LAD A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C59016Tgn(LAD lad, MailboxFutureImpl mailboxFutureImpl, String str, String str2, String str3, int i) {
        this.A01 = lad;
        this.A02 = mailboxFutureImpl;
        this.A00 = i;
        this.A03 = str;
        this.A04 = str2;
        this.A05 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A02;
        MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 18);
        L7B l7b = LAD.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 0, "MCAMailboxAvatarArtifacto", "AvatarArtifactsSync", c56231RyfA00);
    }
}
