package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.TiD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59100TiD implements MailboxCallback {
    public final /* synthetic */ double A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C46258LvA A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;
    public final /* synthetic */ boolean A0D;

    public C59100TiD(MailboxFutureImpl mailboxFutureImpl, C46258LvA c46258LvA, Number number, String str, String str2, String str3, String str4, String str5, String str6, double d, int i, boolean z, boolean z2, boolean z3) {
        this.A03 = c46258LvA;
        this.A02 = mailboxFutureImpl;
        this.A00 = d;
        this.A01 = i;
        this.A09 = str;
        this.A07 = str2;
        this.A05 = str3;
        this.A04 = number;
        this.A06 = str4;
        this.A08 = str5;
        this.A0A = str6;
        this.A0C = z;
        this.A0B = z2;
        this.A0D = z3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A02, false, 0, 1, "MCAMailboxSticker", "IssueNewStickerSearchQuery", C56229Ryd.A00(this, 138));
    }
}
