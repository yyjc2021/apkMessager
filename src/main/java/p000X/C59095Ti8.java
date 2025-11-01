package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import java.util.List;

/* renamed from: X.Ti8 */
/* loaded from: classes11.dex */
public final class C59095Ti8 implements MailboxCallback {
    public final /* synthetic */ C52742Wq A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Boolean A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ List A0A;
    public final /* synthetic */ List A0B;
    public final /* synthetic */ List A0C;

    public C59095Ti8(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, Boolean bool, Number number, Number number2, Number number3, String str, String str2, String str3, String str4, List list, List list2, List list3) {
        this.A00 = c52742Wq;
        this.A01 = mailboxFutureImpl;
        this.A08 = str;
        this.A07 = str2;
        this.A06 = str3;
        this.A0B = list;
        this.A0A = list2;
        this.A09 = str4;
        this.A03 = number;
        this.A05 = number2;
        this.A04 = number3;
        this.A0C = list3;
        this.A02 = bool;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A01;
        MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 48);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 1, "MCAMailboxCommunity", "CreateStandaloneCommunityWithChatTemplates", c56231RyfA00);
    }
}
