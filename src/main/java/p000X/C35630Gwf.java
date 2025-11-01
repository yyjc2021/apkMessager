package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Gwf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35630Gwf implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C32129EzT A01;
    public final /* synthetic */ String A02;

    public C35630Gwf(C32129EzT c32129EzT, String str, long j) {
        this.A01 = c32129EzT;
        this.A02 = str;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        if (mailboxNullable != null) {
            Object obj2 = mailboxNullable.value;
            String str = (String) obj2;
            if (str != null) {
                C32129EzT c32129EzT = this.A01;
                if (obj2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C32129EzT.A01(c32129EzT, str, this.A02, this.A00);
            }
        }
    }
}
