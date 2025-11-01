package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes5.dex */
public final class AF3 implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C56332fO A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public AF3(C56332fO c56332fO, ThreadKey threadKey, String str, String str2, long j, boolean z) {
        this.A05 = z;
        this.A01 = c56332fO;
        this.A00 = j;
        this.A04 = str;
        this.A02 = threadKey;
        this.A03 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C24750yX.A0G(mailboxNullable, 0);
        Number number = (Number) mailboxNullable.value;
        boolean zA1S = AnonymousClass001.A1S(number != null ? AbstractC93744aC.A0Y(number) : null);
        String str = this.A05 ? "Copied Message" : null;
        C56332fO c56332fO = this.A01;
        c56332fO.A0C("event_type", AbstractC93724aA.A00(1328));
        c56332fO.A0C("thread_id", String.valueOf(this.A00));
        c56332fO.A0C(TraceFieldType.TransportType, this.A04);
        c56332fO.A0E(Boolean.valueOf(zA1S));
        AbstractC165637oT.A16(c56332fO, this.A02, str);
        c56332fO.A0C("bot_response_id", this.A03);
        c56332fO.Beo();
    }
}
