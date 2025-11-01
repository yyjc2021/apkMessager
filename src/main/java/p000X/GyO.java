package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* loaded from: classes7.dex */
public final class GyO implements MailboxCallback {
    public static final GyO A00 = new GyO();

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (!AnonymousClass001.A1U(obj)) {
            throw AnonymousClass001.A0T("Failed to add participants using SDK");
        }
    }
}
