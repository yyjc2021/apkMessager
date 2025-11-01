package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* loaded from: classes6.dex */
public final class DTR implements MailboxCallback {
    public static final DTR A00 = new DTR();

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        if (mailboxNullable != null) {
            C24750yX.areEqual(mailboxNullable.value, 0);
        }
    }
}
