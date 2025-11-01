package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import java.util.List;

/* renamed from: X.2na */
/* loaded from: classes2.dex */
public final class C59812na implements MailboxCallback {
    public final /* synthetic */ MailboxFutureImpl A00;
    public final /* synthetic */ C59802nZ A01;
    public final /* synthetic */ List A02;

    public C59812na(MailboxFutureImpl mailboxFutureImpl, C59802nZ c59802nZ, List list) {
        this.A01 = c59802nZ;
        this.A00 = mailboxFutureImpl;
        this.A02 = list;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A00, new MailboxNullable(null), 0, 0, "MCAMailboxThreadActionSystemList", "ThreadActionSystemStatusList", new C62252rv(this, 4));
    }
}
