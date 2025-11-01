package p000X;

import com.facebook.mantle.api.MantleApi;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.DTd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28283DTd implements MailboxCallback {
    public static final C28283DTd A00 = new C28283DTd();

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        C24750yX.A0F(mailbox);
        MantleApi.deleteModel(mailbox, "messenger_smart_compose", "20");
    }
}
