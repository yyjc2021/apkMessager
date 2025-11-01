package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tgh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59010Tgh implements MailboxCallback {

    /* renamed from: $t */
    public final int f3377$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C59010Tgh(Object obj, Object obj2, String str, int i, long j) {
        this.f3377$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
        this.A03 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object objA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i2;
        switch (this.f3377$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 12);
                str = "MCAMailboxAttachments";
                str2 = "MarkAttachmentAsClicked";
                i2 = 1;
                break;
            case 1:
                C58352TBe c58352TBe = (C58352TBe) obj;
                InterfaceC164947n1 interfaceC164947n1 = (InterfaceC164947n1) this.A02;
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint((int) this.A00, "eb_status_end");
                }
                Boolean bool = c58352TBe.A00;
                Number number = c58352TBe.A01;
                BTS bts = new BTS(8, 42, number != null ? AbstractC93744aC.A0Y(number) : null, bool);
                Number number2 = (Number) bts.A01;
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerAnnotate((int) this.A00, "eb_onboard_time", AbstractC93754aD.A09(number2));
                }
                AbstractC157677aR.A00.put(this.A03, bts);
                ((C22I) this.A01).A05(bts);
                return;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 135);
                str = "MCAMailboxSticker";
                str2 = "StickerSearchResultsQuery";
                i = 0;
                i2 = 0;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, dbConnectionResolutionCallbackA00);
    }
}
