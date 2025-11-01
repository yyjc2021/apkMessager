package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* loaded from: classes7.dex */
public final class GyB implements MailboxCallback {
    public static final GyB A00 = new GyB();

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (AnonymousClass001.A1U(obj)) {
            return;
        }
        C18960nH.A0E("BackgroundAccountNotificationController", "Background Account Notification Setting update failed");
    }
}
