package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* loaded from: classes5.dex */
public final class AFF implements MailboxCallback {
    public static final AFF A00 = new AFF();

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (AnonymousClass001.A1U(obj)) {
            return;
        }
        C18960nH.A0E(C18M.A00(854), "Failed to truncate thread co presence");
    }
}
