package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.presence.api.model.Note;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public final class HLR extends C0RQ implements Function2 {
    public final /* synthetic */ C0K4 $advancedCryptoAttachmentForwardHelper$delegate;
    public final /* synthetic */ List $contactPks;
    public final /* synthetic */ Message $message;
    public final /* synthetic */ MailboxNullable $result;
    public final /* synthetic */ String $sendAttributionRaw;
    public final /* synthetic */ C5QX this$0;
    public final /* synthetic */ C30274EGc this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HLR(Message message, C30274EGc c30274EGc, C5QX c5qx, MailboxNullable mailboxNullable, String str, List list, C0K4 c0k4) {
        super(2);
        this.this$0 = c5qx;
        this.$result = mailboxNullable;
        this.$message = message;
        this.$sendAttributionRaw = str;
        this.$advancedCryptoAttachmentForwardHelper$delegate = c0k4;
        this.this$1 = c30274EGc;
        this.$contactPks = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Note note = (Note) obj;
        long jA07 = AnonymousClass001.A07(obj2);
        C24750yX.A0G(note, 0);
        String strA03 = C5QX.A03(note);
        GJH gjh = (GJH) this.$advancedCryptoAttachmentForwardHelper$delegate.getValue();
        MailboxNullable mailboxNullable = this.$result;
        Message message = this.$message;
        String str = this.$sendAttributionRaw;
        Gn4 gn4 = new Gn4(message, this.this$1, str, this.$contactPks);
        Long lValueOf = Long.valueOf(jA07);
        C18O.A1K(mailboxNullable, 0, message);
        gjh.A0D.execute(new RunnableC36117HFh(null, message, gn4, gjh, null, mailboxNullable, lValueOf, strA03, str));
        return C0Es.A00;
    }
}
