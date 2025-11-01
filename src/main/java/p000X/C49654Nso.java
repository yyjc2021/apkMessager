package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.Nso, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49654Nso implements MailboxCallback {
    public static final C49654Nso A00 = new C49654Nso();

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (AnonymousClass001.A1U(obj)) {
            return;
        }
        C18960nH.A0F("UnsendBannerCTAHandlerImplementation", "failed to send receiver banner disable action");
    }
}
