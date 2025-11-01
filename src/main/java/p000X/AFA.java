package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* loaded from: classes5.dex */
public final class AFA implements MailboxCallback {
    public static final AFA A00 = new AFA();

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (AnonymousClass001.A1U(obj)) {
            return;
        }
        C18960nH.A0E("AdminActionsMsysApi", "Bulk delete not successfully submitted");
    }
}
