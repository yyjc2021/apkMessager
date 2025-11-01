package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tgb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59004Tgb implements MailboxCallback {
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ C119555kK A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ String A04;

    public C59004Tgb(C119555kK c119555kK, MailboxFutureImpl mailboxFutureImpl, String str, double d, double d2) {
        this.A02 = c119555kK;
        this.A03 = mailboxFutureImpl;
        this.A00 = d;
        this.A01 = d2;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxLocationSharing", "InsertLocationForAddressQuery", C56231Ryf.A00(this, 165));
    }
}
