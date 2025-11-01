package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.Nsp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49655Nsp implements MailboxCallback {
    public static final C49655Nsp A00 = new C49655Nsp();

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (AnonymousClass001.A1U(obj)) {
            return;
        }
        C18960nH.A0F("UnsendBannerCTAHandlerImplementation", "failed to send sender banner disable action");
    }
}
