package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* loaded from: classes7.dex */
public final class GyK implements MailboxCallback {
    public static final GyK A00 = new GyK();

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (AnonymousClass001.A1U(obj)) {
            return;
        }
        C18960nH.A0E("NotesNotificationController", "Notes Notification Setting update failed");
    }
}
