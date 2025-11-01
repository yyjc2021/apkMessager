package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.TgV, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58998TgV implements MailboxCallback {
    public final /* synthetic */ MailboxFutureImpl A00;
    public final /* synthetic */ C46258LvA A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;

    public C58998TgV(MailboxFutureImpl mailboxFutureImpl, C46258LvA c46258LvA, String str, boolean z) {
        this.A01 = c46258LvA;
        this.A00 = mailboxFutureImpl;
        this.A02 = str;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A00, AbstractC165617oR.A0R(), 0, 0, "MCAMailboxSticker", "StickerSearchStatusQuery", C56229Ryd.A00(this, 136));
    }
}
